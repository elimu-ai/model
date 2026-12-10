package ai.elimu.model.v2.srs;

import java.util.Calendar;
import java.util.List;

import ai.elimu.model.v2.gson.analytics.AssessmentEventGson;

public class SpacedRepetitionHelper {
    
    /**
     * Calculates the probability that a student will be able to recall the correct answer in the
     * next assessment.
     *
     * If the student fails to demonstrate mastery during an assessment event, the sequence is
     * restarted from the beginning.
     *
     * @param assessmentEventGsons assessments in descending order, with the most recent event first
     * @param timeOfMastery the current time, or a past time if you want to calculate mastery scores for past dates
     * @return A value in the range [0.0, 1.0]
     */
    public static float getRecallProbability(List<AssessmentEventGson> assessmentEventGsons, Calendar timeOfMastery) {
        int numberOfCorrectInSequence = 0;

        for (AssessmentEventGson assessmentEventGson : assessmentEventGsons) {
            if (assessmentEventGson.getMasteryScore() == 1.00f) {
                numberOfCorrectInSequence++;
            } else {
                break;
            }
        }

        if (numberOfCorrectInSequence == 0) {
            // The most recent assessment was not mastered.
            return 0.0f;
        }

        long minutesPassedSinceMostRecentAssessment = (timeOfMastery.getTimeInMillis() - assessmentEventGsons.get(0).getTimestamp().getTimeInMillis()) / 1_000 / 60;
        
        double forgettingRate = 0.05 / Math.pow(2.0, numberOfCorrectInSequence - 1);
        
        double recallProbability = Math.pow(1.0 - forgettingRate, (double) minutesPassedSinceMostRecentAssessment);
        return (float) recallProbability;
    }
}

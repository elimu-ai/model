package ai.elimu.model.v2.gson.analytics;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Based on https://github.com/elimu-ai/webapp/blob/main/src/main/java/ai/elimu/entity/analytics/StoryBookLearningEvent.java
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class StoryBookLearningEventGson extends LearningEventGson {

  private String storyBookTitle;
  
  private Long storyBookId;
}

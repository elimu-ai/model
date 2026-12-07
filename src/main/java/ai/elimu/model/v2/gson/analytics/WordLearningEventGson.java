package ai.elimu.model.v2.gson.analytics;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Based on https://github.com/elimu-ai/webapp/blob/main/src/main/java/ai/elimu/entity/analytics/WordLearningEvent.java
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class WordLearningEventGson extends LearningEventGson {

  private String wordText;
  
  private Long wordId;
}

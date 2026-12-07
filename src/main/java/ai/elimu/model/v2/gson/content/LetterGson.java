package ai.elimu.model.v2.gson.content;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Based on https://github.com/elimu-ai/webapp/blob/main/src/main/java/ai/elimu/entity/content/Letter.java
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class LetterGson extends ContentGson {

  private String text;
  
  private Boolean diacritic;
}

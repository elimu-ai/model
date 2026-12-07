package ai.elimu.model.v2.gson.content;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Based on https://github.com/elimu-ai/webapp/blob/main/src/main/java/ai/elimu/entity/content/Number.java
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class NumberGson extends ContentGson {

  private Integer value;

  private String symbol;
}

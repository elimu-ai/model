package ai.elimu.model.v2.gson.content;

import ai.elimu.model.v2.gson.BaseEntityGson;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Based on https://github.com/elimu-ai/webapp/blob/main/src/main/java/ai/elimu/entity/content/Content.java
 */
@Data
@EqualsAndHashCode(callSuper = true)
public abstract class ContentGson extends BaseEntityGson {

  private Integer revisionNumber;

  private Integer usageCount;
}

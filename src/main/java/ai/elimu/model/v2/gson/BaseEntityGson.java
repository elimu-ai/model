package ai.elimu.model.v2.gson;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Based on https://github.com/elimu-ai/webapp/blob/main/src/main/java/ai/elimu/entity/BaseEntity.java
 */
@Data
@EqualsAndHashCode
public abstract class BaseEntityGson {

  private Long id;
}

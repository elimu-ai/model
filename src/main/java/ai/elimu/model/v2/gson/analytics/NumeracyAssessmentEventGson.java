package ai.elimu.model.v2.gson.analytics;

import java.util.List;

import ai.elimu.model.v2.enums.analytics.ContentType;
import ai.elimu.model.v2.enums.content.NumeracySkill;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Based on https://github.com/elimu-ai/webapp/blob/main/src/main/java/ai/elimu/entity/analytics/NumeracyAssessmentEvent.java
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class NumeracyAssessmentEventGson extends AssessmentEventGson {

  private NumeracySkill numeracySkill;

  private List<Integer> numberValues;

  /**
   * The sequence of content IDs. E.g. {@code [22]} for representing one Number Word, and {@code [22,26,19]} for
   * representing three Number Words.
   *
   * This field might not be included, e.g. if the event occurred in a 3rd-party app that did not
   * load the content from the elimu.ai Content Provider. In that case, this field will be {@code null}.
   */
  private List<Long> contentIds;

  /**
   * If the {@link #contentIds} field has been set, its content type also needs to be stored. This is
   * because we want to be able to query assessment events for a specific content type.
   */
  private ContentType contentType;
}

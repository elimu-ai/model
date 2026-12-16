package ai.elimu.model.v2.gson.analytics;

import ai.elimu.model.v2.gson.BaseEntityGson;
import java.util.Calendar;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Based on https://github.com/elimu-ai/webapp/blob/main/src/main/java/ai/elimu/entity/analytics/LearningEvent.java
 */
@Data
@EqualsAndHashCode(callSuper = true)
public abstract class LearningEventGson extends BaseEntityGson {

  private Calendar timestamp;

  private String androidId;

  private String packageName;

  /**
   * The {@code versionCode} of the app (see {@link #packageName}) that reported the event.
   * E.g. {@code 1002003}.
   *
   * See https://developer.android.com/reference/android/content/pm/PackageInfo#versionCode
   */
  private Integer packageVersion;

  /**
   * Any additional data should be stored in the format of a JSON object.
   * 
   * Example:
   * <pre>
   * {'spelling_consistency': 'HIGHLY_PHONEMIC'}
   * </pre>
   */
  private String additionalData;
}

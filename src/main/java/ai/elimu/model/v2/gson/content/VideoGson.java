package ai.elimu.model.v2.gson.content;

import ai.elimu.model.v2.enums.content.LiteracySkill;
import ai.elimu.model.v2.enums.content.NumeracySkill;
import ai.elimu.model.v2.enums.content.VideoFormat;
import java.util.Set;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Based on https://github.com/elimu-ai/webapp/blob/main/src/main/java/ai/elimu/entity/content/multimedia/Video.java
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class VideoGson extends ContentGson {

  private String title;

  private VideoFormat videoFormat;

  private String checksumMd5;

  private String fileUrl;

  private String subtitles;

  private Integer fileSize;

  private ImageGson posterImage;

  private Set<NumberGson> numbers;

  private Set<WordGson> words;

  private Set<LiteracySkill> literacySkills;
  
  private Set<NumeracySkill> numeracySkills;
}

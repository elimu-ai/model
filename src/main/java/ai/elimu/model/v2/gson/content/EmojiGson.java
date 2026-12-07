package ai.elimu.model.v2.gson.content;

import java.util.Set;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Based on https://github.com/elimu-ai/webapp/blob/main/src/main/java/ai/elimu/entity/content/Emoji.java
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class EmojiGson extends ContentGson {

  private String glyph;

  private Double unicodeVersion;

  private Double unicodeEmojiVersion;

  private Set<WordGson> words;
}

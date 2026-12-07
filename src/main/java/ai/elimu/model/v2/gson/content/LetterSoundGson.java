package ai.elimu.model.v2.gson.content;

import java.util.List;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Based on https://github.com/elimu-ai/webapp/blob/main/src/main/java/ai/elimu/entity/content/LetterSound.java
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class LetterSoundGson extends ContentGson {

  private List<LetterGson> letters;

  private List<SoundGson> sounds;
}

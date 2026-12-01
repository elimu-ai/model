package ai.elimu.model.v2.gson.content;

import ai.elimu.model.v2.enums.content.sound.ConsonantPlace;
import ai.elimu.model.v2.enums.content.sound.ConsonantType;
import ai.elimu.model.v2.enums.content.sound.ConsonantVoicing;
import ai.elimu.model.v2.enums.content.sound.LipRounding;
import ai.elimu.model.v2.enums.content.sound.SoundType;
import ai.elimu.model.v2.enums.content.sound.Viseme;
import ai.elimu.model.v2.enums.content.sound.VowelFrontness;
import ai.elimu.model.v2.enums.content.sound.VowelHeight;
import ai.elimu.model.v2.enums.content.sound.VowelLength;
import java.util.List;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * For documentation, see https://github.com/elimu-ai/webapp/tree/main/src/main/java/ai/elimu/entity
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class SoundGson extends ContentGson {

  private String valueIpa;

  private Boolean diacritic;

  private SoundType soundType;

  /**
   * Only used if {@code soundType == SoundType.VOWEL}
   */
  private VowelLength vowelLength;

  /**
   * Only used if {@code soundType == SoundType.VOWEL}
   */
  private VowelHeight vowelHeight;

  /**
   * Only used if {@code soundType == SoundType.VOWEL}
   */
  private VowelFrontness vowelFrontness;

  private LipRounding lipRounding;

  /**
   * Only used if {@code soundType == SoundType.CONSONANT}
   */
  private ConsonantType consonantType;

  /**
   * Only used if {@code soundType == SoundType.CONSONANT}
   */
  private ConsonantPlace consonantPlace;

  /**
   * Only used if {@code soundType == SoundType.CONSONANT}
   */
  private ConsonantVoicing consonantVoicing;

  private String valueSampa;

  /**
   * The mouth shapes of the sound, in the order they are made. Most sounds have one, while a
   * diphthong (e.g. /aɪ/) can have two.
   */
  private List<Viseme> visemes;
}

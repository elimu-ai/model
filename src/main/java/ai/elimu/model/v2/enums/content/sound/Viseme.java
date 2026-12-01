package ai.elimu.model.v2.enums.content.sound;

/**
 * The mouth shape that goes with a group of speech sounds. Sounds that look the same when spoken
 * (e.g. /p/, /b/ and /m/, which all start with the lips pressed together) share one viseme.
 */
public enum Viseme {

    // Consonants

    /** /p/ /b/ /m/ — lips pressed together. */
    BILABIAL,

    /** /f/ /v/ — upper teeth resting on the lower lip. */
    LABIODENTAL,

    /** /θ/ /ð/ — tongue tip pushed out between the teeth. */
    DENTAL,

    /** /t/ /d/ /n/ /l/ — tongue tip raised behind the upper teeth. */
    ALVEOLAR,

    /** /s/ /z/ — teeth almost closed, lips spread. */
    SIBILANT,

    /** /ʃ/ /ʒ/ /tʃ/ /dʒ/ — lips rounded and pushed forward, teeth close together. */
    POSTALVEOLAR,

    /** /j/ — lips spread, middle of the tongue raised. */
    PALATAL,

    /** /k/ /g/ /ŋ/ — mouth a little open, back of the tongue raised. */
    VELAR,

    /** /h/ — relaxed, slightly open mouth. */
    GLOTTAL,

    /** /r/ — lips slightly rounded, tongue pulled up and back. */
    RHOTIC,

    /** /w/ — small, rounded lips. */
    LABIAL_VELAR,

    // Vowels

    /** /ɑ/ /a/ /ɒ/ — jaw dropped, mouth wide open. */
    OPEN_BACK,

    /** /æ/ — mouth open and spread. */
    NEAR_OPEN_FRONT,

    /** /ɛ/ /e/ — mouth half open and spread. */
    MID_FRONT,

    /** /i/ /ɪ/ — lips spread into a smile, teeth showing, tongue high. */
    CLOSE_FRONT,

    /** /ə/ /ʌ/ /ɜ/ — relaxed, half-open mouth. */
    MID_CENTRAL,

    /** /ɔ/ /o/ — jaw half open, lips rounded. */
    MID_BACK_ROUNDED,

    /** /u/ /ʊ/ — small, tightly rounded lips. */
    CLOSE_BACK_ROUNDED
}

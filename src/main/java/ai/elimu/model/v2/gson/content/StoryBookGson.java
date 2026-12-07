package ai.elimu.model.v2.gson.content;

import ai.elimu.model.v2.enums.ReadingLevel;
import java.util.List;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Based on https://github.com/elimu-ai/webapp/blob/main/src/main/java/ai/elimu/entity/content/StoryBook.java
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class StoryBookGson extends ContentGson {

  private String title;

  private String description;

  private ImageGson coverImage;

  private ReadingLevel readingLevel;

  private List<StoryBookChapterGson> storyBookChapters;
}

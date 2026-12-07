package ai.elimu.model.v2.gson.content;

import ai.elimu.model.v2.gson.BaseEntityGson;
import java.util.List;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Based on https://github.com/elimu-ai/webapp/blob/main/src/main/java/ai/elimu/entity/content/StoryBookChapter.java
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class StoryBookChapterGson extends BaseEntityGson {

  private Integer sortOrder;

  private ImageGson image;

  private List<StoryBookParagraphGson> storyBookParagraphs;
}

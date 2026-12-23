/*
 * Emby Server REST API (BETA)
 * 
 */

package embyclient.model;

import java.util.Objects;
import java.util.Arrays;
import com.google.gson.annotations.SerializedName;
import java.io.IOException;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

/**
 * Gets or Sets Entities.ItemGroupingType
 */
@JsonAdapter(EntitiesItemGroupingType.Adapter.class)
public enum EntitiesItemGroupingType {
  ARTISTS("Artists"),
  ALBUMARTISTS("AlbumArtists"),
  GENRES("Genres"),
  STUDIOS("Studios"),
  TAGS("Tags"),
  COMPOSERS("Composers"),
  COLLECTIONS("Collections"),
  ALBUMS("Albums"),
  COLLECTIONFOLDERS("CollectionFolders"),
  LIVETVSERIES("LiveTVSeries"),
  GAMESYSTEMS("GameSystems"),
  PEOPLE("People");

  private String value;

  EntitiesItemGroupingType(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static EntitiesItemGroupingType fromValue(String input) {
    for (EntitiesItemGroupingType b : EntitiesItemGroupingType.values()) {
      if (b.value.equals(input)) {
        return b;
      }
    }
    return null;
  }

  public static class Adapter extends TypeAdapter<EntitiesItemGroupingType> {
    @Override
    public void write(final JsonWriter jsonWriter, final EntitiesItemGroupingType enumeration) throws IOException {
      jsonWriter.value(String.valueOf(enumeration.getValue()));
    }

    @Override
    public EntitiesItemGroupingType read(final JsonReader jsonReader) throws IOException {
      Object value = jsonReader.nextString();
      return EntitiesItemGroupingType.fromValue((String)(value));
    }
  }
}

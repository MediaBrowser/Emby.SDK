/*
 * Emby Server REST API (BETA)
 * 
 */

package embyclient.model;

import java.util.Objects;
import java.util.Arrays;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.IOException;
/**
 * Class holding a string that will be transparently parsed or emitted when serialising from or to JSON.  
 */
@Schema(description = "Class holding a string that will be transparently parsed or emitted when serialising from or to JSON.  ")

public class SerializationJsonString {
  @SerializedName("Json")
  private String json = null;

  public SerializationJsonString json(String json) {
    this.json = json;
    return this;
  }

   /**
   * Get json
   * @return json
  **/
  @Schema(description = "")
  public String getJson() {
    return json;
  }

  public void setJson(String json) {
    this.json = json;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SerializationJsonString serializationJsonString = (SerializationJsonString) o;
    return Objects.equals(this.json, serializationJsonString.json);
  }

  @Override
  public int hashCode() {
    return Objects.hash(json);
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SerializationJsonString {\n");
    
    sb.append("    json: ").append(toIndentedString(json)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(java.lang.Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }

}

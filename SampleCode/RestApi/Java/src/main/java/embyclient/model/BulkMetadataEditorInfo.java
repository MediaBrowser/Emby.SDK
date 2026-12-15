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
import embyclient.model.BulkMetadataEditorField;
import embyclient.model.ParentalRating;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
/**
 * BulkMetadataEditorInfo
 */


public class BulkMetadataEditorInfo {
  @SerializedName("Fields")
  private List<BulkMetadataEditorField> fields = null;

  @SerializedName("ParentalRatingOptions")
  private List<ParentalRating> parentalRatingOptions = null;

  public BulkMetadataEditorInfo fields(List<BulkMetadataEditorField> fields) {
    this.fields = fields;
    return this;
  }

  public BulkMetadataEditorInfo addFieldsItem(BulkMetadataEditorField fieldsItem) {
    if (this.fields == null) {
      this.fields = new ArrayList<>();
    }
    this.fields.add(fieldsItem);
    return this;
  }

   /**
   * The fields editable for every selected item.
   * @return fields
  **/
  @Schema(description = "The fields editable for every selected item.")
  public List<BulkMetadataEditorField> getFields() {
    return fields;
  }

  public void setFields(List<BulkMetadataEditorField> fields) {
    this.fields = fields;
  }

  public BulkMetadataEditorInfo parentalRatingOptions(List<ParentalRating> parentalRatingOptions) {
    this.parentalRatingOptions = parentalRatingOptions;
    return this;
  }

  public BulkMetadataEditorInfo addParentalRatingOptionsItem(ParentalRating parentalRatingOptionsItem) {
    if (this.parentalRatingOptions == null) {
      this.parentalRatingOptions = new ArrayList<>();
    }
    this.parentalRatingOptions.add(parentalRatingOptionsItem);
    return this;
  }

   /**
   * The rating choices for the selected items&#x27; metadata countries.
   * @return parentalRatingOptions
  **/
  @Schema(description = "The rating choices for the selected items' metadata countries.")
  public List<ParentalRating> getParentalRatingOptions() {
    return parentalRatingOptions;
  }

  public void setParentalRatingOptions(List<ParentalRating> parentalRatingOptions) {
    this.parentalRatingOptions = parentalRatingOptions;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    BulkMetadataEditorInfo bulkMetadataEditorInfo = (BulkMetadataEditorInfo) o;
    return Objects.equals(this.fields, bulkMetadataEditorInfo.fields) &&
        Objects.equals(this.parentalRatingOptions, bulkMetadataEditorInfo.parentalRatingOptions);
  }

  @Override
  public int hashCode() {
    return Objects.hash(fields, parentalRatingOptions);
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class BulkMetadataEditorInfo {\n");
    
    sb.append("    fields: ").append(toIndentedString(fields)).append("\n");
    sb.append("    parentalRatingOptions: ").append(toIndentedString(parentalRatingOptions)).append("\n");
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

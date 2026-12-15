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
import embyclient.model.UpdateBulkMetadataField;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
/**
 * UpdateBulkMetadata
 */


public class UpdateBulkMetadata {
  @SerializedName("ItemIds")
  private String itemIds = null;

  @SerializedName("Fields")
  private List<UpdateBulkMetadataField> fields = null;

  public UpdateBulkMetadata itemIds(String itemIds) {
    this.itemIds = itemIds;
    return this;
  }

   /**
   * Get itemIds
   * @return itemIds
  **/
  @Schema(description = "")
  public String getItemIds() {
    return itemIds;
  }

  public void setItemIds(String itemIds) {
    this.itemIds = itemIds;
  }

  public UpdateBulkMetadata fields(List<UpdateBulkMetadataField> fields) {
    this.fields = fields;
    return this;
  }

  public UpdateBulkMetadata addFieldsItem(UpdateBulkMetadataField fieldsItem) {
    if (this.fields == null) {
      this.fields = new ArrayList<>();
    }
    this.fields.add(fieldsItem);
    return this;
  }

   /**
   * Get fields
   * @return fields
  **/
  @Schema(description = "")
  public List<UpdateBulkMetadataField> getFields() {
    return fields;
  }

  public void setFields(List<UpdateBulkMetadataField> fields) {
    this.fields = fields;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    UpdateBulkMetadata updateBulkMetadata = (UpdateBulkMetadata) o;
    return Objects.equals(this.itemIds, updateBulkMetadata.itemIds) &&
        Objects.equals(this.fields, updateBulkMetadata.fields);
  }

  @Override
  public int hashCode() {
    return Objects.hash(itemIds, fields);
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class UpdateBulkMetadata {\n");
    
    sb.append("    itemIds: ").append(toIndentedString(itemIds)).append("\n");
    sb.append("    fields: ").append(toIndentedString(fields)).append("\n");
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

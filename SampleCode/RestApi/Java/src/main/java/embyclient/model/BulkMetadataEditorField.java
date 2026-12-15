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
import embyclient.model.NameLongIdPair;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
/**
 * BulkMetadataEditorField
 */


public class BulkMetadataEditorField {
  @SerializedName("Name")
  private String name = null;

  @SerializedName("Value")
  private Object value = null;

  @SerializedName("Items")
  private List<NameLongIdPair> items = null;

  @SerializedName("HasSameValue")
  private Boolean hasSameValue = null;

  public BulkMetadataEditorField name(String name) {
    this.name = name;
    return this;
  }

   /**
   * Get name
   * @return name
  **/
  @Schema(description = "")
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public BulkMetadataEditorField value(Object value) {
    this.value = value;
    return this;
  }

   /**
   * The initial scalar field value. Omitted from the response when values are mixed or all values are null.
   * @return value
  **/
  @Schema(description = "The initial scalar field value. Omitted from the response when values are mixed or all values are null.")
  public Object getValue() {
    return value;
  }

  public void setValue(Object value) {
    this.value = value;
  }

  public BulkMetadataEditorField items(List<NameLongIdPair> items) {
    this.items = items;
    return this;
  }

  public BulkMetadataEditorField addItemsItem(NameLongIdPair itemsItem) {
    if (this.items == null) {
      this.items = new ArrayList<>();
    }
    this.items.add(itemsItem);
    return this;
  }

   /**
   * The entries present on every selected item, in the first item&#x27;s order. Empty when there are no shared entries. An entry shared by name alone has an ID of zero.
   * @return items
  **/
  @Schema(description = "The entries present on every selected item, in the first item's order. Empty when there are no shared entries. An entry shared by name alone has an ID of zero.")
  public List<NameLongIdPair> getItems() {
    return items;
  }

  public void setItems(List<NameLongIdPair> items) {
    this.items = items;
  }

  public BulkMetadataEditorField hasSameValue(Boolean hasSameValue) {
    this.hasSameValue = hasSameValue;
    return this;
  }

   /**
   * Whether every selected item has the same value for this field, including a shared null value.
   * @return hasSameValue
  **/
  @Schema(description = "Whether every selected item has the same value for this field, including a shared null value.")
  public Boolean isHasSameValue() {
    return hasSameValue;
  }

  public void setHasSameValue(Boolean hasSameValue) {
    this.hasSameValue = hasSameValue;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    BulkMetadataEditorField bulkMetadataEditorField = (BulkMetadataEditorField) o;
    return Objects.equals(this.name, bulkMetadataEditorField.name) &&
        Objects.equals(this.value, bulkMetadataEditorField.value) &&
        Objects.equals(this.items, bulkMetadataEditorField.items) &&
        Objects.equals(this.hasSameValue, bulkMetadataEditorField.hasSameValue);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, value, items, hasSameValue);
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class BulkMetadataEditorField {\n");
    
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    value: ").append(toIndentedString(value)).append("\n");
    sb.append("    items: ").append(toIndentedString(items)).append("\n");
    sb.append("    hasSameValue: ").append(toIndentedString(hasSameValue)).append("\n");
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

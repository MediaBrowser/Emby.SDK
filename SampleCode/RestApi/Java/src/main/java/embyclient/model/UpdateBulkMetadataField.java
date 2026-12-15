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
 * UpdateBulkMetadataField
 */


public class UpdateBulkMetadataField {
  @SerializedName("Name")
  private String name = null;

  @SerializedName("Value")
  private String value = null;

  @SerializedName("Items")
  private List<NameLongIdPair> items = null;

  @SerializedName("ClearExistingItems")
  private Boolean clearExistingItems = null;

  @SerializedName("RemoveItems")
  private List<NameLongIdPair> removeItems = null;

  public UpdateBulkMetadataField name(String name) {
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

  public UpdateBulkMetadataField value(String value) {
    this.value = value;
    return this;
  }

   /**
   * Get value
   * @return value
  **/
  @Schema(description = "")
  public String getValue() {
    return value;
  }

  public void setValue(String value) {
    this.value = value;
  }

  public UpdateBulkMetadataField items(List<NameLongIdPair> items) {
    this.items = items;
    return this;
  }

  public UpdateBulkMetadataField addItemsItem(NameLongIdPair itemsItem) {
    if (this.items == null) {
      this.items = new ArrayList<>();
    }
    this.items.add(itemsItem);
    return this;
  }

   /**
   * Get items
   * @return items
  **/
  @Schema(description = "")
  public List<NameLongIdPair> getItems() {
    return items;
  }

  public void setItems(List<NameLongIdPair> items) {
    this.items = items;
  }

  public UpdateBulkMetadataField clearExistingItems(Boolean clearExistingItems) {
    this.clearExistingItems = clearExistingItems;
    return this;
  }

   /**
   * Get clearExistingItems
   * @return clearExistingItems
  **/
  @Schema(description = "")
  public Boolean isClearExistingItems() {
    return clearExistingItems;
  }

  public void setClearExistingItems(Boolean clearExistingItems) {
    this.clearExistingItems = clearExistingItems;
  }

  public UpdateBulkMetadataField removeItems(List<NameLongIdPair> removeItems) {
    this.removeItems = removeItems;
    return this;
  }

  public UpdateBulkMetadataField addRemoveItemsItem(NameLongIdPair removeItemsItem) {
    if (this.removeItems == null) {
      this.removeItems = new ArrayList<>();
    }
    this.removeItems.add(removeItemsItem);
    return this;
  }

   /**
   * Get removeItems
   * @return removeItems
  **/
  @Schema(description = "")
  public List<NameLongIdPair> getRemoveItems() {
    return removeItems;
  }

  public void setRemoveItems(List<NameLongIdPair> removeItems) {
    this.removeItems = removeItems;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    UpdateBulkMetadataField updateBulkMetadataField = (UpdateBulkMetadataField) o;
    return Objects.equals(this.name, updateBulkMetadataField.name) &&
        Objects.equals(this.value, updateBulkMetadataField.value) &&
        Objects.equals(this.items, updateBulkMetadataField.items) &&
        Objects.equals(this.clearExistingItems, updateBulkMetadataField.clearExistingItems) &&
        Objects.equals(this.removeItems, updateBulkMetadataField.removeItems);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, value, items, clearExistingItems, removeItems);
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class UpdateBulkMetadataField {\n");
    
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    value: ").append(toIndentedString(value)).append("\n");
    sb.append("    items: ").append(toIndentedString(items)).append("\n");
    sb.append("    clearExistingItems: ").append(toIndentedString(clearExistingItems)).append("\n");
    sb.append("    removeItems: ").append(toIndentedString(removeItems)).append("\n");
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

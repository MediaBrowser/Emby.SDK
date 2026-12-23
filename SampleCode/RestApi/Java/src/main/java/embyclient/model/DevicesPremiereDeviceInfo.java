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
import java.util.ArrayList;
import java.util.List;
/**
 * DevicesPremiereDeviceInfo
 */


public class DevicesPremiereDeviceInfo {
  @SerializedName("TotalCount")
  private Integer totalCount = null;

  @SerializedName("UnmatchedCount")
  private Integer unmatchedCount = null;

  @SerializedName("DeviceIds")
  private List<String> deviceIds = null;

  @SerializedName("UnlockedDeviceIds")
  private List<String> unlockedDeviceIds = null;

  public DevicesPremiereDeviceInfo totalCount(Integer totalCount) {
    this.totalCount = totalCount;
    return this;
  }

   /**
   * Get totalCount
   * @return totalCount
  **/
  @Schema(description = "")
  public Integer getTotalCount() {
    return totalCount;
  }

  public void setTotalCount(Integer totalCount) {
    this.totalCount = totalCount;
  }

  public DevicesPremiereDeviceInfo unmatchedCount(Integer unmatchedCount) {
    this.unmatchedCount = unmatchedCount;
    return this;
  }

   /**
   * Get unmatchedCount
   * @return unmatchedCount
  **/
  @Schema(description = "")
  public Integer getUnmatchedCount() {
    return unmatchedCount;
  }

  public void setUnmatchedCount(Integer unmatchedCount) {
    this.unmatchedCount = unmatchedCount;
  }

  public DevicesPremiereDeviceInfo deviceIds(List<String> deviceIds) {
    this.deviceIds = deviceIds;
    return this;
  }

  public DevicesPremiereDeviceInfo addDeviceIdsItem(String deviceIdsItem) {
    if (this.deviceIds == null) {
      this.deviceIds = new ArrayList<>();
    }
    this.deviceIds.add(deviceIdsItem);
    return this;
  }

   /**
   * Get deviceIds
   * @return deviceIds
  **/
  @Schema(description = "")
  public List<String> getDeviceIds() {
    return deviceIds;
  }

  public void setDeviceIds(List<String> deviceIds) {
    this.deviceIds = deviceIds;
  }

  public DevicesPremiereDeviceInfo unlockedDeviceIds(List<String> unlockedDeviceIds) {
    this.unlockedDeviceIds = unlockedDeviceIds;
    return this;
  }

  public DevicesPremiereDeviceInfo addUnlockedDeviceIdsItem(String unlockedDeviceIdsItem) {
    if (this.unlockedDeviceIds == null) {
      this.unlockedDeviceIds = new ArrayList<>();
    }
    this.unlockedDeviceIds.add(unlockedDeviceIdsItem);
    return this;
  }

   /**
   * Get unlockedDeviceIds
   * @return unlockedDeviceIds
  **/
  @Schema(description = "")
  public List<String> getUnlockedDeviceIds() {
    return unlockedDeviceIds;
  }

  public void setUnlockedDeviceIds(List<String> unlockedDeviceIds) {
    this.unlockedDeviceIds = unlockedDeviceIds;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DevicesPremiereDeviceInfo devicesPremiereDeviceInfo = (DevicesPremiereDeviceInfo) o;
    return Objects.equals(this.totalCount, devicesPremiereDeviceInfo.totalCount) &&
        Objects.equals(this.unmatchedCount, devicesPremiereDeviceInfo.unmatchedCount) &&
        Objects.equals(this.deviceIds, devicesPremiereDeviceInfo.deviceIds) &&
        Objects.equals(this.unlockedDeviceIds, devicesPremiereDeviceInfo.unlockedDeviceIds);
  }

  @Override
  public int hashCode() {
    return Objects.hash(totalCount, unmatchedCount, deviceIds, unlockedDeviceIds);
  }


  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DevicesPremiereDeviceInfo {\n");
    
    sb.append("    totalCount: ").append(toIndentedString(totalCount)).append("\n");
    sb.append("    unmatchedCount: ").append(toIndentedString(unmatchedCount)).append("\n");
    sb.append("    deviceIds: ").append(toIndentedString(deviceIds)).append("\n");
    sb.append("    unlockedDeviceIds: ").append(toIndentedString(unlockedDeviceIds)).append("\n");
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

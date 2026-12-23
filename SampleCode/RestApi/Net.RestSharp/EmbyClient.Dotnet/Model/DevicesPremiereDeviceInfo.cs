/*
 * EmbyClient.Dotnet
 */

using System;
using System.Linq;
using System.IO;
using System.Text;
using System.Text.RegularExpressions;
using System.Collections;
using System.Collections.Generic;
using System.Collections.ObjectModel;
using System.Runtime.Serialization;
using Newtonsoft.Json;
using Newtonsoft.Json.Converters;
using SwaggerDateConverter = EmbyClient.Dotnet.Client.SwaggerDateConverter;

namespace EmbyClient.Dotnet.Model
{
    /// <summary>
    /// DevicesPremiereDeviceInfo
    /// </summary>
    [DataContract]
        public partial class DevicesPremiereDeviceInfo :  IEquatable<DevicesPremiereDeviceInfo>
    {
        /// <summary>
        /// Initializes a new instance of the <see cref="DevicesPremiereDeviceInfo" /> class.
        /// </summary>
        /// <param name="totalCount">totalCount.</param>
        /// <param name="unmatchedCount">unmatchedCount.</param>
        /// <param name="deviceIds">deviceIds.</param>
        /// <param name="unlockedDeviceIds">unlockedDeviceIds.</param>
        public DevicesPremiereDeviceInfo(int? totalCount = default(int?), int? unmatchedCount = default(int?), List<string> deviceIds = default(List<string>), List<string> unlockedDeviceIds = default(List<string>))
        {
            this.TotalCount = totalCount;
            this.UnmatchedCount = unmatchedCount;
            this.DeviceIds = deviceIds;
            this.UnlockedDeviceIds = unlockedDeviceIds;
        }
        
        /// <summary>
        /// Gets or Sets TotalCount
        /// </summary>
        [DataMember(Name="TotalCount", EmitDefaultValue=false)]
        public int? TotalCount { get; set; }

        /// <summary>
        /// Gets or Sets UnmatchedCount
        /// </summary>
        [DataMember(Name="UnmatchedCount", EmitDefaultValue=false)]
        public int? UnmatchedCount { get; set; }

        /// <summary>
        /// Gets or Sets DeviceIds
        /// </summary>
        [DataMember(Name="DeviceIds", EmitDefaultValue=false)]
        public List<string> DeviceIds { get; set; }

        /// <summary>
        /// Gets or Sets UnlockedDeviceIds
        /// </summary>
        [DataMember(Name="UnlockedDeviceIds", EmitDefaultValue=false)]
        public List<string> UnlockedDeviceIds { get; set; }

        /// <summary>
        /// Returns the string presentation of the object
        /// </summary>
        /// <returns>String presentation of the object</returns>
        public override string ToString()
        {
            var sb = new StringBuilder();
            sb.Append("class DevicesPremiereDeviceInfo {\n");
            sb.Append("  TotalCount: ").Append(TotalCount).Append("\n");
            sb.Append("  UnmatchedCount: ").Append(UnmatchedCount).Append("\n");
            sb.Append("  DeviceIds: ").Append(DeviceIds).Append("\n");
            sb.Append("  UnlockedDeviceIds: ").Append(UnlockedDeviceIds).Append("\n");
            sb.Append("}\n");
            return sb.ToString();
        }
  
        /// <summary>
        /// Returns the JSON string presentation of the object
        /// </summary>
        /// <returns>JSON string presentation of the object</returns>
        public virtual string ToJson()
        {
            return JsonConvert.SerializeObject(this, Formatting.Indented);
        }

        /// <summary>
        /// Returns true if objects are equal
        /// </summary>
        /// <param name="input">Object to be compared</param>
        /// <returns>Boolean</returns>
        public override bool Equals(object input)
        {
            return this.Equals(input as DevicesPremiereDeviceInfo);
        }

        /// <summary>
        /// Returns true if DevicesPremiereDeviceInfo instances are equal
        /// </summary>
        /// <param name="input">Instance of DevicesPremiereDeviceInfo to be compared</param>
        /// <returns>Boolean</returns>
        public bool Equals(DevicesPremiereDeviceInfo input)
        {
            if (input == null)
                return false;

            return 
                (
                    this.TotalCount == input.TotalCount ||
                    (this.TotalCount != null &&
                    this.TotalCount.Equals(input.TotalCount))
                ) && 
                (
                    this.UnmatchedCount == input.UnmatchedCount ||
                    (this.UnmatchedCount != null &&
                    this.UnmatchedCount.Equals(input.UnmatchedCount))
                ) && 
                (
                    this.DeviceIds == input.DeviceIds ||
                    this.DeviceIds != null &&
                    input.DeviceIds != null &&
                    this.DeviceIds.SequenceEqual(input.DeviceIds)
                ) && 
                (
                    this.UnlockedDeviceIds == input.UnlockedDeviceIds ||
                    this.UnlockedDeviceIds != null &&
                    input.UnlockedDeviceIds != null &&
                    this.UnlockedDeviceIds.SequenceEqual(input.UnlockedDeviceIds)
                );
        }

        /// <summary>
        /// Gets the hash code
        /// </summary>
        /// <returns>Hash code</returns>
        public override int GetHashCode()
        {
            unchecked // Overflow is fine, just wrap
            {
                int hashCode = 41;
                if (this.TotalCount != null)
                    hashCode = hashCode * 59 + this.TotalCount.GetHashCode();
                if (this.UnmatchedCount != null)
                    hashCode = hashCode * 59 + this.UnmatchedCount.GetHashCode();
                if (this.DeviceIds != null)
                    hashCode = hashCode * 59 + this.DeviceIds.GetHashCode();
                if (this.UnlockedDeviceIds != null)
                    hashCode = hashCode * 59 + this.UnlockedDeviceIds.GetHashCode();
                return hashCode;
            }
        }

    }
}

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
    /// UpdateBulkMetadata
    /// </summary>
    [DataContract]
        public partial class UpdateBulkMetadata :  IEquatable<UpdateBulkMetadata>
    {
        /// <summary>
        /// Initializes a new instance of the <see cref="UpdateBulkMetadata" /> class.
        /// </summary>
        /// <param name="itemIds">itemIds.</param>
        /// <param name="fields">fields.</param>
        public UpdateBulkMetadata(string itemIds = default(string), List<UpdateBulkMetadataField> fields = default(List<UpdateBulkMetadataField>))
        {
            this.ItemIds = itemIds;
            this.Fields = fields;
        }
        
        /// <summary>
        /// Gets or Sets ItemIds
        /// </summary>
        [DataMember(Name="ItemIds", EmitDefaultValue=false)]
        public string ItemIds { get; set; }

        /// <summary>
        /// Gets or Sets Fields
        /// </summary>
        [DataMember(Name="Fields", EmitDefaultValue=false)]
        public List<UpdateBulkMetadataField> Fields { get; set; }

        /// <summary>
        /// Returns the string presentation of the object
        /// </summary>
        /// <returns>String presentation of the object</returns>
        public override string ToString()
        {
            var sb = new StringBuilder();
            sb.Append("class UpdateBulkMetadata {\n");
            sb.Append("  ItemIds: ").Append(ItemIds).Append("\n");
            sb.Append("  Fields: ").Append(Fields).Append("\n");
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
            return this.Equals(input as UpdateBulkMetadata);
        }

        /// <summary>
        /// Returns true if UpdateBulkMetadata instances are equal
        /// </summary>
        /// <param name="input">Instance of UpdateBulkMetadata to be compared</param>
        /// <returns>Boolean</returns>
        public bool Equals(UpdateBulkMetadata input)
        {
            if (input == null)
                return false;

            return 
                (
                    this.ItemIds == input.ItemIds ||
                    (this.ItemIds != null &&
                    this.ItemIds.Equals(input.ItemIds))
                ) && 
                (
                    this.Fields == input.Fields ||
                    this.Fields != null &&
                    input.Fields != null &&
                    this.Fields.SequenceEqual(input.Fields)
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
                if (this.ItemIds != null)
                    hashCode = hashCode * 59 + this.ItemIds.GetHashCode();
                if (this.Fields != null)
                    hashCode = hashCode * 59 + this.Fields.GetHashCode();
                return hashCode;
            }
        }

    }
}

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
    /// QueryBulkMetadataEditorInfo
    /// </summary>
    [DataContract]
        public partial class QueryBulkMetadataEditorInfo :  IEquatable<QueryBulkMetadataEditorInfo>
    {
        /// <summary>
        /// Initializes a new instance of the <see cref="QueryBulkMetadataEditorInfo" /> class.
        /// </summary>
        /// <param name="itemIds">itemIds.</param>
        public QueryBulkMetadataEditorInfo(string itemIds = default(string))
        {
            this.ItemIds = itemIds;
        }
        
        /// <summary>
        /// Gets or Sets ItemIds
        /// </summary>
        [DataMember(Name="ItemIds", EmitDefaultValue=false)]
        public string ItemIds { get; set; }

        /// <summary>
        /// Returns the string presentation of the object
        /// </summary>
        /// <returns>String presentation of the object</returns>
        public override string ToString()
        {
            var sb = new StringBuilder();
            sb.Append("class QueryBulkMetadataEditorInfo {\n");
            sb.Append("  ItemIds: ").Append(ItemIds).Append("\n");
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
            return this.Equals(input as QueryBulkMetadataEditorInfo);
        }

        /// <summary>
        /// Returns true if QueryBulkMetadataEditorInfo instances are equal
        /// </summary>
        /// <param name="input">Instance of QueryBulkMetadataEditorInfo to be compared</param>
        /// <returns>Boolean</returns>
        public bool Equals(QueryBulkMetadataEditorInfo input)
        {
            if (input == null)
                return false;

            return 
                (
                    this.ItemIds == input.ItemIds ||
                    (this.ItemIds != null &&
                    this.ItemIds.Equals(input.ItemIds))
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
                return hashCode;
            }
        }

    }
}

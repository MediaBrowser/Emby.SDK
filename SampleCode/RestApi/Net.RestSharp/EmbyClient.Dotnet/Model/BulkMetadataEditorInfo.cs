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
    /// BulkMetadataEditorInfo
    /// </summary>
    [DataContract]
        public partial class BulkMetadataEditorInfo :  IEquatable<BulkMetadataEditorInfo>
    {
        /// <summary>
        /// Initializes a new instance of the <see cref="BulkMetadataEditorInfo" /> class.
        /// </summary>
        /// <param name="fields">The fields editable for every selected item..</param>
        /// <param name="parentalRatingOptions">The rating choices for the selected items&#x27; metadata countries..</param>
        public BulkMetadataEditorInfo(List<BulkMetadataEditorField> fields = default(List<BulkMetadataEditorField>), List<ParentalRating> parentalRatingOptions = default(List<ParentalRating>))
        {
            this.Fields = fields;
            this.ParentalRatingOptions = parentalRatingOptions;
        }
        
        /// <summary>
        /// The fields editable for every selected item.
        /// </summary>
        /// <value>The fields editable for every selected item.</value>
        [DataMember(Name="Fields", EmitDefaultValue=false)]
        public List<BulkMetadataEditorField> Fields { get; set; }

        /// <summary>
        /// The rating choices for the selected items&#x27; metadata countries.
        /// </summary>
        /// <value>The rating choices for the selected items&#x27; metadata countries.</value>
        [DataMember(Name="ParentalRatingOptions", EmitDefaultValue=false)]
        public List<ParentalRating> ParentalRatingOptions { get; set; }

        /// <summary>
        /// Returns the string presentation of the object
        /// </summary>
        /// <returns>String presentation of the object</returns>
        public override string ToString()
        {
            var sb = new StringBuilder();
            sb.Append("class BulkMetadataEditorInfo {\n");
            sb.Append("  Fields: ").Append(Fields).Append("\n");
            sb.Append("  ParentalRatingOptions: ").Append(ParentalRatingOptions).Append("\n");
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
            return this.Equals(input as BulkMetadataEditorInfo);
        }

        /// <summary>
        /// Returns true if BulkMetadataEditorInfo instances are equal
        /// </summary>
        /// <param name="input">Instance of BulkMetadataEditorInfo to be compared</param>
        /// <returns>Boolean</returns>
        public bool Equals(BulkMetadataEditorInfo input)
        {
            if (input == null)
                return false;

            return 
                (
                    this.Fields == input.Fields ||
                    this.Fields != null &&
                    input.Fields != null &&
                    this.Fields.SequenceEqual(input.Fields)
                ) && 
                (
                    this.ParentalRatingOptions == input.ParentalRatingOptions ||
                    this.ParentalRatingOptions != null &&
                    input.ParentalRatingOptions != null &&
                    this.ParentalRatingOptions.SequenceEqual(input.ParentalRatingOptions)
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
                if (this.Fields != null)
                    hashCode = hashCode * 59 + this.Fields.GetHashCode();
                if (this.ParentalRatingOptions != null)
                    hashCode = hashCode * 59 + this.ParentalRatingOptions.GetHashCode();
                return hashCode;
            }
        }

    }
}

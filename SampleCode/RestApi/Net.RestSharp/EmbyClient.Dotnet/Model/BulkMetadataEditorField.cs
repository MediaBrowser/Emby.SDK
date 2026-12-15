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
    /// BulkMetadataEditorField
    /// </summary>
    [DataContract]
        public partial class BulkMetadataEditorField :  IEquatable<BulkMetadataEditorField>
    {
        /// <summary>
        /// Initializes a new instance of the <see cref="BulkMetadataEditorField" /> class.
        /// </summary>
        /// <param name="name">name.</param>
        /// <param name="value">The initial scalar field value. Omitted from the response when values are mixed or all values are null..</param>
        /// <param name="items">The entries present on every selected item, in the first item&#x27;s order. Empty when there are no shared entries. An entry shared by name alone has an ID of zero..</param>
        /// <param name="hasSameValue">Whether every selected item has the same value for this field, including a shared null value..</param>
        public BulkMetadataEditorField(string name = default(string), Object value = default(Object), List<NameLongIdPair> items = default(List<NameLongIdPair>), bool? hasSameValue = default(bool?))
        {
            this.Name = name;
            this.Value = value;
            this.Items = items;
            this.HasSameValue = hasSameValue;
        }
        
        /// <summary>
        /// Gets or Sets Name
        /// </summary>
        [DataMember(Name="Name", EmitDefaultValue=false)]
        public string Name { get; set; }

        /// <summary>
        /// The initial scalar field value. Omitted from the response when values are mixed or all values are null.
        /// </summary>
        /// <value>The initial scalar field value. Omitted from the response when values are mixed or all values are null.</value>
        [DataMember(Name="Value", EmitDefaultValue=false)]
        public Object Value { get; set; }

        /// <summary>
        /// The entries present on every selected item, in the first item&#x27;s order. Empty when there are no shared entries. An entry shared by name alone has an ID of zero.
        /// </summary>
        /// <value>The entries present on every selected item, in the first item&#x27;s order. Empty when there are no shared entries. An entry shared by name alone has an ID of zero.</value>
        [DataMember(Name="Items", EmitDefaultValue=false)]
        public List<NameLongIdPair> Items { get; set; }

        /// <summary>
        /// Whether every selected item has the same value for this field, including a shared null value.
        /// </summary>
        /// <value>Whether every selected item has the same value for this field, including a shared null value.</value>
        [DataMember(Name="HasSameValue", EmitDefaultValue=false)]
        public bool? HasSameValue { get; set; }

        /// <summary>
        /// Returns the string presentation of the object
        /// </summary>
        /// <returns>String presentation of the object</returns>
        public override string ToString()
        {
            var sb = new StringBuilder();
            sb.Append("class BulkMetadataEditorField {\n");
            sb.Append("  Name: ").Append(Name).Append("\n");
            sb.Append("  Value: ").Append(Value).Append("\n");
            sb.Append("  Items: ").Append(Items).Append("\n");
            sb.Append("  HasSameValue: ").Append(HasSameValue).Append("\n");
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
            return this.Equals(input as BulkMetadataEditorField);
        }

        /// <summary>
        /// Returns true if BulkMetadataEditorField instances are equal
        /// </summary>
        /// <param name="input">Instance of BulkMetadataEditorField to be compared</param>
        /// <returns>Boolean</returns>
        public bool Equals(BulkMetadataEditorField input)
        {
            if (input == null)
                return false;

            return 
                (
                    this.Name == input.Name ||
                    (this.Name != null &&
                    this.Name.Equals(input.Name))
                ) && 
                (
                    this.Value == input.Value ||
                    (this.Value != null &&
                    this.Value.Equals(input.Value))
                ) && 
                (
                    this.Items == input.Items ||
                    this.Items != null &&
                    input.Items != null &&
                    this.Items.SequenceEqual(input.Items)
                ) && 
                (
                    this.HasSameValue == input.HasSameValue ||
                    (this.HasSameValue != null &&
                    this.HasSameValue.Equals(input.HasSameValue))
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
                if (this.Name != null)
                    hashCode = hashCode * 59 + this.Name.GetHashCode();
                if (this.Value != null)
                    hashCode = hashCode * 59 + this.Value.GetHashCode();
                if (this.Items != null)
                    hashCode = hashCode * 59 + this.Items.GetHashCode();
                if (this.HasSameValue != null)
                    hashCode = hashCode * 59 + this.HasSameValue.GetHashCode();
                return hashCode;
            }
        }

    }
}

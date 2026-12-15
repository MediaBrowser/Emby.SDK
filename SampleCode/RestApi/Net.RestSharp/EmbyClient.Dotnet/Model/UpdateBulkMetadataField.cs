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
    /// UpdateBulkMetadataField
    /// </summary>
    [DataContract]
        public partial class UpdateBulkMetadataField :  IEquatable<UpdateBulkMetadataField>
    {
        /// <summary>
        /// Initializes a new instance of the <see cref="UpdateBulkMetadataField" /> class.
        /// </summary>
        /// <param name="name">name.</param>
        /// <param name="value">value.</param>
        /// <param name="items">items.</param>
        /// <param name="clearExistingItems">clearExistingItems.</param>
        /// <param name="removeItems">removeItems.</param>
        public UpdateBulkMetadataField(string name = default(string), string value = default(string), List<NameLongIdPair> items = default(List<NameLongIdPair>), bool? clearExistingItems = default(bool?), List<NameLongIdPair> removeItems = default(List<NameLongIdPair>))
        {
            this.Name = name;
            this.Value = value;
            this.Items = items;
            this.ClearExistingItems = clearExistingItems;
            this.RemoveItems = removeItems;
        }
        
        /// <summary>
        /// Gets or Sets Name
        /// </summary>
        [DataMember(Name="Name", EmitDefaultValue=false)]
        public string Name { get; set; }

        /// <summary>
        /// Gets or Sets Value
        /// </summary>
        [DataMember(Name="Value", EmitDefaultValue=false)]
        public string Value { get; set; }

        /// <summary>
        /// Gets or Sets Items
        /// </summary>
        [DataMember(Name="Items", EmitDefaultValue=false)]
        public List<NameLongIdPair> Items { get; set; }

        /// <summary>
        /// Gets or Sets ClearExistingItems
        /// </summary>
        [DataMember(Name="ClearExistingItems", EmitDefaultValue=false)]
        public bool? ClearExistingItems { get; set; }

        /// <summary>
        /// Gets or Sets RemoveItems
        /// </summary>
        [DataMember(Name="RemoveItems", EmitDefaultValue=false)]
        public List<NameLongIdPair> RemoveItems { get; set; }

        /// <summary>
        /// Returns the string presentation of the object
        /// </summary>
        /// <returns>String presentation of the object</returns>
        public override string ToString()
        {
            var sb = new StringBuilder();
            sb.Append("class UpdateBulkMetadataField {\n");
            sb.Append("  Name: ").Append(Name).Append("\n");
            sb.Append("  Value: ").Append(Value).Append("\n");
            sb.Append("  Items: ").Append(Items).Append("\n");
            sb.Append("  ClearExistingItems: ").Append(ClearExistingItems).Append("\n");
            sb.Append("  RemoveItems: ").Append(RemoveItems).Append("\n");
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
            return this.Equals(input as UpdateBulkMetadataField);
        }

        /// <summary>
        /// Returns true if UpdateBulkMetadataField instances are equal
        /// </summary>
        /// <param name="input">Instance of UpdateBulkMetadataField to be compared</param>
        /// <returns>Boolean</returns>
        public bool Equals(UpdateBulkMetadataField input)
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
                    this.ClearExistingItems == input.ClearExistingItems ||
                    (this.ClearExistingItems != null &&
                    this.ClearExistingItems.Equals(input.ClearExistingItems))
                ) && 
                (
                    this.RemoveItems == input.RemoveItems ||
                    this.RemoveItems != null &&
                    input.RemoveItems != null &&
                    this.RemoveItems.SequenceEqual(input.RemoveItems)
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
                if (this.ClearExistingItems != null)
                    hashCode = hashCode * 59 + this.ClearExistingItems.GetHashCode();
                if (this.RemoveItems != null)
                    hashCode = hashCode * 59 + this.RemoveItems.GetHashCode();
                return hashCode;
            }
        }

    }
}

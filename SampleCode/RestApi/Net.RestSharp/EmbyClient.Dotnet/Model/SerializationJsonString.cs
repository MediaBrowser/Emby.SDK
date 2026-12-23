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
    /// Class holding a string that will be transparently parsed or emitted when serialising from or to JSON.  
    /// </summary>
    [DataContract]
        public partial class SerializationJsonString :  IEquatable<SerializationJsonString>
    {
        /// <summary>
        /// Initializes a new instance of the <see cref="SerializationJsonString" /> class.
        /// </summary>
        /// <param name="json">json.</param>
        public SerializationJsonString(string json = default(string))
        {
            this.Json = json;
        }
        
        /// <summary>
        /// Gets or Sets Json
        /// </summary>
        [DataMember(Name="Json", EmitDefaultValue=false)]
        public string Json { get; set; }

        /// <summary>
        /// Returns the string presentation of the object
        /// </summary>
        /// <returns>String presentation of the object</returns>
        public override string ToString()
        {
            var sb = new StringBuilder();
            sb.Append("class SerializationJsonString {\n");
            sb.Append("  Json: ").Append(Json).Append("\n");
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
            return this.Equals(input as SerializationJsonString);
        }

        /// <summary>
        /// Returns true if SerializationJsonString instances are equal
        /// </summary>
        /// <param name="input">Instance of SerializationJsonString to be compared</param>
        /// <returns>Boolean</returns>
        public bool Equals(SerializationJsonString input)
        {
            if (input == null)
                return false;

            return 
                (
                    this.Json == input.Json ||
                    (this.Json != null &&
                    this.Json.Equals(input.Json))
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
                if (this.Json != null)
                    hashCode = hashCode * 59 + this.Json.GetHashCode();
                return hashCode;
            }
        }

    }
}

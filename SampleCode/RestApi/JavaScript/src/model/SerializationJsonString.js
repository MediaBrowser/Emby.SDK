/**
 * Emby Server REST API (BETA)
 * Explore the Emby Server API
 *
 * 
 *
 * NOTE: This class is auto generated.
 * Do not edit the class manually.
 *
 */

import ApiClient from '../ApiClient';

/**
* The SerializationJsonString model module.
* @module model/SerializationJsonString
* @version 4.11.0.28
*/
export default class SerializationJsonString {
    /**
    * Constructs a new <code>SerializationJsonString</code>.
    * Class holding a string that will be transparently parsed or emitted when serialising from or to JSON.  
    * @alias module:model/SerializationJsonString
    * @class
    */

    constructor() {
        
        
        
    }

    /**
    * Constructs a <code>SerializationJsonString</code> from a plain JavaScript object, optionally creating a new instance.
    * Copies all relevant properties from <code>data</code> to <code>obj</code> if supplied or a new instance if not.
    * @param {Object} data The plain JavaScript object bearing properties of interest.
    * @param {module:model/SerializationJsonString} obj Optional instance to populate.
    * @return {module:model/SerializationJsonString} The populated <code>SerializationJsonString</code> instance.
    */
    static constructFromObject(data, obj) {
        if (data) {
            obj = obj || new SerializationJsonString();
                        
            
            if (data.hasOwnProperty('Json')) {
                obj['Json'] = ApiClient.convertToType(data['Json'], 'String');
            }
        }
        return obj;
    }

    /**
    * @member {String} Json
    */
    'Json' = undefined;




}

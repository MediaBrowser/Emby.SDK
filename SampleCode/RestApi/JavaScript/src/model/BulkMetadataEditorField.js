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
import NameLongIdPair from './NameLongIdPair';

/**
* The BulkMetadataEditorField model module.
* @module model/BulkMetadataEditorField
* @version 4.11.0.26
*/
export default class BulkMetadataEditorField {
    /**
    * Constructs a new <code>BulkMetadataEditorField</code>.
    * @alias module:model/BulkMetadataEditorField
    * @class
    */

    constructor() {
        
        
        
    }

    /**
    * Constructs a <code>BulkMetadataEditorField</code> from a plain JavaScript object, optionally creating a new instance.
    * Copies all relevant properties from <code>data</code> to <code>obj</code> if supplied or a new instance if not.
    * @param {Object} data The plain JavaScript object bearing properties of interest.
    * @param {module:model/BulkMetadataEditorField} obj Optional instance to populate.
    * @return {module:model/BulkMetadataEditorField} The populated <code>BulkMetadataEditorField</code> instance.
    */
    static constructFromObject(data, obj) {
        if (data) {
            obj = obj || new BulkMetadataEditorField();
                        
            
            if (data.hasOwnProperty('Name')) {
                obj['Name'] = ApiClient.convertToType(data['Name'], 'String');
            }
            if (data.hasOwnProperty('Value')) {
                obj['Value'] = ApiClient.convertToType(data['Value'], Object);
            }
            if (data.hasOwnProperty('Items')) {
                obj['Items'] = ApiClient.convertToType(data['Items'], [NameLongIdPair]);
            }
            if (data.hasOwnProperty('HasSameValue')) {
                obj['HasSameValue'] = ApiClient.convertToType(data['HasSameValue'], 'Boolean');
            }
        }
        return obj;
    }

    /**
    * @member {String} Name
    */
    'Name' = undefined;
    /**
    * The initial scalar field value. Omitted from the response when values are mixed or all values are null.
    * @member {Object} Value
    */
    'Value' = undefined;
    /**
    * The entries present on every selected item, in the first item's order. Empty when there are no shared entries. An entry shared by name alone has an ID of zero.
    * @member {Array.<module:model/NameLongIdPair>} Items
    */
    'Items' = undefined;
    /**
    * Whether every selected item has the same value for this field, including a shared null value.
    * @member {Boolean} HasSameValue
    */
    'HasSameValue' = undefined;




}

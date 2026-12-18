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
* The UpdateBulkMetadataField model module.
* @module model/UpdateBulkMetadataField
* @version 4.11.0.27
*/
export default class UpdateBulkMetadataField {
    /**
    * Constructs a new <code>UpdateBulkMetadataField</code>.
    * @alias module:model/UpdateBulkMetadataField
    * @class
    */

    constructor() {
        
        
        
    }

    /**
    * Constructs a <code>UpdateBulkMetadataField</code> from a plain JavaScript object, optionally creating a new instance.
    * Copies all relevant properties from <code>data</code> to <code>obj</code> if supplied or a new instance if not.
    * @param {Object} data The plain JavaScript object bearing properties of interest.
    * @param {module:model/UpdateBulkMetadataField} obj Optional instance to populate.
    * @return {module:model/UpdateBulkMetadataField} The populated <code>UpdateBulkMetadataField</code> instance.
    */
    static constructFromObject(data, obj) {
        if (data) {
            obj = obj || new UpdateBulkMetadataField();
                        
            
            if (data.hasOwnProperty('Name')) {
                obj['Name'] = ApiClient.convertToType(data['Name'], 'String');
            }
            if (data.hasOwnProperty('Value')) {
                obj['Value'] = ApiClient.convertToType(data['Value'], 'String');
            }
            if (data.hasOwnProperty('Items')) {
                obj['Items'] = ApiClient.convertToType(data['Items'], [NameLongIdPair]);
            }
            if (data.hasOwnProperty('ClearExistingItems')) {
                obj['ClearExistingItems'] = ApiClient.convertToType(data['ClearExistingItems'], 'Boolean');
            }
            if (data.hasOwnProperty('RemoveItems')) {
                obj['RemoveItems'] = ApiClient.convertToType(data['RemoveItems'], [NameLongIdPair]);
            }
        }
        return obj;
    }

    /**
    * @member {String} Name
    */
    'Name' = undefined;
    /**
    * @member {String} Value
    */
    'Value' = undefined;
    /**
    * @member {Array.<module:model/NameLongIdPair>} Items
    */
    'Items' = undefined;
    /**
    * @member {Boolean} ClearExistingItems
    */
    'ClearExistingItems' = undefined;
    /**
    * @member {Array.<module:model/NameLongIdPair>} RemoveItems
    */
    'RemoveItems' = undefined;




}

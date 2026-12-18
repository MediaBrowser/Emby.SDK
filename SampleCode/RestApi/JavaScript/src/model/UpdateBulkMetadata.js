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
import UpdateBulkMetadataField from './UpdateBulkMetadataField';

/**
* The UpdateBulkMetadata model module.
* @module model/UpdateBulkMetadata
* @version 4.11.0.27
*/
export default class UpdateBulkMetadata {
    /**
    * Constructs a new <code>UpdateBulkMetadata</code>.
    * @alias module:model/UpdateBulkMetadata
    * @class
    */

    constructor() {
        
        
        
    }

    /**
    * Constructs a <code>UpdateBulkMetadata</code> from a plain JavaScript object, optionally creating a new instance.
    * Copies all relevant properties from <code>data</code> to <code>obj</code> if supplied or a new instance if not.
    * @param {Object} data The plain JavaScript object bearing properties of interest.
    * @param {module:model/UpdateBulkMetadata} obj Optional instance to populate.
    * @return {module:model/UpdateBulkMetadata} The populated <code>UpdateBulkMetadata</code> instance.
    */
    static constructFromObject(data, obj) {
        if (data) {
            obj = obj || new UpdateBulkMetadata();
                        
            
            if (data.hasOwnProperty('ItemIds')) {
                obj['ItemIds'] = ApiClient.convertToType(data['ItemIds'], 'String');
            }
            if (data.hasOwnProperty('Fields')) {
                obj['Fields'] = ApiClient.convertToType(data['Fields'], [UpdateBulkMetadataField]);
            }
        }
        return obj;
    }

    /**
    * @member {String} ItemIds
    */
    'ItemIds' = undefined;
    /**
    * @member {Array.<module:model/UpdateBulkMetadataField>} Fields
    */
    'Fields' = undefined;




}

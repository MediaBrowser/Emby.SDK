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
* The QueryBulkMetadataEditorInfo model module.
* @module model/QueryBulkMetadataEditorInfo
* @version 4.11.0.26
*/
export default class QueryBulkMetadataEditorInfo {
    /**
    * Constructs a new <code>QueryBulkMetadataEditorInfo</code>.
    * @alias module:model/QueryBulkMetadataEditorInfo
    * @class
    */

    constructor() {
        
        
        
    }

    /**
    * Constructs a <code>QueryBulkMetadataEditorInfo</code> from a plain JavaScript object, optionally creating a new instance.
    * Copies all relevant properties from <code>data</code> to <code>obj</code> if supplied or a new instance if not.
    * @param {Object} data The plain JavaScript object bearing properties of interest.
    * @param {module:model/QueryBulkMetadataEditorInfo} obj Optional instance to populate.
    * @return {module:model/QueryBulkMetadataEditorInfo} The populated <code>QueryBulkMetadataEditorInfo</code> instance.
    */
    static constructFromObject(data, obj) {
        if (data) {
            obj = obj || new QueryBulkMetadataEditorInfo();
                        
            
            if (data.hasOwnProperty('ItemIds')) {
                obj['ItemIds'] = ApiClient.convertToType(data['ItemIds'], 'String');
            }
        }
        return obj;
    }

    /**
    * @member {String} ItemIds
    */
    'ItemIds' = undefined;




}

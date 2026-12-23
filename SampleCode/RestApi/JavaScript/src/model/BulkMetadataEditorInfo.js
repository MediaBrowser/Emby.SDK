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
import BulkMetadataEditorField from './BulkMetadataEditorField';
import ParentalRating from './ParentalRating';

/**
* The BulkMetadataEditorInfo model module.
* @module model/BulkMetadataEditorInfo
* @version 4.11.0.28
*/
export default class BulkMetadataEditorInfo {
    /**
    * Constructs a new <code>BulkMetadataEditorInfo</code>.
    * @alias module:model/BulkMetadataEditorInfo
    * @class
    */

    constructor() {
        
        
        
    }

    /**
    * Constructs a <code>BulkMetadataEditorInfo</code> from a plain JavaScript object, optionally creating a new instance.
    * Copies all relevant properties from <code>data</code> to <code>obj</code> if supplied or a new instance if not.
    * @param {Object} data The plain JavaScript object bearing properties of interest.
    * @param {module:model/BulkMetadataEditorInfo} obj Optional instance to populate.
    * @return {module:model/BulkMetadataEditorInfo} The populated <code>BulkMetadataEditorInfo</code> instance.
    */
    static constructFromObject(data, obj) {
        if (data) {
            obj = obj || new BulkMetadataEditorInfo();
                        
            
            if (data.hasOwnProperty('Fields')) {
                obj['Fields'] = ApiClient.convertToType(data['Fields'], [BulkMetadataEditorField]);
            }
            if (data.hasOwnProperty('ParentalRatingOptions')) {
                obj['ParentalRatingOptions'] = ApiClient.convertToType(data['ParentalRatingOptions'], [ParentalRating]);
            }
        }
        return obj;
    }

    /**
    * The fields editable for every selected item.
    * @member {Array.<module:model/BulkMetadataEditorField>} Fields
    */
    'Fields' = undefined;
    /**
    * The rating choices for the selected items' metadata countries.
    * @member {Array.<module:model/ParentalRating>} ParentalRatingOptions
    */
    'ParentalRatingOptions' = undefined;




}

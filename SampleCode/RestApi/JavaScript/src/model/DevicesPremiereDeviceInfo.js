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
* The DevicesPremiereDeviceInfo model module.
* @module model/DevicesPremiereDeviceInfo
* @version 4.11.0.28
*/
export default class DevicesPremiereDeviceInfo {
    /**
    * Constructs a new <code>DevicesPremiereDeviceInfo</code>.
    * @alias module:model/DevicesPremiereDeviceInfo
    * @class
    */

    constructor() {
        
        
        
    }

    /**
    * Constructs a <code>DevicesPremiereDeviceInfo</code> from a plain JavaScript object, optionally creating a new instance.
    * Copies all relevant properties from <code>data</code> to <code>obj</code> if supplied or a new instance if not.
    * @param {Object} data The plain JavaScript object bearing properties of interest.
    * @param {module:model/DevicesPremiereDeviceInfo} obj Optional instance to populate.
    * @return {module:model/DevicesPremiereDeviceInfo} The populated <code>DevicesPremiereDeviceInfo</code> instance.
    */
    static constructFromObject(data, obj) {
        if (data) {
            obj = obj || new DevicesPremiereDeviceInfo();
                        
            
            if (data.hasOwnProperty('TotalCount')) {
                obj['TotalCount'] = ApiClient.convertToType(data['TotalCount'], 'Number');
            }
            if (data.hasOwnProperty('UnmatchedCount')) {
                obj['UnmatchedCount'] = ApiClient.convertToType(data['UnmatchedCount'], 'Number');
            }
            if (data.hasOwnProperty('DeviceIds')) {
                obj['DeviceIds'] = ApiClient.convertToType(data['DeviceIds'], ['String']);
            }
            if (data.hasOwnProperty('UnlockedDeviceIds')) {
                obj['UnlockedDeviceIds'] = ApiClient.convertToType(data['UnlockedDeviceIds'], ['String']);
            }
        }
        return obj;
    }

    /**
    * @member {Number} TotalCount
    */
    'TotalCount' = undefined;
    /**
    * @member {Number} UnmatchedCount
    */
    'UnmatchedCount' = undefined;
    /**
    * @member {Array.<String>} DeviceIds
    */
    'DeviceIds' = undefined;
    /**
    * @member {Array.<String>} UnlockedDeviceIds
    */
    'UnlockedDeviceIds' = undefined;




}

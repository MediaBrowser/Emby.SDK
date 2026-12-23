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
* The SessionPostMessage model module.
* @module model/SessionPostMessage
* @version 4.11.0.28
*/
export default class SessionPostMessage {
    /**
    * Constructs a new <code>SessionPostMessage</code>.
    * @alias module:model/SessionPostMessage
    * @class
    */

    constructor() {
        
        
        
    }

    /**
    * Constructs a <code>SessionPostMessage</code> from a plain JavaScript object, optionally creating a new instance.
    * Copies all relevant properties from <code>data</code> to <code>obj</code> if supplied or a new instance if not.
    * @param {Object} data The plain JavaScript object bearing properties of interest.
    * @param {module:model/SessionPostMessage} obj Optional instance to populate.
    * @return {module:model/SessionPostMessage} The populated <code>SessionPostMessage</code> instance.
    */
    static constructFromObject(data, obj) {
        if (data) {
            obj = obj || new SessionPostMessage();
                        
            
            if (data.hasOwnProperty('PartyId')) {
                obj['PartyId'] = ApiClient.convertToType(data['PartyId'], 'String');
            }
            if (data.hasOwnProperty('Message')) {
                obj['Message'] = ApiClient.convertToType(data['Message'], 'String');
            }
        }
        return obj;
    }

    /**
    * @member {String} PartyId
    */
    'PartyId' = undefined;
    /**
    * @member {String} Message
    */
    'Message' = undefined;




}

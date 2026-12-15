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

import ApiClient from "../ApiClient";
import BaseItemDto from '../model/BaseItemDto';
import BulkMetadataEditorInfo from '../model/BulkMetadataEditorInfo';
import MetadataEditorInfo from '../model/MetadataEditorInfo';
import QueryBulkMetadataEditorInfo from '../model/QueryBulkMetadataEditorInfo';
import UpdateBulkMetadata from '../model/UpdateBulkMetadata';

/**
* ItemUpdateService service.
* @module api/ItemUpdateServiceApi
* @version 4.11.0.26
*/
export default class ItemUpdateServiceApi {

    /**
    * Constructs a new ItemUpdateServiceApi. 
    * @alias module:api/ItemUpdateServiceApi
    * @class
    * @param {module:ApiClient} [apiClient] Optional API client implementation to use,
    * default to {@link module:ApiClient#instance} if unspecified.
    */
    constructor(apiClient) {
        this.apiClient = apiClient || ApiClient.instance;
    }



    /**
     * Gets editable metadata fields and their initial values for one or more items
     * Requires authentication as user
     * @return {Promise} a {@link https://www.promisejs.org/|Promise}, with an object containing data of type {@link module:model/BulkMetadataEditorInfo} and HTTP response
     */
    getItemsBulkmetadataeditorWithHttpInfo() {
      let postBody = null;

      let pathParams = {
      };
      let queryParams = {
        'ItemIds': ItemIds
      };
      let headerParams = {
      };
      let formParams = {
      };

      let authNames = ['apikeyauth', 'embyauth'];
      let contentTypes = [];
      let accepts = ['application/json', 'application/xml'];
      let returnType = BulkMetadataEditorInfo;

      return this.apiClient.callApi(
        '/Items/BulkMetadataEditor', 'GET',
        pathParams, queryParams, headerParams, formParams, postBody,
        authNames, contentTypes, accepts, returnType
      );
    }

    /**
     * Gets editable metadata fields and their initial values for one or more items
     * Requires authentication as user
     * @return {Promise} a {@link https://www.promisejs.org/|Promise}, with data of type {@link module:model/BulkMetadataEditorInfo}
     */
    getItemsBulkmetadataeditor() {
      return this.getItemsBulkmetadataeditorWithHttpInfo()
        .then(function(response_and_data) {
          return response_and_data.data;
        });
    }


    /**
     * Gets metadata editor info for an item
     * Requires authentication as user
     * @return {Promise} a {@link https://www.promisejs.org/|Promise}, with an object containing data of type {@link module:model/MetadataEditorInfo} and HTTP response
     */
    getItemsByItemidMetadataeditorWithHttpInfo() {
      let postBody = null;

      let pathParams = {
        'ItemId': ItemId
      };
      let queryParams = {
      };
      let headerParams = {
      };
      let formParams = {
      };

      let authNames = ['apikeyauth', 'embyauth'];
      let contentTypes = [];
      let accepts = ['application/json', 'application/xml'];
      let returnType = MetadataEditorInfo;

      return this.apiClient.callApi(
        '/Items/{ItemId}/MetadataEditor', 'GET',
        pathParams, queryParams, headerParams, formParams, postBody,
        authNames, contentTypes, accepts, returnType
      );
    }

    /**
     * Gets metadata editor info for an item
     * Requires authentication as user
     * @return {Promise} a {@link https://www.promisejs.org/|Promise}, with data of type {@link module:model/MetadataEditorInfo}
     */
    getItemsByItemidMetadataeditor() {
      return this.getItemsByItemidMetadataeditorWithHttpInfo()
        .then(function(response_and_data) {
          return response_and_data.data;
        });
    }


    /**
     * Updates metadata fields for one or more items
     * Requires authentication as user
     * @return {Promise} a {@link https://www.promisejs.org/|Promise}, with an object containing HTTP response
     */
    postItemsBulkmetadataeditorWithHttpInfo() {
      let postBody = body;

      let pathParams = {
      };
      let queryParams = {
      };
      let headerParams = {
      };
      let formParams = {
      };

      let authNames = ['apikeyauth', 'embyauth'];
      let contentTypes = ['application/json', 'application/xml'];
      let accepts = [];
      let returnType = null;

      return this.apiClient.callApi(
        '/Items/BulkMetadataEditor', 'POST',
        pathParams, queryParams, headerParams, formParams, postBody,
        authNames, contentTypes, accepts, returnType
      );
    }

    /**
     * Updates metadata fields for one or more items
     * Requires authentication as user
     * @return {Promise} a {@link https://www.promisejs.org/|Promise}
     */
    postItemsBulkmetadataeditor() {
      return this.postItemsBulkmetadataeditorWithHttpInfo()
        .then(function(response_and_data) {
          return response_and_data.data;
        });
    }


    /**
     * Gets editable metadata for selections too large for a query string
     * Requires authentication as user
     * @return {Promise} a {@link https://www.promisejs.org/|Promise}, with an object containing data of type {@link module:model/BulkMetadataEditorInfo} and HTTP response
     */
    postItemsBulkmetadataeditorQueryWithHttpInfo() {
      let postBody = body;

      let pathParams = {
      };
      let queryParams = {
      };
      let headerParams = {
      };
      let formParams = {
      };

      let authNames = ['apikeyauth', 'embyauth'];
      let contentTypes = ['application/json', 'application/xml'];
      let accepts = ['application/json', 'application/xml'];
      let returnType = BulkMetadataEditorInfo;

      return this.apiClient.callApi(
        '/Items/BulkMetadataEditor/Query', 'POST',
        pathParams, queryParams, headerParams, formParams, postBody,
        authNames, contentTypes, accepts, returnType
      );
    }

    /**
     * Gets editable metadata for selections too large for a query string
     * Requires authentication as user
     * @return {Promise} a {@link https://www.promisejs.org/|Promise}, with data of type {@link module:model/BulkMetadataEditorInfo}
     */
    postItemsBulkmetadataeditorQuery() {
      return this.postItemsBulkmetadataeditorQueryWithHttpInfo()
        .then(function(response_and_data) {
          return response_and_data.data;
        });
    }


    /**
     * Updates an item
     * Requires authentication as user
     * @return {Promise} a {@link https://www.promisejs.org/|Promise}, with an object containing HTTP response
     */
    postItemsByItemidWithHttpInfo() {
      let postBody = body;

      let pathParams = {
        'ItemId': ItemId
      };
      let queryParams = {
      };
      let headerParams = {
      };
      let formParams = {
      };

      let authNames = ['apikeyauth', 'embyauth'];
      let contentTypes = ['application/json', 'application/xml'];
      let accepts = [];
      let returnType = null;

      return this.apiClient.callApi(
        '/Items/{ItemId}', 'POST',
        pathParams, queryParams, headerParams, formParams, postBody,
        authNames, contentTypes, accepts, returnType
      );
    }

    /**
     * Updates an item
     * Requires authentication as user
     * @return {Promise} a {@link https://www.promisejs.org/|Promise}
     */
    postItemsByItemid() {
      return this.postItemsByItemidWithHttpInfo()
        .then(function(response_and_data) {
          return response_and_data.data;
        });
    }

}

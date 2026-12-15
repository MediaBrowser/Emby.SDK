/*
 * Emby Server REST API (BETA)
 * 
 */

package embyclient.api;

import embyclient.model.BaseItemDto;
import embyclient.model.BulkMetadataEditorInfo;
import embyclient.model.MetadataEditorInfo;
import embyclient.model.QueryBulkMetadataEditorInfo;
import embyclient.model.UpdateBulkMetadata;
import org.junit.Test;
import org.junit.Ignore;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * API tests for ItemUpdateServiceApi
 */
@Ignore
public class ItemUpdateServiceApiTest {

    private final ItemUpdateServiceApi api = new ItemUpdateServiceApi();

    /**
     * Gets editable metadata fields and their initial values for one or more items
     *
     * Requires authentication as user
     *
     * @throws Exception
     *          if the Api call fails
     */
    @Test
    public void getItemsBulkmetadataeditorTest() throws Exception {
        String itemIds = null;
        BulkMetadataEditorInfo response = api.getItemsBulkmetadataeditor(itemIds);

        // TODO: test validations
    }
    /**
     * Gets metadata editor info for an item
     *
     * Requires authentication as user
     *
     * @throws Exception
     *          if the Api call fails
     */
    @Test
    public void getItemsByItemidMetadataeditorTest() throws Exception {
        String itemId = null;
        MetadataEditorInfo response = api.getItemsByItemidMetadataeditor(itemId);

        // TODO: test validations
    }
    /**
     * Updates metadata fields for one or more items
     *
     * Requires authentication as user
     *
     * @throws Exception
     *          if the Api call fails
     */
    @Test
    public void postItemsBulkmetadataeditorTest() throws Exception {
        UpdateBulkMetadata body = null;
        api.postItemsBulkmetadataeditor(body);

        // TODO: test validations
    }
    /**
     * Gets editable metadata for selections too large for a query string
     *
     * Requires authentication as user
     *
     * @throws Exception
     *          if the Api call fails
     */
    @Test
    public void postItemsBulkmetadataeditorQueryTest() throws Exception {
        QueryBulkMetadataEditorInfo body = null;
        BulkMetadataEditorInfo response = api.postItemsBulkmetadataeditorQuery(body);

        // TODO: test validations
    }
    /**
     * Updates an item
     *
     * Requires authentication as user
     *
     * @throws Exception
     *          if the Api call fails
     */
    @Test
    public void postItemsByItemidTest() throws Exception {
        BaseItemDto body = null;
        String itemId = null;
        api.postItemsByItemid(body, itemId);

        // TODO: test validations
    }
}

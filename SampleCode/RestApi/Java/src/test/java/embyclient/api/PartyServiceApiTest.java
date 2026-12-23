/*
 * Emby Server REST API (BETA)
 * 
 */

package embyclient.api;

import embyclient.model.QueryResultSessionPartyMessage;
import embyclient.model.SessionPartyInfoResult;
import embyclient.model.SessionPostMessage;
import org.junit.Test;
import org.junit.Ignore;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * API tests for PartyServiceApi
 */
@Ignore
public class PartyServiceApiTest {

    private final PartyServiceApi api = new PartyServiceApi();

    /**
     * Gets a list of active parties
     *
     * Requires authentication as user
     *
     * @throws Exception
     *          if the Api call fails
     */
    @Test
    public void getPartiesTest() throws Exception {
        api.getParties();

        // TODO: test validations
    }
    /**
     * Gets info about the session&#x27;s current party
     *
     * Requires authentication as user
     *
     * @throws Exception
     *          if the Api call fails
     */
    @Test
    public void getPartiesInfoTest() throws Exception {
        SessionPartyInfoResult response = api.getPartiesInfo();

        // TODO: test validations
    }
    /**
     * Gets party messages
     *
     * Requires authentication as user
     *
     * @throws Exception
     *          if the Api call fails
     */
    @Test
    public void getPartiesMessagesTest() throws Exception {
        String partyId = null;
        Boolean fromEnd = null;
        QueryResultSessionPartyMessage response = api.getPartiesMessages(partyId, fromEnd);

        // TODO: test validations
    }
    /**
     * Creates a party
     *
     * Requires authentication as user
     *
     * @throws Exception
     *          if the Api call fails
     */
    @Test
    public void postPartiesTest() throws Exception {
        SessionPartyInfoResult response = api.postParties();

        // TODO: test validations
    }
    /**
     * Joins a party
     *
     * Requires authentication as user
     *
     * @throws Exception
     *          if the Api call fails
     */
    @Test
    public void postPartiesByIdJoinTest() throws Exception {
        String id = null;
        SessionPartyInfoResult response = api.postPartiesByIdJoin(id);

        // TODO: test validations
    }
    /**
     * Leaves a party
     *
     * Requires authentication as user
     *
     * @throws Exception
     *          if the Api call fails
     */
    @Test
    public void postPartiesLeaveTest() throws Exception {
        String partyId = null;
        api.postPartiesLeave(partyId);

        // TODO: test validations
    }
    /**
     * Posts a message to the party
     *
     * Requires authentication as user
     *
     * @throws Exception
     *          if the Api call fails
     */
    @Test
    public void postPartiesMessagesTest() throws Exception {
        SessionPostMessage body = null;
        api.postPartiesMessages(body);

        // TODO: test validations
    }
}

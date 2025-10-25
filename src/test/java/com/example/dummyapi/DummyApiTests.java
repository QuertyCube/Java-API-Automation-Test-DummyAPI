package com.example.dummyapi;

import com.example.dummyapi.client.ApiClient;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * API test suite for DummyAPI endpoints using Rest Assured and JUnit 5.
 * Uses ApiClient for API calls and TestUtils for assertions.
 */
public class DummyApiTests {

    // DummyAPI app-id and base URI
    private static final String APP_ID = "6112dc7c3f812e0d9b6679dd";
    private static final String BASE_URI = "https://dummyapi.io/data/v1";

    private static ApiClient apiClient;

    /**
     * Initialize ApiClient before running tests
     */
    @BeforeAll
    public static void setup() {
        apiClient = new ApiClient(BASE_URI, APP_ID);
    }

    /**
     * Test: GET /user - Validate user list response and item types
     */
    @Test
    public void testGetUsersList() {
        int reqLimit = 5;
        var resp = apiClient.getUsers(reqLimit);
        assertEquals(200, resp.statusCode());
        var data = resp.jsonPath().getList("data");
        int size = data.size();
        Object totalObj = resp.jsonPath().get("total");
        Integer total = (totalObj instanceof Number) ? ((Number) totalObj).intValue() : null;
        Object limitObj = resp.jsonPath().get("limit");
        Integer limitFromResp = (limitObj instanceof Number) ? ((Number) limitObj).intValue() : null;
        Object pageObj = resp.jsonPath().get("page");
        Integer pageFromResp = (pageObj instanceof Number) ? ((Number) pageObj).intValue() : null;

        assertTrue(size >= 0, "data size should be >= 0");
        if (limitFromResp != null) {
            assertTrue(size <= limitFromResp, "data size should be <= response limit");
            assertEquals(reqLimit, limitFromResp.intValue(), "response limit should equal requested limit");
        }
        if (total != null) {
            assertTrue(size <= total, "data size should be <= total available");
        }
        // Assert each user item structure
        for (Object itemObj : data) {
            TestUtils.assertUserItem(itemObj);
        }
        if (pageFromResp != null)
            assertTrue(pageFromResp instanceof Integer);
        if (limitFromResp != null)
            assertTrue(limitFromResp instanceof Integer);
        if (total != null)
            assertTrue(total instanceof Integer);
    }

    /**
     * Test: GET /post - Validate post list response and item types
     */
    @Test
    public void testGetPostsList() {
        int reqLimit = 5;
        var resp = apiClient.getPosts(reqLimit);
        assertEquals(200, resp.statusCode());
        var data = resp.jsonPath().getList("data");
        int size = data.size();
        Object totalObj = resp.jsonPath().get("total");
        Integer total = (totalObj instanceof Number) ? ((Number) totalObj).intValue() : null;
        Object limitObj = resp.jsonPath().get("limit");
        Integer limitFromResp = (limitObj instanceof Number) ? ((Number) limitObj).intValue() : null;

        assertTrue(size >= 0);
        if (limitFromResp != null)
            assertTrue(size <= limitFromResp);
        if (total != null)
            assertTrue(size <= total);
        if (limitFromResp != null)
            assertEquals(reqLimit, limitFromResp.intValue());
        // Assert each post item structure
        for (Object postObj : data) {
            TestUtils.assertPostItem(postObj);
        }
    }

    /**
     * Test: GET /tag - Validate tag list response and item types
     */
    @Test
    public void testGetTagsList() {
        int reqLimit = 5;
        var resp = apiClient.getTags(reqLimit);
        assertEquals(200, resp.statusCode());
        var data = resp.jsonPath().getList("data");
        int size = data.size();
        Object limitObj = resp.jsonPath().get("limit");
        Integer limitFromResp = (limitObj instanceof Number) ? ((Number) limitObj).intValue() : null;

        assertTrue(size >= 0);
        if (limitFromResp != null)
            assertTrue(size <= limitFromResp);
        if (limitFromResp != null)
            assertEquals(reqLimit, limitFromResp.intValue());
        // Assert each tag item structure
        for (Object tagObj : data) {
            TestUtils.assertTagItem(tagObj);
        }
    }

    /**
     * Test: GET /tag/{tag}/post - Validate posts by tag and item types
     */
    @Test
    public void testGetPostsByTag_water() {
        String tag = "water";
        int reqLimit = 10;
        var resp = apiClient.getPostsByTag(tag, reqLimit);
        assertEquals(200, resp.statusCode());
        var data = resp.jsonPath().getList("data");
        int size = data.size();
        Object totalObj = resp.jsonPath().get("total");
        Integer total = (totalObj instanceof Number) ? ((Number) totalObj).intValue() : null;
        Object limitObj = resp.jsonPath().get("limit");
        Integer limitFromResp = (limitObj instanceof Number) ? ((Number) limitObj).intValue() : null;

        assertTrue(size >= 0);
        if (limitFromResp != null)
            assertTrue(size <= limitFromResp);
        if (total != null)
            assertTrue(size <= total);
        if (limitFromResp != null)
            assertEquals(reqLimit, limitFromResp.intValue());
        // Check at least one post contains the requested tag
        @SuppressWarnings("unchecked")
        long found = data.stream()
                .map(o -> (java.util.Map<String, Object>) o)
                .filter(m -> {
                    var tags = m.get("tags");
                    if (tags instanceof java.util.List) {
                        return ((java.util.List<?>) tags).contains(tag);
                    }
                    return false;
                }).count();
        assertTrue(found > 0, "expected at least one post with tag '" + tag + "'");
        // Assert each post item structure
        for (Object postObj : data) {
            TestUtils.assertPostItem(postObj);
        }
    }
}

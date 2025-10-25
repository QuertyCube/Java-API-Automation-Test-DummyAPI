package com.example.dummyapi;

import java.util.List;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Helper class for reusable assertions on DummyAPI response items.
 */
public class TestUtils {
    /**
     * Assert structure and types for a user item from DummyAPI response
     */
    public static void assertUserItem(Object itemObj) {
        assertNotNull(itemObj);
        assertTrue(itemObj instanceof Map);
        Map<?,?> item = (Map<?,?>) itemObj;
        assertNotNull(item.get("id"));
        assertTrue(item.get("id") instanceof String);
        assertNotNull(item.get("firstName"));
        assertTrue(item.get("firstName") instanceof String);
        assertNotNull(item.get("lastName"));
        assertTrue(item.get("lastName") instanceof String);
        var pic = item.get("picture");
        assertTrue(pic == null || pic instanceof String);
    }

    /**
     * Assert structure and types for a post item from DummyAPI response
     */
    public static void assertPostItem(Object postObj) {
        assertNotNull(postObj);
        assertTrue(postObj instanceof Map);
        Map<?,?> post = (Map<?,?>) postObj;
        assertNotNull(post.get("id"));
        assertTrue(post.get("id") instanceof String);
        var image = post.get("image");
        assertTrue(image == null || image instanceof String);
        var likes = post.get("likes");
        assertTrue(likes == null || likes instanceof Integer);
        var tags = post.get("tags");
        assertTrue(tags == null || tags instanceof List);
        var text = post.get("text");
        assertTrue(text == null || text instanceof String);
        var owner = post.get("owner");
        assertNotNull(owner);
        assertTrue(owner instanceof Map);
        Map<?,?> ownerMap = (Map<?,?>) owner;
        assertNotNull(ownerMap.get("id"));
        assertTrue(ownerMap.get("id") instanceof String);
    }

    /**
     * Assert type for a tag item from DummyAPI response
     */
    public static void assertTagItem(Object tagObj) {
        assertTrue(tagObj == null || tagObj instanceof String);
    }
}

package com.example.dummyapi.client;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

/**
 * DummyAPI HTTP requests using Rest Assured.
 * Encapsulates endpoint calls for test code simplicity.
 */
public class ApiClient {
    // Base URI for DummyAPI endpoints
    private final String baseUri;
    // App ID for authentication
    private final String appId;

    /**
     * Construct ApiClient with base URI and app-id
     */
    public ApiClient(String baseUri, String appId) {
        this.baseUri = baseUri;
        this.appId = appId;
    }

    /**
     * Create base request specification with authentication
     */
    private RequestSpecification baseSpec() {
        return RestAssured.given()
                .baseUri(baseUri)
                .header("app-id", appId);
    }

    /**
     * GET /user - Fetch user list with limit
     */
    public Response getUsers(int limit) {
        return baseSpec()
                .queryParam("limit", limit)
                .get("/user");
    }

    /**
     * GET /post - Fetch post list with limit
     */
    public Response getPosts(int limit) {
        return baseSpec()
                .queryParam("limit", limit)
                .get("/post");
    }

    /**
     * GET /tag - Fetch tag list with limit
     */
    public Response getTags(int limit) {
        return baseSpec()
                .queryParam("limit", limit)
                .get("/tag");
    }

    /**
     * GET /tag/{tag}/post - Fetch posts by tag with limit
     */
    public Response getPostsByTag(String tag, int limit) {
        return baseSpec()
                .pathParam("tag", tag)
                .queryParam("limit", limit)
                .get("/tag/{tag}/post");
    }
}

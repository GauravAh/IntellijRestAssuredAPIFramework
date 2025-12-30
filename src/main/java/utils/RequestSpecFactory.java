package utils;

import config.ConfigManager;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

public class RequestSpecFactory {

    public static RequestSpecification getRequestSpec(){
        return new RequestSpecBuilder()
                .setBaseUri(ConfigManager.getS("baseUrl"))
                .setContentType(ConfigManager.getS("contentType"))
                .build();
    }

}

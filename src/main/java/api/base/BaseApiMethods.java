package api.base;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import java.util.List;

import static io.restassured.RestAssured.given;

public class BaseApiMethods {

    public static <T> T sendGetWithPathParamsAndExtract(Class<T> responseClass, String endPoint, String... pathParams) {
        return given().when().get(endPoint, pathParams).then().statusCode(200).extract().as(responseClass);
    }

    public static <T> List<T> sendGetRequestAndExtractToList(Class<T> responseClass, String endPoint) {
        return given().when().get(endPoint).jsonPath().getList(".", responseClass);
    }

    public static <T> Response sendPostRequest(T body, String request) {
        return given().contentType(ContentType.JSON).body(body).when().post(request);
    }


}

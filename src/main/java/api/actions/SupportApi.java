package api.actions;

import infostructure.BaseRouter;
import io.qameta.allure.Allure;

import static io.restassured.RestAssured.given;

public class SupportApi extends BaseRouter {

    public void resetTestData() {
        Allure.step("Сбросить тестовые данные", () -> given().when().post("/api/test/reset").then().statusCode(200));
    }
}

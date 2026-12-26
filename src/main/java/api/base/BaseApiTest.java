package api.base;

import config.ConfigReader;
import infostructure.BaseRouter;
import io.restassured.RestAssured;
import org.testng.annotations.BeforeSuite;

public class BaseApiTest extends BaseRouter {

    @BeforeSuite
    public void setUp() {
        RestAssured.baseURI = ConfigReader.get("baseApiUrl");
    }
}

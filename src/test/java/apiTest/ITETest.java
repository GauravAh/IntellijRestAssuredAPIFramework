package apiTest;

import static io.restassured.RestAssured.given;

import dto.ItePojo;
import org.testng.annotations.Test;
import reporting.ExtentLogger;
import utils.DataProviderCSV;
import io.restassured.response.Response;
import utils.RequestSpecFactory;

public class ITETest {

    @Test(dataProvider = "apiCsvData",dataProviderClass = DataProviderCSV.class)
    public void IteTestCase(ItePojo data){

        String requestBody = "{\n" +
                "    \"firstname\" : \""+data.getFirstname()+"\",\n" +
                "    \"lastname\" : \""+data.getLastname()+"\",\n" +
                "    \"totalprice\" : "+data.getTotalprice()+",\n" +
                "    \"depositpaid\" : "+data.getDepositpaid()+",   \n" +
                "    \"bookingdates\" : {\n" +
                "        \"checkin\" : \""+data.getCheckin()+"\",\n" +
                "        \"checkout\" : \""+data.getCheckout()+"\"\n" +
                "    },\n" +
                "    \"additionalneeds\" : \""+data.getAdditionalneeds()+"\"\n" +
                "}";

        Response response =  given()
                .spec(RequestSpecFactory.getRequestSpec())
                .body(requestBody)
                .when()
                .post("/booking")
                .then()
                .statusCode(200)
                .extract().response();

        System.out.println("Response is./." + response.prettyPrint());
        ExtentLogger.logJson(response.prettyPrint());

    }

}

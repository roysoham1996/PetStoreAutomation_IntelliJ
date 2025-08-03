package api.endpoints;

import api.payloads.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import java.util.ResourceBundle;

import static io.restassured.RestAssured.get;
import static io.restassured.RestAssured.given;

public class UserEndPoints2 {

    //creating for getting urls from properties file
    static ResourceBundle getUrl()
    {
        ResourceBundle routes = ResourceBundle.getBundle("routes");
        return routes;
    }

    public static Response createUser(User payload)
    {
       String post_url = getUrl().getString("post_url");
        Response response = given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body(payload)

                .when()
                .post(post_url);

        return response;
    }

    public static Response readUser(String userName)
    {
        String get_url = getUrl().getString("get_url");
        Response response = given()
                .pathParam("username",userName)

                .when()
                .get(get_url);

        return response;
    }

    public static Response updateUser(User payload, String userName)
    {
        String update_url = getUrl().getString("update_url");
        Response response = given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .pathParam("username",userName)
                .body(payload)

                .when()
                .put(update_url);

        return response;
    }

    public static Response deleteUser(String userName)
    {
        String delete_url = getUrl().getString("delete_url");
        Response response = given()
                .pathParam("username",userName)

                .when()
                .delete(delete_url);

        return response;
    }


}

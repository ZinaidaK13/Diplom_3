package steps;

import data.UserData;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import request.LoginUserRequestAPI;
import request.UserRequestAPI;

import static io.restassured.RestAssured.given;
import static org.apache.http.HttpStatus.SC_ACCEPTED;
import static org.hamcrest.Matchers.equalTo;

public class UserStepsAPI {
    @Step("Удалить пользователя")
    public static Response deleteUser(String accessToken) {
        return given()
                .baseUri("https://stellarburgers.education-services.ru")
                .log().all()
                .header("Content-Type", "application/json")
                .header("Authorization", accessToken) // Bearer токен (уже с префиксом)
                .when()
                .delete(UserData.USER_DELETE_ENDPOINT);
    }

    @Step("Проверить успешное удаление пользователя (202)")
    public static void verifyDeleteUserSuccess(Response response) {
        response.then()
                .log().all()
                .statusCode(SC_ACCEPTED)
                .body("success", equalTo(true));

    }

    @Step("Отправить POST-запрос на авторизацию пользователя")
    public static Response loginUser(LoginUserRequestAPI request) {
        return given()
                .baseUri("https://stellarburgers.education-services.ru")
                .log().ifValidationFails()
                .header("Content-Type", "application/json")
                .body(request)
                .when()
                .post(UserData.USER_LOGIN_ENDPOINT);

    }

    @Step("Отправить POST-запрос на создание пользователя")
    public static Response createUserAPI(UserRequestAPI request) {
        return given()
                .baseUri("https://stellarburgers.education-services.ru")
                .log().all()
                .header("Content-Type", "application/json")
                .body(request)
                .when()
                .post(UserData.USER_CREATE_ENDPOINT)
                .then()
                .log().all()
                .extract().response();
                    }

}

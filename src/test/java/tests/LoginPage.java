package tests;

import com.codeborne.selenide.Configuration;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class LoginPage {
    public void login(String username, String password) {
        $("[data-test=\"username\"]").setValue(username);
        $("[data-test=\"password\"]").setValue(password);
        $("#login-button").click();
    }
}

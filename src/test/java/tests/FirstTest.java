package tests;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static org.junit.jupiter.api.Assertions.*;
import static com.codeborne.selenide.WebDriverRunner.url;


public class FirstTest {

    @Test
    void openSauceDemoTest() {
        assertEquals("Swag Labs", title());
    }

    @Test
    void checkPresenceOfLogoTest(){
        $(".login_logo").shouldBe(visible);
    }
    @Test
    void checkTheFieldTest(){
        $(".form_group").shouldBe(visible);
    }

    @BeforeEach
    void openBrowser(){
        Configuration.browser = "chrome";
        open("https://www.saucedemo.com");
    }

    LoginPage lp = new LoginPage();
    @Test
    void successfulLoginTest(){
        lp.login("standard_user","secret_sauce");
        assertTrue(url().contains("inventory.html"));
    }
    @Test
    void failedLoginTest(){
        lp.login("locked_out_user", "secret_sauce");
        $(".error-message-container").shouldHave(exactText("Epic sadface: Sorry, this user has been locked out."));
    }
    @Test
    void cartWorkingTest(){
        lp.login("standard_user","secret_sauce");
        $("#add-to-cart-sauce-labs-backpack").click();
        $("[data-test=\"shopping-cart-badge\"]").shouldHave(exactText("1"));
    }
}
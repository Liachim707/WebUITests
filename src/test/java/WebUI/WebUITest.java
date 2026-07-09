package WebUI;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class WebUITest {

    @BeforeAll
    public static void setup() {
        Configuration.browser = "chrome";
        Configuration.pageLoadTimeout = 30_000;
    }

    @Test
    public void authorization() {
        Selenide.open("https://www.saucedemo.com/");
        $("#user-name").setValue("standard_user");

        $("#password").setValue("secret_sauce");

        $("#login-button").click();

        $("[data-test='title']").shouldBe(visible);
    }

    @Test
    public void productpage() {
        Selenide.open("https://www.saucedemo.com/");
        $("#user-name").setValue("standard_user");

        $("#password").setValue("secret_sauce");

        $("#login-button").click();

        $(".inventory_item_name").click();

        $(".inventory_details_name").shouldBe(visible);
    }

    @AfterAll
    public static void close() {
        Selenide.closeWebDriver();
    }
}

package WebUI;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.$;

public class WebUITest {

    @BeforeAll
    public static void setup() {
        Configuration.browser = "chrome";
        Configuration.pageLoadTimeout = 30_000;
    }

    private void login() {
        Selenide.open("https://www.saucedemo.com/");
        $("#user-name").setValue("standard_user");
        $("#password").setValue("secret_sauce");
        $("#login-button").click();
    }

    @Test
    public void authorization() {
        login();

        $("[data-test='title']").shouldHave(Condition.exactText("Products"));
    }

    @Test
    public void productpage() {
        login();

        String productName = $(".inventory_item_name")
                .shouldBe(Condition.visible)
                .getText();

        $(".inventory_item_name").click();

        $(".inventory_details_name")
                .shouldBe(Condition.visible)
                .shouldHave(Condition.exactText(productName));
    }

    @AfterAll
    public static void close() {
        Selenide.closeWebDriver();
    }
}

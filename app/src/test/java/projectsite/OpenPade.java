package projectsite;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeAll;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.$;

public class OpenPade {
    @BeforeAll
    static void homePage() {
        open("https://demoqa.com/");
        $("[href='/elements']").shouldBe(visible);
        $("[href='/elements']").click();
    }
    @Test
    void openingPage() {
        $("#item-0").click();
        $("#userName-label").shouldBe(visible);
        $("#userName").setValue("Alpha");
        $("#userEmail").setValue("Alpha@mai.ru");
        $("#currentAddress").setValue("New York");
        $("#permanentAddress").setValue("Oregon");

        $("#submit").shouldBe(visible);
        $("#submit").click();
    }
}

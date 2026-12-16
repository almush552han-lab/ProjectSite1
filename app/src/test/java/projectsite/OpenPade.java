package projectsite;

import org.junit.jupiter.api.BeforeAll;
import static com.codeborne.selenide.Selenide.open;

public class OpenPade {
    @BeforeAll
    static void homePage() {
        open("");
    }
}

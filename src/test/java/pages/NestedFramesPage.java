package pages;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.*;

public class NestedFramesPage {

    public SelenideElement getNestedFrame() {
        return $("div#framesWrapper");
    }

    public SelenideElement getParentFrame() {
        // Фрейм можно найти по ID или name
        return $("iframe#frame1");
    }

    public SelenideElement getChildFrame() {
        // Дочерний фрейм внутри родительского
        return $("iframe");
    }
}
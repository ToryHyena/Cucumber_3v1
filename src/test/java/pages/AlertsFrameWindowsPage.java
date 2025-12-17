package pages;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selectors.*;
import static com.codeborne.selenide.Selenide.*;

public class AlertsFrameWindowsPage {

    public SelenideElement getBrowserWindow() {
        return $(byText("Browser Windows"));
    }

    public SelenideElement getAlerts() {
        return $(byText("Alerts"));
    }

    public SelenideElement getFrames() {
        return $(byText("Frames"));
    }

    public SelenideElement getNestedFrames() {
        return $(byText("Nested Frames"));
    }

    public SelenideElement getModalDialogs() {
        return $(byText("Modal Dialogs"));
    }
}
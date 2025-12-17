package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selectors.*;
import static com.codeborne.selenide.Selenide.*;

public class WidgetsPage {

    public SelenideElement getProgressBarButtonInMenu() {
        return $(byText("Progress Bar"));
    }

    public SelenideElement getStartButton() {
        return $("#startStopButton");
    }

    public SelenideElement getElementProgressBar() {
        return $(".progress-bar");
    }

    // ПРОКРУЧИВАЕМЫЙ ЭЛЕМЕНТ
    public SelenideElement getElementSelectMenu() {
        return $(byText("Select Menu"))
                .scrollIntoView("{behavior: 'smooth', block: 'center'}");
    }

    public SelenideElement getElementOldSelectMenu() {
        return $("#oldSelectMenu");
    }

    // ЛОКАТОРЫ ДЛЯ МУЛЬТИСЕЛЕКТА
    public SelenideElement getMultiSelectDropdown() {
        // Поле "Select..." для открытия списка
        return $x("//div[text()='Select...']");
    }

    public SelenideElement getElementMultiSelect() {
        // Контейнер мультиселекта
        return $("#withOptGroup");
    }

    public SelenideElement getElementMultiGreen() {
        return $(byText("Green"));
    }

    public SelenideElement getElementMultiBlue() {
        // Ищем Blue разными способами
        return $(withText("Blue"));
    }

    public SelenideElement getElementMultiBlack() {
        return $x("//div[text()='Black']");
    }

    public ElementsCollection getElementsMultiDropDown() {
        // Пробуем разные локаторы для выбранных значений
        ElementsCollection values = $$(".css-12jo7m5");
        if (values.isEmpty()) {
            values = $$(".css-1rhbuit-multiValue");
        }
        if (values.isEmpty()) {
            values = $$("[class*='multiValue']");
        }
        return values;
    }

    // ДОПОЛНИТЕЛЬНЫЙ МЕТОД ДЛЯ ПРОКРУТКИ К МУЛЬТИСЕЛЕКТУ
    public SelenideElement getMultiSelectContainer() {
        return $("#withOptGroup")
                .scrollIntoView("{behavior: 'smooth', block: 'center'}");
    }
}
package steps;

import com.codeborne.selenide.*;
import io.cucumber.java.ru.*;
import pages.AlertsFrameWindowsPage;
import pages.NestedFramesPage;
import pages.WidgetsPage;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.*;
import static com.codeborne.selenide.Selenide.*;
import static org.junit.jupiter.api.Assertions.*;

public class Stepdefs {

    @Дано("открыт сайт {string}")
    public void openDemo(String url) {
        // Настройки браузера
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 30000;
        Configuration.pageLoadStrategy = "normal";

        // Открываем сайт
        Selenide.open(url);

        // Ждём загрузки
        $(byTagName("body")).shouldBe(visible);
        sleep(2000);
    }

    @Когда("сделан клик по кнопке {string}")
    public void clickAlertsButton(String buttonText) {
        $(byText(buttonText))
                .scrollIntoView("{behavior: 'smooth', block: 'center'}")
                .shouldBe(visible, enabled)
                .click();

        sleep(2000);
    }

    @Тогда("в меню отображаются шесть подпунктов")
    public void elementsMenuCount() {
        AlertsFrameWindowsPage alertsFrameWindowsPage = new AlertsFrameWindowsPage();

        // Проверяем все 5 пунктов меню (шестой - заголовок)
        assertTrue(alertsFrameWindowsPage.getBrowserWindow().isDisplayed(),
                "Карточка с названием Browser Windows присутствует");
        assertTrue(alertsFrameWindowsPage.getAlerts().isDisplayed(),
                "Карточка с названием Alerts присутствует");
        assertTrue(alertsFrameWindowsPage.getFrames().isDisplayed(),
                "Карточка с названием Frames присутствует");
        assertTrue(alertsFrameWindowsPage.getNestedFrames().isDisplayed(),
                "Карточка с названием Nested Frames присутствует");
        assertTrue(alertsFrameWindowsPage.getModalDialogs().isDisplayed(),
                "Карточка с названием Modal Dialogs присутствует");

        System.out.println("✓ Все пункты меню отображаются");
    }

    @Когда("нажимаем на пункт Nested Frames")
    public void openNestedFrames() {
        AlertsFrameWindowsPage alertsFrameWindowsPage = new AlertsFrameWindowsPage();
        alertsFrameWindowsPage.getNestedFrames()
                .shouldBe(visible, enabled)
                .click();

        sleep(2000);
    }

    @Тогда("форма содержит текст Sample Nested Iframe page")
    public void checkNestedFrames() {
        NestedFramesPage nestedFramesPage = new NestedFramesPage();
        nestedFramesPage.getNestedFrame()
                .shouldHave(text("Sample Nested Iframe page"));
        System.out.println("✓ Форма содержит правильный текст");
    }

    @Когда("переходим во вложенный фрейм")
    public void openChildFrame() {
        NestedFramesPage nestedFramesPage = new NestedFramesPage();

        // Переход в родительский фрейм
        switchTo().frame(nestedFramesPage.getParentFrame());
        sleep(1000);

        // Переход в дочерний фрейм
        switchTo().frame(nestedFramesPage.getChildFrame());
        sleep(1000);

        System.out.println("✓ Перешли во вложенный фрейм");
    }

    @Тогда("фрейм содержит текст Child frame")
    public void checkTextChildFrame() {
        $("body").shouldHave(text("Child Iframe"));
        System.out.println("✓ Дочерний фрейм содержит правильный текст");
    }

    @Когда("переходим в родительский фрейм")
    public void openParentFrame() {
        switchTo().parentFrame();
        sleep(1000);
        System.out.println("✓ Перешли в родительский фрейм");
    }

    @Тогда("фрейм содержит текст Parent frame")
    public void checkTextParentframe() {
        $("body").shouldHave(text("Parent frame"));
        System.out.println("✓ Родительский фрейм содержит правильный текст");
    }

    @Затем("переходим в основной документ")
    public void openMainDoc() {
        switchTo().defaultContent();
        sleep(1000);
        System.out.println("✓ Вернулись на основную страницу");
    }

    @Когда("сделан клик по {string}")
    public void clickWidgetsButton(String widgetName) {
        $(byText(widgetName))
                .shouldBe(visible, enabled)
                .click();

        sleep(2000);
        System.out.println("✓ Клик по разделу: " + widgetName);
    }

    @И("в меню Widgets сделан клик по пункту Progress Bar")
    public void openProgressbar() {
        WidgetsPage widgetsPage = new WidgetsPage();
        widgetsPage.getProgressBarButtonInMenu()
                .shouldBe(visible, enabled)
                .click();

        sleep(2000);
        System.out.println("✓ Открыт раздел Progress Bar");
    }

    @Тогда("на форме имеется кнопка с текстом Start")
    public void checkButtonStart() {
        WidgetsPage widgetsPage = new WidgetsPage();
        widgetsPage.getStartButton()
                .shouldBe(visible)
                .shouldHave(text("Start"));
        System.out.println("✓ Кнопка Start отображается");
    }

    @Когда("сделан клик по кнопке Start")
    public void clickButtonStart() {
        WidgetsPage widgetsPage = new WidgetsPage();
        widgetsPage.getStartButton()
                .shouldBe(visible, enabled)
                .click();

        sleep(500);
        System.out.println("✓ Клик по кнопке Start");
    }

    @Тогда("на форме имеется кнопка с текстом Stop")
    public void checkTextStop() {
        WidgetsPage widgetsPage = new WidgetsPage();
        widgetsPage.getStartButton()
                .shouldHave(text("Stop"));
        System.out.println("✓ Кнопка переименовалась в Stop");
    }

    @Когда("прогресс бар достиг отметки {int}%")
    public void checkProgressbar(int percentage) {
        WidgetsPage widgetsPage = new WidgetsPage();
        SelenideElement progressBar = widgetsPage.getElementProgressBar();

        // Ждём пока прогресс бар достигнет указанного процента
        progressBar.shouldHave(Condition.match("Progress at least " + percentage + "%",
                element -> {
                    String value = element.getAttribute("aria-valuenow");
                    return value != null && Integer.parseInt(value) >= percentage;
                }), Duration.ofSeconds(15));

        // Останавливаем прогресс бар
        widgetsPage.getStartButton().click();
        System.out.println("✓ Прогресс бар достиг " + percentage + "% и остановлен");
    }

    @И("после сделан клик по пункту Select menu")
    public void clickSelectmenu() {
        WidgetsPage widgetsPage = new WidgetsPage();

        // ПРОКРУТКА до элемента перед кликом
        widgetsPage.getElementSelectMenu()
                .scrollIntoView("{behavior: 'smooth', block: 'center'}")
                .shouldBe(visible, enabled)
                .click();

        sleep(2000);
        System.out.println("✓ Открыт раздел Select Menu");
    }

    @Затем("в выпадающем списке Old Select Menu выбрать значение")
    public void clickSelectOldMenu() {
        WidgetsPage widgetsPage = new WidgetsPage();

        // Прокрутка и клик по выпадающему списку
        widgetsPage.getElementOldSelectMenu()
                .scrollIntoView("{behavior: 'smooth', block: 'center'}")
                .shouldBe(visible, enabled)
                .click();

        // Выбираем значение Blue (value="1")
        widgetsPage.getElementOldSelectMenu().selectOptionByValue("1");
        sleep(1000);
        System.out.println("✓ В Old Select Menu выбрано значение Blue");
    }

    @Тогда("в списке выбрано требуемое значение")
    public void checkSelectOldMenu() {
        WidgetsPage widgetsPage = new WidgetsPage();
        assertEquals("Blue", widgetsPage.getElementOldSelectMenu().getSelectedOptionText(),
                "Выбранное значение не соответствует ожидаемому");
        System.out.println("✓ Проверено: выбрано значение Blue");
    }

    @Когда("в выпадающем списке Multi select drop down выбрано несколько значений {string}")
    public void clickMultiSelect(String color) {
        // 1. ОТКРЫВАЕМ МУЛЬТИСЕЛЕКТ ПОЛЕ
        $x("//div[text()='Select...']")
                .scrollIntoView("{behavior: 'smooth', block: 'center'}")
                .shouldBe(visible, enabled)
                .click();

        sleep(1000);

        // 2. ВЫБИРАЕМ ЦВЕТА В ЗАВИСИМОСТИ ОТ ПАРАМЕТРА
        if ("greenBlue".equals(color)) {
            // Выбираем Green
            $(byText("Green"))
                    .shouldBe(visible)
                    .click();

            // СНОВА ОТКРЫВАЕМ СПИСОК (после первого выбора он закрывается)
            sleep(500);
            $x("//div[text()='Select...']").click();
            sleep(500);

            // Выбираем Blue
            $(withText("Blue"))
                    .shouldBe(visible)
                    .click();

        } else if ("blueBlack".equals(color)) {
            // Выбираем Blue
            $(withText("Blue"))
                    .shouldBe(visible)
                    .click();

            // СНОВА ОТКРЫВАЕМ СПИСОК
            sleep(500);
            $x("//div[text()='Select...']").click();
            sleep(500);

            // Выбираем Black
            $x("//div[text()='Black']")
                    .shouldBe(visible)
                    .click();
        }

        // 3. ЗАКРЫВАЕМ ВЫПАДАЮЩИЙ СПИСОК
        sleep(500);
        $("body").click();
        sleep(1000);

        System.out.println("✓ В Multi select выбраны цвета для варианта: " + color);
    }

    @Тогда("в списке выбраны несколько значений {string}")
    public void checkMultiSelect(String color) {
        // Ждём обновления интерфейса
        sleep(1000);

        // Проверяем выбранные значения (пробуем разные локаторы)
        ElementsCollection selectedValues = $$(".css-12jo7m5");

        if (selectedValues.size() < 2) {
            // Если значения не видны, возможно они в другом формате
            selectedValues = $$(".css-1rhbuit-multiValue");
        }

        if (selectedValues.size() < 2) {
            selectedValues = $$("[class*='multiValue']");
        }

        // Проверяем что выбрано ровно 2 значения
        selectedValues.shouldHave(CollectionCondition.size(2));

        // Получаем тексты выбранных значений
        String firstText = selectedValues.get(0).getText();
        String secondText = selectedValues.get(1).getText();

        // Проверяем в зависимости от варианта
        if ("greenBlue".equals(color)) {
            assertEquals("Green", firstText, "Первое значение не соответствует");
            assertEquals("Blue", secondText, "Второе значение не соответствует");
            System.out.println("✓ Проверено: выбраны Green и Blue");
        } else {
            assertEquals("Blue", firstText, "Первое значение не соответствует");
            assertEquals("Black", secondText, "Второе значение не соответствует");
            System.out.println("✓ Проверено: выбраны Blue и Black");
        }
    }

    // ДОПОЛНИТЕЛЬНЫЙ МЕТОД ДЛЯ АЛЬТЕРНАТИВНОГО ВЫБОРА ЦВЕТОВ
    @Когда("открыт мультиселект и выбраны цвета {string}")
    public void selectColorsAlternative(String colorOption) {
        // Прокручиваем к мультиселекту
        $("#withOptGroup")
                .scrollIntoView("{behavior: 'smooth', block: 'center'}")
                .shouldBe(visible);
        sleep(1000);

        // Открываем мультиселект
        $x("//div[text()='Select...']").click();
        sleep(1500);

        // Выбираем цвета по варианту
        if ("greenBlue".equals(colorOption)) {
            $(byText("Green")).click();
            sleep(800);

            // Снова открываем список
            $x("//div[text()='Select...']").click();
            sleep(800);

            $(withText("Blue")).click();

        } else if ("blueBlack".equals(colorOption)) {
            $(withText("Blue")).click();
            sleep(800);

            // Снова открываем список
            $x("//div[text()='Select...']").click();
            sleep(800);

            $x("//div[text()='Black']").click();
        }

        // Закрываем список
        sleep(1000);
        $("body").click();
        sleep(1000);

        System.out.println("✓ Альтернативный метод: выбраны цвета " + colorOption);
    }
}
package edu.praktikum.sprint6.pom;

import org.openqa.selenium.*;

public class CreateOrder {
    private final WebDriver webDriver;
    private final String url = "https://qa-scooter.praktikum-services.ru/";
    // Локатор кнопки куки
    private final By cookieButton = By.id("rcc-confirm-button");

    // Локатор для верхней кнопки Заказать
    private final By orderButtonHeader = By.xpath("//div[contains(@class, 'Header')]//button[text()='Заказать']");
    // Нижняя кнопка
    private final By orderButtonFooter = By.xpath("//div[contains(@class, 'Home_FinishButton')]/button");
    // Локаторы первой страницы формы (Для кого самокат)
    private final By nameField = By.xpath(".//input[@placeholder='* Имя']");
    private final By lastNameField = By.xpath(".//input[@placeholder='* Фамилия']");
    private final By addressField = By.xpath(".//input[@placeholder='* Адрес: куда привезти заказ']");
    private final By metroField = By.className("select-search__input");
    private final By phoneField = By.xpath(".//input[@placeholder='* Телефон: на него позвонит курьер']");
    private final By nextButton = By.xpath(".//button[text()='Далее']");

    // Локаторы второй страницы формы (Про аренду)
    private final By dateField = By.xpath(".//input[@placeholder='* Когда привезти самокат']");
    private final By periodField = By.className("Dropdown-placeholder");
    private final By periodOneDayOption = By.xpath("//div[@class='Dropdown-option' and text()='сутки']");
    private final By periodFourDaysOption = By.xpath("//div[contains(@class, 'Dropdown-option') and text()='четверо суток']");
    private final By blackColorCheckbox = By.id("black");
    private final By greyColorCheckbox = By.id("grey");
    private final By commentField = By.xpath(".//input[@placeholder='Комментарий для курьера']");
    private final By orderButton = By.xpath(".//button[text()='Заказать' and @class='Button_Button__ra12g Button_Middle__1CSJM']");
    private final By confirmButton = By.xpath(".//button[text()='Да']");
    private final By orderSuccess = By.xpath("//div[contains(text(), 'Заказ оформлен')]");;


    public CreateOrder(WebDriver webDriver) {
        this.webDriver = webDriver;
    }

    public CreateOrder open() {
        webDriver.get(url);
        return this;
    }
    public String getUrl() {
        return url;
    }

    //Метод для принятия кук
    public CreateOrder clickConfirm() {
    webDriver.findElement(cookieButton).click();
        return this;
    }
    //Метод для нажатия верхней кнопки Заказать
    public CreateOrder clickOrderButtonHeader() {
        webDriver.findElement(orderButtonHeader).click();
        return this;
    }
    //Метод для нажатия верхней кнопки Заказать
    public CreateOrder clickOrderButtonFooter() {
        webDriver.findElement(orderButtonFooter).click();
        return this;
    }
    // метод заполнения имени
    public CreateOrder enterNameField (String name) {
        webDriver.findElement(nameField).sendKeys(name);
        return this;

    }
    // метод заполнения фамилии
    public CreateOrder enterLastNameField (String lastName) {
        webDriver.findElement(lastNameField).sendKeys(lastName);
        return this;

    }
    // метод заполнения адреса
    public CreateOrder enterAddress(String address) {
        webDriver.findElement(addressField).sendKeys(address);
        return this;
    }
    // метод заполнения станции метро
    public CreateOrder selectMetroStation(String metroStation) {
        webDriver.findElement(metroField).sendKeys(Keys.ARROW_DOWN);
        webDriver.findElement(metroField).sendKeys(Keys.ENTER);
        return this;
    }
    // метод заполнения адреса

    public CreateOrder  enterPhone(String phone) {
        webDriver.findElement(phoneField).sendKeys(phone);
        return this;
    }

    public CreateOrder  clickNext() {
        WebElement next = webDriver.findElement(nextButton);
        ((JavascriptExecutor)webDriver).executeScript("arguments[0].scrollIntoView();", next);
        next.click();
        return this;
    }
    // метод заполнения даты
    public CreateOrder selectDateField (String date) {
        webDriver.findElement(dateField).sendKeys(date);
        webDriver.findElement(dateField ).sendKeys(Keys.ENTER);
        return this;
    }
    // метод заполнения срока аренды
    public CreateOrder selectPeriod () {

        return this;
    }
    //для выбора периода аренды
    public CreateOrder selectOnePeriod() {
        webDriver.findElement(periodField).click();
        webDriver.findElement(periodOneDayOption).click();

        return this;
    }
    //для выбора периода аренды
    public CreateOrder selectPeriodFourDaysOption() {
        webDriver.findElement(periodField).click();
        webDriver.findElement(periodFourDaysOption).click();

        return this;
    }
    //для выбора черного цвета
    public CreateOrder selectBlackColorCheckbox() {
        webDriver.findElement(blackColorCheckbox).click();
        return this;
    }

    //для выбора черного цвета
    public CreateOrder selectGreyColorCheckbox() {
        webDriver.findElement(greyColorCheckbox).click();
        return this;
    }
    // метод заполнения комментария
    public CreateOrder enterCommentField (String comment) {
        webDriver.findElement(commentField).sendKeys(comment);
        return this;

    }
    //для нажатия Заказать
    public CreateOrder selectOrderButton() {
        webDriver.findElement(orderButton).click();
        return this;
    }
    //метод нажатия кнопки подтверждения
    public CreateOrder selectConfirmButton() {
        webDriver.findElement(confirmButton).click();
        return this;
    }
    //метод проверки сообщения о создании заказа

    public CreateOrder selectOrderSuccess() {
        webDriver.findElement(orderSuccess);
        return this;
    }



}

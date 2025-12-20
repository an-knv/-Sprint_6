package edu.praktikum.sprint6.pom;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CreateOrderPageScooter {
    private final WebDriver webDriver;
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
    private final By orderSuccess = By.xpath("//div[contains(text(), 'Заказ оформлен')]");


    public CreateOrderPageScooter(WebDriver webDriver) {
        this.webDriver = webDriver;
    }


    // метод заполнения имени
    public CreateOrderPageScooter enterNameField(String name) {
        webDriver.findElement(nameField).sendKeys(name);
        return this;

    }

    // метод заполнения фамилии
    public CreateOrderPageScooter enterLastNameField(String lastName) {
        webDriver.findElement(lastNameField).sendKeys(lastName);
        return this;

    }

    // метод заполнения адреса
    public CreateOrderPageScooter enterAddress(String address) {
        webDriver.findElement(addressField).sendKeys(address);
        return this;
    }

    // метод заполнения станции метро
    public CreateOrderPageScooter selectMetroStation() {
        webDriver.findElement(metroField).sendKeys(Keys.ARROW_DOWN);
        webDriver.findElement(metroField).sendKeys(Keys.ENTER);
        return this;
    }
    // метод заполнения адреса

    public CreateOrderPageScooter enterPhone(String phone) {
        webDriver.findElement(phoneField).sendKeys(phone);
        return this;
    }

    public CreateOrderPageScooter clickNext() {
        WebElement next = webDriver.findElement(nextButton);
        ((JavascriptExecutor) webDriver).executeScript("arguments[0].scrollIntoView();", next);
        next.click();
        return this;
    }

    // метод заполнения даты
    public CreateOrderPageScooter selectDateField(String date) {
        webDriver.findElement(dateField).sendKeys(date);
        webDriver.findElement(dateField).sendKeys(Keys.ENTER);
        return this;
    }

    // метод заполнения срока аренды
    public CreateOrderPageScooter selectPeriod() {

        return this;
    }

    //для выбора периода аренды
    public CreateOrderPageScooter selectOnePeriod() {
        webDriver.findElement(periodField).click();
        webDriver.findElement(periodOneDayOption).click();

        return this;
    }

    //для выбора периода аренды
    public CreateOrderPageScooter selectPeriodFourDaysOption() {
        webDriver.findElement(periodField).click();
        webDriver.findElement(periodFourDaysOption).click();

        return this;
    }

    //для выбора черного цвета
    public CreateOrderPageScooter selectBlackColorCheckbox() {
        webDriver.findElement(blackColorCheckbox).click();
        return this;
    }

    //для выбора черного цвета
    public CreateOrderPageScooter selectGreyColorCheckbox() {
        webDriver.findElement(greyColorCheckbox).click();
        return this;
    }

    // метод заполнения комментария
    public CreateOrderPageScooter enterCommentField(String comment) {
        webDriver.findElement(commentField).sendKeys(comment);
        return this;

    }

    //для нажатия Заказать
    public CreateOrderPageScooter selectOrderButton() {
        webDriver.findElement(orderButton).click();
        return this;
    }

    //метод нажатия кнопки подтверждения
    public CreateOrderPageScooter selectConfirmButton() {
        webDriver.findElement(confirmButton).click();
        return this;
    }

    // метод получения сообщения об успешном оформлении заказа
    public Boolean isOrderSuccess() {
        try {
         webDriver.findElement(orderSuccess);
        return true;
        } catch (Exception exception) {
            return false; // Элемент не найден - неудача
        }
    }

}


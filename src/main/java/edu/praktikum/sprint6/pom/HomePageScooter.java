package edu.praktikum.sprint6.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
//Класс главной страницы
public class HomePageScooter {

        private final WebDriver webDriver;
        private final String url = "https://qa-scooter.praktikum-services.ru/";

    // Локатор кнопки куки
    private final By cookieButton = By.id("rcc-confirm-button");

    // Локатор для верхней кнопки Заказать
    private final By orderButtonHeader = By.xpath("//div[contains(@class, 'Header')]//button[text()='Заказать']");
    // Нижняя кнопка
    private final By orderButtonFooter = By.xpath("//div[contains(@class, 'Home_FinishButton')]/button");
        public HomePageScooter(WebDriver webDriver) {
        this.webDriver = webDriver;
    }

        public HomePageScooter open() {
            webDriver.get(url);
            return this;
        }

        //Метод для принятия кук
    public HomePageScooter clickConfirm() {
        webDriver.findElement(cookieButton).click();
        return this;
    }
    //Метод для нажатия верхней кнопки Заказать
    public HomePageScooter clickOrderButtonHeader() {
        webDriver.findElement(orderButtonHeader).click();
        return this;
    }
    //Метод для нажатия верхней кнопки Заказать
    public HomePageScooter clickOrderButtonFooter() {
        webDriver.findElement(orderButtonFooter).click();
        return this;
    }




        //Метод для нажатия вопроса
        public void clickQuestion(int questionId) {
            String questionLocator = String.format("accordion__heading-%d", questionId);
            WebElement question = webDriver.findElement(By.id(questionLocator));
            ((JavascriptExecutor)webDriver).executeScript("arguments[0].scrollIntoView();", question);
            question.click();
        }
        // метод получения ответа
        public String getAnswerText(int questionId) {
            String answerLocator = String.format("accordion__panel-%d", questionId);
            WebElement answerElement = new WebDriverWait(webDriver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.visibilityOfElementLocated(By.id(answerLocator)));
            return answerElement.getText();
        }



}

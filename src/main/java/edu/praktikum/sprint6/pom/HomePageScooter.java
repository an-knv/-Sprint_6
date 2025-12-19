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
        // Локатор для вопроса
        //private final By question = By.className("accordion__button");
        // Локатор для ответа
        //private final By answer = By.className("accordion__panel");
        // Локатор для верхней кнопки Заказать
        //private final By orderButtonHeader = By.xpath("//div[contains(@class, 'Header')]//button[text()='Заказать']");

        public HomePageScooter(WebDriver webDriver) {
        this.webDriver = webDriver;
    }

        public HomePageScooter open() {
            webDriver.get(url);
            return this;
        }
        public String getUrl() {
        return url;
    }



        //Метод для нажатия вопроса
        public void clickQuestion(int questionId) {
            WebElement question = webDriver.findElement(By.id("accordion__heading-" + questionId));
            ((JavascriptExecutor)webDriver).executeScript("arguments[0].scrollIntoView();", question);
            question.click();
        }
        // метод получения ответа
        public String getAnswerText(int questionId) {
            WebElement answerElement = new WebDriverWait(webDriver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.visibilityOfElementLocated(
                            By.id("accordion__panel-" + questionId)
                    ));
            return answerElement.getText();
        }



}

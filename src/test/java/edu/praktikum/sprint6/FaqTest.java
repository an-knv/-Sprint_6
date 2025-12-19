package edu.praktikum.sprint6;

import edu.praktikum.sprint6.pom.HomePageScooter;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;



import java.util.stream.Stream;

import static java.time.Duration.ofSeconds;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FaqTest {
    private WebDriver webDriver;
    // Данные для проверки
    public static Stream<Arguments> FAQTestData() {
        return Stream.of(
                Arguments.of(0, "Сутки — 400 рублей. Оплата курьеру — наличными или картой."),
                Arguments.of(1, "Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим."),
                Arguments.of(2, "Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30."),
                Arguments.of(3, "Только начиная с завтрашнего дня. Но скоро станем расторопнее."),
                Arguments.of(4, "Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010."),
                Arguments.of(5, "Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится."),
                Arguments.of(6, "Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои."),
                Arguments.of(7, "Да, обязательно. Всем самокатов! И Москве, и Московской области.")
        );
    }

    @BeforeEach
    public void setUp() {

        webDriver = new ChromeDriver();
        webDriver.manage().timeouts().implicitlyWait(ofSeconds(3));
    }

    @ParameterizedTest
    @MethodSource("FAQTestData")
    public void TestAccordion(int questionId, String expectedAnswer) {


        // Создали объект класса главной страницы
        HomePageScooter objHomeFAQ = new HomePageScooter(webDriver);


        objHomeFAQ.open() // Открываем УРЛ
                  .clickQuestion(questionId);// Кликаем на вопрос


        // Получаем и проверяем текст ответа
        String actualAnswer = objHomeFAQ.getAnswerText(questionId);
        assertEquals(expectedAnswer, actualAnswer);
    }


    @AfterEach
    public void teardown() {
        // Закрой браузер с проверкой на null

        webDriver.quit();

    }
}
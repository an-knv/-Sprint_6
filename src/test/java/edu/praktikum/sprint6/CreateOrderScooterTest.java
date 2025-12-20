package edu.praktikum.sprint6;

import edu.praktikum.sprint6.extensions.BrowserExtension;
import edu.praktikum.sprint6.pom.CreateOrderPageScooter;
import edu.praktikum.sprint6.pom.HomePageScooter;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;


import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;


public class CreateOrderScooterTest {

    @RegisterExtension
    public BrowserExtension browserExtension = new BrowserExtension();

    // Данные для теста
    private static Stream<Arguments> orderTestData() {
        return Stream.of(
                Arguments.of(
                        "Иван",
                        "Иванов",
                        "Москва Митинская 52",
                        "+79030000001",
                        "31.12.2025",
                        "Предварительно позвонить"
                ),
                Arguments.of(
                        "Анна",
                        "Сидорова",
                        "Москва Красная площадь",
                        "+79008007000",
                        "01.01.2026",
                        "Оставить у двери"
                )
        );
    }
    //проверка верней кнопки
    @ParameterizedTest
    @MethodSource("orderTestData")
    public void createOrderHeader(String name,
                            String lastName,
                            String Address,
                            String phone,
                            String date,
                            String comment) {
        HomePageScooter objHomePage = new HomePageScooter(browserExtension.getWebDriver());
        objHomePage.open()
                .clickConfirm()
                .clickOrderButtonHeader();

        CreateOrderPageScooter objOrderPage = new CreateOrderPageScooter(browserExtension.getWebDriver());
        objOrderPage.enterNameField(name)
                .enterLastNameField(lastName)
                .enterAddress(Address)
                .selectMetroStation()
                .enterPhone(phone)
                .clickNext()
                .selectDateField(date)
                .selectPeriod()
                .selectOnePeriod()
                .selectBlackColorCheckbox()
                .enterCommentField(comment)
                .selectOrderButton()
                .isOrderSuccess()
        ;
        Assertions.assertTrue(objOrderPage.isOrderSuccess());

    }
    //проверка нижней кнопки
    @ParameterizedTest
    @MethodSource("orderTestData")
    public void createOrderFooter(String name,
                            String lastName,
                            String Address,
                            String phone,
                            String date,
                            String comment) {

        HomePageScooter homePage = new HomePageScooter(browserExtension.getWebDriver());
        homePage.open()
                .clickConfirm()
                .clickOrderButtonFooter();
        CreateOrderPageScooter objOrderPage = new CreateOrderPageScooter(browserExtension.getWebDriver());
        objOrderPage.enterNameField(name)
                .enterLastNameField(lastName)
                .enterAddress(Address)
                .selectMetroStation()
                .enterPhone(phone)
                .clickNext()
                .selectDateField(date)
                .selectPeriod()
                .selectPeriodFourDaysOption()
                .selectGreyColorCheckbox()
                .enterCommentField(comment)
                .selectOrderButton()
                .selectConfirmButton()
                .isOrderSuccess()
        ;
        assertTrue(objOrderPage.isOrderSuccess());
    }
}

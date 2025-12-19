package edu.praktikum.sprint6;

import edu.praktikum.sprint6.extensions.BrowserExtension;
import edu.praktikum.sprint6.pom.CreateOrder;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class CreateOrderScooterTest {
    private static final Logger log = LoggerFactory.getLogger(CreateOrderScooterTest.class);
    @RegisterExtension
    public BrowserExtension browserExtension = new BrowserExtension();

    // Данные для теста
    private static Stream<Arguments> orderTestData() {
        return Stream.of(
                Arguments.of(
                        "Иван",
                        "Иванов",
                        "Москва Митинская 52",
                        "Черкизовская",
                        "+79030000001",
                        "31.12.2025",
                        "Предварительно позвонить"
                ),
                Arguments.of(
                        "Анна",
                        "Сидорова",
                        "Москва Красная площадь",
                        "Комсомольская",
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
                            String metroField,
                            String phone,
                            String date,
                            String comment) {

        CreateOrder objOrderPage = new CreateOrder(browserExtension.getWebDriver());
        objOrderPage.open()
                .clickConfirm()
                .clickOrderButtonHeader()
                .enterNameField(name)
                .enterLastNameField(lastName)
                .enterAddress(Address)
                .selectMetroStation(metroField)
                .enterPhone(phone)
                .clickNext()
                .selectDateField(date)
                .selectPeriod()
                .selectOnePeriod()
                .selectBlackColorCheckbox()
                .enterCommentField(comment)
                .selectOrderButton()
                .selectConfirmButton()
                .selectOrderSuccess()
        ;

    }
    //проверка нижней кнопки
    @ParameterizedTest
    @MethodSource("orderTestData")
    public void createOrderFooter(String name,
                            String lastName,
                            String Address,
                            String metroField,
                            String phone,
                            String date,
                            String comment) {

        CreateOrder objOrderPage = new CreateOrder(browserExtension.getWebDriver());
        objOrderPage.open()
                .clickConfirm()
                .clickOrderButtonFooter()
                .enterNameField(name)
                .enterLastNameField(lastName)
                .enterAddress(Address)
                .selectMetroStation(metroField)
                .enterPhone(phone)
                .clickNext()
                .selectDateField(date)
                .selectPeriod()
                .selectPeriodFourDaysOption()
                .selectGreyColorCheckbox()
                .enterCommentField(comment)
                .selectOrderButton()
                .selectConfirmButton()
                .selectOrderSuccess()
        ;

    }
}

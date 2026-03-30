package ru.netology.javaqa.hw30032026.services;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class RestServiceTest {

    @Test
    public void monthServiceTestFirst() {
        RestService service = new RestService();

        int income = 10000;
        int expences = 3000;
        int treshold = 20000;
        int expected = 3;

        int actual = service.calculate(income, expences, treshold);

        // производим проверку (сравниваем ожидаемый и фактический):
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void monthServiceTestSecond() {
        RestService service = new RestService();

        int income = 100000;
        int expences = 60000;
        int treshold = 150000;
        int expected = 2;

        int actual = service.calculate(income, expences, treshold);

        // производим проверку (сравниваем ожидаемый и фактический):
        Assertions.assertEquals(expected, actual);
    }
}

package ru.netology.javaqa.hw30032026.services;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;

public class RestServiceTest {

    @ParameterizedTest
//    @CsvSource({
//            "3, 20000, 3000, 10000",
//            "2, 150000, 60000, 100000"
//})
    @CsvFileSource(files ="src/test/resources/rest.csv")
    public void monthServiceTestFirst(int expected, int treshold, int expences,int income) {
        RestService service = new RestService();

        //int income = 10000;
        //int expences = 3000;
        //int treshold = 20000;
        //int expected = 3;

        int actual = service.calculate(income, expences, treshold);

        // производим проверку (сравниваем ожидаемый и фактический):
        Assertions.assertEquals(expected, actual);
    }
    }

//    @Test
//    public void monthServiceTestSecond() {
//        RestService service = new RestService();
//
//        int income = 100000;
//        int expences = 60000;
//        int treshold = 150000;
//        int expected = 2;
//
//        int actual = service.calculate(income, expences, treshold);
//
//        // производим проверку (сравниваем ожидаемый и фактический):
//        Assertions.assertEquals(expected, actual);
//    }
//}

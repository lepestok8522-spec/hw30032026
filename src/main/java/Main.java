import ru.netology.javaqa.hw30032026.services.RestService;

public class Main {
    public static void main(String[] args) {

        RestService service = new RestService();

        int income = 100000;
        int expences = 60000;
        int treshold = 150000;

        int result = service.calculate(income, expences, treshold);
        System.out.println(result);
    }
}

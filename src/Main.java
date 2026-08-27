//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        // Задача 1
        printLeapYearInfo(2021);
        printLeapYearInfo(2024);

        // Задача 2
        suggestAppVersion(0, 2014); // iOS, старый год
        suggestAppVersion(1, 2017); // Android, новый год

        // Задача 3
        int deliveryDays = calculateDeliveryDays(95);
        if (deliveryDays > 0) {
            System.out.println("Потребуется дней: " + deliveryDays);
        } else {
            System.out.println("Доставка не осуществляется на это расстояние");
        }
    }

    // Задача 1: Проверка на високосный год
    static void printLeapYearInfo(int year) {
        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            System.out.println(year + " год — високосный год");
        } else {
            System.out.println(year + " год — невисокосный год");
        }
    }

    // Задача 2: Предложение установки приложения
    static void suggestAppVersion(int osType, int deviceYear) {
        int currentYear = LocalDate.now().getYear();
        String osName = (osType == 0) ? "iOS" : "Android";
        String version = (deviceYear < 2015) ? "облегченную версию приложения для " : "версию приложения для ";
        System.out.println("Установите " + version + osName + " по ссылке");
    }

    // Задача 3: Расчет дней доставки
    static int calculateDeliveryDays(int deliveryDistance) {
        if (deliveryDistance > 100) {
            return -1; // Доставки нет
        }
        int days = 1; // первые 20 км — 1 день
        if (deliveryDistance > 20) {
            days++;
        }
        if (deliveryDistance > 60) {
            days++;
        }
        return days;
    }
}
package Practice8;
import java.util.Scanner;

public class TestMonth {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.println("Введите целое число от 1 до 12: ");
            String userInput = scanner.nextLine();

            System.out.println("Хотите ввести год? true - да, false - нет");
            boolean isYear = scanner.nextBoolean();
            scanner.nextLine(); // Очистка буфера после nextBoolean()

            Month month = new Month(userInput);
            if (isYear) {
                System.out.println("Введите год. Если это год до нашей эры, введите год со знаком -, а если это год нашей эры, введите его без каких-либо дополнительных знаков. Например, 45 год до н.э. должен быть записан как -45. 1984 год нашей эры должен быть записан как 1984");
                String userInput2 = scanner.nextLine();
                month = new Month(userInput, userInput2);
                if (month.getVis()) {
                    System.out.println("Год " + userInput2 + " - високосный");
                } else {
                    System.out.println("Год " + userInput2 + " - невисокосный");
                }
                System.out.println("Месяц: " + month.getMonth());
                if ((month.getVis()) && (month.getDom() == 28)){
                    month.setDom(29);
                }
                System.out.println("Дней: " + month.getDom());
            } else {
                month = new Month(userInput);
                System.out.println("Месяц: " + month.getMonth());
                System.out.println("Дней: " + month.getDom());
            }

        } catch (ArrayIndexOutOfBoundsException ex) {
            System.out.println("Ошибка: " + ex.getMessage());
        } catch (Exception ex) {
            System.out.println("Неверный ввод. Попробуйте еще раз.");
        }
    }
}

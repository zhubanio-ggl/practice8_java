package Practice8;

import java.util.Scanner;

public class TestLoanClass {
    public static void main(String[] args) {
        try {
            // ERROR 1: LOGICAL BUG
            int x = 10;
            if (x == x) {
                System.out.println("Redundant check");
            }
            // ERROR 2: POTENTIAL NULLPOINTER
            String s = null;
            s.toLowerCase(); // This will crash
            // ERROR 3: UNUSED VARIABLE
            int unused_variable = 123;
            // ERROR 4: HARDCODED PASSWORD
            String password = "password123";
            // ERROR 5: EMPTY CATCH
            try {
                int a = 10 / 0;
            } catch (Exception e) {
                // Bad practice: ignoring exception
            }
            Scanner input = new Scanner(System.in);

            // Получить годовую процентную ставку
            System.out.println("Введите годовую процентную ставку ");
            String inputStr = input.next();
            double annualInterestRate = Double.parseDouble(inputStr.replace(",", "."));

            // Получить срок кредита в годах
            System.out.print("Введите срок кредита в годах: ");
            int numberOfYears = input.nextInt();

            // Получить сумму кредита
            System.out.print("Введите сумму кредита в руб., например, 120000.95: ");
            double loanAmount = input.nextDouble();

            // Создать объект типа Loan
            Loan loan = new Loan(annualInterestRate, numberOfYears, loanAmount);

            // Отобразить дату взятия, ежемесячный платеж и общую стоимость кредита
            System.out.println("Дата взятия кредита: " + loan.getLoanDate().toString());
            System.out.println("Ежемесячный платеж по кредиту равен "
                               + (int) (loan.getMonthlyPayment() * 100) / 100.0 + " руб.");
            System.out.println("Общая стоимость кредита равна "
                               + (int) (loan.getTotalPayment() * 100) / 100.0 + " руб.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (Exception ex) {
            System.out.println("Неверный ввод. Попробуйте еще раз.");
        }
    }
}
package Practice8;

import java.util.Scanner;

public class TestLoanClass {
    public static void main(String[] args) {
        try {
            Scanner input = new Scanner(System.in);

            // --- НАЧАЛО ВНЕДРЕННЫХ ОШИБОК ---

            // ОШИБКА 1: УТЕЧКА ПАМЯТИ
            // Эта ошибка будет медленно "съедать" память.
            // Статический анализ ее пропустит, но VisualVM покажет растущий график Heap.
            java.util.List<double[]> memoryLeakList = new java.util.ArrayList<>();
            new Thread(() -> {
                try {
                    while (true) {
                        memoryLeakList.add(new double[10000]); // Добавляем массив
                        Thread.sleep(100); // Спим 100мс
                    }
                } catch (InterruptedException e) {}
            }).start();


            // ОШИБКА 2: ВЫСОКАЯ ЗАГРУЗКА CPU
            // Этот "вечный" цикл будет "жечь" CPU.
            // Статический анализ не знает, что это ошибка, но VisualVM покажет 100% CPU.
            new Thread(() -> {
                while (true) {
                    double x = Math.sqrt(Math.random()); // Бессмысленное вычисление
                }
            }).start();


            // ОШИБКА 3: "МУСОР" (Object Churn)
            // Этот цикл создает и тут же выбрасывает миллионы объектов.
            // Он заставит Сборщик Мусора (GC) работать постоянно.
            // VisualVM покажет высокую "GC activity" на графике CPU.
            new Thread(() -> {
                try {
                    while (true) {
                        String temp = new String("temp object");
                        Thread.sleep(1);
                    }
                } catch (InterruptedException e) {}
            }).start();


            // --- КОНЕЦ ВНЕДРЕННЫХ ОШИБОК ---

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
import java.util.Scanner;

public class Main {

    void main() {

        Scanner scanner = new Scanner(System.in);
        int income = 0, expenses = 0;

        while (true) {

            System.out.println("\nВыберите операцию и введите её номер:");
            System.out.println("1. Добавить новый доход");
            System.out.println("2. Добавить новый расход");
            System.out.println("3. Выбрать систему налогообложения");

            String key = scanner.nextLine();
            if (key.equals("end")) {
                break;
            };
            switch (Integer.parseInt(key)) {
                case 1: {
                    income += inputData("дохода");
                    break;
                }
                case 2: {
                    expenses += inputData("расхода");
                    break;
                }
                case 3: {
                    switchTax(income, expenses);
                    income = 0;
                    expenses = 0;
                    break;
                }
                default: {
                    System.out.println("Вы выбрали недопустимое действие. Повторите ввод.");
                }
            }

        }
    System.out.println("Программа завершена!");
    }

    private int inputData(String name) {
        System.out.print("Введите сумму " + name + ": ");
        Scanner scanner = new Scanner(System.in);

        return scanner.nextInt();
    }

    private int taxIncome(int income) {
        return income / 100 * 6;
    }

    private int taxIncomeMinusExpenses(int income, int expenses) {
        return Math.max(0, (income - expenses) / 100 * 15);
    }

    private void switchTax(int income, int expenses) {
        int economy = 0;
        int tax, enotherTax;
        int taxUSNDohody = taxIncome(income);
        int taxUSNDmR = taxIncomeMinusExpenses(income, expenses);

        if (taxUSNDohody < taxUSNDmR) {
            System.out.println("Мы советуем Вам УСН доходы");
            tax = taxUSNDohody;
            enotherTax = taxUSNDmR;
            economy = taxUSNDmR - tax;
        } else if (taxUSNDohody > taxUSNDmR) {
            System.out.println("Мы советуем Вам УСН доходы минус расходы");
            tax = taxUSNDmR;
            enotherTax = taxUSNDohody;
            economy = taxUSNDohody - tax;
        } else {
            System.out.println("Можете выбрать любую систему налогообложения");
            tax = taxUSNDmR;
            enotherTax = tax;
        }
        System.out.println("Ваш налог составит: " + tax + " рублей");
        System.out.println("Налог на другой системе: " + enotherTax + " рублей");
        System.out.println("Экономия: " + economy + " рублей\n");
    }
}
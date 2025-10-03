public class Main {
    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount("Светлана");
        BankAccount acc2 = new BankAccount("Розалия");

        System.out.println("=== БАНКОВСКИЕ СЧЕТА ===");
        System.out.println("Сгенерированные номера счетов:");
        System.out.println("Светлана: " + acc1.getNumber());
        System.out.println("Розалия:  " + acc2.getNumber());

        System.out.println("\n--- НАЧАЛЬНОЕ СОСТОЯНИЕ ---");
        System.out.println(acc1);
        System.out.println(acc2);

        System.out.println("\n--- ВЫПОЛНЕНИЕ ОПЕРАЦИЙ ---");

        // Пополнение счета
        boolean depositResult = acc1.deposit(1000);
        System.out.println("Операция: Пополнение счета");
        System.out.println("Счет: " + acc1.getNumber() + " (Светлана)");
        System.out.println("Сумма: 1000 руб.");
        System.out.println("Статус: " + (depositResult ? "УСПЕШНО" : "ОТКЛОНЕНО"));
        if (depositResult) {
            System.out.println("Текущий баланс: " + acc1.getBalance() + " руб.");
        }

        // Снятие средств
        boolean withdrawResult1 = acc1.withdraw(500);
        System.out.println("\nОперация: Снятие наличных");
        System.out.println("Счет: " + acc1.getNumber() + " (Светлана)");
        System.out.println("Сумма: 500 руб.");
        System.out.println("Статус: " + (withdrawResult1 ? "УСПЕШНО" : "ОТКЛОНЕНО"));
        if (withdrawResult1) {
            System.out.println("Текущий баланс: " + acc1.getBalance() + " руб.");
        }

        // Перевод между счетами
        boolean transferResult = acc1.transfer(acc2, 300);
        System.out.println("\nОперация: Перевод между счетами");
        System.out.println("Отправитель: " + acc1.getNumber() + " (Светлана)");
        System.out.println("Получатель: " + acc2.getNumber() + " (Розалия)");
        System.out.println("Сумма: 300 руб.");
        System.out.println("Статус: " + (transferResult ? "УСПЕШНО" : "ОТКЛОНЕНО"));
        if (transferResult) {
            System.out.println("Баланс Светланы: " + acc1.getBalance() + " руб.");
            System.out.println("Баланс Розалии: " + acc2.getBalance() + " руб.");
        }

        // Попытка снятия при недостатке средств
        boolean withdrawResult2 = acc1.withdraw(500);
        System.out.println("\nОперация: Снятие наличных");
        System.out.println("Счет: " + acc1.getNumber() + " (Светлана)");
        System.out.println("Сумма: 500 руб.");
        System.out.println("Статус: " + (withdrawResult2 ? "УСПЕШНО" : "ОТКЛОНЕНО"));
        if (!withdrawResult2) {
            System.out.println("Причина: недостаточно средств");
            System.out.println("Доступно: " + acc1.getBalance() + " руб.");
        }

        System.out.println("\n--- ИТОГОВОЕ СОСТОЯНИЕ ---");
        System.out.println(acc1);
        System.out.println(acc2);

        System.out.println("\n--- ПРОВЕРКА СРАВНЕНИЯ ОБЪЕКТОВ ---");
        BankAccount acc3 = new BankAccount("Светлана");
        BankAccount acc4 = new BankAccount("Светлана");

        System.out.println("Номера счетов для сравнения:");
        System.out.println("acc3: " + acc3.getNumber());
        System.out.println("acc4: " + acc4.getNumber());

        System.out.println("\nРезультаты сравнения:");
        System.out.println("acc1.equals(acc1): " + acc1.equals(acc1));
        System.out.println("acc1.equals(acc3): " + acc1.equals(acc3));
        System.out.println("acc3.equals(acc4): " + acc3.equals(acc4));

        System.out.println("\nХеш-коды:");
        System.out.println("acc3: " + acc3.hashCode());
        System.out.println("acc4: " + acc4.hashCode());
    }
}
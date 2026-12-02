void main() {
    FinancialOperation operation = new FinancialOperation(
            "A-001",
            100.00
    );

    System.out.println("=== FinancialOperation ===");
    System.out.println(operation.getInfo());
    System.out.println("Сумма корректная: " + operation.hasValidAmount());

    operation.markCompleted();
    System.out.println("После завершения: " + operation.getInfo());

    Transaction transaction = new Transaction(
            "B-001",
            250.00,
            "Карта",
            "RUB",
            "Оплата заказа"
    );

    System.out.println("\n=== Transaction ===");
    System.out.println(transaction.getInfo());
    System.out.println("Завершена: " + transaction.isCompleted());
    System.out.println("Описание содержит «заказ»: "
            + transaction.hasDescriptionKeyword("заказ"));
    System.out.println("Оплачена картой: "
            + transaction.usesPaymentMethod("карта"));

    transaction.markCompleted();
    System.out.println("После завершения: " + transaction.getInfo());
    System.out.println("Завершена: " + transaction.isCompleted());

        // 3. Проверяем BankTransfer
    BankTransfer transfer = new BankTransfer(
            "C-001",
            250.00,
            "Карта",
            "RUB",
            "Перевод за заказ",
            "40817810000000000001",
            "40817810000000000002",
            10.00
    );

    System.out.println("\n=== BankTransfer ===");
    System.out.println(transfer.getInfo());
    System.out.println("Сумма списания с комиссией: "
            + transfer.totalDebit());
    System.out.println("Перевод между одинаковыми счетами: "
            + transfer.isInternalTransfer());
    System.out.println("Сумма укладывается в лимит 260: "
            + transfer.isTotalDebitWithinLimit(260.00));

    FinancialOperation polymorphicOperation = transfer;
    System.out.println("\n=== Проверка полиморфизма ===");
    System.out.println(polymorphicOperation.getInfo());
}

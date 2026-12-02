public class BankTransfer extends Transaction {
    private String sourceAccount;
    private String destinationAccount;
    private double  fee;

    public BankTransfer(
            String id,
            double amount,
            String paymentMethod,
            String currency,
            String description,
            String sourceAccount,
            String destinationAccount,
            double fee
    ) {
        super(id, amount, paymentMethod, currency, description);
        setSourceAccount(sourceAccount);
        setDestinationAccount(destinationAccount);
        setFee(fee);
    }

    public double totalDebit() {
        return getAmount() + fee;
    }

    public boolean isInternalTransfer() {
        return sourceAccount.equals(destinationAccount);
    }

    public boolean isTotalDebitWithinLimit(double limit) {
    if (limit <= 0) {
        throw new IllegalArgumentException("Лимит не может быть null или отрицательным");
    }
    return totalDebit() <= limit;
    }

    public String getSourceAccount() {
        return sourceAccount;
    }

    public String getDestinationAccount() {
        return destinationAccount;
    }

    public double getFee() {
        return fee;
    }

    public void setSourceAccount(String sourceAccount) {
        if (sourceAccount == null || sourceAccount.isBlank()) {
            throw new IllegalArgumentException("Исходный счёт не должен быть пустым");
        }
        this.sourceAccount = sourceAccount;
    }

    public void setDestinationAccount(String destinationAccount) {
        if (destinationAccount == null || destinationAccount.isBlank()) {
            throw new IllegalArgumentException("Счёт получателя не должен быть пустым");
        }
        this.destinationAccount = destinationAccount;
    }

    public void setFee(double fee) {
        if (fee < 0) {
            throw new IllegalArgumentException("Комиссия не может быть отрицательной");
        }
        this.fee = fee;
    }

    @Override
    public String getInfo() {
        return super.getInfo()
            + ", счёт отправителя: " + getSourceAccount()
            + ", счёт получателя: " + getDestinationAccount()
            + ", комиссия: " + getFee();
    }
}

public class FinancialOperation {
    private String id;
    private Double amount;
    private String status;

    public FinancialOperation(String id, double amount) {
        setId(id);
        setAmount(amount);
        this.status = "PENDING";
    }

    public boolean hasValidAmount() {
        return amount > 0;
    }

    public void markCompleted() {
        if (!hasValidAmount()) {
            throw new IllegalStateException("Сумма должна быть положительной");
        }
        status = "COMPLETED";
    }

    public void markFailed() {
        status = "FAILED";
    }

    public String getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }

    public String getStatus() {
        return status;
    }

    public void setId(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("ID операции не должен быть пустым");
        }
        this.id = id;
    }

    public void setAmount(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма должна быть положительной");
        }
        this.amount = amount;
    }

    public String getInfo() {
        return "Операция №" + getId()
            + ", сумма: " + getAmount()
            + ", статус: " + getStatus();
    }
}

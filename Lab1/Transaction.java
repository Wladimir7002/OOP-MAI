public class Transaction extends FinancialOperation {
    private String paymentMethod;
    private String currency;
    private String description;

    public Transaction(
            String operationId,
            double amount,
            String paymentMethod,
            String currency,
            String description
    ) {
        super(operationId, amount);
        setPaymentMethod(paymentMethod);
        setCurrency(currency);
        setDescription(description);
    }

    public boolean isCompleted() {
        return "COMPLETED".equals(getStatus());
    }

    public boolean hasDescriptionKeyword(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return false;
        }
        return description.toLowerCase().contains(keyword.toLowerCase());
    }

    public boolean usesPaymentMethod(String method) {
    if (method == null || method.isBlank()) {
        return false;
    }
    return paymentMethod.equalsIgnoreCase(method.trim());
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public String getCurrency() {
        return currency;
    }

    public String getDescription() {
        return description;
    }

    public void setPaymentMethod(String paymentMethod) {
        if (paymentMethod == null || paymentMethod.isBlank()) {
            throw new IllegalArgumentException("Способ оплаты не должен быть пустым");
        }
        this.paymentMethod = paymentMethod;
    }

    public void setCurrency(String currency) {
        if (currency == null || currency.isBlank()) {
            throw new IllegalArgumentException("Валюта не должна быть пустой");
        }
        this.currency = currency;
    }

    public void setDescription(String description) {
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Описание не должно быть пустым");
        }
        this.description = description;
    }

    @Override
    public String getInfo() {
        return super.getInfo()
        + ", способ оплаты: " + getPaymentMethod()
        + ", валюта: " + getCurrency()
        + ", описание: " + getDescription();
    }
}

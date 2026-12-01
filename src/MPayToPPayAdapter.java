public class MPayToPPayAdapter implements PPay {

    private final MPay mpay;

    public MPayToPPayAdapter(MPay mpay) {
        if (mpay == null) {
            throw new IllegalArgumentException("Objeto MPay nao pode ser nulo.");
        }
        this.mpay = mpay;
    }

    @Override
    public String getCustCardNo() {
        return mpay.getCreditCardNo();
    }

    @Override
    public String getCardOwnerName() {
        return mpay.getCustomerName();
    }

    @Override
    public String getCardExpMonthDate() {
        String mes = mpay.getCardExpMonth() != null ? mpay.getCardExpMonth() : "";
        String ano = mpay.getCardExpYear() != null ? mpay.getCardExpYear() : "";
        if (mes.isEmpty() && ano.isEmpty()) {
            return "";
        }
        return mes + "/" + ano;
    }

    @Override
    public Integer getCVVNo() {
        return mpay.getCardCVVNo() != null ? mpay.getCardCVVNo().intValue() : null;
    }

    @Override
    public Double getTotalAmount() {
        return mpay.getAmount();
    }

    @Override
    public void setCustCardNo(String custCardNo) {
        mpay.setCreditCardNo(custCardNo);
    }

    @Override
    public void setCardOwnerName(String cardOwnerName) {
        mpay.setCustomerName(cardOwnerName);
    }

    @Override
    public void setCardExpMonthDate(String cardExpMonthDate) {
        if (cardExpMonthDate == null || cardExpMonthDate.isBlank()) {
            mpay.setCardExpMonth(null);
            mpay.setCardExpYear(null);
            return;
        }
        String[] partes = cardExpMonthDate.split("/", 2);
        mpay.setCardExpMonth(partes[0].trim());
        mpay.setCardExpYear(partes.length > 1 ? partes[1].trim() : "");
    }

    @Override
    public void setCVVNo(Integer cVVNo) {
        mpay.setCardCVVNo(cVVNo != null ? cVVNo.shortValue() : null);
    }

    @Override
    public void setTotalAmount(Double totalAmount) {
        mpay.setAmount(totalAmount);
    }
}

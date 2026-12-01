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
        throw new UnsupportedOperationException("Setter ainda nao implementado.");
    }

    @Override
    public void setCardOwnerName(String cardOwnerName) {
        throw new UnsupportedOperationException("Setter ainda nao implementado.");
    }

    @Override
    public void setCardExpMonthDate(String cardExpMonthDate) {
        throw new UnsupportedOperationException("Setter ainda nao implementado.");
    }

    @Override
    public void setCVVNo(Integer cVVNo) {
        throw new UnsupportedOperationException("Setter ainda nao implementado.");
    }

    @Override
    public void setTotalAmount(Double totalAmount) {
        throw new UnsupportedOperationException("Setter ainda nao implementado.");
    }
}

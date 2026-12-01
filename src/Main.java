public class Main {

    public static void main(String[] args) {
        MPay mpay = new MpayImpl();
        mpay.setCreditCardNo("4111222233334444");
        mpay.setCustomerName("Xavier Silva");
        mpay.setCardExpMonth("09");
        mpay.setCardExpYear("28");
        mpay.setCardCVVNo((short) 321);
        mpay.setAmount(199.90);

        PPay ppay = new MPayToPPayAdapter(mpay);

        System.out.println("=== Teste do Adapter (MPay -> PPay) ===");
        testPPay(ppay);
    }

    public static void testPPay(PPay pp) {
        System.out.println(pp.getCardOwnerName());
        System.out.println(pp.getCustCardNo());
        System.out.println(pp.getCardExpMonthDate());
        System.out.println(pp.getCVVNo());
        System.out.println(pp.getTotalAmount());
    }
}

package DESIGN_PATTERN.factory;

public class TestFactory {

    public static void main(String[] args) {
        PaymentFactory factory = new PaymentFactory();
        PayamentService ser= factory.getPaymentStatus("paytm");
        System.out.println(ser);
        ser.paymentStatus();
    }
}

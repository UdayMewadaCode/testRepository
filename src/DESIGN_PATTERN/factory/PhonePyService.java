package DESIGN_PATTERN.factory;

public class PhonePyService implements PayamentService{
    @Override
    public void paymentStatus() {
        System.out.println("Payment done by PhonePay_SERVICES");
    }
}

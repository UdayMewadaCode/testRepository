package DESIGN_PATTERN.factory;

public class PaytmService implements PayamentService{

    @Override
    public void paymentStatus() {
        System.out.println("payment done by PAYTM_SERVICE");
    }
}

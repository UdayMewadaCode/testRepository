package DESIGN_PATTERN.factory;

public class GpayServices implements PayamentService{
    @Override
    public void paymentStatus() {
        System.out.println("payment done BY G_PAY_SERVICES");
    }
}

package DESIGN_PATTERN.factory;

public class PaymentFactory {
    private PayamentService service=null;

    public PayamentService getPaymentStatus(String str){
        if(str.equalsIgnoreCase("phonepay")){
            service=new PhonePyService();
        }
        if(str.equalsIgnoreCase("paytm")){
            service=new PaytmService();
        }
        if(str.equalsIgnoreCase("gpay")){
            service=new GpayServices();
        }

        return service;
    }
}

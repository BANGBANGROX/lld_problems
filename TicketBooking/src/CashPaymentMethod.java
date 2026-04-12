public class CashPaymentMethod implements PaymentMethod {
    @Override
    public void pay(final long amount) {
        System.out.println("Executing payment");
    }
}

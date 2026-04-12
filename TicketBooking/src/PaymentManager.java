public class PaymentManager {
    public void executePayment(final Ticket ticket, final PaymentMethod paymentMethod) {
        paymentMethod.pay(ticket.getTotalPrice());
    }
}

public class CreditPaymentService {
    public int payment(int amount, int months, double percent) {
        double result = amount * (percent / 12 / 100) * Math.pow((1 + percent / 12 / 100), months) / (Math.pow((1 + percent / 12 / 100), months) - 1);
        return (int) result;
    }
}

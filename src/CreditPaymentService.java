public class CreditPaymentService {
    public int payment(int a, int b, double c) {
        double result = a * (c / 12 / 100) * Math.pow((1 + c / 12 / 100), b) / (Math.pow((1 + c / 12 / 100), b) - 1);
        return (int) result;
    }
}

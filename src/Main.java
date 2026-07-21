public class Main {
    public static void main(String[] args) {
        CreditPaymentService service = new CreditPaymentService();
        int amount;
        int months;
        double percent;

        System.out.println("Если сумма кредита 1 000 000 руб., срок кредита 12 месяцев, процентная ставка 9.99 % годовых, то ежемесячный платёж будет " + service.payment(1000000, 12, 9.99) + " руб.");

        System.out.println("Если сумма кредита 1 000 000 руб., срок кредита 24 месяцев, процентная ставка 9.99 % годовых, то ежемесячный платёж будет " + service.payment(1000000, 24, 9.99) + " руб.");

        System.out.println("Если сумма кредита 1 000 000 руб., срок кредита 36 месяцев, процентная ставка 9.99 % годовых, то ежемесячный платёж будет " + service.payment(1000000, 36, 9.99) + " руб.");
    }
}
public class Payment {

        void pay(double amount) {
            System.out.println("Processing payment of $" + amount);
        }
    }

    class CreditCardPayment extends Payment {
        @Override
        void pay(double amount) {
            System.out.println("Paid $" + amount + " using Credit Card.");
        }
    }

    class UpiPayment extends Payment {
        @Override
        void pay(double amount) {
            System.out.println("Paid $" + amount + " via UPI.");
        }
    }

    class Main {
        public static void main(String[] args) {
            Payment p1 = new CreditCardPayment();
            Payment p2 = new UpiPayment();

            p1.pay(500);
            p2.pay(250);
        }
    }



package org.example.designpattern.creational;

//Factory Design Pattern

enum PaymentType {
    PAYTM, GOOGLEPAY, PAYPAL
}

interface Payment {
    void pay();
}

class PaytmPayment implements Payment {
    public void pay() {
        System.out.println("Paying using Paytm");
    }
}

class GooglePayPayment implements Payment {
    public void pay() {
        System.out.println("Paying using Google Pay");
    }
}

class PaypalPayment implements Payment {
    public void pay() {
        System.out.println("Paying using Paypal");
    }
}

class PaymentFactory {
    public static Payment createPayment(PaymentType type) {

        switch (type) {
            case PAYTM:
                return new PaytmPayment();

            case GOOGLEPAY:
                return new GooglePayPayment();

            case PAYPAL:
                return new PaypalPayment();

            default:
                throw new IllegalArgumentException("Invalid payment type");
        }
    }
}

public class MakePayment {
    public static void main(String[] args) {

        Payment payment = PaymentFactory.createPayment(PaymentType.PAYTM);
        payment.pay();

        payment = PaymentFactory.createPayment(PaymentType.GOOGLEPAY);
        payment.pay();

        payment = PaymentFactory.createPayment(PaymentType.PAYPAL);
        payment.pay();
    }
}

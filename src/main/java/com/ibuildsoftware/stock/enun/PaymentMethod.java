package com.ibuildsoftware.stock.enun;

public enum PaymentMethod {

    BANK_DEPOSIT("Bank Deposit"),
    BANK_TRANSFER("Bank Transfer"),
    CASH("Cash"),
    CHECK("Check"),
    CREDIT_CARD("Credit Card"),
    DIGITAL_WALLET("Digital Wallet"),
    INVOICE("Invoiced"),
    MEAL_VOUCHER("Meal Voucher"),
    OTHER("Other"),
    PIX("PIX"),
    STORE_CREDIT("Store Credit"),
    TICKET_VOUCHER("Food Voucher"),
    VOUCHER("Gift Voucher"),
    DEBIT_CARD("Debit Card"),
    INSTALLMENT_CREDIT("Store Installment Credit");

    private final String descricao;

    PaymentMethod(String descricao) {
        this.descricao = descricao;
    }
}

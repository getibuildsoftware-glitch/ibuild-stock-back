package com.ibuildsoftware.stock.enun;

public enum OrderStatus {

    AWAITING_PAYMENT("Awaiting Payment"),
    AWAITING_SHIPMENT("Awaiting Shipment"),
    CANCELLED("Cancelled"),
    DELIVERED("Delivered"),
    IN_TRANSIT("In Transit"),
    INVOICED("Invoiced"),
    PACKED("Packed"),
    PAYMENT_APPROVED("Payment Approved"),
    PAYMENT_DECLINED("Payment Declined"),
    REFUNDED("Refunded"),
    RETURNED("Returned"),
    SHIPPED("Shipped"),
    PREPARING("Preparing");

    private final String descricao;

    OrderStatus(String descricao) {
        this.descricao = descricao;
    }
}

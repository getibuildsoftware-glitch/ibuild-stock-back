package com.ibuildsoftware.stock.enun;

public enum OrderType {

    BONUS("Bonus"),
    CUSTOMER_RETURN("Customer Return"),
    ESTIMATE("Estimate"),
    GIFT("Gift"),
    PURCHASE("Purchase"),
    PRODUCTION_ORDER("Production Order"),
    RETURN("Return"),
    SALES("Sale"),
    SHIPMENT("Shipment"),
    SUPPLIER_RETURN("Supplier Return"),
    CONSIGNMENT("Consignment"),
    TRANSFER("Transfer");

    private final String descricao;

    OrderType(String descricao) {
        this.descricao = descricao;
    }
}

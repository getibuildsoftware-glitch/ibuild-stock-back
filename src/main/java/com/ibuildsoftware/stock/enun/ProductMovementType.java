package com.ibuildsoftware.stock.enun;

public enum ProductMovementType {

    INVENTORY_ADJUSTMENT_IN("Inventory Adjustment In"),
    INVENTORY_ADJUSTMENT_OUT("Inventory Adjustment Out"),
    INVENTORY_COUNT_IN("Inventory Count In"),
    INVENTORY_COUNT_OUT("Inventory Count Out"),
    INTERNAL_CONSUMPTION_OUT("Internal Consumption Out"),
    LOSS_OUT("Loss Out"),
    PURCHASE_IN("Purchase In"),
    PRODUCTION_IN("Production In"),
    PROMOTIONAL_GIFT_OUT("Promotional Gift Out"),
    PURCHASE_RETURN_OUT("Supplier Return Out"),
    QUALITY_DAMAGE_OUT("Damaged Goods Out"),
    RESERVATION_RELEASE("Stock Reservation Release"),
    STOCK_BONUS_IN("Stock Bonus In"),
    STOCK_BONUS_OUT("Stock Bonus Out"),
    STOCK_RESERVATION("Stock Reservation"),
    THEFT_OUT("Theft Out"),
    TRANSFER_IN("Transfer In"),
    TRANSFER_OUT("Transfer Out"),
    CUSTOMER_RETURN_IN("Customer Return In"),
    SALE_OUT("Sale Out");

    private final String descricao;

    ProductMovementType(String descricao) {
        this.descricao = descricao;
    }
}

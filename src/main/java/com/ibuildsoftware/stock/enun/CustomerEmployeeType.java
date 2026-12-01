package com.ibuildsoftware.stock.enun;

import lombok.Getter;

@Getter
public enum CustomerEmployeeType {

    CUSTOMER("Customer"),
    EMPLOYEE("Employee"),
    SERVICE_PROVIDER("Service Provider");

    private final String description;

    CustomerEmployeeType(String description) {
        this.description = description;
    }

}

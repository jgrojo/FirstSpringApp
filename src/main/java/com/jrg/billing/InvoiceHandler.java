package com.jrg.billing;

import lombok.ToString;
import lombok.Data;

enum CURRENCY {PESOS, USD, YEN}

@Data
public class InvoiceHandler {
    private String invoiceId;
    private String invoiceStatus;
    private String country;
}

package com.barcodesinc.barcodes.model;

import java.io.Serializable;

/**
 * Created by noelnv on 10/1/17.
 */

public class TransactionRecord implements Serializable{
    private String transactionType;
    private String pn;
    private int qty;
    private String sn;
    private String deviceId;

    public TransactionRecord(String transactionType, String pn, int qty, String sn, String deviceId) {
        this.transactionType = transactionType;
        this.pn = pn;
        this.qty = qty;
        this.sn = sn;
        this.deviceId = deviceId;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public String getPn() {
        return pn;
    }

    public int getQty() {
        return qty;
    }

    public String getSn() {
        return sn;
    }

    public String getDeviceId() {
        return deviceId;
    }
}

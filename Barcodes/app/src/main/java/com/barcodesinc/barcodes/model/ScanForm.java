package com.barcodesinc.barcodes.model;

import android.support.annotation.NonNull;

/**
 * Created by noelnv on 10/1/17.
 */

public class ScanForm {

    private String pn;
    private String qty;
    private String sn;
    private TransactionType transactionType;
    private String deviceId;

    public ScanForm(@NonNull String pn, @NonNull String qty, @NonNull String sn, @NonNull TransactionType transactionType, String deviceId) {
        this.pn = pn.toUpperCase();
        this.qty = qty.toUpperCase();
        this.sn = sn.toUpperCase();
        this.transactionType = transactionType;
        this.deviceId = deviceId;
    }

    public String validate(){
        StringBuilder b = new StringBuilder();
        if(!pn.startsWith("P") || pn.length() < 6){
            b.append("PN is invalid.\n");
        }

        if(!qty.startsWith("Q") || qty.length() < 2){
            b.append("QTY is invalid.\n");
        }

        if(!sn.startsWith("DB") || sn.length() < 3){
            b.append("SN is invalid.\n");
        }

        if(transactionType == null){
            b.append("Transaction Type is null.\n");
        }

        if(deviceId == null){
            b.append("Device Id is null.");
        }

        String msg = b.toString();

        if(msg.isEmpty()){
            return null;
        }else{
            return msg;
        }
    }

    public String getConvertedPn() {
        return pn.substring(1, 6) + "GB";
    }

    public int getConvertedQty() {
        return Integer.valueOf(qty.substring(1));
    }

    public String getSn() {
        return sn;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public int getTransactionTypeStringId() {
        return transactionType.getValueResId();
    }
}

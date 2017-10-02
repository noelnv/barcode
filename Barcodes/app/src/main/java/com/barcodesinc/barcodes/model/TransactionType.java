package com.barcodesinc.barcodes.model;

import com.barcodesinc.barcodes.R;

/**
 * Created by noelnv on 10/1/17.
 */

public enum TransactionType {

    SHIPPING(0, R.string.transaction_type_shipping, R.string.shipping),
    RECEIVING(1, R.string.transaction_type_receiving, R.string.receiving);

    private int id;
    private int valueResId;
    private int displayValueResId;

    TransactionType(int id, int stringId, int displayValueResId) {
        this.id = id;
        this.valueResId = stringId;
        this.displayValueResId = displayValueResId;
    }

    public int getValueResId() {
        return valueResId;
    }

    public int getId() {
        return id;
    }

    public int getDisplayValueResId() {
        return displayValueResId;
    }

    public static TransactionType forId(int id){
        if(id == 0){
            return SHIPPING;
        }else{
            return RECEIVING;
        }
    }

}

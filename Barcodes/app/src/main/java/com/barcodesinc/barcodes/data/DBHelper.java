package com.barcodesinc.barcodes.data;

/**
 * Created by noelnv on 9/28/17.
 */

public interface DBHelper {

    String testConnection();
    void insertTransaction(String transactionType,
                           String pn,
                           int qty,
                           String sn,
                           String deviceId);

    String insertTrasactionStatement = "INSERT INTO `transactions` (`transaction_type`, `pn`, `qty`, `sn`, `device_id`, `time_stamp`) VALUES " +
            "( ?, ?, ?, ?, ?, CURRENT_TIMESTAMP() )";

    String testQuery = "SELECT version()";
}

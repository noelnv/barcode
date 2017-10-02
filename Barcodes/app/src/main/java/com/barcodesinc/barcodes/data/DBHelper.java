package com.barcodesinc.barcodes.data;

import com.barcodesinc.barcodes.model.TransactionRecord;

/**
 * Created by noelnv on 9/28/17.
 */

public interface DBHelper {

    String testConnection();
    boolean insertTransaction(TransactionRecord record);

    String insertTrasactionStatement = "INSERT INTO `transactions` (`transaction_type`, `pn`, `qty`, `sn`, `device_id`, `time_stamp`) VALUES " +
            "( ?, ?, ?, ?, ?, CURRENT_TIMESTAMP() )";

    String testQuery = "SELECT version()";
}

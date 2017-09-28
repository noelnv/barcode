package com.barcodesinc.barcodes.service;

import android.app.IntentService;
import android.content.Intent;
import android.util.Log;

import com.barcodesinc.barcodes.data.DBHelper;
import com.barcodesinc.barcodes.data.MySQLDBHelper;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


/**
 * An {@link IntentService} subclass for handling asynchronous task requests in
 * a service on a separate handler thread.
 * <p>
 * TODO: Customize class - update intent actions and extra parameters.
 */
public class ScanProcessingService extends IntentService {
    private static final String TAG = ScanProcessingService.class.getName();

    // / TODO: Rename actions, choose action names that describe tasks that this
    // IntentService can perform, e.g. ACTION_FETCH_NEW_ITEMS
    public static final String ACTION_PROCESS = "com.barcodesinc.barcodes.service.action.process";


    // TODO: Rename parameters
    public static final String EXTRA_PARAM1 = "com.barcodesinc.barcodes.service.extra.PARAM1";
    public static final String EXTRA_PARAM2 = "com.barcodesinc.barcodes.service.extra.PARAM2";

    public ScanProcessingService() {
        super("ScanProcessingService");
    }

    @Override
    protected void onHandleIntent(Intent intent) {
        if (intent != null) {
            final String action = intent.getAction();
            if (ACTION_PROCESS.equals(action)) {
//                final String param1 = intent.getStringExtra(EXTRA_PARAM1);
//                final String param2 = intent.getStringExtra(EXTRA_PARAM2);
                handleActionProcess();
            }
        }
    }

    /**
     * Handle action Foo in the provided background thread with the provided
     * parameters.
     */
    private void handleActionProcess() {
        Log.d(TAG, "handling the process action");


        DBHelper h = new MySQLDBHelper("10.0.2.2", 3306, "barcode", "root", "admin");

        h.insertTransaction("Receiving", "12345GB", 125, "DB1234567890", "02");

    }
}

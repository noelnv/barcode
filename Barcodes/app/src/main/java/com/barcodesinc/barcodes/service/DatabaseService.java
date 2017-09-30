package com.barcodesinc.barcodes.service;

import android.app.IntentService;
import android.content.Intent;
import android.support.v4.content.LocalBroadcastManager;
import android.util.Log;

import com.barcodesinc.barcodes.application.BarcodeApplication;
import com.barcodesinc.barcodes.data.DBHelper;
import com.barcodesinc.barcodes.data.MySQLDBHelper;


/**
 * An {@link IntentService} subclass for handling asynchronous task requests in
 * a service on a separate handler thread.
 * <p>
 */
public class DatabaseService extends IntentService {
    private static final String TAG = DatabaseService.class.getName();

    public static final String ACTION_TEST = "com.barcodesinc.barcodes.service.action.test";
    public static final String ACTION_PROCESS = "com.barcodesinc.barcodes.service.action.process";

    public static final String EXTRA_PARAM1 = "com.barcodesinc.barcodes.service.extra.PARAM1";
    public static final String EXTRA_PARAM2 = "com.barcodesinc.barcodes.service.extra.PARAM2";

    public static final String RESULT_TEST = "com.barcodesinc.barcodes.service.result.test";
    public static final String RESULT_TEST_EXTRA_MSG = "com.barcodesinc.barcodes.service.result.extra.msg";

    public DatabaseService() {
        super("DatabaseService");
    }

    @Override
    protected void onHandleIntent(Intent intent) {
        if (intent != null) {
            final String action = intent.getAction();
            if (ACTION_PROCESS.equals(action)) {
//                final String param1 = intent.getStringExtra(EXTRA_PARAM1);
//                final String param2 = intent.getStringExtra(EXTRA_PARAM2);
                handleActionProcess();
            }else if (ACTION_TEST.equals(action)){
                handleActionTest(action);
            }
        }
    }

    private void handleActionTest(String action) {
        BarcodeApplication barcodeApp = (BarcodeApplication) getApplication();
        DBHelper dbHelper = barcodeApp.getAppComponent().getDBHelper();

        String msg = dbHelper.testConnection();
        Log.i(TAG, msg);


        Intent testResultIntent = new Intent(RESULT_TEST);
        testResultIntent.putExtra(RESULT_TEST_EXTRA_MSG, msg);
        LocalBroadcastManager.getInstance(this).sendBroadcast(testResultIntent);

    }

    private void handleActionProcess() {
        Log.d(TAG, "handling the process action");

        DBHelper h = new MySQLDBHelper("10.0.2.2", 3306, "barcode", "root", "admin");

        h.insertTransaction("Receiving", "12345GB", 125, "DB1234567890", "02");
    }
}

package com.barcodesinc.barcodes.service;

import android.app.IntentService;
import android.content.Intent;
import android.support.v4.content.LocalBroadcastManager;
import android.util.Log;

import com.barcodesinc.barcodes.application.BarcodeApplication;
import com.barcodesinc.barcodes.data.DBHelper;
import com.barcodesinc.barcodes.data.MySQLDBHelper;
import com.barcodesinc.barcodes.model.TransactionRecord;


/**
 * An {@link IntentService} subclass for handling asynchronous task requests in
 * a service on a separate handler thread.
 * <p>
 */
public class DatabaseService extends IntentService {
    private static final String TAG = DatabaseService.class.getName();

    public static final String ACTION_TEST =                "com.barcodesinc.barcodes.service.action.test";
    public static final String ACTION_SAVE =                "com.barcodesinc.barcodes.service.action.save";
    public static final String ACTION_SAVE_EXTRA_RECORD =   "com.barcodesinc.barcodes.service.action.extra.record";
    public static final String RESULT_TEST =                "com.barcodesinc.barcodes.service.result.test";
    public static final String RESULT_TEST_EXTRA_MSG =      "com.barcodesinc.barcodes.service.result.extra.msg";
    public static final String RESULT_SAVE =                "com.barcodesinc.barcodes.service.result.save";
    public static final String RESULT_SAVE_EXTRA_SUCCESS =  "com.barcodesinc.barcodes.service.result.extra.success";

    public DatabaseService() {
        super("DatabaseService");
    }

    @Override
    protected void onHandleIntent(Intent intent) {
        if (intent != null) {
            final String action = intent.getAction();
            if (ACTION_SAVE.equals(action)) {
//                final String param1 = intent.getStringExtra(EXTRA_PARAM1);
//                final String param2 = intent.getStringExtra(EXTRA_PARAM2);
                TransactionRecord record = (TransactionRecord) intent.getSerializableExtra(ACTION_SAVE_EXTRA_RECORD);
                handleActionSave(record);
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

    private void handleActionSave(TransactionRecord record) {
        Log.d(TAG, "handling the save action");

        BarcodeApplication barcodeApp = (BarcodeApplication) getApplication();
        DBHelper dbHelper = barcodeApp.getAppComponent().getDBHelper();
        boolean success = dbHelper.insertTransaction(record);

        Intent saveResultIntent = new Intent(RESULT_SAVE);
        saveResultIntent.putExtra(RESULT_SAVE_EXTRA_SUCCESS, success);

        LocalBroadcastManager.getInstance(this).sendBroadcast(saveResultIntent);
    }
}

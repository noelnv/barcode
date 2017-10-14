package com.barcodesinc.barcodes.repository;

import android.arch.lifecycle.LiveData;
import android.arch.lifecycle.MutableLiveData;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.provider.ContactsContract;
import android.provider.Settings;
import android.support.v4.content.LocalBroadcastManager;
import android.util.Log;

import com.barcodesinc.barcodes.R;
import com.barcodesinc.barcodes.model.ScanForm;
import com.barcodesinc.barcodes.model.TransactionRecord;
import com.barcodesinc.barcodes.service.DatabaseService;

/**
 * Created by noelnv on 9/29/17.
 */

public class AndroidDeviceRepository implements DeviceRepository {
    private static final String TAG = AndroidDeviceRepository.class.getName();
    private Context context;

    private SharedPreferences prefs;

    private MutableLiveData<Boolean> connectionTestingInProgress;
    private MutableLiveData<String> testResultMessage;

    private MutableLiveData<Boolean> transactionSaveInProgress;
    private MutableLiveData<String> transactionResultMessage;


    private BroadcastReceiver testResultReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            connectionTestingInProgress.setValue(false);
            String msg = intent.getStringExtra(DatabaseService.RESULT_TEST_EXTRA_MSG);
            testResultMessage.setValue(msg);
            LocalBroadcastManager.getInstance(context).unregisterReceiver(testResultReceiver);
        }
    };

    private BroadcastReceiver saveResultReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            transactionSaveInProgress.setValue(false);
            boolean success = intent.getBooleanExtra(DatabaseService.RESULT_SAVE_EXTRA_SUCCESS, false);
            if(success){
                transactionResultMessage.setValue("Save Succeeded.");
            }else{
                transactionResultMessage.setValue("Save Failed.");
            }
            LocalBroadcastManager.getInstance(context).unregisterReceiver(saveResultReceiver);
        }
    };

    public AndroidDeviceRepository(Context context, SharedPreferences preferences) {
        this.context = context;
        this.prefs = preferences;
    }

    public LiveData<String> getDeviceId(){
        final MutableLiveData<String> data  = new MutableLiveData<>();

        final String android_id = Settings.Secure.getString(context.getContentResolver(),
                Settings.Secure.ANDROID_ID);
        data.setValue(android_id);
        return data;
    }

    @Override
    public MutableLiveData<String> getObservableDBUrl() {
        final MutableLiveData<String> data = new MutableLiveData<>();
        String val = getDBUrl();
        data.setValue(val);
        return data;
    }

    @Override
    public String getDBUrl() {
        return prefs.getString(context.getString(R.string.pref_key_db_url), "barcode-externallo-14et13d848ezt-1350511149.us-east-1.elb.amazonaws.com");
    }

    @Override
    public void setDBUrl(String dbUrl) {
       prefs.edit().putString(context.getString(R.string.pref_key_db_url), dbUrl).apply();
    }

    @Override
    public MutableLiveData<Integer> getObservablePort() {
        final MutableLiveData<Integer> data = new MutableLiveData<>();
        Integer val = getPort();
        data.setValue(val);
        return data;
    }

    @Override
    public Integer getPort() {
        return prefs.getInt(context.getString(R.string.pref_key_port), 3306);
    }

    @Override
    public void setPort(Integer port) {
        prefs.edit().putInt(context.getString(R.string.pref_key_port), port).apply();
    }

    @Override
    public MutableLiveData<String> getObservableUsername() {
        final MutableLiveData<String> data = new MutableLiveData<>();
        String val = getUsername();
        data.setValue(val);
        return data;
    }

    @Override
    public String getUsername() {
        return prefs.getString(context.getString(R.string.pref_key_username), "root");
    }

    @Override
    public void setUsername(String username) {
        prefs.edit().putString(context.getString(R.string.pref_key_username), username).apply();
    }

    @Override
    public MutableLiveData<String> getObservablePassword() {
        final MutableLiveData<String> data = new MutableLiveData<>();
        String val = getPassword();
        data.setValue(val);
        return data;
    }

    @Override
    public String getPassword() {
        return prefs.getString(context.getString(R.string.pref_key_password), "admin");
    }

    @Override
    public void setPassword(String password) {
        prefs.edit().putString(context.getString(R.string.pref_key_password), password).apply();
    }

    @Override
    public void testConnection() {
        IntentFilter intentFilter = new IntentFilter(DatabaseService.RESULT_TEST);
        LocalBroadcastManager.getInstance(context).registerReceiver(testResultReceiver, intentFilter);

        connectionTestingInProgress.setValue(true);
        Intent testIntent = new Intent(context, DatabaseService.class);
        testIntent.setAction(DatabaseService.ACTION_TEST);
        context.startService(testIntent);
    }

    @Override
    public LiveData<Boolean> getObservableConnectionTestingInProgress() {
        connectionTestingInProgress = new MutableLiveData<>();
        connectionTestingInProgress.setValue(false);
        return connectionTestingInProgress;
    }

    @Override
    public LiveData<String> getObservableTestResultMessage() {
        testResultMessage = new MutableLiveData<>();
        testResultMessage.setValue("");
        return testResultMessage;
    }

    @Override
    public void confirmTestResult() {
        testResultMessage.setValue("");
    }

    @Override
    public void cancelTest() {
        connectionTestingInProgress.setValue(false);
        Intent testIntent = new Intent(context, DatabaseService.class);
        testIntent.setAction(DatabaseService.ACTION_TEST);
        boolean stopped = context.stopService(testIntent);
        if(stopped){
            Log.d(TAG, "service stopped");
        }else{
            Log.d(TAG, "service could not be stopped");
        }
        LocalBroadcastManager.getInstance(context).unregisterReceiver(testResultReceiver);
    }

    @Override
    public void saveTransaction(ScanForm scanForm) {
        TransactionRecord record = new TransactionRecord(context.getString(scanForm.getTransactionTypeStringId()), scanForm.getConvertedPn(), scanForm.getConvertedQty(), scanForm.getSn(), scanForm.getDeviceId());

        IntentFilter intentFilter = new IntentFilter(DatabaseService.RESULT_SAVE);
        LocalBroadcastManager.getInstance(context).registerReceiver(saveResultReceiver, intentFilter);

        transactionSaveInProgress.setValue(true);
        Intent saveIntent = new Intent(context, DatabaseService.class);
        saveIntent.setAction(DatabaseService.ACTION_SAVE);
        saveIntent.putExtra(DatabaseService.ACTION_SAVE_EXTRA_RECORD, record);

        context.startService(saveIntent);

    }

    @Override
    public LiveData<Boolean> getObservableTransactionSaveInProgress() {
        transactionSaveInProgress = new MutableLiveData<>();
        transactionSaveInProgress.setValue(false);
        return transactionSaveInProgress;
    }

    @Override
    public LiveData<String> getObservableTransactionResultMessage() {
        transactionResultMessage = new MutableLiveData<>();
        transactionResultMessage.setValue("");
        return transactionResultMessage;
    }

    @Override
    public void confirmSaveResult() {
        transactionResultMessage.setValue("");
    }
}

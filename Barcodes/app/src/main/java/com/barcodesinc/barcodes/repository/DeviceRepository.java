package com.barcodesinc.barcodes.repository;

import android.arch.lifecycle.LiveData;
import android.arch.lifecycle.MutableLiveData;

import com.barcodesinc.barcodes.model.ScanForm;

/**
 * Created by noelnv on 9/30/17.
 */

public interface DeviceRepository {
    LiveData<String> getDeviceId();

    MutableLiveData<String> getObservableDBUrl();;
    String getDBUrl();;
    void setDBUrl(String dbUrl);
    MutableLiveData<Integer> getObservablePort();
    Integer getPort();
    void setPort(Integer port);
    MutableLiveData<String> getObservableUsername();
    String getUsername();
    void setUsername(String username);
    MutableLiveData<String> getObservablePassword();
    String getPassword();
    void setPassword(String password);

    void testConnection();

    LiveData<Boolean> getObservableConnectionTestingInProgress();
    LiveData<String> getObservableTestResultMessage();

    void confirmTestResult();

    void cancelTest();

    void saveTransaction(ScanForm scanForm);
    LiveData<Boolean> getObservableTransactionSaveInProgress();
    LiveData<String> getObservableTransactionResultMessage();


    void confirmSaveResult();
}

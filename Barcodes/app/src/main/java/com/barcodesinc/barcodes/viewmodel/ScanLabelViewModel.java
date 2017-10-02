package com.barcodesinc.barcodes.viewmodel;

import android.arch.lifecycle.LiveData;
import android.arch.lifecycle.ViewModel;
import android.util.Log;


import com.barcodesinc.barcodes.model.ScanForm;
import com.barcodesinc.barcodes.model.TransactionType;
import com.barcodesinc.barcodes.repository.DeviceRepository;

import javax.inject.Inject;

/**
 * Created by noelnv on 10/1/17.
 */

public class ScanLabelViewModel extends ViewModel {
    private static final String TAG = ScanLabelViewModel.class.getName();

    private LiveData<String> deviceId;
    private DeviceRepository deviceRepo;

    private TransactionType transactionType;
    private String pn;
    private String qty;
    private String sn;


    private LiveData<Boolean> transactionSavingInProgress;
    private LiveData<String> saveResultMessage;

    @Inject
    public ScanLabelViewModel(DeviceRepository deviceRepo) {
        this.deviceRepo = deviceRepo;
    }

    public void init(){
        if (this.deviceId == null){
            deviceId = deviceRepo.getDeviceId();
        }

        if(transactionSavingInProgress == null){
            transactionSavingInProgress = deviceRepo.getObservableTransactionSaveInProgress();
        }

        if(saveResultMessage == null){
            saveResultMessage = deviceRepo.getObservableTransactionResultMessage();
        }

    }

    public LiveData<String> getDeviceId() {
        return deviceId;
    }


    public String getPn() {
        return pn;
    }

    public void setPn(String pn) {
        this.pn = pn;
        Log.d(TAG, this.pn);
    }

    public String getQty() {
        return qty;
    }

    public void setQty(String qty) {
        this.qty = qty;
        Log.d(TAG, this.qty);
    }

    public String getSn() {
        return sn;
    }

    public void setSn(String sn) {
        this.sn = sn;
        Log.d(TAG, this.sn);
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(TransactionType transactionType) {
        this.transactionType = transactionType;
    }


    public LiveData<Boolean> getTransactionSavingInProgress() {
        return transactionSavingInProgress;
    }



    public LiveData<String> getSaveResultMessage() {
        return saveResultMessage;
    }

    public void submit() {
        ScanForm form = new ScanForm(pn, qty, sn, transactionType, deviceId.getValue());
        String validationMessage = form.validate();

        if(validationMessage == null){
            Log.d(TAG, "Data is valid.");
            deviceRepo.saveTransaction(form);
        }else{
            Log.d(TAG, validationMessage);
        }
    }

    public void confirmSaveResultDialog() {
        deviceRepo.confirmSaveResult();
    }
}

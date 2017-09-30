package com.barcodesinc.barcodes.viewmodel;

import android.arch.lifecycle.LiveData;
import android.arch.lifecycle.ViewModel;

import com.barcodesinc.barcodes.repository.DeviceRepository;

import javax.inject.Inject;


/**
 * Created by noelnv on 9/29/17.
 */

public class MainViewModel extends ViewModel {
    private LiveData<String> deviceId;
    private DeviceRepository deviceRepo;


    @Inject
    public MainViewModel(DeviceRepository deviceRepo) {
        this.deviceRepo = deviceRepo;
    }

    public void init(){
        if (this.deviceId != null){
            return;
        }else{
            deviceId = deviceRepo.getDeviceId();
        }
    }

    public LiveData<String> getDeviceId() {
        return deviceId;
    }
}

package com.barcodesinc.barcodes.viewmodel.factory;

import android.arch.lifecycle.ViewModel;
import android.arch.lifecycle.ViewModelProvider;

import com.barcodesinc.barcodes.repository.DeviceRepository;
import com.barcodesinc.barcodes.viewmodel.ScanLabelViewModel;

import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Created by noelnv on 9/30/17.
 */

@Singleton
public class ScanLabelViewModelFactory implements ViewModelProvider.Factory {

    private DeviceRepository deviceRepository;

    @Inject
    public ScanLabelViewModelFactory(DeviceRepository deviceRepository) {
        this.deviceRepository = deviceRepository;
    }

    @Override
    public <T extends ViewModel> T create(Class<T> modelClass) {
        return (T) new ScanLabelViewModel(deviceRepository);
    }
}

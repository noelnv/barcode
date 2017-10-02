package com.barcodesinc.barcodes.dagger;

import com.barcodesinc.barcodes.data.DBHelper;
import com.barcodesinc.barcodes.viewmodel.factory.MainViewModelFactory;
import com.barcodesinc.barcodes.viewmodel.factory.ScanLabelViewModelFactory;
import com.barcodesinc.barcodes.viewmodel.factory.SettingsViewModelFactory;

import javax.inject.Singleton;

import dagger.Component;

/**
 * Created by noelnv on 9/30/17.
 */
@Singleton
@Component(modules = {AppModule.class})
public interface AppComponent {
    MainViewModelFactory getMainViewModelFactory();
    SettingsViewModelFactory getSettingsViewModelFactory();
    ScanLabelViewModelFactory getScanLabelViewModelFactory();
    DBHelper getDBHelper();
}

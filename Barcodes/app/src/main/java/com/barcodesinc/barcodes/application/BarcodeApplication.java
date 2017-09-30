package com.barcodesinc.barcodes.application;

import android.app.Application;

import com.barcodesinc.barcodes.dagger.AppComponent;
import com.barcodesinc.barcodes.dagger.AppModule;
import com.barcodesinc.barcodes.dagger.DaggerAppComponent;

/**
 * Created by noelnv on 9/30/17.
 */

public class BarcodeApplication extends Application {

    private AppComponent appComponent;

    @Override
    public void onCreate() {
        super.onCreate();

        AppModule appModule = new AppModule(getApplicationContext());

        this.appComponent = DaggerAppComponent.builder()
                .appModule(appModule)
                .build();
    }

    public AppComponent getAppComponent() {
        return appComponent;
    }
}

package com.barcodesinc.barcodes.dagger;

import android.content.Context;
import android.content.SharedPreferences;

import com.barcodesinc.barcodes.R;
import com.barcodesinc.barcodes.data.DBHelper;
import com.barcodesinc.barcodes.data.MySQLDBHelper;
import com.barcodesinc.barcodes.repository.AndroidDeviceRepository;
import com.barcodesinc.barcodes.repository.DeviceRepository;

import dagger.Module;
import dagger.Provides;

/**
 * Created by noelnv on 9/30/17.
 */

@Module
public class AppModule {

    private Context context;

    public AppModule(Context context) {
        this.context = context;
    }

    @Provides
    DeviceRepository provideDeviceRepository(){
        return new AndroidDeviceRepository(context, provideSharedPreferences());
    }

    @Provides
    SharedPreferences provideSharedPreferences(){
        return context.getSharedPreferences(context.getString(R.string.preferences_store), Context.MODE_PRIVATE);
    }

    @Provides
    DBHelper provideDBHelper(){
        DeviceRepository deviceRepo = provideDeviceRepository();
        String url = deviceRepo.getDBUrl();
        Integer port = deviceRepo.getPort();
        String username = deviceRepo.getUsername();
        String password = deviceRepo.getPassword();
        return new MySQLDBHelper(url, port, "barcode", username, password);
    }
}

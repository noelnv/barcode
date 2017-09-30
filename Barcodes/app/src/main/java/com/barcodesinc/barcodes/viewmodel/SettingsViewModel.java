package com.barcodesinc.barcodes.viewmodel;

import android.arch.lifecycle.LiveData;
import android.arch.lifecycle.MutableLiveData;
import android.arch.lifecycle.ViewModel;

import com.barcodesinc.barcodes.repository.DeviceRepository;

import javax.inject.Inject;


/**
 * Created by noelnv on 9/30/17.
 */

public class SettingsViewModel extends ViewModel {
    private static final String TAG = SettingsViewModel.class.getName();

    private LiveData<Boolean> connectionTestingInProgress;
    private LiveData<String> testResultMessage;

    private MutableLiveData<String> dbUrl;
    private MutableLiveData<Integer> port;
    private MutableLiveData<String> username;
    private MutableLiveData<String> password;

    private DeviceRepository deviceRepo;


    @Inject
    public SettingsViewModel(DeviceRepository deviceRepo) {
        this.deviceRepo = deviceRepo;
    }

    public void init(){
        if (this.dbUrl == null){
            this.dbUrl = deviceRepo.getObservableDBUrl();
        }

        if (this.port == null) {
            this.port = deviceRepo.getObservablePort();
        }

        if (this.username == null){
            this.username = deviceRepo.getObservableUsername();
        }

        if (this.password == null){
            this.password = deviceRepo.getObservablePassword();
        }

        if(this.connectionTestingInProgress == null){
            this.connectionTestingInProgress = deviceRepo.getObservableConnectionTestingInProgress();
        }

        if(this.testResultMessage == null){
            this.testResultMessage = deviceRepo.getObservableTestResultMessage();
        }
    }

    public LiveData<String> getDbUrl() {
        return this.dbUrl;
    }

    public void setDbUrl(String dburl){
        if(!dburl.equals(this.dbUrl.getValue())) {
            deviceRepo.setDBUrl(dburl);
            this.dbUrl.setValue(dburl);
        }
    }

    public LiveData<Integer> getPort() {
        return port;
    }

    public void setPort(String port){
        if(!port.equals(this.port.getValue())){

            if(port.isEmpty()){
                deviceRepo.setPort(0);
                this.port.setValue(0);
            }else {
                deviceRepo.setPort(Integer.valueOf(port));
                this.port.setValue(Integer.valueOf(port));
            }
        }
    }

    public LiveData<String> getUsername() {
        return username;
    }

    public void setUsername(String username){
        if(!username.equals(this.username.getValue())){
            deviceRepo.setUsername(username);
            this.username.setValue(username);
        }
    }

    public LiveData<String> getPassword() {
        return password;
    }

    public void setPassword(String password){
        if(!password.equals(this.password.getValue())){
            deviceRepo.setPassword(password);
            this.password.setValue(password);
        }
    }

    public LiveData<Boolean> getConnectionTestingInProgress(){
        return connectionTestingInProgress;
    }

    public LiveData<String> getTestResultMessage(){
        return testResultMessage;
    }

    public void handleTestButton() {
        deviceRepo.testConnection();
    }

    public void confirmTestResultDialog() {
        deviceRepo.confirmTestResult();
    }

    public void cancelTest() {
        deviceRepo.cancelTest();
    }
}

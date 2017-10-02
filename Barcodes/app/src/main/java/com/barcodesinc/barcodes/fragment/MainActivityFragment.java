package com.barcodesinc.barcodes.fragment;


import android.arch.lifecycle.Observer;
import android.arch.lifecycle.ViewModelProvider;
import android.arch.lifecycle.ViewModelProviders;
import android.os.Bundle;

import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import com.barcodesinc.barcodes.R;
import com.barcodesinc.barcodes.activity.MainActivity;
import com.barcodesinc.barcodes.application.BarcodeApplication;
import com.barcodesinc.barcodes.model.TransactionType;
import com.barcodesinc.barcodes.viewmodel.MainViewModel;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

/**
 * A placeholder fragment containing a simple view.
 */
public class MainActivityFragment extends Fragment {
    private static final String TAG = MainActivityFragment.class.getName();

    private MainViewModel viewModel;

    @BindView(R.id.textView_deviceId) TextView deviceIdTextView;
    @BindView(R.id.button_settings) Button buttonSettings;
    @BindView(R.id.button_receiving) Button buttonReceiving;
    @BindView(R.id.button_shipping) Button buttonShipping;

    public MainActivityFragment() {
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);

        ViewModelProvider.Factory mainViewModelFactory = ((BarcodeApplication)getActivity().getApplication()).getAppComponent().getMainViewModelFactory();
        viewModel = ViewModelProviders.of(this, mainViewModelFactory).get(MainViewModel.class);
        viewModel.init();

        viewModel.getDeviceId().observe(this, new Observer<String>() {
            @Override
            public void onChanged(@Nullable String s) {
                deviceIdTextView.setText(s);
            }
        });
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_main, container, false);

        ButterKnife.bind(this, view);

        return view;
    }

    @OnClick(R.id.button_settings)
    public void settingButtonTapped(View view){
        MainActivity mainActivity = (MainActivity) getActivity();
        Fragment settingsFragment = new SettingsFragment();
        mainActivity.swapFragment(settingsFragment, "settings");

    }

    @OnClick(R.id.button_receiving)
    public void receivingButtonTapped(View view){
        swapScanFragment(TransactionType.RECEIVING);
    }

    @OnClick(R.id.button_shipping)
    public void shippingButtonTapped(View view){
        swapScanFragment(TransactionType.SHIPPING);
    }

    private void swapScanFragment(TransactionType transactionType){
        MainActivity mainActivity = (MainActivity) getActivity();
        Fragment scanFragment = new ScanLabelFragment();
        Bundle args = new Bundle();
        args.putInt(ScanLabelFragment.ARG_TRANSACTION_TYPE_KEY, transactionType.getId());
        scanFragment.setArguments(args);
        mainActivity.swapFragment(scanFragment, "scan");
    }
}

package com.barcodesinc.barcodes.fragment;

import android.app.Activity;
import android.app.Fragment;
import android.os.Bundle;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import com.barcodesinc.barcodes.R;
import com.barcodesinc.barcodes.activity.MainActivity;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

/**
 * A placeholder fragment containing a simple view.
 */
public class MainActivityFragment extends Fragment {
    private static final String TAG = MainActivityFragment.class.getName();

    @BindView(R.id.button_settings) Button buttonSettings;
    @BindView(R.id.button_receiving) Button buttonReceiving;
    @BindView(R.id.button_shipping) Button buttonShipping;

    public MainActivityFragment() {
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
        swapScanFragment();
    }

    @OnClick(R.id.button_shipping)
    public void shippingButtonTapped(View view){
        swapScanFragment();
    }

    private void swapScanFragment(){
        MainActivity mainActivity = (MainActivity) getActivity();
        Fragment scanFragment = new ScanLabelFragment();
        mainActivity.swapFragment(scanFragment, "scan");
    }
}

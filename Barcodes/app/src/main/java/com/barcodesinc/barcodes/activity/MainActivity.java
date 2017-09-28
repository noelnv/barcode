package com.barcodesinc.barcodes.activity;

import android.app.Activity;
import android.app.Fragment;
import android.os.Bundle;


import com.barcodesinc.barcodes.R;
import com.barcodesinc.barcodes.fragment.MainActivityFragment;
import com.barcodesinc.barcodes.fragment.SettingsFragment;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (findViewById(R.id.fragment_container) != null) {
            if (savedInstanceState != null) {
                return;
            }
            Fragment firstFragment = new MainActivityFragment();
            firstFragment.setArguments(getIntent().getExtras());
            getFragmentManager().beginTransaction()
                    .add(R.id.fragment_container, firstFragment)
                    .commit();
        }
    }

    public void swapFragment(Fragment fragment, String transactionName){
        if (findViewById(R.id.fragment_container) != null) {
            getFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, fragment)
                    .addToBackStack(transactionName)
                    .commit();
        }
    }

}

package com.barcodesinc.barcodes.fragment;



import android.os.Bundle;
import android.support.v4.app.Fragment;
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
 * A simple {@link Fragment} subclass.
 */
public class ScanResultFragment extends Fragment {

    @BindView(R.id.button_scan_new) Button scanNewButton;
    @BindView(R.id.button_menu) Button menuButton;

    public ScanResultFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view =  inflater.inflate(R.layout.fragment_scan_result, container, false);
        ButterKnife.bind(this, view);
        return view;
    }

    @OnClick(R.id.button_scan_new)
    public void scanNewButtonTapped(View view){
        MainActivity mainActivity = (MainActivity) getActivity();
        Fragment fragment = new ScanLabelFragment();
        mainActivity.swapFragment(fragment, "scan");
    }

    @OnClick(R.id.button_menu)
    public void menuButtonTapped(View view){
        MainActivity mainActivity = (MainActivity) getActivity();
        Fragment fragment = new MainActivityFragment();
        mainActivity.swapFragment(fragment, "menu");
    }

}

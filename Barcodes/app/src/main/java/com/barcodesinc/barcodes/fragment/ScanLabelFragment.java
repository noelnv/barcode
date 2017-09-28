package com.barcodesinc.barcodes.fragment;


import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import com.barcodesinc.barcodes.R;
import com.barcodesinc.barcodes.activity.MainActivity;
import com.barcodesinc.barcodes.service.ScanProcessingService;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

/**
 * A simple {@link Fragment} subclass.
 */
public class ScanLabelFragment extends Fragment {
    private final String TAG = ScanLabelFragment.class.getName();

    @BindView(R.id.button_submit) Button buttonSubmit;

    public ScanLabelFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view =  inflater.inflate(R.layout.fragment_scan_label, container, false);
        ButterKnife.bind(this, view);
        return view;
    }

    @OnClick(R.id.button_submit)
    public void submitButtonTapped(View view){

        invokeService();

        MainActivity mainActivity = (MainActivity) getActivity();
        Fragment resultFragment = new ScanResultFragment();
        mainActivity.swapFragment(resultFragment, "result");
    }

    private void invokeService() {
        Intent processIntent = new Intent(getActivity(), ScanProcessingService.class);
        processIntent.setAction(ScanProcessingService.ACTION_PROCESS);
        getActivity().startService(processIntent);
    }

}

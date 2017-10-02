package com.barcodesinc.barcodes.fragment;



import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.arch.lifecycle.Observer;
import android.arch.lifecycle.ViewModelProvider;
import android.arch.lifecycle.ViewModelProviders;
import android.content.DialogInterface;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.text.Editable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import com.barcodesinc.barcodes.R;
import com.barcodesinc.barcodes.application.BarcodeApplication;
import com.barcodesinc.barcodes.model.TransactionType;
import com.barcodesinc.barcodes.viewmodel.ScanLabelViewModel;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.OnTextChanged;

/**
 * A simple {@link Fragment} subclass.
 */
public class ScanLabelFragment extends Fragment {
    private static final String TAG = ScanLabelFragment.class.getName();

    public static final String ARG_TRANSACTION_TYPE_KEY = "transactionType";

    private ScanLabelViewModel viewModel;

    @BindView(R.id.button_submit) Button buttonSubmit;
    @BindView(R.id.textView_transaction_type) TextView transactionTypeTextView;
    @BindView(R.id.textView_device_id) TextView deviceIdTextView;


    @BindView(R.id.editText_pn) EditText pnEditText;
    @BindView(R.id.editText_qty) EditText qtyEditText;
    @BindView(R.id.editText_sn) EditText snEditText;

    private ProgressDialog progressDialog;
    private AlertDialog testResultDialog;

    public ScanLabelFragment() {
        // Required empty public constructor
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        Log.d(TAG, "onActivityCreated");
        super.onActivityCreated(savedInstanceState);

        progressDialog = new ProgressDialog(getContext());
        progressDialog.setMessage(getString(R.string.saving_transaction));

        ViewModelProvider.Factory viewModelFactory = ((BarcodeApplication)getActivity().getApplication()).getAppComponent().getScanLabelViewModelFactory();

        viewModel = ViewModelProviders.of(this, viewModelFactory).get(ScanLabelViewModel.class);
        viewModel.init();

        viewModel.getDeviceId().observe(this, new Observer<String>() {
            @Override
            public void onChanged(@Nullable String s) {
                deviceIdTextView.setText(s);
            }
        });


        Bundle args = getArguments();
        int transactionTypeId = args.getInt(ARG_TRANSACTION_TYPE_KEY);
        TransactionType transType = TransactionType.forId(transactionTypeId);

        String transactionTypeLabel = getString(transType.getDisplayValueResId());
        transactionTypeTextView.setText(transactionTypeLabel);
        viewModel.setTransactionType(transType);

        viewModel.getTransactionSavingInProgress().observe(this, new Observer<Boolean>() {
            @Override
            public void onChanged(@Nullable Boolean aBoolean) {
                if(aBoolean.booleanValue() == true){
                    progressDialog.show();
                }else{
                    progressDialog.dismiss();
                }
            }
        });

        viewModel.getSaveResultMessage().observe(this, new Observer<String>() {
            @Override
            public void onChanged(@Nullable String s) {
                if(!s.isEmpty()) {
                    testResultDialog = new AlertDialog.Builder(getContext())
                            .setMessage(s)
                            .setCancelable(false)
                            .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface dialog, int which) {
                                    viewModel.confirmSaveResultDialog();
                                }
                            })
                            .create();
                    testResultDialog.show();
                }
            }
        });

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        Log.d(TAG, "onCreateView");

        // Inflate the layout for this fragment
        View view =  inflater.inflate(R.layout.fragment_scan_label, container, false);
        ButterKnife.bind(this, view);

        return view;
    }

    @OnClick(R.id.button_submit)
    public void submitButtonTapped(View view){

        viewModel.submit();
    }

    @OnTextChanged(R.id.editText_pn)
    public void onPnTextChanged(Editable value){
        viewModel.setPn(value.toString());
    }

    @OnTextChanged(R.id.editText_qty)
    public void onQtyTextChanged(Editable value){
        viewModel.setQty(value.toString());
    }

    @OnTextChanged(R.id.editText_sn)
    public void onSnTextChanged(Editable value){
        viewModel.setSn(value.toString());
    }

}

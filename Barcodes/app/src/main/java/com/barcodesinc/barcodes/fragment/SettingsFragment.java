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
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

import com.barcodesinc.barcodes.R;
import com.barcodesinc.barcodes.application.BarcodeApplication;
import com.barcodesinc.barcodes.viewmodel.SettingsViewModel;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.OnTextChanged;


public class SettingsFragment extends Fragment {
    private static final String TAG = SettingsFragment.class.getName();
    private SettingsViewModel viewModel;

    private ProgressDialog progressDialog;

    private AlertDialog testResultDialog;

    @BindView(R.id.editText_dbUrl)
    EditText dbUrlEditText;

    @BindView(R.id.editText_port)
    EditText portEditText;

    @BindView(R.id.editText_username)
    EditText usernameEditText;

    @BindView(R.id.editText_password)
    EditText passwordEditText;

    @BindView(R.id.button_test)
    Button testButton;
    public SettingsFragment() {
        // Required empty public constructor
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);

        progressDialog = new ProgressDialog(getContext());
        progressDialog.setMessage(getString(R.string.testing_connection));
        progressDialog.setOnCancelListener(new DialogInterface.OnCancelListener() {
            @Override
            public void onCancel(DialogInterface dialog) {
                viewModel.cancelTest();
            }
        });

        ViewModelProvider.Factory factory = ((BarcodeApplication)getActivity().getApplication()).getAppComponent().getSettingsViewModelFactory();
        viewModel = ViewModelProviders.of(this, factory).get(SettingsViewModel.class);
        viewModel.init();

        viewModel.getDbUrl().observe(this, new Observer<String>() {
            @Override
            public void onChanged(@Nullable String s) {
                setText(dbUrlEditText, s);
            }
        });

        viewModel.getPort().observe(this, new Observer<Integer>() {
            @Override
            public void onChanged(@Nullable Integer integer) {
                setText(portEditText, integer+"");
            }
        });

        viewModel.getUsername().observe(this, new Observer<String>() {
            @Override
            public void onChanged(@Nullable String s) {
                setText(usernameEditText, s);
            }
        });

        viewModel.getPassword().observe(this, new Observer<String>() {
            @Override
            public void onChanged(@Nullable String s) {
                setText(passwordEditText, s);
            }
        });

        viewModel.getConnectionTestingInProgress().observe(this, new Observer<Boolean>() {
            @Override
            public void onChanged(@Nullable Boolean aBoolean) {
                if(aBoolean.booleanValue() == true){
                    progressDialog.show();
                }else{
                    progressDialog.dismiss();
                }
            }
        });

        viewModel.getTestResultMessage().observe(this, new Observer<String>() {
            @Override
            public void onChanged(@Nullable String s) {
                if(!s.isEmpty()) {
                    testResultDialog = new AlertDialog.Builder(getContext())
                            .setMessage(s)
                            .setCancelable(false)
                            .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface dialog, int which) {
                                    viewModel.confirmTestResultDialog();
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
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_settings, container, false);

        ButterKnife.bind(this, view);

        return view;
    }


    @OnTextChanged(R.id.editText_dbUrl)
    public void dbUrlTextChanged(Editable editable){
        viewModel.setDbUrl(editable.toString());
    }

    @OnTextChanged(R.id.editText_port)
    public void portTextChanged(Editable editable){
        viewModel.setPort(editable.toString());
    }

    @OnTextChanged(R.id.editText_username)
    public void usernameTextChanged(Editable editable){
        viewModel.setUsername(editable.toString());
    }

    @OnTextChanged(R.id.editText_password)
    public void passwordTextChanged(Editable editable){
        viewModel.setPassword(editable.toString());
    }

    private void setText(EditText editText, String value){
        UIUtils.setText(editText, value);
    }

    @OnClick(R.id.button_test)
    public void testButtonTapped(Button button){
        viewModel.handleTestButton();
    }

}

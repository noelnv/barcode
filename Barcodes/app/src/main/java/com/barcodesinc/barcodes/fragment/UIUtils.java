package com.barcodesinc.barcodes.fragment;

import android.widget.EditText;

/**
 * Created by noelnv on 9/30/17.
 */

public class UIUtils {

    public static void setText(EditText editText, String value){
        if(!value.equals(editText.getText().toString())){
            editText.setText(value);
        }
    }
}

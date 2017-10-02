package com.barcodesinc.barcodes.data;

import android.support.annotation.NonNull;
import android.util.Log;

import com.barcodesinc.barcodes.model.TransactionRecord;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.inject.Inject;

/**
 * Created by noelnv on 9/28/17.
 */

public class MySQLDBHelper implements DBHelper {
    private static final String TAG = MySQLDBHelper.class.getName();


    private String dbUrl;
    private int port;
    private String dbName;
    private String username;
    private String password;

    public MySQLDBHelper(@NonNull String dbUrl,
                         @NonNull int port,
                         @NonNull String dbName,
                         @NonNull String username,
                         @NonNull String password){
        this.dbUrl = dbUrl;
        this.port = port;
        this.dbName = dbName;
        this.username = username;
        this.password = password;
    }


    @Override
    public String testConnection() {
        Connection con = null;
        try {
            con = getConnection();
            Log.d(TAG, "Preparing statement");
            PreparedStatement preparedStatement = con.prepareStatement(testQuery);

            ResultSet rs = preparedStatement.executeQuery();
            while (rs.next()) {
                Log.i(TAG, rs.getString(1));
            }
            return "Connection Acquired Successfully";
        }catch (Exception e){
            return e.getMessage();
        }finally {
            try {
                Log.d(TAG, "Closing...");
                con.close();
                Log.d(TAG, "Closed");
            } catch (Exception e) {
                Log.e(TAG, "Error closing connection: ", e);
            }
        }
    }

    public boolean insertTransaction(String transactionType, String pn, int qty, String sn, String deviceId) {
        Connection con = null;
        try {
            con = getConnection();

            Log.d(TAG, "Preparing statement");
            PreparedStatement preparedStatement = con.prepareStatement(insertTrasactionStatement);

            preparedStatement.setString(1, transactionType);
            preparedStatement.setString(2, pn);
            preparedStatement.setInt(3, qty);
            preparedStatement.setString(4, sn);
            preparedStatement.setString(5, deviceId);

            Log.d(TAG, "Executing statement");
            preparedStatement.execute();
            return true;
        } catch (Exception e) {
            Log.e(TAG, "Error doing SQL stuff: ", e);
            return false;
        }finally {
            try {
                Log.d(TAG, "Closing");
                con.close();
                Log.d(TAG, "Closed");
            } catch (Exception e) {
                Log.e(TAG, "Error closing connection: ", e);
            }
        }
    }

    @Override
    public boolean insertTransaction(TransactionRecord record) {
        return insertTransaction(record.getTransactionType(), record.getPn(), record.getQty(), record.getSn(), record.getDeviceId());
    }

    private String buildURL(){
        String url = "jdbc:mysql://" + dbUrl + ":" + port + "/" + dbName;
        return url;
    }

    private Connection getConnection() throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.jdbc.Driver");
        String url = buildURL();
        Log.d(TAG, "Getting connection...");
        Connection con= DriverManager.getConnection(url, username, password);
        Log.d(TAG, "Got connection!");
        return con;
    }
}

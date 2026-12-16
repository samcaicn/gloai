package com.tmobile.echolocate;

import android.content.Context;
import android.os.SystemProperties;
import android.util.Log;
import com.oplus.telephony.RadioManager;
import com.tmobile.echolocate.DataMetricsPhoneStateUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class DataMetrics5gSa {
    private static final String VONR_STATUS_IS_CAPABLE = "CAPABLE";
    private static final String VONR_STATUS_IS_INCAPABLE = "INCAPABLE";
    private static final String VONR_STATUS_IS_NOT_EXIST = "NOT_EXIST";
    private static final boolean isUstVonr;
    private Context mContext;
    private DataMetricsPhoneStateUtils mDataMetricsPhoneStateUtils;
    private String mPackageName;
    private RadioManager mRadioManager;
    private static final String TAG = DataMetrics5gSa.class.getSimpleName();
    private static final boolean isMTKPlatform = SystemProperties.get("ro.boot.hardware", "unknow").toLowerCase().startsWith("mt");

    static {
        isUstVonr = SystemProperties.getInt("ro.oplus.radio.vonr_support", 0) == 1;
    }

    public DataMetrics5gSa() {
        this.mDataMetricsPhoneStateUtils = null;
        this.mPackageName = null;
        this.mRadioManager = null;
        Log.d(TAG, "new " + DataMetrics5gSa.class.getName() + " without context");
        this.mContext = DataMetricsPhoneStateUtils.getContext();
        this.mDataMetricsPhoneStateUtils = DataMetricsPhoneStateUtils.getInstance(this.mContext);
        this.mPackageName = this.mDataMetricsPhoneStateUtils.getPackageName(this.mContext);
        this.mRadioManager = RadioManager.getInstance();
        boolean checkPermission = this.mDataMetricsPhoneStateUtils.isPermissionApplication(this.mContext, this.mPackageName);
        Log.d(TAG, "mPackageName = " + this.mPackageName + ", checkPermission = " + checkPermission);
        if (!checkPermission) {
            throw new SecurityException("Application no permission!");
        }
    }

    public DataMetrics5gSa(Context context) {
        this.mDataMetricsPhoneStateUtils = null;
        this.mPackageName = null;
        this.mRadioManager = null;
        Log.d(TAG, "new " + DataMetrics5gSa.class.getName() + " with context");
        this.mContext = context;
        this.mDataMetricsPhoneStateUtils = DataMetricsPhoneStateUtils.getInstance(this.mContext);
        this.mPackageName = this.mDataMetricsPhoneStateUtils.getPackageName(this.mContext);
        this.mRadioManager = RadioManager.getInstance(this.mContext);
        boolean checkPermission = this.mDataMetricsPhoneStateUtils.isPermissionApplication(this.mContext, this.mPackageName);
        Log.d(TAG, "mPackageName = " + this.mPackageName + ", checkPermission = " + checkPermission);
        if (!checkPermission) {
            throw new SecurityException("Application no permission!");
        }
    }

    public List<DlCarrierLog> getDlCarrierLog() {
        if (this.mDataMetricsPhoneStateUtils == null || this.mRadioManager == null || !this.mDataMetricsPhoneStateUtils.isPermissionApplication(this.mContext, this.mPackageName)) {
            throw new SecurityException("Application no permission!");
        }
        List<DlCarrierLog> dlCarrierLogList = this.mRadioManager.getEchoLocateDlCarrierLog();
        return dlCarrierLogList;
    }

    public List<UlCarrierLog> getUlCarrierLog() {
        Log.d(TAG, "begin getUlCarrierLog");
        if (this.mDataMetricsPhoneStateUtils == null || this.mRadioManager == null || !this.mDataMetricsPhoneStateUtils.isPermissionApplication(this.mContext, this.mPackageName)) {
            throw new SecurityException("Application no permission!");
        }
        List<UlCarrierLog> ulCarrierLogList = this.mRadioManager.getEchoLocateUlCarrierLog();
        return ulCarrierLogList;
    }

    public RrcLog getRrcLog() {
        new RrcLog();
        if (this.mDataMetricsPhoneStateUtils == null || this.mRadioManager == null || !this.mDataMetricsPhoneStateUtils.isPermissionApplication(this.mContext, this.mPackageName)) {
            throw new SecurityException("Application no permission!");
        }
        RrcLog rrcLog = this.mRadioManager.getRrcLog();
        return rrcLog;
    }

    public NetworkLog getNetworkLog() {
        new NetworkLog();
        if (this.mDataMetricsPhoneStateUtils == null || this.mRadioManager == null || !this.mDataMetricsPhoneStateUtils.isPermissionApplication(this.mContext, this.mPackageName)) {
            throw new SecurityException("Application no permission!");
        }
        NetworkLog networkLog = this.mRadioManager.getEchoLocateNetworkLog();
        return networkLog;
    }

    private String getVonrStatus() {
        int vonrStatus;
        String vonrCapable = SystemProperties.get("ro.oplus.radio.vonr_support", "");
        if (!"1".equals(vonrCapable) || (vonrStatus = this.mRadioManager.getSyncNr5gFullVoiceSupport()) == -1) {
            return VONR_STATUS_IS_NOT_EXIST;
        }
        Log.d(TAG, "getVonrStatus value: " + vonrStatus);
        return (vonrStatus & 1) == 1 ? VONR_STATUS_IS_CAPABLE : VONR_STATUS_IS_INCAPABLE;
    }

    public SettingsLog getSettingsLog() {
        if (this.mDataMetricsPhoneStateUtils == null || !this.mDataMetricsPhoneStateUtils.isPermissionApplication(this.mContext, this.mPackageName)) {
            throw new SecurityException("Application no permission!");
        }
        SettingsLog settingsLog = this.mRadioManager.getEchoLocateSettingsLog();
        if (settingsLog == null) {
            Log.e(TAG, "settingsLog is null");
            return new SettingsLog();
        }
        if (!isMTKPlatform) {
            settingsLog.setVonrStatus(getVonrStatus());
        }
        Log.d(TAG, "getSettingsLog: " + settingsLog.toString());
        return settingsLog;
    }

    public int getApiVersion() {
        if (this.mDataMetricsPhoneStateUtils == null || !this.mDataMetricsPhoneStateUtils.isPermissionApplication(this.mContext, this.mPackageName)) {
            throw new SecurityException("Application no permission!");
        }
        if (isUstVonr) {
            return 3;
        }
        return 2;
    }

    public UiLog getUiLog() {
        new UiLog();
        if (this.mDataMetricsPhoneStateUtils == null || !this.mDataMetricsPhoneStateUtils.isPermissionApplication(this.mContext, this.mPackageName)) {
            throw new SecurityException("Application no permission!");
        }
        UiLog uiLog = this.mRadioManager.getEchoLocateUiLog();
        return uiLog;
    }

    public List<DataMetricsPhoneStateUtils.ProviderInfo> getTrafficStatsContentProviderInfo() {
        if (this.mDataMetricsPhoneStateUtils == null || this.mContext == null || !this.mDataMetricsPhoneStateUtils.isPermissionApplication(this.mContext, this.mPackageName)) {
            throw new SecurityException("Application no permission!");
        }
        DataMetricsPhoneStateUtils.ProviderInfo providerInfo = new DataMetricsPhoneStateUtils.ProviderInfo(this.mContext);
        List<DataMetricsPhoneStateUtils.ProviderInfo> providerInfoList = new ArrayList<>();
        providerInfoList.add(providerInfo);
        Log.d("DataMetrics5gSa", "providerInfoList= " + providerInfoList.get(0));
        return providerInfoList;
    }
}

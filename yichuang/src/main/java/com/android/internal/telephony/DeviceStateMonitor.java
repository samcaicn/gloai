package com.android.internal.telephony;

import androidx.annotation.NonNull;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.display.DisplayManager;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.BatteryManager;
import android.os.Handler;
import android.os.Message;
import android.os.PowerManager;
import android.provider.Settings;
import android.view.Display;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.flags.FeatureFlags;
import com.android.internal.telephony.util.ConnectivitySettingsUtils;
import com.android.telephony.Rlog;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class DeviceStateMonitor extends Handler {

    @VisibleForTesting
    static final int CELL_INFO_INTERVAL_SHORT_MS = 2000;
    protected static final boolean DBG = false;

    @VisibleForTesting
    static final int EVENT_CHARGING_STATE_CHANGED = 4;

    @VisibleForTesting
    static final int EVENT_SCREEN_STATE_CHANGED = 2;

    @VisibleForTesting
    static final int EVENT_WIFI_CONNECTION_CHANGED = 7;
    protected static final String TAG = "DeviceStateMonitor";
    private final BroadcastReceiver mBroadcastReceiver;
    private int mCellInfoMinInterval;
    private final DisplayManager.DisplayListener mDisplayListener;

    @NonNull
    private final FeatureFlags mFeatureFlags;
    private boolean mIsAlwaysSignalStrengthReportingEnabled;
    private boolean mIsAutomotiveProjectionActive;
    private boolean mIsCharging;
    private boolean mIsLowDataExpected;
    private boolean mIsPowerSaveOn;
    private boolean mIsRadioOn;
    private boolean mIsScreenOn;
    private boolean mIsTetheringOn;
    private boolean mIsWifiConnected;
    private final ConnectivityManager.NetworkCallback mNetworkCallback;
    private final Phone mPhone;
    private int mUnsolicitedResponseFilter;
    private final NetworkRequest mWifiNetworkRequest;

    @VisibleForTesting
    static final int CELL_INFO_INTERVAL_LONG_MS = 10000;
    private static final int[] LINK_CAPACITY_DOWNLINK_THRESHOLDS = {100, 500, 1000, 5000, CELL_INFO_INTERVAL_LONG_MS, 20000, 50000, 75000, 100000, 200000, 500000, 1000000, 1500000, 2000000};
    private static final int[] LINK_CAPACITY_UPLINK_THRESHOLDS = {100, 500, 1000, 5000, CELL_INFO_INTERVAL_LONG_MS, 20000, 50000, 75000, 100000, 200000, 500000};
    private final LocalLog mLocalLog = new LocalLog(64);
    private final RegistrantList mPhysicalChannelConfigRegistrants = new RegistrantList();
    private final RegistrantList mSignalStrengthReportDecisionCallbackRegistrants = new RegistrantList();

    public DeviceStateMonitor(Phone phone, @NonNull FeatureFlags featureFlags) {
        NetworkRequest build = new NetworkRequest.Builder().addTransportType(1).addCapability(12).removeCapability(13).build();
        this.mWifiNetworkRequest = build;
        ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback() { // from class: com.android.internal.telephony.DeviceStateMonitor.1
            Set<Network> mWifiNetworks = new HashSet();

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                synchronized (this.mWifiNetworks) {
                    try {
                        if (this.mWifiNetworks.size() == 0) {
                            DeviceStateMonitor.this.obtainMessage(7, 1, 0).sendToTarget();
                            DeviceStateMonitor.this.log("Wifi (default) connected", true);
                        }
                        this.mWifiNetworks.add(network);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                synchronized (this.mWifiNetworks) {
                    try {
                        this.mWifiNetworks.remove(network);
                        if (this.mWifiNetworks.size() == 0) {
                            DeviceStateMonitor.this.obtainMessage(7, 0, 0).sendToTarget();
                            DeviceStateMonitor.this.log("Wifi (default) disconnected", true);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        };
        this.mNetworkCallback = networkCallback;
        this.mCellInfoMinInterval = 2000;
        this.mUnsolicitedResponseFilter = -1;
        DisplayManager.DisplayListener displayListener = new DisplayManager.DisplayListener() { // from class: com.android.internal.telephony.DeviceStateMonitor.2
            @Override // android.hardware.display.DisplayManager.DisplayListener
            public void onDisplayAdded(int i) {
            }

            @Override // android.hardware.display.DisplayManager.DisplayListener
            public void onDisplayRemoved(int i) {
            }

            @Override // android.hardware.display.DisplayManager.DisplayListener
            public void onDisplayChanged(int i) {
                boolean isScreenOn = DeviceStateMonitor.this.isScreenOn();
                Message obtainMessage = DeviceStateMonitor.this.obtainMessage(2);
                obtainMessage.arg1 = isScreenOn ? 1 : 0;
                DeviceStateMonitor.this.sendMessage(obtainMessage);
            }
        };
        this.mDisplayListener = displayListener;
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.android.internal.telephony.DeviceStateMonitor.3
            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                char c;
                Message obtainMessage;
                DeviceStateMonitor.this.log("received: " + intent, true);
                String action = intent.getAction();
                int i = 0;
                switch (action.hashCode()) {
                    case -1754841973:
                        if (action.equals("android.net.conn.TETHER_STATE_CHANGED")) {
                            c = 3;
                            break;
                        }
                        c = 65535;
                        break;
                    case -54942926:
                        if (action.equals("android.os.action.DISCHARGING")) {
                            c = 2;
                            break;
                        }
                        c = 65535;
                        break;
                    case 948344062:
                        if (action.equals("android.os.action.CHARGING")) {
                            c = 1;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1779291251:
                        if (action.equals("android.os.action.POWER_SAVE_MODE_CHANGED")) {
                            c = 0;
                            break;
                        }
                        c = 65535;
                        break;
                    default:
                        c = 65535;
                        break;
                }
                String str = ConnectivitySettingsUtils.PRIVATE_DNS_MODE_OFF_STRING;
                if (c == 0) {
                    obtainMessage = DeviceStateMonitor.this.obtainMessage(3);
                    obtainMessage.arg1 = DeviceStateMonitor.this.isPowerSaveModeOn() ? 1 : 0;
                    DeviceStateMonitor deviceStateMonitor = DeviceStateMonitor.this;
                    StringBuilder sb = new StringBuilder();
                    sb.append("Power Save mode ");
                    if (obtainMessage.arg1 == 1) {
                        str = "on";
                    }
                    sb.append(str);
                    deviceStateMonitor.log(sb.toString(), true);
                } else if (c == 1) {
                    obtainMessage = DeviceStateMonitor.this.obtainMessage(4);
                    obtainMessage.arg1 = 1;
                } else if (c == 2) {
                    obtainMessage = DeviceStateMonitor.this.obtainMessage(4);
                    obtainMessage.arg1 = 0;
                } else if (c == 3) {
                    ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("tetherArray");
                    if (stringArrayListExtra != null && stringArrayListExtra.size() > 0) {
                        i = 1;
                    }
                    DeviceStateMonitor deviceStateMonitor2 = DeviceStateMonitor.this;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Tethering ");
                    if (i != 0) {
                        str = "on";
                    }
                    sb2.append(str);
                    deviceStateMonitor2.log(sb2.toString(), true);
                    obtainMessage = DeviceStateMonitor.this.obtainMessage(5);
                    obtainMessage.arg1 = i;
                } else {
                    DeviceStateMonitor.this.log("Unexpected broadcast intent: " + intent, false);
                    return;
                }
                DeviceStateMonitor.this.sendMessage(obtainMessage);
            }
        };
        this.mBroadcastReceiver = broadcastReceiver;
        this.mPhone = phone;
        this.mFeatureFlags = featureFlags;
        ((DisplayManager) phone.getContext().getSystemService("display")).registerDisplayListener(displayListener, null);
        this.mIsPowerSaveOn = isPowerSaveModeOn();
        this.mIsCharging = isDeviceCharging();
        this.mIsScreenOn = isScreenOn();
        this.mIsRadioOn = isRadioOn();
        this.mIsAutomotiveProjectionActive = isAutomotiveProjectionActive();
        this.mIsTetheringOn = false;
        this.mIsLowDataExpected = false;
        log("DeviceStateMonitor mIsTetheringOn=" + this.mIsTetheringOn + ", mIsScreenOn=" + this.mIsScreenOn + ", mIsCharging=" + this.mIsCharging + ", mIsPowerSaveOn=" + this.mIsPowerSaveOn + ", mIsLowDataExpected=" + this.mIsLowDataExpected + ", mIsAutomotiveProjectionActive=" + this.mIsAutomotiveProjectionActive + ", mIsWifiConnected=" + this.mIsWifiConnected + ", mIsAlwaysSignalStrengthReportingEnabled=" + this.mIsAlwaysSignalStrengthReportingEnabled + ", mIsRadioOn=" + this.mIsRadioOn, false);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
        intentFilter.addAction("android.os.action.CHARGING");
        intentFilter.addAction("android.os.action.DISCHARGING");
        intentFilter.addAction("android.net.conn.TETHER_STATE_CHANGED");
        phone.getContext().registerReceiver(broadcastReceiver, intentFilter, null, phone);
        phone.mCi.registerForRilConnected(this, 0, null);
        phone.mCi.registerForAvailable(this, 6, null);
        phone.mCi.registerForOn(this, 9, null);
        phone.mCi.registerForOffOrNotAvailable(this, 10, null);
        ((ConnectivityManager) phone.getContext().getSystemService("connectivity")).registerNetworkCallback(build, networkCallback);
        ((UiModeManager) phone.getContext().getSystemService("uimode")).addOnProjectionStateChangedListener(1, phone.getContext().getMainExecutor(), new UiModeManager.OnProjectionStateChangedListener() { // from class: com.android.internal.telephony.DeviceStateMonitor$$ExternalSyntheticLambda0
            public final void onProjectionStateChanged(int i, Set set) {
                DeviceStateMonitor.this.lambda$new$0(i, set);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(int i, Set set) {
        Message obtainMessage = obtainMessage(1);
        obtainMessage.arg1 = Math.min(set.size(), 1);
        sendMessage(obtainMessage);
    }

    private boolean isLowDataExpected() {
        return ((this.mIsCharging || this.mIsTetheringOn || this.mIsScreenOn) && this.mIsRadioOn) ? false : true;
    }

    @VisibleForTesting
    public int computeCellInfoMinInterval() {
        boolean z = this.mIsScreenOn;
        if (z && !this.mIsWifiConnected) {
            return 2000;
        }
        if (z && this.mIsCharging) {
            return 2000;
        }
        return CELL_INFO_INTERVAL_LONG_MS;
    }

    private boolean shouldEnableSignalStrengthReports() {
        Rlog.d(TAG, "shouldEnableSignalStrengthReports, mIsAlwaysSignalStrengthReportingEnabled:" + this.mIsAlwaysSignalStrengthReportingEnabled + " mIsCharging:" + this.mIsCharging + " mIsScreenOn:" + this.mIsScreenOn + "mIsRadioOn" + this.mIsRadioOn);
        return (this.mIsAlwaysSignalStrengthReportingEnabled || this.mIsCharging || this.mIsScreenOn) && this.mIsRadioOn;
    }

    private boolean shouldEnableFullNetworkStateReports() {
        return shouldEnableNrTrackingIndications();
    }

    private boolean shouldEnableDataCallDormancyChangedReports() {
        return shouldEnableNrTrackingIndications();
    }

    private boolean shouldEnableLinkCapacityEstimateReports() {
        return shouldEnableHighPowerConsumptionIndications();
    }

    private boolean shouldEnablePhysicalChannelConfigReports() {
        return shouldEnableNrTrackingIndications();
    }

    private boolean shouldEnableBarringInfoReports() {
        return shouldEnableHighPowerConsumptionIndications();
    }

    public boolean shouldEnableHighPowerConsumptionIndications() {
        return (this.mIsCharging || this.mIsScreenOn || this.mIsTetheringOn || this.mIsAutomotiveProjectionActive) && this.mIsRadioOn;
    }

    private boolean shouldEnableNrTrackingIndications() {
        int i = Settings.Global.getInt(this.mPhone.getContext().getContentResolver(), "nr_nsa_tracking_screen_off_mode", 0);
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return shouldEnableHighPowerConsumptionIndications();
                }
                return true;
            }
            if (this.mPhone.getServiceState().getNrState() == 3) {
                return true;
            }
        }
        return shouldEnableHighPowerConsumptionIndications();
    }

    public void setAlwaysReportSignalStrength(boolean z) {
        Message obtainMessage = obtainMessage(8);
        obtainMessage.arg1 = z ? 1 : 0;
        sendMessage(obtainMessage);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        log("handleMessage msg=" + message, false);
        int i = message.what;
        if (i != 1000) {
            switch (i) {
                case 0:
                case 6:
                    onReset();
                    return;
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 8:
                    break;
                case 7:
                    onUpdateDeviceState(i, message.arg1 != 0);
                    return;
                case 9:
                    onUpdateDeviceState(i, true);
                    return;
                case 10:
                    onUpdateDeviceState(i, false);
                    return;
                default:
                    throw new IllegalStateException("Unexpected message arrives. msg = " + message.what);
            }
        }
        onUpdateDeviceState(i, message.arg1 != 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void onUpdateDeviceState(int r7, boolean r8) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.DeviceStateMonitor.onUpdateDeviceState(int, boolean):void");
    }

    private void onReset() {
        log("onReset.", true);
        sendDeviceState(1, this.mIsCharging);
        sendDeviceState(2, this.mIsLowDataExpected);
        sendDeviceState(0, this.mIsPowerSaveOn);
        setUnsolResponseFilter(this.mUnsolicitedResponseFilter, true);
        setLinkCapacityReportingCriteria();
        setCellInfoMinInterval(this.mCellInfoMinInterval);
    }

    private String deviceTypeToString(int i) {
        if (i == 0) {
            return "POWER_SAVE_MODE";
        }
        if (i == 1) {
            return "CHARGING_STATE";
        }
        if (i == 2) {
            return "LOW_DATA_EXPECTED";
        }
        return "UNKNOWN";
    }

    private void sendDeviceState(int i, boolean z) {
        log("send type: " + deviceTypeToString(i) + ", state=" + z, true);
        this.mPhone.mCi.sendDeviceState(i, z, null);
    }

    private void setUnsolResponseFilter(int i, boolean z) {
        if (z || i != this.mUnsolicitedResponseFilter) {
            log("old filter: " + this.mUnsolicitedResponseFilter + ", new filter: " + i, true);
            this.mPhone.mCi.setUnsolResponseFilter(i, null);
            this.mUnsolicitedResponseFilter = i;
        }
    }

    private void setLinkCapacityReportingCriteria() {
        Phone phone = this.mPhone;
        int[] iArr = LINK_CAPACITY_DOWNLINK_THRESHOLDS;
        int[] iArr2 = LINK_CAPACITY_UPLINK_THRESHOLDS;
        phone.setLinkCapacityReportingCriteria(iArr, iArr2, 1);
        this.mPhone.setLinkCapacityReportingCriteria(iArr, iArr2, 2);
        this.mPhone.setLinkCapacityReportingCriteria(iArr, iArr2, 3);
        this.mPhone.setLinkCapacityReportingCriteria(iArr, iArr2, 4);
        if (this.mPhone.getHalVersion(4).greaterOrEqual(RIL.RADIO_HAL_VERSION_1_5)) {
            this.mPhone.setLinkCapacityReportingCriteria(iArr, iArr2, 6);
        }
    }

    private void setCellInfoMinInterval(int i) {
        this.mPhone.setCellInfoMinInterval(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isPowerSaveModeOn() {
        boolean isPowerSaveMode = ((PowerManager) this.mPhone.getContext().getSystemService("power")).isPowerSaveMode();
        log("isPowerSaveModeOn=" + isPowerSaveMode, true);
        return isPowerSaveMode;
    }

    private boolean isDeviceCharging() {
        boolean isCharging = ((BatteryManager) this.mPhone.getContext().getSystemService("batterymanager")).isCharging();
        log("isDeviceCharging=" + isCharging, true);
        return isCharging;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isScreenOn() {
        Display[] displays = ((DisplayManager) this.mPhone.getContext().getSystemService("display")).getDisplays();
        if (displays != null) {
            for (Display display : displays) {
                if (display.getState() == 2) {
                    log("Screen on for display=" + display, true);
                    return true;
                }
            }
            log("Screens all off", true);
            return false;
        }
        log("No displays found", true);
        return false;
    }

    private boolean isRadioOn() {
        return this.mPhone.isRadioOn();
    }

    private boolean isAutomotiveProjectionActive() {
        UiModeManager uiModeManager = (UiModeManager) this.mPhone.getContext().getSystemService("uimode");
        if (uiModeManager == null) {
            return false;
        }
        boolean z = (uiModeManager.getActiveProjectionTypes() & 1) != 0;
        log("isAutomotiveProjectionActive=" + z, true);
        return z;
    }

    public void registerForPhysicalChannelConfigNotifChanged(Handler handler, int i, Object obj) {
        this.mPhysicalChannelConfigRegistrants.add(new Registrant(handler, i, obj));
    }

    public void unregisterForPhysicalChannelConfigNotifChanged(Handler handler) {
        this.mPhysicalChannelConfigRegistrants.remove(handler);
    }

    public void registerForSignalStrengthReportDecision(Handler handler, int i, Object obj) {
        if (!this.mFeatureFlags.oemEnabledSatelliteFlag()) {
            Rlog.d(TAG, "oemEnabledSatelliteFlag is disabled");
        } else {
            this.mSignalStrengthReportDecisionCallbackRegistrants.add(new Registrant(handler, i, obj));
        }
    }

    public void unregisterForSignalStrengthReportDecision(Handler handler) {
        if (!this.mFeatureFlags.oemEnabledSatelliteFlag()) {
            Rlog.d(TAG, "oemEnabledSatelliteFlag is disabled");
        } else {
            this.mSignalStrengthReportDecisionCallbackRegistrants.remove(handler);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void log(String str, boolean z) {
        if (z) {
            this.mLocalLog.log(str);
        }
    }

    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter, "  ");
        indentingPrintWriter.increaseIndent();
        indentingPrintWriter.println("mIsTetheringOn=" + this.mIsTetheringOn);
        indentingPrintWriter.println("mIsScreenOn=" + this.mIsScreenOn);
        indentingPrintWriter.println("mIsCharging=" + this.mIsCharging);
        indentingPrintWriter.println("mIsPowerSaveOn=" + this.mIsPowerSaveOn);
        indentingPrintWriter.println("mIsLowDataExpected=" + this.mIsLowDataExpected);
        indentingPrintWriter.println("mIsAutomotiveProjectionActive=" + this.mIsAutomotiveProjectionActive);
        indentingPrintWriter.println("mUnsolicitedResponseFilter=" + this.mUnsolicitedResponseFilter);
        indentingPrintWriter.println("mIsWifiConnected=" + this.mIsWifiConnected);
        indentingPrintWriter.println("mIsAlwaysSignalStrengthReportingEnabled=" + this.mIsAlwaysSignalStrengthReportingEnabled);
        indentingPrintWriter.println("mIsRadioOn=" + this.mIsRadioOn);
        indentingPrintWriter.println("Local logs:");
        indentingPrintWriter.increaseIndent();
        this.mLocalLog.dump(fileDescriptor, indentingPrintWriter, strArr);
        indentingPrintWriter.decreaseIndent();
        indentingPrintWriter.decreaseIndent();
        indentingPrintWriter.flush();
    }
}

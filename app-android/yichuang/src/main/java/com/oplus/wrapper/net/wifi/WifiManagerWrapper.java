package com.oplus.wrapper.net.wifi;

import android.net.wifi.SoftApCapability;
import android.net.wifi.SoftApInfo;
import android.net.wifi.WifiClient;
import android.net.wifi.WifiManager;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class WifiManagerWrapper {
    public static final String EXTRA_WIFI_AP_STATE = "wifi_state";
    public static final String WIFI_AP_STATE_CHANGED_ACTION = "android.net.wifi.WIFI_AP_STATE_CHANGED";
    public static final int WIFI_AP_STATE_DISABLED = 11;
    public static final int WIFI_AP_STATE_DISABLING = 10;
    public static final int WIFI_AP_STATE_ENABLED = 13;
    public static final int WIFI_AP_STATE_ENABLING = 12;
    public static final int WIFI_AP_STATE_FAILED = 14;
    private WifiManager.SoftApCallback mCallback;
    private SoftApCallbackWrapper mSoftApCallbackWrapper;
    private android.net.wifi.WifiManager mWifiManager;

    public WifiManagerWrapper(android.net.wifi.WifiManager manager) {
        this.mWifiManager = manager;
    }

    public boolean isWifiApEnabled() {
        return this.mWifiManager.isWifiApEnabled();
    }

    public boolean stopSoftAp() {
        return this.mWifiManager.stopSoftAp();
    }

    public int getWifiApState() {
        return this.mWifiManager.getWifiApState();
    }

    public void registerSoftApCallback(Executor executor, SoftApCallbackWrapper wrapper) {
        this.mSoftApCallbackWrapper = wrapper;
        this.mCallback = new WifiManager.SoftApCallback() { // from class: com.oplus.wrapper.net.wifi.WifiManagerWrapper.1
            public void onStateChanged(int state, int failureReason) {
                if (WifiManagerWrapper.this.mSoftApCallbackWrapper != null) {
                    WifiManagerWrapper.this.mSoftApCallbackWrapper.onStateChanged(state, failureReason);
                }
            }

            public void onConnectedClientsChanged(SoftApInfo info, List<WifiClient> clients) {
            }

            public void onInfoChanged(List<SoftApInfo> softApInfoList) {
            }

            public void onCapabilityChanged(SoftApCapability softApCapability) {
            }

            public void onBlockedClientConnecting(WifiClient client, int blockedReason) {
            }
        };
        this.mWifiManager.registerSoftApCallback(executor, this.mCallback);
    }

    public void unregisterSoftApCallback(SoftApCallbackWrapper wrapper) {
        if (this.mCallback != null) {
            this.mWifiManager.unregisterSoftApCallback(this.mCallback);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface SoftApCallbackWrapper {
        default void onStateChanged(int state, int failureReason) {
        }
    }
}

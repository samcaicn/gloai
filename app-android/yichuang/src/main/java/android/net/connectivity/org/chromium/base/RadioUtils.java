package android.net.connectivity.org.chromium.base;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.connectivity.org.chromium.base.compat.ApiHelperForM;
import android.net.connectivity.org.chromium.base.compat.ApiHelperForP;
import android.net.connectivity.org.jni_zero.JNINamespace;
import android.os.Process;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;

@JNINamespace("base::android")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class RadioUtils {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static Boolean sHaveAccessNetworkState;
    private static Boolean sHaveAccessWifiState;

    private RadioUtils() {
    }

    private static boolean isSupported() {
        return haveAccessNetworkState() && haveAccessWifiState();
    }

    private static boolean haveAccessNetworkState() {
        if (sHaveAccessNetworkState == null) {
            sHaveAccessNetworkState = Boolean.valueOf(ApiCompatibilityUtils.checkPermission(ContextUtils.getApplicationContext(), "android.permission.ACCESS_NETWORK_STATE", Process.myPid(), Process.myUid()) == 0);
        }
        return sHaveAccessNetworkState.booleanValue();
    }

    private static boolean haveAccessWifiState() {
        if (sHaveAccessWifiState == null) {
            sHaveAccessWifiState = Boolean.valueOf(ApiCompatibilityUtils.checkPermission(ContextUtils.getApplicationContext(), "android.permission.ACCESS_WIFI_STATE", Process.myPid(), Process.myUid()) == 0);
        }
        return sHaveAccessWifiState.booleanValue();
    }

    private static boolean isWifiConnected() {
        TraceEvent te = TraceEvent.scoped("RadioUtils::isWifiConnected");
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) ContextUtils.getApplicationContext().getSystemService("connectivity");
            Network network = ApiHelperForM.getActiveNetwork(connectivityManager);
            if (network != null) {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
                if (networkCapabilities != null) {
                    boolean hasTransport = networkCapabilities.hasTransport(1);
                    if (te != null) {
                        te.close();
                    }
                    return hasTransport;
                }
                if (te != null) {
                    te.close();
                }
                return false;
            }
            if (te != null) {
                te.close();
            }
            return false;
        } catch (Throwable th) {
            if (te != null) {
                try {
                    te.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    private static int getCellSignalLevel() {
        TraceEvent te = TraceEvent.scoped("RadioUtils::getCellSignalLevel");
        try {
            TelephonyManager telephonyManager = (TelephonyManager) ContextUtils.getApplicationContext().getSystemService("phone");
            int level = -1;
            try {
                SignalStrength signalStrength = ApiHelperForP.getSignalStrength(telephonyManager);
                if (signalStrength != null) {
                    level = signalStrength.getLevel();
                }
            } catch (SecurityException e) {
            }
            if (te != null) {
                te.close();
            }
            return level;
        } catch (Throwable th) {
            if (te != null) {
                try {
                    te.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    private static int getCellDataActivity() {
        TraceEvent te = TraceEvent.scoped("RadioUtils::getCellDataActivity");
        try {
            TelephonyManager telephonyManager = (TelephonyManager) ContextUtils.getApplicationContext().getSystemService("phone");
            try {
                int dataActivity = telephonyManager.getDataActivity();
                if (te != null) {
                    te.close();
                }
                return dataActivity;
            } catch (SecurityException e) {
                if (te != null) {
                    te.close();
                    return -1;
                }
                return -1;
            }
        } catch (Throwable th) {
            if (te != null) {
                try {
                    te.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}

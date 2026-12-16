package org.chromium.base;

import WV.AbstractC0721ah;
import WV.K2;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Process;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RadioUtils {
    public static Boolean a;
    public static Boolean b;

    public static int getCellDataActivity() {
        TraceEvent i = TraceEvent.i("RadioUtils::getCellDataActivity", null);
        try {
            try {
                int dataActivity = ((TelephonyManager) AbstractC0721ah.a.getSystemService("phone")).getDataActivity();
                if (i != null) {
                    i.close();
                }
                return dataActivity;
            } catch (SecurityException unused) {
                if (i != null) {
                    i.close();
                    return -1;
                }
                return -1;
            }
        } catch (Throwable th) {
            if (i != null) {
                try {
                    i.close();
                } catch (Throwable unused2) {
                }
            }
            throw th;
        }
    }

    public static int getCellSignalLevel() {
        TraceEvent i = TraceEvent.i("RadioUtils::getCellSignalLevel", null);
        try {
            int i2 = -1;
            try {
                SignalStrength signalStrength = ((TelephonyManager) AbstractC0721ah.a.getSystemService("phone")).getSignalStrength();
                if (signalStrength != null) {
                    i2 = signalStrength.getLevel();
                }
            } catch (SecurityException unused) {
            }
            if (i != null) {
                i.close();
            }
            return i2;
        } catch (Throwable th) {
            if (i != null) {
                try {
                    i.close();
                } catch (Throwable unused2) {
                }
            }
            throw th;
        }
    }

    public static boolean isSupported() {
        boolean z;
        boolean z2;
        if (a == null) {
            if (K2.a(AbstractC0721ah.a, "android.permission.ACCESS_NETWORK_STATE", Process.myPid(), Process.myUid()) == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            a = Boolean.valueOf(z2);
        }
        if (a.booleanValue()) {
            if (b == null) {
                if (K2.a(AbstractC0721ah.a, "android.permission.ACCESS_WIFI_STATE", Process.myPid(), Process.myUid()) == 0) {
                    z = true;
                } else {
                    z = false;
                }
                b = Boolean.valueOf(z);
            }
            if (b.booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static boolean isWifiConnected() {
        TraceEvent i = TraceEvent.i("RadioUtils::isWifiConnected", null);
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) AbstractC0721ah.a.getSystemService("connectivity");
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null) {
                if (i != null) {
                    i.close();
                }
                return false;
            }
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
            if (networkCapabilities == null) {
                if (i != null) {
                    i.close();
                }
                return false;
            }
            boolean hasTransport = networkCapabilities.hasTransport(1);
            if (i != null) {
                i.close();
            }
            return hasTransport;
        } catch (Throwable th) {
            if (i != null) {
                try {
                    i.close();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }
}

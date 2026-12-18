package com.bytedance.bdinstall.i_;

import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.openbroadcast.plugin.SystemHookUtils;
import com.bytedance.bdinstall.ai;
import com.bytedance.bdinstall.q;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;
import java.util.List;
import java.util.Locale;

/* compiled from: DefaultSensitiveInterceptor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b extends a {
    private ai a;

    public void a(ai aiVar) {
        this.a = aiVar;
    }

    public String a(int i) {
        return SystemHookUtils.getImeiBySlot(this.a.ab(), i, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public String b(int i) {
        return SystemHookUtils.getMeidBySlot(this.a.ab(), i, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public WifiInfo a() {
        return SystemHookUtils.getConnectionInfo((WifiManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSystemService("wifi"), WifiManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public String a(WifiInfo wifiInfo) {
        return wifiInfo != null ? SystemHookUtils.getSSID(wifiInfo, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : "";
    }

    public String b(WifiInfo wifiInfo) {
        return wifiInfo != null ? SystemHookUtils.getMacAddress(wifiInfo, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : "";
    }

    public byte[] a(NetworkInterface networkInterface) {
        if (networkInterface != null) {
            try {
                return SystemHookUtils.getHardwareAddress(networkInterface, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            } catch (SocketException e) {
                e.printStackTrace();
            }
        }
        return new byte[0];
    }

    public Enumeration<NetworkInterface> b() {
        try {
            return NetworkInterface.getNetworkInterfaces();
        } catch (SocketException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<SubscriptionInfo> c() {
        if (Build.VERSION.SDK_INT >= 22) {
            return SystemHookUtils.getActiveSubscriptionInfoList(SubscriptionManager.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return null;
    }

    public String a(SubscriptionInfo subscriptionInfo) {
        return Build.VERSION.SDK_INT >= 22 ? SystemHookUtils.getIccId(subscriptionInfo, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : "";
    }

    public String d() {
        return SystemHookUtils.getDeviceID(this.a.ab(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public String e() {
        try {
            return this.a.ab().getSimSerialNumber();
        } catch (SecurityException unused) {
            q.a("getSSN , no permission, ignore");
            return "";
        }
    }

    public String f() {
        return this.a.ab().getNetworkOperator();
    }

    public String g() {
        return this.a.ab().getNetworkOperatorName();
    }

    public String h() {
        return this.a.ab().getSimCountryIso();
    }

    public String i() {
        return Locale.getDefault().getCountry();
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String j() {
        /*
            r8 = this;
            r0 = 28
            r1 = 18
            r2 = 0
            int r3 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4f
            if (r3 < r1) goto L43
            java.util.UUID r3 = new java.util.UUID     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4f
            r4 = -1301668207276963122(0xedef8ba979d64ace, double:-3.563403477674908E221)
            r6 = -6645017420763422227(0xa3c827dcd51d21ed, double:-2.5964014370906125E-136)
            r3.<init>(r4, r6)     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4f
            android.media.MediaDrm r4 = new android.media.MediaDrm     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4f
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4f
            java.lang.String r2 = "deviceUniqueId"
            byte[] r2 = r4.getPropertyByteArray(r2)     // Catch: java.lang.Exception -> L41 java.lang.Throwable -> L75
            java.lang.String r2 = com.bytedance.bdinstall.au.a(r2)     // Catch: java.lang.Exception -> L41 java.lang.Throwable -> L75
            int r3 = android.os.Build.VERSION.SDK_INT
            if (r3 < r0) goto L34
            r4.close()     // Catch: java.lang.Exception -> L2f
            goto L40
        L2f:
            r0 = move-exception
            r0.printStackTrace()
            goto L40
        L34:
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 < r1) goto L40
            r4.release()     // Catch: java.lang.Exception -> L3c
            goto L40
        L3c:
            r0 = move-exception
            r0.printStackTrace()
        L40:
            return r2
        L41:
            r2 = move-exception
            goto L52
        L43:
            int r2 = android.os.Build.VERSION.SDK_INT
            if (r2 < r0) goto L48
            goto L72
        L48:
            int r0 = android.os.Build.VERSION.SDK_INT
            goto L72
        L4b:
            r3 = move-exception
            r4 = r2
            r2 = r3
            goto L76
        L4f:
            r3 = move-exception
            r4 = r2
            r2 = r3
        L52:
            r2.printStackTrace()     // Catch: java.lang.Throwable -> L75
            int r2 = android.os.Build.VERSION.SDK_INT
            if (r2 < r0) goto L64
            if (r4 == 0) goto L72
            r4.close()     // Catch: java.lang.Exception -> L5f
            goto L72
        L5f:
            r0 = move-exception
            r0.printStackTrace()
            goto L72
        L64:
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 < r1) goto L72
            if (r4 == 0) goto L72
            r4.release()     // Catch: java.lang.Exception -> L6e
            goto L72
        L6e:
            r0 = move-exception
            r0.printStackTrace()
        L72:
            java.lang.String r0 = ""
            return r0
        L75:
            r2 = move-exception
        L76:
            int r3 = android.os.Build.VERSION.SDK_INT
            if (r3 < r0) goto L85
            if (r4 == 0) goto L93
            r4.close()     // Catch: java.lang.Exception -> L80
            goto L93
        L80:
            r0 = move-exception
            r0.printStackTrace()
            goto L93
        L85:
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 < r1) goto L93
            if (r4 == 0) goto L93
            r4.release()     // Catch: java.lang.Exception -> L8f
            goto L93
        L8f:
            r0 = move-exception
            r0.printStackTrace()
        L93:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdinstall.i_.b.j():java.lang.String");
    }
}

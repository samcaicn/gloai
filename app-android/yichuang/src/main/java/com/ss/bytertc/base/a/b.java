package com.ss.bytertc.base.a;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.bytedance.android.openbroadcast.plugin.NetWorkUtilsHook;
import com.volcengine.zeus.receiver.PluginBroadcastReceiver;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: NetworkUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b {
    private static InterfaceC0042b a;

    /* compiled from: NetworkUtils.java */
    /* renamed from: com.ss.bytertc.base.a.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface InterfaceC0042b {
        a a();
    }

    /* compiled from: NetworkUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum a {
        UNKNOWN(-1),
        NONE(0),
        MOBILE(1),
        MOBILE_2G(2),
        MOBILE_3G(3),
        WIFI(4),
        MOBILE_4G(5),
        MOBILE_5G(6);

        final int i;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }

        a(int i) {
            this.i = i;
        }

        public boolean a() {
            return this != NONE;
        }
    }

    public static void registerReceiver(Context context, PluginBroadcastReceiver pluginBroadcastReceiver) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (pluginBroadcastReceiver == null || context2 == null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        intentFilter.addAction("android.net.wifi.STATE_CHANGE");
        ZeusTransformUtils.registerReceiver((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), pluginBroadcastReceiver, intentFilter, "com.byted.broadcast.lite");
    }

    public static void unregisterReceiver(Context context, PluginBroadcastReceiver pluginBroadcastReceiver) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (pluginBroadcastReceiver == null || context2 == null) {
            return;
        }
        ZeusTransformUtils.unregisterReceiver((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), pluginBroadcastReceiver, "com.byted.broadcast.lite");
    }

    public static a a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        InterfaceC0042b interfaceC0042b = a;
        if (interfaceC0042b != null && interfaceC0042b.a() != a.NONE) {
            return a.a();
        }
        try {
            NetworkInfo activeNetworkInfo = NetWorkUtilsHook.getActiveNetworkInfo((ConnectivityManager) ZeusTransformUtils.preCheckCast(context2.getSystemService("connectivity"), ConnectivityManager.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
            if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                int type = activeNetworkInfo.getType();
                if (1 == type) {
                    return a.WIFI;
                }
                if (type == 0) {
                    switch (b(context2)) {
                        case 0:
                            return a.UNKNOWN;
                        case 1:
                        case 2:
                        case 4:
                        case 7:
                        case 11:
                        case 16:
                            return a.MOBILE_2G;
                        case 3:
                        case 5:
                        case 6:
                        case 8:
                        case 9:
                        case 10:
                        case 12:
                        case 14:
                        case 15:
                        case 17:
                            return a.MOBILE_3G;
                        case 13:
                        case 18:
                            return a.MOBILE_4G;
                        case 19:
                        default:
                            return a.UNKNOWN;
                        case 20:
                            return a.MOBILE_5G;
                    }
                }
                return a.MOBILE;
            }
            return a.NONE;
        } catch (Throwable unused) {
            return a.UNKNOWN;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int b(android.content.Context r11) {
        /*
            java.lang.String r0 = "BPEA_Test"
            java.lang.Class<android.content.Context> r1 = android.content.Context.class
            java.lang.String r2 = "com.byted.broadcast.lite"
            java.lang.Object r11 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r11, r1, r2)
            android.content.Context r11 = (android.content.Context) r11
            java.lang.String r1 = "phone"
            java.lang.Object r11 = r11.getSystemService(r1)
            java.lang.Class<android.telephony.TelephonyManager> r1 = android.telephony.TelephonyManager.class
            java.lang.Object r11 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r11, r1, r2)
            android.telephony.TelephonyManager r11 = (android.telephony.TelephonyManager) r11
            r1 = -1
            java.lang.String r3 = "com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry"
            java.lang.Class r3 = com.volcengine.zeus.transform.ZeusTransformUtils.forName(r3, r2)     // Catch: java.lang.Exception -> L8c
            java.lang.String r4 = "com.bytedance.bpea.basics.Cert"
            java.lang.Class r4 = com.volcengine.zeus.transform.ZeusTransformUtils.forName(r4, r2)     // Catch: java.lang.Exception -> L8c
            java.lang.String r5 = "com.bytedance.bpea.cert.token.TokenCert"
            java.lang.Class r5 = com.volcengine.zeus.transform.ZeusTransformUtils.forName(r5, r2)     // Catch: java.lang.Exception -> L8c
            if (r3 == 0) goto L8a
            if (r4 == 0) goto L8a
            if (r5 == 0) goto L8a
            java.lang.String r6 = "getNetworkType"
            r7 = 2
            java.lang.Class[] r8 = new java.lang.Class[r7]     // Catch: java.lang.Exception -> L8c
            java.lang.Class<android.telephony.TelephonyManager> r9 = android.telephony.TelephonyManager.class
            r10 = 0
            r8[r10] = r9     // Catch: java.lang.Exception -> L8c
            r9 = 1
            r8[r9] = r4     // Catch: java.lang.Exception -> L8c
            java.lang.reflect.Method r3 = r3.getDeclaredMethod(r6, r8)     // Catch: java.lang.Exception -> L8c
            java.lang.String r4 = "with"
            java.lang.Class[] r6 = new java.lang.Class[r9]     // Catch: java.lang.Exception -> L8c
            java.lang.Class<java.lang.String> r8 = java.lang.String.class
            r6[r10] = r8     // Catch: java.lang.Exception -> L8c
            java.lang.reflect.Method r4 = r5.getDeclaredMethod(r4, r6)     // Catch: java.lang.Exception -> L8c
            if (r3 == 0) goto L8a
            if (r4 == 0) goto L8a
            java.lang.Object[] r5 = new java.lang.Object[r7]     // Catch: java.lang.Exception -> L8c
            r5[r10] = r11     // Catch: java.lang.Exception -> L8c
            java.lang.Object[] r6 = new java.lang.Object[r9]     // Catch: java.lang.Exception -> L8c
            java.lang.String r7 = "bpea-rtc_generic_device_info"
            r6[r10] = r7     // Catch: java.lang.Exception -> L8c
            r7 = 0
            java.lang.Object r4 = r4.invoke(r7, r6)     // Catch: java.lang.Exception -> L8c
            r5[r9] = r4     // Catch: java.lang.Exception -> L8c
            java.lang.Object r3 = r3.invoke(r7, r5)     // Catch: java.lang.Exception -> L8c
            java.lang.Class<java.lang.Integer> r4 = java.lang.Integer.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r2)     // Catch: java.lang.Exception -> L8c
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch: java.lang.Exception -> L8c
            int r2 = r2.intValue()     // Catch: java.lang.Exception -> L8c
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L8d
            r3.<init>()     // Catch: java.lang.Exception -> L8d
            java.lang.String r4 = "BPEA get network_type: "
            r3.append(r4)     // Catch: java.lang.Exception -> L8d
            r3.append(r2)     // Catch: java.lang.Exception -> L8d
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Exception -> L8d
            com.ss.bytertc.engine.utils.c.a(r0, r3)     // Catch: java.lang.Exception -> L8d
            goto L92
        L8a:
            r2 = -1
            goto L92
        L8c:
            r2 = -1
        L8d:
            java.lang.String r3 = "BPEA not exist"
            com.ss.bytertc.engine.utils.c.a(r0, r3)
        L92:
            if (r2 != r1) goto Lb4
            int r11 = r11.getNetworkType()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            int r2 = r11.intValue()
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r1 = "system get network_type: "
            r11.append(r1)
            r11.append(r2)
            java.lang.String r11 = r11.toString()
            com.ss.bytertc.engine.utils.c.a(r0, r11)
        Lb4:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.bytertc.base.a.b.b(android.content.Context):int");
    }
}

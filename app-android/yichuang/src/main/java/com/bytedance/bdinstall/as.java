package com.bytedance.bdinstall;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.os.Build;
import android.telephony.SubscriptionInfo;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.openbroadcast.plugin.SystemHookUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import me.ele.lancet.base.annotations.Insert;
import me.ele.lancet.base.annotations.TargetClass;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: SstInfoCompat.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class as {
    private static af b = new a();
    private static final AtomicBoolean c = new AtomicBoolean(false);
    private static volatile String d = null;
    public static final ConcurrentHashMap<String, af> a = new ConcurrentHashMap<>();

    static /* synthetic */ WifiInfo a(Context context, ai aiVar) {
        return b((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), aiVar);
    }

    public static af a(String str) {
        af afVar = (af) ZeusTransformUtils.preCheckCast(a.get(str), af.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return afVar != null ? afVar : b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(String str, af afVar) {
        af afVar2 = (af) ZeusTransformUtils.wrapperContextForParams(afVar, af.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ConcurrentHashMap<String, af> concurrentHashMap = a;
        if (concurrentHashMap.containsKey(str)) {
            return;
        }
        concurrentHashMap.put(str, afVar2);
    }

    /* compiled from: SstInfoCompat.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static final class a implements af {
        @Override // com.bytedance.bdinstall.af
        public String c(Context context, ai aiVar) {
            return a(this, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), aiVar);
        }

        private a() {
        }

        @Override // com.bytedance.bdinstall.af
        public String b(Context context, ai aiVar) {
            try {
                if (!com.bytedance.bdinstall.l.h.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) || !as.c.compareAndSet(false, true)) {
                    if (!as.c.get()) {
                        return null;
                    }
                    q.a("getDefaultImeiOrMeid# get Meid from memory cache： " + as.d);
                    return as.d;
                }
                return aiVar.aa().d();
            } catch (Exception unused) {
                q.b("no get_phone_state permission,getDeviceId return null");
                return null;
            }
        }

        @Override // com.bytedance.bdinstall.af
        public String a(Context context, ai aiVar) {
            byte[] a;
            WifiInfo a2 = as.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), aiVar);
            com.bytedance.bdinstall.i.b aa = aiVar.aa();
            String b = aa.b(a2);
            if (!"02:00:00:00:00:00".equals(b) && !TextUtils.isEmpty(b)) {
                return b;
            }
            try {
                Enumeration<NetworkInterface> b2 = aa.b();
                String a3 = a();
                while (b2.hasMoreElements()) {
                    NetworkInterface networkInterface = (NetworkInterface) ZeusTransformUtils.preCheckCast(b2.nextElement(), NetworkInterface.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (networkInterface.getName().equals(a3) && (a = aa.a(networkInterface)) != null && a.length != 0) {
                        StringBuilder sb = new StringBuilder();
                        for (byte b3 : a) {
                            sb.append(String.format("%02X:", Byte.valueOf(b3)));
                        }
                        if (sb.length() > 0) {
                            sb.deleteCharAt(sb.length() - 1);
                        }
                        return sb.toString();
                    }
                }
                return b;
            } catch (Exception e) {
                e.printStackTrace();
                return b;
            }
        }

        @Override // com.bytedance.bdinstall.af
        public String a(Context context, int i, ai aiVar) {
            return aiVar.aa().b(i);
        }

        @Override // com.bytedance.bdinstall.af
        public String b(Context context, int i, ai aiVar) {
            return aiVar.aa().a(i);
        }

        @Override // com.bytedance.bdinstall.af
        public String a(Context context, int i) {
            String str = (String) ZeusTransformUtils.preCheckCast(a(i, "getDeviceId", (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            q.a("getDeviceId  deviceId=" + str);
            return str;
        }

        @Override // com.bytedance.bdinstall.af
        public String[] d(Context context, ai aiVar) {
            com.bytedance.bdinstall.i.b aa = aiVar.aa();
            try {
                if (Build.VERSION.SDK_INT < 22) {
                    return new String[]{aa.e()};
                }
                try {
                    List<SubscriptionInfo> c = aa.c();
                    if (c != null && !c.isEmpty()) {
                        String[] strArr = new String[c.size()];
                        for (int i = 0; i < c.size(); i++) {
                            strArr[i] = aa.a((SubscriptionInfo) ZeusTransformUtils.preCheckCast(c.get(i), SubscriptionInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                        }
                        return strArr;
                    }
                    return new String[0];
                } catch (SecurityException unused) {
                    q.a("getSSN , no permission, ignore");
                    return null;
                }
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        }

        private static Object a(int i, String str, Context context) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSystemService("phone"), TelephonyManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (Build.VERSION.SDK_INT < 21) {
                    return null;
                }
                Method method = telephonyManager.getClass().getMethod(str, a(str));
                if (i >= 0) {
                    return method.invoke(telephonyManager, Integer.valueOf(i));
                }
                return null;
            } catch (Exception e) {
                e.printStackTrace();
                q.b(e.getMessage(), e);
                return null;
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
        
            com.bytedance.bdinstall.q.a("length:" + r0.length);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private static java.lang.Class<?>[] a(java.lang.String r6) {
            /*
                r0 = 0
                java.lang.Class<android.telephony.TelephonyManager> r1 = android.telephony.TelephonyManager.class
                java.lang.reflect.Method[] r1 = r1.getDeclaredMethods()     // Catch: java.lang.Exception -> L38
                int r2 = r1.length     // Catch: java.lang.Exception -> L38
                r3 = 0
            L9:
                if (r3 >= r2) goto L43
                r4 = r1[r3]     // Catch: java.lang.Exception -> L38
                java.lang.String r5 = r4.getName()     // Catch: java.lang.Exception -> L38
                boolean r5 = r6.equals(r5)     // Catch: java.lang.Exception -> L38
                if (r5 == 0) goto L35
                java.lang.Class[] r0 = r4.getParameterTypes()     // Catch: java.lang.Exception -> L38
                int r4 = r0.length     // Catch: java.lang.Exception -> L38
                r5 = 1
                if (r4 < r5) goto L35
                java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L38
                r6.<init>()     // Catch: java.lang.Exception -> L38
                java.lang.String r1 = "length:"
                r6.append(r1)     // Catch: java.lang.Exception -> L38
                int r1 = r0.length     // Catch: java.lang.Exception -> L38
                r6.append(r1)     // Catch: java.lang.Exception -> L38
                java.lang.String r6 = r6.toString()     // Catch: java.lang.Exception -> L38
                com.bytedance.bdinstall.q.a(r6)     // Catch: java.lang.Exception -> L38
                goto L43
            L35:
                int r3 = r3 + 1
                goto L9
            L38:
                r6 = move-exception
                r6.printStackTrace()
                java.lang.String r1 = r6.getMessage()
                com.bytedance.bdinstall.q.b(r1, r6)
            L43:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdinstall.as.a.a(java.lang.String):java.lang.Class[]");
        }

        private static String a() {
            try {
                String str = (String) ZeusTransformUtils.preCheckCast(com.bytedance.bdinstall.l.u.a("wifi.interface"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                return TextUtils.isEmpty(str) ? "wlan0" : str;
            } catch (Exception e) {
                e.printStackTrace();
                return "wlan0";
            }
        }

        @Override // com.bytedance.bdinstall.af
        public JSONArray a(Context context) {
            JSONArray jSONArray = new JSONArray();
            try {
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (NetworkInterface.getNetworkInterfaces() == null) {
                return new JSONArray();
            }
            Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
            while (it.hasNext()) {
                NetworkInterface networkInterface = (NetworkInterface) ZeusTransformUtils.preCheckCast(it.next(), NetworkInterface.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                String name = networkInterface.getName();
                if ("dummy0".equals(name) || "wlan0".equals(name)) {
                    Iterator it2 = Collections.list(networkInterface.getInetAddresses()).iterator();
                    while (it2.hasNext()) {
                        String hostAddress = ((InetAddress) ZeusTransformUtils.preCheckCast(it2.next(), InetAddress.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getHostAddress();
                        if (!TextUtils.isEmpty(hostAddress)) {
                            if (!(hostAddress.indexOf(58) < 0)) {
                                int indexOf = hostAddress.indexOf(37);
                                if ("dummy0".equals(name)) {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("type", "client_tun");
                                    if (indexOf >= 0) {
                                        hostAddress = hostAddress.substring(0, indexOf);
                                    }
                                    jSONObject.put("value", hostAddress.toUpperCase());
                                    jSONArray.put(jSONObject);
                                } else if ("wlan0".equals(name) || "fe80".equalsIgnoreCase(hostAddress.split("::")[0])) {
                                    JSONObject jSONObject2 = new JSONObject();
                                    jSONObject2.put("type", "client_anpi");
                                    if (indexOf >= 0) {
                                        hostAddress = hostAddress.substring(0, indexOf);
                                    }
                                    jSONObject2.put("value", hostAddress.toUpperCase());
                                    jSONArray.put(jSONObject2);
                                }
                            }
                        }
                    }
                }
            }
            return jSONArray;
        }

        @TargetClass("com.bytedance.bdinstall.SstInfoCompat$DefaultProvider")
        @Insert("getSerial")
        public static String a(a aVar, Context context, ai aiVar) {
            return SystemHookUtils.getSerial("");
        }
    }

    private static WifiInfo b(Context context, ai aiVar) {
        WifiInfo a2;
        String a3;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 == null) {
            return null;
        }
        try {
            com.bytedance.bdinstall.i.b aa = aiVar.aa();
            a2 = aa.a();
            a3 = aa.a(a2);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (((ConnectivityManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSystemService("connectivity"), ConnectivityManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getNetworkInfo(1).getState() != NetworkInfo.State.CONNECTED || a3 == null) {
            return null;
        }
        return a2;
    }
}

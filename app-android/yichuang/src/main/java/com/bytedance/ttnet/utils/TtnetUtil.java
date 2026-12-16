package com.bytedance.ttnet.utils;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.frameworks.baselib.network.http.util.BoeUtils;
import com.bytedance.frameworks.baselib.network.http.util.LRUCache;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class TtnetUtil {
    private static final String LOG_TAG = "TtnetUtil";
    private static volatile boolean mDisableOkHttpDispatch = false;

    private TtnetUtil() {
    }

    public static void enableOkhttpBoeProxy(boolean z) {
        BoeUtils.enableOkhttpBoeProxy(z);
    }

    public static boolean getDisableOkHttpDispatch() {
        return mDisableOkHttpDispatch;
    }

    public static boolean inCookieHostList(String str, List<String> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!StringUtils.isEmpty(str) && !Lists.isEmpty(list2)) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (!StringUtils.isEmpty(str2) && str.endsWith(str2)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0032, code lost:
    
        if (r2 == null) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String outputThrowableStackTrace(java.lang.Throwable r3) {
        /*
            r0 = 0
            if (r3 != 0) goto L4
            return r0
        L4:
            java.io.StringWriter r1 = new java.io.StringWriter     // Catch: java.lang.Throwable -> L2d
            r1.<init>()     // Catch: java.lang.Throwable -> L2d
            java.io.PrintWriter r2 = new java.io.PrintWriter     // Catch: java.lang.Throwable -> L2d
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L2d
            r3.printStackTrace(r2)     // Catch: java.lang.Throwable -> L2b
            java.lang.Throwable r3 = r3.getCause()     // Catch: java.lang.Throwable -> L2b
            if (r3 == 0) goto L23
            r3.printStackTrace(r2)     // Catch: java.lang.Throwable -> L2b
            java.lang.Throwable r3 = r3.getCause()     // Catch: java.lang.Throwable -> L2b
            if (r3 == 0) goto L23
            r3.printStackTrace(r2)     // Catch: java.lang.Throwable -> L2b
        L23:
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L2b
        L27:
            r2.close()
            goto L35
        L2b:
            r3 = move-exception
            goto L2f
        L2d:
            r3 = move-exception
            r2 = r0
        L2f:
            r3.printStackTrace()     // Catch: java.lang.Throwable -> L36
            if (r2 == 0) goto L35
            goto L27
        L35:
            return r0
        L36:
            r3 = move-exception
            if (r2 == 0) goto L3c
            r2.close()
        L3c:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ttnet.utils.TtnetUtil.outputThrowableStackTrace(java.lang.Throwable):java.lang.String");
    }

    public static void parseShareCookieHostList(String str, List<String> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (StringUtils.isEmpty(str) || list2 == null) {
            return;
        }
        for (String str2 : str.split(",")) {
            if (!StringUtils.isEmpty(str2) && !inCookieHostList(str2, list2)) {
                list2.add(str2.trim());
            }
        }
    }

    public static void safeAddInterceptorInRetrofitCache(LRUCache<String, Retrofit> lRUCache, Interceptor interceptor) {
        Interceptor interceptor2 = (Interceptor) ZeusTransformUtils.wrapperContextForParams(interceptor, Interceptor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (lRUCache == null || lRUCache.size() <= 0) {
            return;
        }
        Map<String, Retrofit> map = lRUCache.map();
        Collection<Retrofit> values = map.values();
        synchronized (map) {
            Iterator<Retrofit> it = values.iterator();
            while (it.hasNext()) {
                List<Interceptor> interceptors = ((Retrofit) ZeusTransformUtils.preCheckCast(it.next(), Retrofit.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).interceptors();
                if (interceptors != null && !interceptors.contains(interceptor2)) {
                    interceptors.add(interceptor2);
                }
            }
        }
    }

    public static void safeRemoveInterceptorInRetrofitCache(LRUCache<String, Retrofit> lRUCache, Interceptor interceptor) {
        Interceptor interceptor2 = (Interceptor) ZeusTransformUtils.wrapperContextForParams(interceptor, Interceptor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (lRUCache == null || lRUCache.size() <= 0) {
            return;
        }
        Map<String, Retrofit> map = lRUCache.map();
        Collection<Retrofit> values = map.values();
        synchronized (map) {
            Iterator<Retrofit> it = values.iterator();
            while (it.hasNext()) {
                List<Interceptor> interceptors = ((Retrofit) ZeusTransformUtils.preCheckCast(it.next(), Retrofit.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).interceptors();
                if (interceptors != null) {
                    interceptors.remove(interceptor2);
                }
            }
        }
    }

    public static void setBroadcastReceiverEnabled(Context context, Class<? extends BroadcastReceiver> cls, boolean z) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int i = z ? 1 : 2;
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(z ? "enabling" : "disabling");
            sb.append(" connectivity receiver");
            Logger.d(LOG_TAG, sb.toString());
            ZeusTransformUtils.setComponentEnabledSetting(context2.getPackageManager(), new ComponentName(context2, cls), i, 1);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void setDisableOkHttpDispatch(boolean z) {
        mDisableOkHttpDispatch = z;
    }

    public static void setOkhttpBypassBoeJson(String str) {
        BoeUtils.setOkhttpBypassBoeJson(str);
    }

    public static boolean splitStringIntoKeyValuePairs(String str, String str2, String str3, List<Pair<String, String>> list) {
        String[] split;
        String[] split2;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || list2 == null || (split = str.split(str2)) == null) {
            return false;
        }
        for (int i = 0; i < split.length; i++) {
            if (!TextUtils.isEmpty(split[i]) && (split2 = split[i].trim().split(str3)) != null && split2.length == 2 && !TextUtils.isEmpty(split2[0]) && !TextUtils.isEmpty(split2[1])) {
                list2.add(new Pair(split2[0].trim(), split2[1].trim()));
            }
        }
        return list2.size() != 0;
    }
}

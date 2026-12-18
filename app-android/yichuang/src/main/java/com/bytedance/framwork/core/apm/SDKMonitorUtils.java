package com.bytedance.framwork.core.apm;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.framwork.core.apm.SDKMonitor;
import glide.e_.a.a.a;
import glide.h_.b.a.d.f;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class SDKMonitorUtils {
    public static ConcurrentHashMap<String, SDKMonitor> a = new ConcurrentHashMap<>();
    public static ConcurrentHashMap<String, List<String>> b = new ConcurrentHashMap<>();
    public static ConcurrentHashMap<String, List<String>> c = new ConcurrentHashMap<>();

    public static List<String> convertReportUrl(List<String> list) {
        LinkedList linkedList = new LinkedList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            try {
                linkedList.add(("https://" + new URL(it.next()).getHost()) + "/monitor/collect/");
            } catch (MalformedURLException e) {
                e.printStackTrace();
            }
        }
        return linkedList;
    }

    public static SDKMonitor getInstance(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (a.get(str) == null) {
                synchronized (SDKMonitorUtils.class) {
                    if (a.get(str) == null) {
                        a.put(str, new SDKMonitor(str));
                    }
                }
            }
            return a.get(str);
        }
        throw new IllegalArgumentException("param 'aid' is not allowed to assigned empty string");
    }

    public static synchronized void initMonitor(Context context, String str, JSONObject jSONObject, SDKMonitor.IGetExtendParams iGetExtendParams) {
        synchronized (SDKMonitorUtils.class) {
            initMonitor(context, str, jSONObject, false, true, iGetExtendParams);
        }
    }

    public static synchronized void setConfigUrl(String str, List<String> list) {
        synchronized (SDKMonitorUtils.class) {
            if (!TextUtils.isEmpty(str) && !glide.b(list)) {
                c.put(str, list);
            }
        }
    }

    public static synchronized void setDefaultReportUrl(String str, List<String> list) {
        synchronized (SDKMonitorUtils.class) {
            if (!TextUtils.isEmpty(str) && !glide.b(list)) {
                b.put(str, list);
            }
        }
    }

    public static synchronized void initMonitor(Context context, String str, JSONObject jSONObject, boolean z, SDKMonitor.IGetExtendParams iGetExtendParams) {
        synchronized (SDKMonitorUtils.class) {
            initMonitor(context, str, jSONObject, z, true, iGetExtendParams);
        }
    }

    public static synchronized void initMonitor(Context context, String str, JSONObject jSONObject, boolean z, boolean z2, SDKMonitor.IGetExtendParams iGetExtendParams) {
        synchronized (SDKMonitorUtils.class) {
            initMonitor(context, str, "", jSONObject, z, z2, iGetExtendParams);
        }
    }

    public static synchronized void initMonitor(Context context, String str, String str2, JSONObject jSONObject, boolean z, SDKMonitor.IGetExtendParams iGetExtendParams) {
        synchronized (SDKMonitorUtils.class) {
            initMonitor(context, str, str2, jSONObject, z, true, iGetExtendParams);
        }
    }

    public static synchronized void initMonitor(Context context, String str, String str2, JSONObject jSONObject, boolean z, boolean z2, SDKMonitor.IGetExtendParams iGetExtendParams) {
        synchronized (SDKMonitorUtils.class) {
            initMonitor(context, str, str2, jSONObject, z, false, iGetExtendParams, null);
        }
    }

    public static synchronized void initMonitor(Context context, String str, String str2, JSONObject jSONObject, boolean z, boolean z2, SDKMonitor.IGetExtendParams iGetExtendParams, a aVar) {
        synchronized (SDKMonitorUtils.class) {
            if (context == null) {
                return;
            }
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("param 'aid' is not allowed to assigned empty string");
            }
            if (jSONObject != null) {
                if (a.get(str) == null || !a.get(str).p()) {
                    if (TextUtils.isEmpty(str2)) {
                        Log.e(SDKMonitor.TAG, "Token can not be null!");
                    }
                    SDKMonitor sDKMonitor = a.get(str);
                    if (sDKMonitor == null) {
                        sDKMonitor = new SDKMonitor(str, str2);
                        a.put(str, sDKMonitor);
                    } else {
                        sDKMonitor.setToken(str2);
                    }
                    sDKMonitor.setDebug(z);
                    sDKMonitor.setDynamicParams(aVar);
                    sDKMonitor.l(c.remove(str));
                    sDKMonitor.w(b.remove(str));
                    sDKMonitor.init(context, jSONObject, iGetExtendParams);
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("param 'headerInfo' is not allowed to be null");
        }
    }
}

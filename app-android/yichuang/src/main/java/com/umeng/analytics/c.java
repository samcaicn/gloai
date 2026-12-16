package com.umeng.analytics;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.umeng.analytics.pro.at;
import com.umeng.analytics.pro.d;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.common.MLog;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONStringer;
import org.json.JSONTokener;

/* compiled from: InternalConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class c {
    private static final int a = 3;
    private static final String b = "umeng_pcp";
    private static final String c = "mob";
    private static final String d = "em";
    private static final String e = "cp";
    private static final String f = "pk";
    private static final String g = "pv";
    private static String[] h = new String[2];
    private static Object i = new Object();
    private static Map<String, Object> j = new HashMap();

    public static void a(Context context, String str, String str2) {
        String[] strArr = h;
        strArr[0] = str;
        strArr[1] = str2;
        if (context != null) {
            com.umeng.common.b.a(context).a(str, str2);
        }
    }

    public static void b(Context context) {
        String[] strArr = h;
        strArr[0] = null;
        strArr[1] = null;
        if (context != null) {
            com.umeng.common.b.a(context).b();
        }
    }

    public static Map<String, Object> c(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(b, 0);
        String string = sharedPreferences.getString(e, "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            String str = new String(at.a(Base64.decode(string, 0), UMConfigure.sAppkey.getBytes()));
            if (str.length() <= 0) {
                return null;
            }
            HashMap hashMap = new HashMap();
            try {
                JSONArray jSONArray = (JSONArray) new JSONTokener(str).nextValue();
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    hashMap.put(jSONObject.getString("pk"), jSONObject.get("pv"));
                }
                sharedPreferences.edit().putString(e, "").apply();
                return hashMap;
            } catch (Throwable unused) {
                return hashMap;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static String[] a(Context context) {
        String[] a2;
        if (!TextUtils.isEmpty(h[0]) && !TextUtils.isEmpty(h[1])) {
            return h;
        }
        if (context == null || (a2 = com.umeng.common.b.a(context).a()) == null) {
            return null;
        }
        String[] strArr = h;
        strArr[0] = a2[0];
        strArr[1] = a2[1];
        return strArr;
    }

    public static void b(String str) {
        Context appContext = UMGlobalContext.getAppContext();
        if (appContext != null) {
            try {
                SharedPreferences sharedPreferences = appContext.getSharedPreferences(b, 0);
                byte[] a2 = at.a(str.getBytes(), UMConfigure.sAppkey.getBytes());
                sharedPreferences.edit().putString(d, a2.length == 0 ? d.Q : Base64.encodeToString(a2, 0)).apply();
            } catch (Throwable unused) {
            }
        }
    }

    public static void a(String str) {
        Context appContext = UMGlobalContext.getAppContext();
        if (appContext != null) {
            try {
                SharedPreferences sharedPreferences = appContext.getSharedPreferences(b, 0);
                byte[] a2 = at.a(str.getBytes(), UMConfigure.sAppkey.getBytes());
                sharedPreferences.edit().putString(c, a2.length == 0 ? d.Q : Base64.encodeToString(a2, 0)).apply();
            } catch (Throwable unused) {
            }
        }
    }

    public static String b() {
        Context appContext = UMGlobalContext.getAppContext();
        if (appContext == null) {
            return null;
        }
        try {
            SharedPreferences sharedPreferences = appContext.getSharedPreferences(b, 0);
            String string = sharedPreferences.getString(d, "");
            if (d.Q.equals(string)) {
                sharedPreferences.edit().putString(d, "").apply();
                return "";
            }
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            sharedPreferences.edit().putString(d, "").apply();
            return new String(at.a(Base64.decode(string, 0), UMConfigure.sAppkey.getBytes()));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String a() {
        Context appContext = UMGlobalContext.getAppContext();
        if (appContext == null) {
            return null;
        }
        try {
            SharedPreferences sharedPreferences = appContext.getSharedPreferences(b, 0);
            String string = sharedPreferences.getString(c, "");
            if (d.Q.equals(string)) {
                sharedPreferences.edit().putString(c, "").apply();
                return "";
            }
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            sharedPreferences.edit().putString(c, "").apply();
            return new String(at.a(Base64.decode(string, 0), UMConfigure.sAppkey.getBytes()));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void a(Context context, Map<String, Object> map) {
        if (map != null) {
            JSONStringer jSONStringer = new JSONStringer();
            try {
                synchronized (i) {
                    jSONStringer.array();
                    for (String str : map.keySet()) {
                        jSONStringer.object();
                        jSONStringer.key("pk");
                        jSONStringer.value(str);
                        jSONStringer.key("pv");
                        jSONStringer.value(map.get(str));
                        jSONStringer.endObject();
                    }
                    jSONStringer.endArray();
                }
                SharedPreferences sharedPreferences = context.getSharedPreferences(b, 0);
                sharedPreferences.edit().putString(e, Base64.encodeToString(at.a(jSONStringer.toString().getBytes(), UMConfigure.sAppkey.getBytes()), 0)).apply();
            } catch (Throwable unused) {
            }
        }
    }

    public static void a(String str, Object obj) {
        synchronized (i) {
            if (j.containsKey(str)) {
                UMRTLog.i("MobclickRT", "更新账号自定义KV: key=" + str + "; val=" + obj);
                j.put(str, obj);
                a(UMGlobalContext.getAppContext(), j);
            } else {
                if (j.size() >= 3) {
                    UMRTLog.i("MobclickRT", "设置账号自定义KV: 已经设置3个KV键值对，忽略设置请求。");
                    MLog.e("userProfile: Only 3 user-defined key-value pairs can be configured, please check!");
                    return;
                }
                UMRTLog.i("MobclickRT", "设置账号自定义KV: key=" + str + "; val=" + obj);
                j.put(str, obj);
                a(UMGlobalContext.getAppContext(), j);
            }
        }
    }
}

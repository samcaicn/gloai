package com.alipay.apmobilesecuritysdk.f;

import android.content.Context;
import android.os.Environment;
import f.c.c.a.a.b.e;
import java.io.File;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class a {
    public static String a(Context context, String str, String str2) {
        String a;
        if (context == null || f.c.c.a.a.a.b.d(str)) {
            return null;
        }
        if (!f.c.c.a.a.a.b.d(str2)) {
            try {
                a = e.a(context, str, str2, "");
                if (f.c.c.a.a.a.b.d(a)) {
                    return null;
                }
            } catch (Throwable unused) {
                return null;
            }
        }
        return f.c.c.a.a.a.a.c.f(f.c.c.a.a.a.a.c.a(), a);
    }

    public static String a(String str, String str2) {
        synchronized (a.class) {
            if (f.c.c.a.a.a.b.d(str) || f.c.c.a.a.a.b.d(str2)) {
                return null;
            }
            try {
                String a = f.c.c.a.a.b.b.a(str);
                if (f.c.c.a.a.a.b.d(a)) {
                    return null;
                }
                String string = new JSONObject(a).getString(str2);
                if (f.c.c.a.a.a.b.d(string)) {
                    return null;
                }
                return f.c.c.a.a.a.a.c.f(f.c.c.a.a.a.a.c.a(), string);
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    public static void a(Context context, String str, String str2, String str3) {
        if (!f.c.c.a.a.a.b.d(str) && !f.c.c.a.a.a.b.d(str2) && context != null) {
            try {
                String b = f.c.c.a.a.a.a.c.b(f.c.c.a.a.a.a.c.a(), str3);
                HashMap hashMap = new HashMap();
                hashMap.put(str2, b);
                e.b(context, str, hashMap);
            } catch (Throwable unused) {
            }
        }
    }

    public static void a(String str, String str2, String str3) {
        synchronized (a.class) {
            if (f.c.c.a.a.a.b.d(str) || f.c.c.a.a.a.b.d(str2)) {
                return;
            }
            try {
                String a = f.c.c.a.a.b.b.a(str);
                JSONObject jSONObject = new JSONObject();
                if (f.c.c.a.a.a.b.g(a)) {
                    try {
                        jSONObject = new JSONObject(a);
                    } catch (Exception unused) {
                        jSONObject = new JSONObject();
                    }
                }
                jSONObject.put(str2, f.c.c.a.a.a.a.c.b(f.c.c.a.a.a.a.c.a(), str3));
                jSONObject.toString();
                try {
                    System.clearProperty(str);
                } catch (Throwable unused2) {
                }
                if (f.c.c.a.a.b.c.b()) {
                    String str4 = ".SystemConfig" + File.separator + str;
                    if (f.c.c.a.a.b.c.b()) {
                        File file = new File(Environment.getExternalStorageDirectory(), str4);
                        if (file.exists() && file.isFile()) {
                            file.delete();
                        }
                    }
                }
            } catch (Throwable unused3) {
            }
        }
    }
}

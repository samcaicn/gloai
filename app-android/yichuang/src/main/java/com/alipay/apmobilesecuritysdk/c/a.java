package com.alipay.apmobilesecuritysdk.c;

import android.content.Context;
import android.os.Build;
import f.c.c.a.a.c.d;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public final class a {
    public static synchronized void a(Context context, String str, String str2, String str3) {
        synchronized (a.class) {
            f.c.c.a.a.c.a b = b(context, str, str2, str3);
            d.b(context.getFilesDir().getAbsolutePath() + "/log/ap", new SimpleDateFormat("yyyyMMdd").format(Calendar.getInstance().getTime()) + ".log", b.toString());
        }
    }

    public static synchronized void a(String str) {
        synchronized (a.class) {
            d.a(str);
        }
    }

    public static synchronized void a(Throwable th) {
        synchronized (a.class) {
            d.c(th);
        }
    }

    private static f.c.c.a.a.c.a b(Context context, String str, String str2, String str3) {
        String str4;
        try {
            str4 = context.getPackageName();
        } catch (Throwable unused) {
            str4 = "";
        }
        return new f.c.c.a.a.c.a(Build.MODEL, str4, "APPSecuritySDK-ALIPAYSDK", "3.3.0.1905151001", str, str2, str3);
    }
}

package com.alipay.apmobilesecuritysdk.a;

import android.content.Context;
import android.os.Environment;
import com.alipay.apmobilesecuritysdk.d.e;
import com.alipay.apmobilesecuritysdk.e.g;
import com.alipay.apmobilesecuritysdk.e.h;
import com.alipay.apmobilesecuritysdk.e.i;
import com.alipay.apmobilesecuritysdk.otherid.UmidSdkWrapper;
import glide.c_.c.a.a.a.b;
import glide.c_.c.a.a.e.e.c;
import glide.c_.c.a.a.e.e.d;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public final class a {
    private Context a;
    private com.alipay.apmobilesecuritysdk.b.a b = com.alipay.apmobilesecuritysdk.b.a.a();
    private int c = 4;

    public a(Context context) {
        this.a = context;
    }

    public static String a(Context context) {
        String b = b(context);
        return b.d(b) ? h.f(context) : b;
    }

    public static String a(Context context, String str) {
        try {
            b();
            String a = i.a(str);
            if (!b.d(a)) {
                return a;
            }
            String a2 = g.a(context, str);
            i.a(str, a2);
            return !b.d(a2) ? a2 : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    private static boolean a() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String[] strArr = {"2017-01-27 2017-01-28", "2017-11-10 2017-11-11", "2017-12-11 2017-12-12"};
        int random = ((int) (Math.random() * 24.0d * 60.0d * 60.0d)) * 1;
        for (int i = 0; i < 3; i++) {
            try {
                String[] split = strArr[i].split(" ");
                if (split != null && split.length == 2) {
                    Date date = new Date();
                    Date parse = simpleDateFormat.parse(split[0] + " 00:00:00");
                    Date parse2 = simpleDateFormat.parse(split[1] + " 23:59:59");
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTime(parse2);
                    calendar.add(13, random);
                    Date time = calendar.getTime();
                    if (date.after(parse) && date.before(time)) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    private c b(Map<String, String> map) {
        String str;
        com.alipay.apmobilesecuritysdk.e.b b;
        com.alipay.apmobilesecuritysdk.e.b c;
        String str2 = "";
        try {
            Context context = this.a;
            d dVar = new d();
            String c2 = b.c(map, "appName", "");
            String c3 = b.c(map, "sessionId", "");
            String c4 = b.c(map, "rpcVersion", "");
            String a = a(context, c2);
            String securityToken = UmidSdkWrapper.getSecurityToken(context);
            String d = h.d(context);
            if (b.g(c3)) {
                dVar.c = c3;
            } else {
                dVar.c = a;
            }
            dVar.d = securityToken;
            dVar.e = d;
            dVar.a = "android";
            com.alipay.apmobilesecuritysdk.e.c c5 = com.alipay.apmobilesecuritysdk.e.d.c(context);
            if (c5 != null) {
                str = c5.a;
                String str3 = c5.c;
            } else {
                str = "";
            }
            if (b.d(str) && (c = com.alipay.apmobilesecuritysdk.e.a.c(context)) != null) {
                str = c.a;
                String str4 = c.c;
            }
            com.alipay.apmobilesecuritysdk.e.c b2 = com.alipay.apmobilesecuritysdk.e.d.b();
            if (b2 != null) {
                str2 = b2.a;
                String str5 = b2.c;
            }
            if (b.d(str2) && (b = com.alipay.apmobilesecuritysdk.e.a.b()) != null) {
                str2 = b.a;
                String str6 = b.c;
            }
            dVar.g = c4;
            if (b.d(str)) {
                dVar.b = str2;
            } else {
                dVar.b = str;
            }
            dVar.f = e.a(context, map);
            return glide.c_.c.a.a.e.d.c(this.a, this.b.c()).a(dVar);
        } catch (Throwable th) {
            th.printStackTrace();
            com.alipay.apmobilesecuritysdk.c.a.a(th);
            return null;
        }
    }

    private static String b(Context context) {
        try {
            String b = i.b();
            if (!b.d(b)) {
                return b;
            }
            com.alipay.apmobilesecuritysdk.e.c b2 = com.alipay.apmobilesecuritysdk.e.d.b(context);
            if (b2 != null) {
                i.a(b2);
                String str = b2.a;
                if (b.g(str)) {
                    return str;
                }
            }
            com.alipay.apmobilesecuritysdk.e.b b3 = com.alipay.apmobilesecuritysdk.e.a.b(context);
            if (b3 == null) {
                return "";
            }
            i.a(b3);
            String str2 = b3.a;
            return b.g(str2) ? str2 : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    private static void b() {
        try {
            String[] strArr = {"device_feature_file_name", "wallet_times", "wxcasxx_v3", "wxcasxx_v4", "wxxzyy_v1"};
            for (int i = 0; i < 5; i++) {
                String str = strArr[i];
                File file = new File(Environment.getExternalStorageDirectory(), ".SystemConfig/" + str);
                if (file.exists() && file.canWrite()) {
                    file.delete();
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0200 A[Catch: Exception -> 0x023d, TryCatch #0 {Exception -> 0x023d, blocks: (B:3:0x0006, B:5:0x0037, B:8:0x0040, B:12:0x00be, B:15:0x01e5, B:17:0x0200, B:19:0x0206, B:21:0x020c, B:25:0x0215, B:27:0x021b, B:32:0x00d4, B:34:0x00ec, B:39:0x00f9, B:40:0x0109, B:41:0x0110, B:46:0x0122, B:48:0x0172, B:50:0x017c, B:51:0x0184, B:53:0x0191, B:55:0x019b, B:56:0x01a3, B:57:0x019f, B:58:0x0180, B:60:0x0055, B:62:0x0063, B:65:0x006e, B:67:0x0074, B:70:0x007f, B:73:0x0088, B:76:0x0095, B:80:0x00a2, B:82:0x00b0), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0206 A[Catch: Exception -> 0x023d, TryCatch #0 {Exception -> 0x023d, blocks: (B:3:0x0006, B:5:0x0037, B:8:0x0040, B:12:0x00be, B:15:0x01e5, B:17:0x0200, B:19:0x0206, B:21:0x020c, B:25:0x0215, B:27:0x021b, B:32:0x00d4, B:34:0x00ec, B:39:0x00f9, B:40:0x0109, B:41:0x0110, B:46:0x0122, B:48:0x0172, B:50:0x017c, B:51:0x0184, B:53:0x0191, B:55:0x019b, B:56:0x01a3, B:57:0x019f, B:58:0x0180, B:60:0x0055, B:62:0x0063, B:65:0x006e, B:67:0x0074, B:70:0x007f, B:73:0x0088, B:76:0x0095, B:80:0x00a2, B:82:0x00b0), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0215 A[Catch: Exception -> 0x023d, TryCatch #0 {Exception -> 0x023d, blocks: (B:3:0x0006, B:5:0x0037, B:8:0x0040, B:12:0x00be, B:15:0x01e5, B:17:0x0200, B:19:0x0206, B:21:0x020c, B:25:0x0215, B:27:0x021b, B:32:0x00d4, B:34:0x00ec, B:39:0x00f9, B:40:0x0109, B:41:0x0110, B:46:0x0122, B:48:0x0172, B:50:0x017c, B:51:0x0184, B:53:0x0191, B:55:0x019b, B:56:0x01a3, B:57:0x019f, B:58:0x0180, B:60:0x0055, B:62:0x0063, B:65:0x006e, B:67:0x0074, B:70:0x007f, B:73:0x0088, B:76:0x0095, B:80:0x00a2, B:82:0x00b0), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d4 A[Catch: Exception -> 0x023d, TryCatch #0 {Exception -> 0x023d, blocks: (B:3:0x0006, B:5:0x0037, B:8:0x0040, B:12:0x00be, B:15:0x01e5, B:17:0x0200, B:19:0x0206, B:21:0x020c, B:25:0x0215, B:27:0x021b, B:32:0x00d4, B:34:0x00ec, B:39:0x00f9, B:40:0x0109, B:41:0x0110, B:46:0x0122, B:48:0x0172, B:50:0x017c, B:51:0x0184, B:53:0x0191, B:55:0x019b, B:56:0x01a3, B:57:0x019f, B:58:0x0180, B:60:0x0055, B:62:0x0063, B:65:0x006e, B:67:0x0074, B:70:0x007f, B:73:0x0088, B:76:0x0095, B:80:0x00a2, B:82:0x00b0), top: B:2:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int a(java.util.Map<java.lang.String, java.lang.String> r10) {
        /*
            Method dump skipped, instructions count: 580
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.apmobilesecuritysdk.a.a.a(java.util.Map):int");
    }
}

package com.bytedance.android.live.core.b_;

import com.bytedance.android.live.saas.middleware.BDLiveSdk;

/* compiled from: ALogger.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {
    public static void a(String str, String str2) {
        if (BDLiveSdk.getALog() == null) {
            return;
        }
        BDLiveSdk.getALog().v(str, str2);
    }

    public static void b(String str, String str2) {
        if (BDLiveSdk.getALog() == null) {
            return;
        }
        BDLiveSdk.getALog().d(str, str2);
    }

    public static void c(String str, String str2) {
        if (BDLiveSdk.getALog() == null) {
            return;
        }
        BDLiveSdk.getALog().i(str, str2);
    }

    public static void d(String str, String str2) {
        if (BDLiveSdk.getALog() == null) {
            return;
        }
        BDLiveSdk.getALog().w(str, str2);
    }

    public static void e(String str, String str2) {
        if (BDLiveSdk.getALog() == null) {
            return;
        }
        BDLiveSdk.getALog().e(str, str2);
    }

    public static void a(String str, Throwable th) {
        if (BDLiveSdk.getALog() == null) {
            return;
        }
        a(5, str, null, th);
    }

    public static void b(String str, Throwable th) {
        if (BDLiveSdk.getALog() == null) {
            return;
        }
        a(6, str, null, th);
    }

    public static void a(String str, String str2, Throwable th) {
        if (BDLiveSdk.getALog() == null) {
            return;
        }
        a(5, str, str2, th);
    }

    public static void b(String str, String str2, Throwable th) {
        if (BDLiveSdk.getALog() == null) {
            return;
        }
        a(6, str, str2, th);
    }

    public static void a(int i, String str, String str2, Throwable th) {
        if (BDLiveSdk.getALog() == null) {
            return;
        }
        BDLiveSdk.getALog().throwable(i, str, str2, th);
    }

    public static void a(int i, String str, String str2) {
        if (BDLiveSdk.getALog() == null) {
            return;
        }
        BDLiveSdk.getALog().json(i, str, str2);
    }

    public static void a(int i, String str, StackTraceElement[] stackTraceElementArr) {
        if (BDLiveSdk.getALog() == null) {
            return;
        }
        BDLiveSdk.getALog().stacktrace(i, str, stackTraceElementArr);
    }
}

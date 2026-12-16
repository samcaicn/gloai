package com.bytedance.android.tools.a;

import android.os.Process;
import android.util.Log;
import com.bytedance.android.tools.a.i;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Debug.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    private static final String c = "TEST_KV@pid:" + Process.myPid();
    static boolean a = false;
    static i.b.a b = new i.b.a() { // from class: com.bytedance.android.tools.a.b.1
        @Override // com.bytedance.android.tools.a.i.b.a
        public void a(int i, String str) {
            if (i == 1) {
                if (b.a) {
                    Log.i(b.c, str);
                }
            } else if (i == 2) {
                Log.w(b.c, str);
            } else if (i != 3) {
                Log.d(b.c, str);
            } else {
                Log.e(b.c, str);
            }
        }

        @Override // com.bytedance.android.tools.a.i.b.a
        public void a(int i, String str, Throwable th) {
            if (i == 1) {
                if (b.a) {
                    Log.i(b.c, str, th);
                }
            } else if (i == 2) {
                Log.w(b.c, str, th);
            } else if (i != 3) {
                Log.d(b.c, str, th);
            } else {
                Log.e(b.c, str, th);
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(String str) {
        b.a(2, c(str));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(String str) {
        b.a(3, c(str));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(String str, Throwable th) {
        b.a(3, c(str), th);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(String str, Throwable th) {
        if (a) {
            throw new g(str, th);
        }
        a(str, th);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Throwable th) {
        if (a) {
            throw new g(th);
        }
        a(th.getMessage() == null ? "No message." : th.getMessage(), th);
    }

    private static String c(String str) {
        return "@Thread: {" + Process.myPid() + "," + Thread.currentThread().getName() + "}, msg: " + str;
    }
}

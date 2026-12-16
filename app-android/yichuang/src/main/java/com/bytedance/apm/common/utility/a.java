package com.bytedance.apm.common.utility;

import android.util.Log;

/* compiled from: Logger.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private static int a = 4;
    private static b b = C0034a.a();

    public static int a() {
        return a;
    }

    public static boolean b() {
        return a <= 3;
    }

    public static void a(String str, String str2) {
        if (str2 != null && b.a(3)) {
            b.a(str, str2);
        }
    }

    public static void a(String str) {
        b("Logger", str);
    }

    public static void b(String str, String str2) {
        if (str2 != null && b.a(6)) {
            b.b(str, str2);
        }
    }

    /* compiled from: Logger.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class b {
        public void a(String str, String str2) {
        }

        public void b(String str, String str2) {
        }

        public boolean a(int i) {
            return a.a() <= i;
        }
    }

    /* compiled from: Logger.java */
    /* renamed from: com.bytedance.apm.common.utility.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static final class C0034a extends b {
        private C0034a() {
        }

        static C0034a a() {
            return C0035a.a;
        }

        @Override // com.bytedance.apm.common.utility.a.b
        public void a(String str, String str2) {
            Log.d(str, str2);
        }

        @Override // com.bytedance.apm.common.utility.a.b
        public void b(String str, String str2) {
            Log.e(str, str2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: Logger.java */
        /* renamed from: com.bytedance.apm.common.utility.a$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static class C0035a {
            private static final C0034a a = new C0034a();
        }
    }
}

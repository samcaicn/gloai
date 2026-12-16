package com.bytedance.a.a.c;

import android.util.Log;

/* compiled from: Logger.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static com.bytedance.a.a.c.a f938a = new a();

    /* compiled from: Logger.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class a implements com.bytedance.a.a.c.a {
        @Override // com.bytedance.a.a.c.a
        public void a(String str, String str2) {
            if (com.bytedance.a.a.a.a()) {
                Log.d(str, str2);
            }
        }

        @Override // com.bytedance.a.a.c.a
        public void b(String str, String str2) {
            if (com.bytedance.a.a.a.a()) {
                Log.w(str, str2);
            }
        }

        @Override // com.bytedance.a.a.c.a
        public void c(String str, String str2) {
            if (com.bytedance.a.a.a.a()) {
                Log.e(str, str2);
            }
        }

        @Override // com.bytedance.a.a.c.a
        public void a(String str, String str2, Throwable th) {
            if (com.bytedance.a.a.a.a()) {
                Log.e(str, str2, th);
            }
        }
    }

    public static void a(String str, String str2) {
        com.bytedance.a.a.c.a aVar = f938a;
        if (aVar != null) {
            aVar.a(str, str2);
        }
    }
}

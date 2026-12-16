package b.d;

import android.util.Log;

/* compiled from: FsLogger.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    static int f183a = 4;

    /* renamed from: b, reason: collision with root package name */
    static a f184b;

    /* compiled from: FsLogger.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static abstract class a {
        public void a(String str, String str2) {
        }
    }

    public static void a(String str) {
        a("Logger", str);
    }

    public static void a(String str, String str2) {
        if (str2 != null && f183a <= 3) {
            Log.d(str, str2);
        }
    }

    public static void b(String str) {
        b("Logger", str);
    }

    public static void b(String str, String str2) {
        if (str2 == null) {
            return;
        }
        if (f183a <= 6) {
            Log.e(str, str2);
        }
        a aVar = f184b;
        if (aVar != null) {
            aVar.a(str, str2);
        }
    }
}

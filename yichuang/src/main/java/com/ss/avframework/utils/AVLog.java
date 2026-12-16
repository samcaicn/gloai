package com.ss.avframework.utils;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.ss.avframework.engine.MediaEngineFactory;
import com.ss.avframework.utils.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class AVLog {
    private static a a;
    private static a b;
    private static a c;

    /* renamed from: d, reason: collision with root package name */
    private static boolean f898d;

    /* renamed from: e, reason: collision with root package name */
    private static boolean f899e;

    /* renamed from: f, reason: collision with root package name */
    private static boolean f900f;

    /* renamed from: g, reason: collision with root package name */
    private static int f901g;
    private static Map<String, b> h;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface a {
        void a(int i, String str, String str2, Throwable th);
    }

    public static void a(Object... objArr) {
    }

    private static native void nativePrintln(int i, String str, String str2);

    private static native void nativeSetPrintLevel(int i);

    static {
        MediaEngineFactory.b();
        b.a a2 = com.ss.avframework.utils.b.a();
        if (a2 != null) {
            b = new a(a2) { // from class: com.ss.avframework.utils.AVLog.1
                final /* synthetic */ b.a a;

                {
                    this.a = (b.a) ZeusTransformUtils.wrapperContextForParams(a2, b.a.class, "com.byted.broadcast.lite");
                }

                @Override // com.ss.avframework.utils.AVLog.a
                public void a(int i, String str, String str2, Throwable th) {
                    this.a.a(i, str, str2, th);
                }
            };
        }
        f899e = false;
        f900f = false;
        f901g = 5;
        h = new ConcurrentHashMap();
    }

    public static void a(int i) {
        f901g = i;
        nativeSetPrintLevel(i);
    }

    public static void a(String str, String str2) {
        nativePrintln(4, str, str2);
    }

    public static void b(String str, String str2) {
        nativePrintln(3, str, str2);
    }

    public static void c(String str, String str2) {
        nativePrintln(5, str, str2);
    }

    public static void d(String str, String str2) {
        nativePrintln(6, str, str2);
    }

    public static void e(String str, String str2) {
        c(4, str, str2, null);
    }

    public static void f(String str, String str2) {
        c(3, str, str2, null);
    }

    public static void g(String str, String str2) {
        c(5, str, str2, null);
    }

    public static void h(String str, String str2) {
        c(6, str, str2, null);
    }

    public static void a(String str, String str2, Throwable th) {
        c(6, str, str2, th);
    }

    public static void a(Context context, int i) {
        Monitor.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), i);
    }

    public static void a(int i, String str, String str2, Throwable th) {
        if (i < f901g) {
            return;
        }
        a aVar = a;
        if (aVar != null) {
            aVar.a(i, str, str2, th);
            return;
        }
        switch (i) {
            case 2:
                Log.v(str, str2, th);
                return;
            case 3:
                Log.d(str, str2, th);
                return;
            case 4:
                Log.i(str, str2, th);
                return;
            case 5:
                Log.w(str, str2, th);
                return;
            case 6:
                Log.e(str, str2, th);
                return;
            case 7:
                Log.wtf(str, str2, th);
                return;
            default:
                return;
        }
    }

    public static a a(a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        a aVar3 = c;
        c = aVar2;
        return aVar3;
    }

    public static a a() {
        return c;
    }

    public static boolean b() {
        return c != null;
    }

    public static void b(int i, String str, String str2, Throwable th) {
        a aVar = c;
        if (aVar != null && !f898d) {
            aVar.a(i, str, str2, th);
        }
        c(i, str, str2, th);
    }

    public static a b(a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        a aVar3 = b;
        b = aVar2;
        return aVar3;
    }

    public static a c() {
        return b;
    }

    public static void c(int i, String str, String str2, Throwable th) {
        if (!f899e) {
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
            sb.append(th != null ? Log.getStackTraceString(th) : "");
            Monitor.a(str, i, sb.toString());
        }
        if (f900f) {
            return;
        }
        a aVar = b;
        if (aVar != null) {
            aVar.a(5, str, "[" + i + "] " + str2, th);
            return;
        }
        a(i, str, str2, th);
    }

    public static boolean a(int i, String str, String str2, Throwable th, String str3, int i2) {
        int a2 = a(str3, i2);
        if (a2 < 0) {
            return false;
        }
        if (a2 > 0) {
            str2 = "[repeat " + a2 + " times] " + str2;
        }
        c(i, str, str2, th);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class b {
        long a;
        int b;

        b() {
        }
    }

    private static int a(String str, int i) {
        if (TextUtils.isEmpty(str) || i <= 0) {
            return -1;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (!h.containsKey(str)) {
            h.put(str, new b());
        }
        b bVar = (b) ZeusTransformUtils.preCheckCast(h.get(str), b.class, "com.byted.broadcast.lite");
        if (bVar == null) {
            return -1;
        }
        bVar.b++;
        if (currentTimeMillis - bVar.a < i) {
            return -1;
        }
        int i2 = bVar.b;
        bVar.b = 0;
        bVar.a = currentTimeMillis;
        return i2;
    }
}

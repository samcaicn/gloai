package com.bytedance.android.bytehook;

import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class ByteHook {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f1929a = false;

    /* renamed from: b, reason: collision with root package name */
    private static int f1930b = 1;

    /* renamed from: c, reason: collision with root package name */
    private static final com.bytedance.android.bytehook.a f1931c = null;
    private static final int d = c.AUTOMATIC.a();

    private static native int nativeInit(int i, boolean z);

    private static native void nativeSetDebug(boolean z);

    public static int a() {
        if (f1929a) {
            return f1930b;
        }
        return a(new b().a());
    }

    public static synchronized int a(a aVar) {
        synchronized (ByteHook.class) {
            if (f1929a) {
                return f1930b;
            }
            f1929a = true;
            try {
                if (aVar.a() == null) {
                    System.loadLibrary("bytehook");
                } else {
                    aVar.a().a("bytehook");
                }
                try {
                    f1930b = nativeInit(aVar.b(), aVar.c());
                } catch (Throwable unused) {
                    f1930b = TTCJPayResult.TT_CJ_PAY_RESULT_PROCESSING;
                }
                return f1930b;
            } catch (Throwable unused2) {
                f1930b = 100;
                return 100;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private com.bytedance.android.bytehook.a f1932a;

        /* renamed from: b, reason: collision with root package name */
        private int f1933b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f1934c;

        public void a(com.bytedance.android.bytehook.a aVar) {
            this.f1932a = (com.bytedance.android.bytehook.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.bytehook.a.class, "com.byted.broadcast.lite");
        }

        public com.bytedance.android.bytehook.a a() {
            return this.f1932a;
        }

        public void a(int i) {
            this.f1933b = i;
        }

        public int b() {
            return this.f1933b;
        }

        public void a(boolean z) {
            this.f1934c = z;
        }

        public boolean c() {
            return this.f1934c;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private com.bytedance.android.bytehook.a f1935a = ByteHook.f1931c;

        /* renamed from: b, reason: collision with root package name */
        private int f1936b = ByteHook.d;

        /* renamed from: c, reason: collision with root package name */
        private boolean f1937c = false;

        public a a() {
            a aVar = new a();
            aVar.a(this.f1935a);
            aVar.a(this.f1936b);
            aVar.a(this.f1937c);
            return aVar;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum c {
        AUTOMATIC(0),
        MANUAL(1);


        /* renamed from: c, reason: collision with root package name */
        private final int f1940c;

        public static c valueOf(String str) {
            return (c) ZeusTransformUtils.preCheckCast(Enum.valueOf(c.class, str), c.class, "com.byted.broadcast.lite");
        }

        c(int i) {
            this.f1940c = i;
        }

        int a() {
            return this.f1940c;
        }
    }
}

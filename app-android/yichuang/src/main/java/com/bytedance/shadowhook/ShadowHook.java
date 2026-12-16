package com.bytedance.shadowhook;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class ShadowHook {
    private static boolean a = false;
    private static int b = 2;
    private static long c = -1;
    private static final c d = null;
    private static final int e = d.SHARED.a();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface c {
        void a(String str);
    }

    private static native String nativeGetArch();

    private static native int nativeGetInitErrno();

    private static native String nativeGetRecords(int i);

    private static native int nativeInit(int i, boolean z);

    private static native void nativeSetDebuggable(boolean z);

    private static native String nativeToErrmsg(int i);

    public static int a() {
        if (a) {
            return b;
        }
        return a(new b().a());
    }

    public static synchronized int a(a aVar) {
        synchronized (ShadowHook.class) {
            if (a) {
                return b;
            }
            a = true;
            long currentTimeMillis = System.currentTimeMillis();
            if (!b(aVar)) {
                b = 100;
                c = System.currentTimeMillis() - currentTimeMillis;
                return b;
            }
            try {
                b = nativeInit(aVar.b(), aVar.c());
            } catch (Throwable unused) {
                b = 101;
            }
            c = System.currentTimeMillis() - currentTimeMillis;
            return b;
        }
    }

    private static boolean b(a aVar) {
        if (aVar != null) {
            try {
                if (aVar.a() != null) {
                    aVar.a().a("shadowhook");
                    return true;
                }
            } catch (Throwable unused) {
                return false;
            }
        }
        System.loadLibrary("shadowhook");
        return true;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        private c a;
        private int b;
        private boolean c;

        public void a(c cVar) {
            this.a = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public c a() {
            return this.a;
        }

        public void a(int i) {
            this.b = i;
        }

        public int b() {
            return this.b;
        }

        public void a(boolean z) {
            this.c = z;
        }

        public boolean c() {
            return this.c;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class b {
        private c a = ShadowHook.d;
        private int b = ShadowHook.e;
        private boolean c = false;

        public a a() {
            a aVar = new a();
            aVar.a(this.a);
            aVar.a(this.b);
            aVar.a(this.c);
            return aVar;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum d {
        SHARED(0),
        UNIQUE(1);

        private final int c;

        public static d valueOf(String str) {
            return (d) ZeusTransformUtils.preCheckCast(Enum.valueOf(d.class, str), d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        d(int i) {
            this.c = i;
        }

        int a() {
            return this.c;
        }
    }
}

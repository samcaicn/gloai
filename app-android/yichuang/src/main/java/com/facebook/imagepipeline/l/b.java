package com.facebook.imagepipeline.l;

/* compiled from: FrescoSystrace.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    public static final a a = new C0129b();
    private static volatile c b = null;

    /* compiled from: FrescoSystrace.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
    }

    /* compiled from: FrescoSystrace.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface c {
        void a();

        void a(String str);

        boolean b();
    }

    private b() {
    }

    public static void a(String str) {
        c().a(str);
    }

    public static void a() {
        c().a();
    }

    public static boolean b() {
        return c().b();
    }

    private static c c() {
        if (b == null) {
            synchronized (b.class) {
                if (b == null) {
                    b = new com.facebook.imagepipeline.l.a();
                }
            }
        }
        return b;
    }

    /* compiled from: FrescoSystrace.java */
    /* renamed from: com.facebook.imagepipeline.l.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static final class C0129b implements a {
        private C0129b() {
        }
    }
}

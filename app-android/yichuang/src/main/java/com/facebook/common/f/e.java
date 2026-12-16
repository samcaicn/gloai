package com.facebook.common.f;

/* compiled from: NoOpMemoryTrimmableRegistry.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e implements d {
    private static e a;

    @Override // com.facebook.common.f.d
    public void a(c cVar) {
    }

    public static synchronized e a() {
        e eVar;
        synchronized (e.class) {
            if (a == null) {
                a = new e();
            }
            eVar = a;
        }
        return eVar;
    }
}

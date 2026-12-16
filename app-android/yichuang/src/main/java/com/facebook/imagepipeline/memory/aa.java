package com.facebook.imagepipeline.memory;

/* compiled from: NoOpPoolStatsTracker.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class aa implements ag {
    private static aa a;

    @Override // com.facebook.imagepipeline.memory.ag
    public void a(int i) {
    }

    @Override // com.facebook.imagepipeline.memory.ag
    public void a(a aVar) {
    }

    @Override // com.facebook.imagepipeline.memory.ag
    public void b() {
    }

    @Override // com.facebook.imagepipeline.memory.ag
    public void b(int i) {
    }

    @Override // com.facebook.imagepipeline.memory.ag
    public void c() {
    }

    @Override // com.facebook.imagepipeline.memory.ag
    public void c(int i) {
    }

    @Override // com.facebook.imagepipeline.memory.ag
    public void d(int i) {
    }

    private aa() {
    }

    public static synchronized aa a() {
        aa aaVar;
        synchronized (aa.class) {
            if (a == null) {
                a = new aa();
            }
            aaVar = a;
        }
        return aaVar;
    }
}

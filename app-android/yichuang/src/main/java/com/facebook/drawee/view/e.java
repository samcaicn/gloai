package com.facebook.drawee.view;

/* compiled from: LazySizeAttach.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e implements com.facebook.imagepipeline.b {
    private com.facebook.imagepipeline.k.c a;
    private com.facebook.drawee.b.b b;
    private c c;

    @Override // com.facebook.imagepipeline.b
    public void a(int i, int i2) {
        com.facebook.imagepipeline.k.c cVar = this.a;
        com.facebook.drawee.b.b bVar = this.b;
        if (cVar == null) {
            return;
        }
        cVar.a(new com.facebook.imagepipeline.common.d(i, i2));
        bVar.b((com.facebook.drawee.b.b) cVar.s());
        this.c.setController(bVar.o());
    }
}

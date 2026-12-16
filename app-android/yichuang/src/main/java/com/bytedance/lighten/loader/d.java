package com.bytedance.lighten.loader;

import android.graphics.Bitmap;

/* compiled from: CropPostProcessor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class d extends com.facebook.imagepipeline.k.a {
    private com.bytedance.lighten.a.f a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(com.bytedance.lighten.a.f fVar) {
        this.a = fVar;
    }

    @Override // com.facebook.imagepipeline.k.a, com.facebook.imagepipeline.k.d
    public com.facebook.common.g.a<Bitmap> a(Bitmap bitmap, com.facebook.imagepipeline.b.f fVar) {
        return com.facebook.common.g.a.b(fVar.a(bitmap, this.a.a(), this.a.b(), this.a.c(), this.a.d()));
    }
}

package com.facebook.drawee.backends.pipeline.info.a;

import com.facebook.drawee.backends.pipeline.info.g;
import com.facebook.drawee.backends.pipeline.info.h;

/* compiled from: ImagePerfImageOriginListener.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b implements com.facebook.drawee.backends.pipeline.info.b {
    private final h a;
    private final g b;

    public b(h hVar, g gVar) {
        this.a = hVar;
        this.b = gVar;
    }

    @Override // com.facebook.drawee.backends.pipeline.info.b
    public void a(String str, int i, boolean z) {
        this.a.b(i);
        this.b.a(this.a, 1);
    }
}

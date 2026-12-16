package com.facebook.drawee.backends.pipeline.a;

import com.facebook.drawee.backends.pipeline.info.b;
import com.facebook.drawee.backends.pipeline.info.d;

/* compiled from: DebugOverlayImageOriginListener.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a implements b {
    private int a = 1;

    @Override // com.facebook.drawee.backends.pipeline.info.b
    public void a(String str, int i, boolean z) {
        this.a = i;
    }

    public String a() {
        return d.a(this.a);
    }
}

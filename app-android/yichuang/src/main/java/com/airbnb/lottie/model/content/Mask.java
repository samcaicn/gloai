package com.airbnb.lottie.model.content;

import glide.b_.a.s.i.d;
import glide.b_.a.s.i.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class Mask {
    public final MaskMode a;
    public final h b;
    public final d c;
    public final boolean d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public enum MaskMode {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    public Mask(MaskMode maskMode, h hVar, d dVar, boolean z) {
        this.a = maskMode;
        this.b = hVar;
        this.c = dVar;
        this.d = z;
    }

    public MaskMode a() {
        return this.a;
    }

    public h b() {
        return this.b;
    }

    public d c() {
        return this.c;
    }

    public boolean d() {
        return this.d;
    }
}

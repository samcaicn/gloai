package com.lynx.tasm.behavior.c_;

/* compiled from: UnmergeableOperation.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class n extends m {
    public n(int i, int i2) {
        super(i, i2, false);
    }

    @Override // com.lynx.tasm.behavior.c_.m
    public final void a(m mVar) {
        throw new RuntimeException("try merge UnmergeableOperation!");
    }
}

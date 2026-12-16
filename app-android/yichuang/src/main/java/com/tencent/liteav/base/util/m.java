package com.tencent.liteav.base.util;

import com.tencent.liteav.base.util.j;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class m implements Runnable {
    private final j.a a;

    private m(j.a aVar) {
        this.a = aVar;
    }

    public static Runnable a(j.a aVar) {
        return new m(aVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        j.a aVar = this.a;
        j.this.a.execute(aVar.a);
    }
}

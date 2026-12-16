package com.tencent.liteav.b;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class d implements Runnable {
    private final a a;
    private final boolean b;

    private d(a aVar, boolean z) {
        this.a = aVar;
        this.b = z;
    }

    public static Runnable a(a aVar, boolean z) {
        return new d(aVar, z);
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.b(this.a, this.b);
    }
}

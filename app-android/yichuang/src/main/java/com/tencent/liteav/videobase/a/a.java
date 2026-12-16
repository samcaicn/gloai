package com.tencent.liteav.videobase.a;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public abstract class a {
    public boolean a = false;

    public abstract com.tencent.liteav.videobase.frame.d a(long j, com.tencent.liteav.videobase.frame.d dVar);

    public final void a(com.tencent.liteav.videobase.frame.e eVar) {
        if (this.a) {
            return;
        }
        b(eVar);
        this.a = true;
    }

    public void b() {
    }

    public void b(com.tencent.liteav.videobase.frame.e eVar) {
    }

    public final void a() {
        if (this.a) {
            b();
            this.a = false;
        }
    }
}

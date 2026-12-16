package com.tencent.liteav.audio.route;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class i implements Runnable {
    private final AudioRouteManager a;
    private final boolean b;

    private i(AudioRouteManager audioRouteManager, boolean z) {
        this.a = audioRouteManager;
        this.b = z;
    }

    public static Runnable a(AudioRouteManager audioRouteManager, boolean z) {
        return new i(audioRouteManager, z);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.setHandFreeModeEnabledInternal(this.b);
    }
}

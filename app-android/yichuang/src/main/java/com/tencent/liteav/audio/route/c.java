package com.tencent.liteav.audio.route;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class c implements Runnable {
    private final AudioRouteManager a;

    private c(AudioRouteManager audioRouteManager) {
        this.a = audioRouteManager;
    }

    public static Runnable a(AudioRouteManager audioRouteManager) {
        return new c(audioRouteManager);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.autoCheckRouteUpdate(true);
    }
}

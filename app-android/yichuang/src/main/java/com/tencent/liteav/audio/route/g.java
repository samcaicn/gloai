package com.tencent.liteav.audio.route;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class g implements Runnable {
    private final AudioRouteManager a;

    private g(AudioRouteManager audioRouteManager) {
        this.a = audioRouteManager;
    }

    public static Runnable a(AudioRouteManager audioRouteManager) {
        return new g(audioRouteManager);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.stopInternal();
    }
}

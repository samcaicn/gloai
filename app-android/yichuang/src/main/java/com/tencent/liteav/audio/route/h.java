package com.tencent.liteav.audio.route;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class h implements Runnable {
    private final AudioRouteManager a;
    private final int b;

    private h(AudioRouteManager audioRouteManager, int i) {
        this.a = audioRouteManager;
        this.b = i;
    }

    public static Runnable a(AudioRouteManager audioRouteManager, int i) {
        return new h(audioRouteManager, i);
    }

    @Override // java.lang.Runnable
    public final void run() {
        AudioRouteManager.lambda$notifyAudioIOSceneChanged$2(this.a, this.b);
    }
}

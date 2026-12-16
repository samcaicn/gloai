package com.tencent.liteav.audio.route;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class j implements Runnable {
    private final AudioRouteManager a;
    private final boolean b;

    private j(AudioRouteManager audioRouteManager, boolean z) {
        this.a = audioRouteManager;
        this.b = z;
    }

    public static Runnable a(AudioRouteManager audioRouteManager, boolean z) {
        return new j(audioRouteManager, z);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.handleWiredHeadsetChangedInternal(this.b);
    }
}

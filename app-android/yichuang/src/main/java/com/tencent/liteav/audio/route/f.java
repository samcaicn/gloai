package com.tencent.liteav.audio.route;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class f implements Runnable {
    private final AudioRouteManager a;
    private final String b;

    private f(AudioRouteManager audioRouteManager, String str) {
        this.a = audioRouteManager;
        this.b = str;
    }

    public static Runnable a(AudioRouteManager audioRouteManager, String str) {
        return new f(audioRouteManager, str);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.startInternal(this.b);
    }
}

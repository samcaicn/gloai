package com.tencent.rtmp.ui;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public final /* synthetic */ class c implements Runnable {
    private final TXCloudVideoView a;

    private c(TXCloudVideoView tXCloudVideoView) {
        this.a = tXCloudVideoView;
    }

    public static Runnable a(TXCloudVideoView tXCloudVideoView) {
        return new c(tXCloudVideoView);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.hideIndicatorView();
    }
}

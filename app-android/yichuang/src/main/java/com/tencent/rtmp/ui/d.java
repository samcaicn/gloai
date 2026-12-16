package com.tencent.rtmp.ui;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public final /* synthetic */ class d implements Runnable {
    private final TXCloudVideoView a;
    private final int b;
    private final int c;
    private final int d;
    private final int e;

    private d(TXCloudVideoView tXCloudVideoView, int i, int i2, int i3, int i4) {
        this.a = tXCloudVideoView;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }

    public static Runnable a(TXCloudVideoView tXCloudVideoView, int i, int i2, int i3, int i4) {
        return new d(tXCloudVideoView, i, i2, i3, i4);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.showFocusViewInternal(this.b, this.c, this.d, this.e);
    }
}

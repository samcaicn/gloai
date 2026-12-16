package c.a.b;

import androidx.camera.core.VideoCapture;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class p1 implements Runnable {
    public final /* synthetic */ VideoCapture a;
    public final /* synthetic */ VideoCapture.OnVideoSavedCallback b;

    public /* synthetic */ p1(VideoCapture videoCapture, VideoCapture.OnVideoSavedCallback onVideoSavedCallback) {
        this.a = videoCapture;
        this.b = onVideoSavedCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.j(this.b);
    }
}

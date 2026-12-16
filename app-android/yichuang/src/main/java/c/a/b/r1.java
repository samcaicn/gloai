package c.a.b;

import androidx.camera.core.VideoCapture;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class r1 implements Runnable {
    public final /* synthetic */ VideoCapture.VideoSavedListenerWrapper a;
    public final /* synthetic */ VideoCapture.OutputFileResults b;

    public /* synthetic */ r1(VideoCapture.VideoSavedListenerWrapper videoSavedListenerWrapper, VideoCapture.OutputFileResults outputFileResults) {
        this.a = videoSavedListenerWrapper;
        this.b = outputFileResults;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.d(this.b);
    }
}

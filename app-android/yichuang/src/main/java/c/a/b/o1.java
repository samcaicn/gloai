package c.a.b;

import androidx.camera.core.VideoCapture;
import java.util.concurrent.Executor;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class o1 implements Runnable {
    public final /* synthetic */ VideoCapture a;
    public final /* synthetic */ VideoCapture.OutputFileOptions b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Executor f41c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VideoCapture.OnVideoSavedCallback f42d;

    public /* synthetic */ o1(VideoCapture videoCapture, VideoCapture.OutputFileOptions outputFileOptions, Executor executor, VideoCapture.OnVideoSavedCallback onVideoSavedCallback) {
        this.a = videoCapture;
        this.b = outputFileOptions;
        this.f41c = executor;
        this.f42d = onVideoSavedCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.e(this.b, this.f41c, this.f42d);
    }
}

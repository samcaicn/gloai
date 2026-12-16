package c.a.b;

import android.util.Size;
import androidx.camera.core.VideoCapture;
import androidx.concurrent.futures.CallbackToFutureAdapter;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class u1 implements Runnable {
    public final /* synthetic */ VideoCapture a;
    public final /* synthetic */ VideoCapture.OnVideoSavedCallback b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f53c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Size f54d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CallbackToFutureAdapter.Completer f55e;

    public /* synthetic */ u1(VideoCapture videoCapture, VideoCapture.OnVideoSavedCallback onVideoSavedCallback, String str, Size size, CallbackToFutureAdapter.Completer completer) {
        this.a = videoCapture;
        this.b = onVideoSavedCallback;
        this.f53c = str;
        this.f54d = size;
        this.f55e = completer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.l(this.b, this.f53c, this.f54d, this.f55e);
    }
}

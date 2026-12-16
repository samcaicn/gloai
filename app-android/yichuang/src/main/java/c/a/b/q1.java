package c.a.b;

import androidx.camera.core.VideoCapture;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class q1 implements Runnable {
    public final /* synthetic */ VideoCapture.VideoSavedListenerWrapper a;
    public final /* synthetic */ int b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f45c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Throwable f46d;

    public /* synthetic */ q1(VideoCapture.VideoSavedListenerWrapper videoSavedListenerWrapper, int i, String str, Throwable th) {
        this.a = videoSavedListenerWrapper;
        this.b = i;
        this.f45c = str;
        this.f46d = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.b(this.b, this.f45c, this.f46d);
    }
}

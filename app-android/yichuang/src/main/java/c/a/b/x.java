package c.a.b;

import androidx.camera.core.ImageCapture;
import androidx.concurrent.futures.CallbackToFutureAdapter;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class x implements CallbackToFutureAdapter.Resolver {
    public final /* synthetic */ ImageCapture.CaptureCallbackChecker a;
    public final /* synthetic */ ImageCapture.CaptureCallbackChecker.CaptureResultChecker b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f56c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f57d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f58e;

    public /* synthetic */ x(ImageCapture.CaptureCallbackChecker captureCallbackChecker, ImageCapture.CaptureCallbackChecker.CaptureResultChecker captureResultChecker, long j, long j2, Object obj) {
        this.a = captureCallbackChecker;
        this.b = captureResultChecker;
        this.f56c = j;
        this.f57d = j2;
        this.f58e = obj;
    }

    public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
        return this.a.b(this.b, this.f56c, this.f57d, this.f58e, completer);
    }
}

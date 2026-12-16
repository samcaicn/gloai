package c.a.b;

import androidx.camera.core.ImageCapture;
import androidx.camera.core.impl.CaptureConfig;
import androidx.camera.core.impl.CaptureStage;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.util.List;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class h0 implements CallbackToFutureAdapter.Resolver {
    public final /* synthetic */ ImageCapture a;
    public final /* synthetic */ CaptureConfig.Builder b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f35c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CaptureStage f36d;

    public /* synthetic */ h0(ImageCapture imageCapture, CaptureConfig.Builder builder, List list, CaptureStage captureStage) {
        this.a = imageCapture;
        this.b = builder;
        this.f35c = list;
        this.f36d = captureStage;
    }

    public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
        return this.a.h(this.b, this.f35c, this.f36d, completer);
    }
}

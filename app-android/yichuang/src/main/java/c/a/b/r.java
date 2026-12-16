package c.a.b;

import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.ImageAnalysisAbstractAnalyzer;
import androidx.camera.core.ImageProxy;
import androidx.concurrent.futures.CallbackToFutureAdapter;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class r implements Runnable {
    public final /* synthetic */ ImageAnalysisAbstractAnalyzer a;
    public final /* synthetic */ ImageProxy b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ImageAnalysis.Analyzer f47c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CallbackToFutureAdapter.Completer f48d;

    public /* synthetic */ r(ImageAnalysisAbstractAnalyzer imageAnalysisAbstractAnalyzer, ImageProxy imageProxy, ImageAnalysis.Analyzer analyzer, CallbackToFutureAdapter.Completer completer) {
        this.a = imageAnalysisAbstractAnalyzer;
        this.b = imageProxy;
        this.f47c = analyzer;
        this.f48d = completer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.b(this.b, this.f47c, this.f48d);
    }
}

package c.a.b;

import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.ImageAnalysisAbstractAnalyzer;
import androidx.camera.core.ImageProxy;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.util.concurrent.Executor;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class s implements CallbackToFutureAdapter.Resolver {
    public final /* synthetic */ ImageAnalysisAbstractAnalyzer a;
    public final /* synthetic */ Executor b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ImageProxy f49c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageAnalysis.Analyzer f50d;

    public /* synthetic */ s(ImageAnalysisAbstractAnalyzer imageAnalysisAbstractAnalyzer, Executor executor, ImageProxy imageProxy, ImageAnalysis.Analyzer analyzer) {
        this.a = imageAnalysisAbstractAnalyzer;
        this.b = executor;
        this.f49c = imageProxy;
        this.f50d = analyzer;
    }

    public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
        return this.a.d(this.b, this.f49c, this.f50d, completer);
    }
}

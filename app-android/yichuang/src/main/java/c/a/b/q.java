package c.a.b;

import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.ImageProxy;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class q implements ImageAnalysis.Analyzer {
    public final /* synthetic */ ImageAnalysis a;
    public final /* synthetic */ ImageAnalysis.Analyzer b;

    public /* synthetic */ q(ImageAnalysis imageAnalysis, ImageAnalysis.Analyzer analyzer) {
        this.a = imageAnalysis;
        this.b = analyzer;
    }

    public final void analyze(ImageProxy imageProxy) {
        this.a.d(this.b, imageProxy);
    }
}

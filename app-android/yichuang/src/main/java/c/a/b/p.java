package c.a.b;

import android.util.Size;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.impl.ImageAnalysisConfig;
import androidx.camera.core.impl.SessionConfig;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class p implements SessionConfig.ErrorListener {
    public final /* synthetic */ ImageAnalysis a;
    public final /* synthetic */ String b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ImageAnalysisConfig f43c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Size f44d;

    public /* synthetic */ p(ImageAnalysis imageAnalysis, String str, ImageAnalysisConfig imageAnalysisConfig, Size size) {
        this.a = imageAnalysis;
        this.b = str;
        this.f43c = imageAnalysisConfig;
        this.f44d = size;
    }

    public final void onError(SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
        this.a.b(this.b, this.f43c, this.f44d, sessionConfig, sessionError);
    }
}

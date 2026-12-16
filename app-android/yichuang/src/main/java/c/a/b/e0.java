package c.a.b;

import android.util.Size;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.impl.ImageCaptureConfig;
import androidx.camera.core.impl.SessionConfig;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class e0 implements SessionConfig.ErrorListener {
    public final /* synthetic */ ImageCapture a;
    public final /* synthetic */ String b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ImageCaptureConfig f29c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Size f30d;

    public /* synthetic */ e0(ImageCapture imageCapture, String str, ImageCaptureConfig imageCaptureConfig, Size size) {
        this.a = imageCapture;
        this.b = str;
        this.f29c = imageCaptureConfig;
        this.f30d = size;
    }

    public final void onError(SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
        this.a.f(this.b, this.f29c, this.f30d, sessionConfig, sessionError);
    }
}

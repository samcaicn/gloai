package c.a.b;

import android.util.Size;
import androidx.camera.core.Preview;
import androidx.camera.core.impl.PreviewConfig;
import androidx.camera.core.impl.SessionConfig;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class y0 implements SessionConfig.ErrorListener {
    public final /* synthetic */ Preview a;
    public final /* synthetic */ String b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ PreviewConfig f59c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Size f60d;

    public /* synthetic */ y0(Preview preview, String str, PreviewConfig previewConfig, Size size) {
        this.a = preview;
        this.b = str;
        this.f59c = previewConfig;
        this.f60d = size;
    }

    public final void onError(SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
        this.a.b(this.b, this.f59c, this.f60d, sessionConfig, sessionError);
    }
}

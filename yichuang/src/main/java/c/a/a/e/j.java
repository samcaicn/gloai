package c.a.a.e;

import androidx.camera.camera2.interop.CaptureRequestOptions;
import androidx.camera.core.impl.Config;

/* compiled from: lambda */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final /* synthetic */ class j implements Config.OptionMatcher {
    public final /* synthetic */ CaptureRequestOptions.Builder a;
    public final /* synthetic */ Config b;

    public /* synthetic */ j(CaptureRequestOptions.Builder builder, Config config) {
        this.a = builder;
        this.b = config;
    }

    public final boolean onOptionMatched(Config.Option option) {
        return CaptureRequestOptions.Builder.a(this.a, this.b, option);
    }
}

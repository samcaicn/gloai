package WV;

import android.webkit.TracingConfig;
import android.webkit.TracingController;
import java.io.OutputStream;
import java.util.concurrent.Executor;
import org.chromium.android_webview.AwTracingController;
import org.chromium.base.ThreadUtils;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class YV extends TracingController {
    public final ZO a;

    public YV(ZO zo) {
        this.a = zo;
    }

    @Override // android.webkit.TracingController
    public final boolean isTracing() {
        return this.a.b();
    }

    @Override // android.webkit.TracingController
    public final void start(TracingConfig tracingConfig) {
        if (tracingConfig != null) {
            this.a.c(tracingConfig.getPredefinedCategories(), tracingConfig.getCustomIncludedCategories(), tracingConfig.getTracingMode());
            return;
        }
        throw new IllegalArgumentException("tracingConfig cannot be null");
    }

    @Override // android.webkit.TracingController
    public final boolean stop(OutputStream outputStream, Executor executor) {
        ZO zo = this.a;
        zo.getClass();
        if (!ThreadUtils.f()) {
            return ((Boolean) zo.a.d(new TO(zo, outputStream, executor))).booleanValue();
        }
        AwTracingController awTracingController = zo.b;
        if (outputStream == null) {
            if (J.N.ZJO(9, awTracingController.b, awTracingController)) {
                awTracingController.a = null;
                J.N.ZJO(10, awTracingController.b, awTracingController);
                return true;
            }
            return false;
        }
        YO yo = new YO(outputStream, executor);
        if (!J.N.ZJO(9, awTracingController.b, awTracingController)) {
            return false;
        }
        awTracingController.a = yo;
        J.N.ZJO(10, awTracingController.b, awTracingController);
        return true;
    }
}

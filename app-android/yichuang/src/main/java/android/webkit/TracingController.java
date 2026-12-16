package android.webkit;

import java.io.OutputStream;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public abstract class TracingController {
    public abstract boolean isTracing();

    public abstract void start(TracingConfig tracingConfig);

    public abstract boolean stop(OutputStream outputStream, Executor executor);

    @Deprecated
    public TracingController() {
    }

    public static TracingController getInstance() {
        return WebViewFactory.getProvider().getTracingController();
    }
}

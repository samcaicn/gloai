package WV;

import java.io.OutputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import org.chromium.android_webview.AwTracingController;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class TO implements Callable {
    public final /* synthetic */ ZO a;
    public final /* synthetic */ OutputStream b;
    public final /* synthetic */ Executor c;

    public /* synthetic */ TO(ZO zo, OutputStream outputStream, Executor executor) {
        this.a = zo;
        this.b = outputStream;
        this.c = executor;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        AwTracingController awTracingController = this.a.b;
        OutputStream outputStream = this.b;
        boolean z = true;
        if (outputStream == null) {
            if (J.N.ZJO(9, awTracingController.b, awTracingController)) {
                awTracingController.a = null;
                J.N.ZJO(10, awTracingController.b, awTracingController);
            }
            z = false;
        } else {
            YO yo = new YO(outputStream, this.c);
            if (J.N.ZJO(9, awTracingController.b, awTracingController)) {
                awTracingController.a = yo;
                J.N.ZJO(10, awTracingController.b, awTracingController);
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }
}

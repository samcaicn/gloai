package WV;

import java.io.OutputStream;
import java.util.Collection;
import java.util.concurrent.Executor;
import org.chromium.android_webview.AwTracingController;
import org.chromium.base.ThreadUtils;
import org.chromium.base.TraceEvent;
import org.chromium.support_lib_boundary.TracingControllerBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.pS, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1671pS implements TracingControllerBoundaryInterface {
    public final ZO a;

    public C1671pS(ZO zo) {
        this.a = zo;
    }

    @Override // org.chromium.support_lib_boundary.TracingControllerBoundaryInterface
    public final boolean isTracing() {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.TRACING_CONTROLLER_IS_TRACING", null);
        try {
            GS.a(29);
            boolean b = this.a.b();
            if (i != null) {
                i.close();
            }
            return b;
        } catch (Throwable th) {
            if (i != null) {
                try {
                    i.close();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }

    @Override // org.chromium.support_lib_boundary.TracingControllerBoundaryInterface
    public final void start(int i, Collection collection, int i2) {
        TraceEvent i3 = TraceEvent.i("WebView.APICall.AndroidX.TRACING_CONTROLLER_START", null);
        try {
            GS.a(30);
            this.a.c(i, collection, i2);
            if (i3 != null) {
                i3.close();
            }
        } catch (Throwable th) {
            if (i3 != null) {
                try {
                    i3.close();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }

    @Override // org.chromium.support_lib_boundary.TracingControllerBoundaryInterface
    public final boolean stop(OutputStream outputStream, Executor executor) {
        boolean z;
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.TRACING_CONTROLLER_STOP", null);
        try {
            GS.a(31);
            ZO zo = this.a;
            if (!ThreadUtils.f()) {
                z = ((Boolean) zo.a.d(new TO(zo, outputStream, executor))).booleanValue();
            } else {
                AwTracingController awTracingController = zo.b;
                if (outputStream == null) {
                    if (J.N.ZJO(9, awTracingController.b, awTracingController)) {
                        awTracingController.a = null;
                        J.N.ZJO(10, awTracingController.b, awTracingController);
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    YO yo = new YO(outputStream, executor);
                    if (J.N.ZJO(9, awTracingController.b, awTracingController)) {
                        awTracingController.a = yo;
                        J.N.ZJO(10, awTracingController.b, awTracingController);
                        z = true;
                    }
                    z = false;
                }
            }
            if (i != null) {
                i.close();
            }
            return z;
        } catch (Throwable th) {
            if (i != null) {
                try {
                    i.close();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }
}

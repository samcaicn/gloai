package WV;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import org.chromium.android_webview.AwProxyController;
import org.chromium.base.ThreadUtils;
import org.chromium.base.TraceEvent;
import org.chromium.support_lib_boundary.ProxyControllerBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.hS, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1159hS implements ProxyControllerBoundaryInterface {
    public final WZ a;
    public final AwProxyController b;

    public C1159hS(WZ wz, AwProxyController awProxyController) {
        this.a = wz;
        this.b = awProxyController;
    }

    @Override // org.chromium.support_lib_boundary.ProxyControllerBoundaryInterface
    public final void clearProxyOverride(final Runnable runnable, final Executor executor) {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.CLEAR_PROXY_OVERRIDE", null);
        try {
            GS.a(1);
            if (!ThreadUtils.f()) {
                RuntimeException runtimeException = (RuntimeException) this.a.d(new Callable() { // from class: WV.gS
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        Runnable runnable2 = runnable;
                        try {
                            AwProxyController awProxyController = C1159hS.this.b;
                            awProxyController.getClass();
                            Executor executor2 = executor;
                            if (executor2 != null) {
                                J.N.VOOO(0, awProxyController, runnable2, executor2);
                                return null;
                            }
                            throw new IllegalArgumentException("Executor must not be null");
                        } catch (RuntimeException e) {
                            return e;
                        }
                    }
                });
                if (runtimeException != null) {
                    Throwable cause = runtimeException.getCause();
                    if (cause instanceof ExecutionException) {
                        cause = cause.getCause();
                    }
                    if (cause instanceof RuntimeException) {
                        throw ((RuntimeException) cause);
                    }
                    throw runtimeException;
                }
            } else {
                AwProxyController awProxyController = this.b;
                awProxyController.getClass();
                if (executor != null) {
                    J.N.VOOO(0, awProxyController, runnable, executor);
                } else {
                    throw new IllegalArgumentException("Executor must not be null");
                }
            }
            if (i != null) {
                i.close();
            }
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

    @Override // org.chromium.support_lib_boundary.ProxyControllerBoundaryInterface
    public final void setProxyOverride(String[][] strArr, String[] strArr2, Runnable runnable, Executor executor) {
        setProxyOverride(strArr, strArr2, runnable, executor, false);
    }

    @Override // org.chromium.support_lib_boundary.ProxyControllerBoundaryInterface
    public final void setProxyOverride(final String[][] strArr, final String[] strArr2, final Runnable runnable, final Executor executor, final boolean z) {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.SET_PROXY_OVERRIDE_OR_REVERSE_BYPASS", null);
        try {
            GS.a(z ? 25 : 55);
            if (!ThreadUtils.f()) {
                RuntimeException runtimeException = (RuntimeException) this.a.d(new Callable() { // from class: WV.fS
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        String[][] strArr3 = strArr;
                        String[] strArr4 = strArr2;
                        Runnable runnable2 = runnable;
                        Executor executor2 = executor;
                        boolean z2 = z;
                        C1159hS c1159hS = C1159hS.this;
                        c1159hS.getClass();
                        try {
                            c1159hS.b.a(strArr3, strArr4, runnable2, executor2, z2);
                            return null;
                        } catch (RuntimeException e) {
                            return e;
                        }
                    }
                });
                if (runtimeException != null) {
                    Throwable cause = runtimeException.getCause();
                    if (cause instanceof ExecutionException) {
                        cause = cause.getCause();
                    }
                    if (!(cause instanceof RuntimeException)) {
                        throw runtimeException;
                    }
                    throw ((RuntimeException) cause);
                }
            } else {
                this.b.a(strArr, strArr2, runnable, executor, z);
            }
            if (i != null) {
                i.close();
            }
        } finally {
        }
    }
}

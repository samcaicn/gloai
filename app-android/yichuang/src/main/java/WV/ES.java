package WV;

import android.net.Uri;
import android.os.CancellationSignal;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.lang.reflect.InvocationHandler;
import java.util.concurrent.Executor;
import org.chromium.android_webview.AwContents;
import org.chromium.base.TraceEvent;
import org.chromium.content_public.browser.MessagePayload;
import org.chromium.content_public.browser.MessagePort;
import org.chromium.support_lib_boundary.SpeculativeLoadingParametersBoundaryInterface;
import org.chromium.support_lib_boundary.VisualStateCallbackBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewRendererClientBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ES implements WebViewProviderBoundaryInterface {
    public final WebView a;
    public final C1221iP b;

    public ES(WebView webView) {
        this.a = webView;
        this.b = com.android.webview.chromium.U.a(webView);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [WV.jS, java.lang.Object] */
    @Override // org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface
    public final InvocationHandler addDocumentStartJavaScript(String str, String[] strArr) {
        C1602oN b;
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.ADD_DOCUMENT_START_SCRIPT", null);
        try {
            GS.a(52);
            C1221iP c1221iP = this.b;
            if (c1221iP.a()) {
                b = (C1602oN) c1221iP.a.d(new CallableC0897dP(c1221iP, str, strArr));
            } else {
                b = c1221iP.c.b(str, strArr);
            }
            ?? obj = new Object();
            obj.a = b;
            C0157Gb c = AbstractC0183Hb.c(obj);
            if (i != null) {
                i.close();
            }
            return c;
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

    @Override // org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface
    public final void addWebMessageListener(String str, String[] strArr, InvocationHandler invocationHandler) {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.ADD_WEB_MESSAGE_LISTENER", null);
        try {
            GS.a(0);
            C1221iP c1221iP = this.b;
            C1862sS c1862sS = new C1862sS(this.a, invocationHandler);
            if (c1221iP.a()) {
                c1221iP.a.a(new RunnableC0832cP(c1221iP, str, strArr, c1862sS));
            } else {
                c1221iP.c.c(str, strArr, c1862sS);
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

    @Override // org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface
    public final InvocationHandler[] createWebMessageChannel() {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.CREATE_WEB_MESSAGE_CHANNEL", null);
        try {
            GS.a(80);
            InvocationHandler[] a = C2054vS.a(this.b.b());
            if (i != null) {
                i.close();
            }
            return a;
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

    @Override // org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface
    public final InvocationHandler getProfile() {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.GET_WEBVIEW_PROFILE", null);
        try {
            GS.a(94);
            C0157Gb c = AbstractC0183Hb.c(new C0900dS(this.b.c()));
            if (i != null) {
                i.close();
            }
            return c;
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

    @Override // org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface
    public final WebChromeClient getWebChromeClient() {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.GET_WEBCHROME_CLIENT", null);
        try {
            GS.a(7);
            WebChromeClient webChromeClient = this.b.f;
            if (i != null) {
                i.close();
            }
            return webChromeClient;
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

    @Override // org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface
    public final WebViewClient getWebViewClient() {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.GET_WEBVIEW_CLIENT", null);
        try {
            GS.a(8);
            WebViewClient webViewClient = this.b.e;
            if (i != null) {
                i.close();
            }
            return webViewClient;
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

    @Override // org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface
    public final InvocationHandler getWebViewRenderer() {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.GET_WEBVIEW_RENDERER", null);
        try {
            GS.a(9);
            C0157Gb c = AbstractC0183Hb.c(new JS(this.b.d()));
            if (i != null) {
                i.close();
            }
            return c;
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

    @Override // org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface
    public final InvocationHandler getWebViewRendererClient() {
        InvocationHandler invocationHandler = null;
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.GET_WEBVIEW_RENDERER_CLIENT", null);
        try {
            GS.a(10);
            AbstractC1348kP e = this.b.e();
            if (e != null) {
                invocationHandler = e.a();
            }
            if (i != null) {
                i.close();
            }
            return invocationHandler;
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

    @Override // org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface
    public final void insertVisualStateCallback(long j, InvocationHandler invocationHandler) {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.INSERT_VISUAL_STATE_CALLBACK", null);
        try {
            GS.a(12);
            this.b.f(new DS((VisualStateCallbackBoundaryInterface) AbstractC0183Hb.a(VisualStateCallbackBoundaryInterface.class, invocationHandler)), j);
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

    @Override // org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface
    public final boolean isAudioMuted() {
        boolean z;
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.IS_AUDIO_MUTED", null);
        try {
            GS.a(101);
            AwContents awContents = this.b.c;
            awContents.getClass();
            if (C0686a8.b.b("WebViewMuteAudio")) {
                z = awContents.j.isAudioMuted();
            } else {
                z = false;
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

    @Override // org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface
    public final void postMessageToMainFrame(InvocationHandler invocationHandler, Uri uri) {
        MessagePayload messagePayload;
        Object obj;
        MessagePort[] messagePortArr = null;
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.POST_MESSAGE_TO_MAIN_FRAME", null);
        try {
            GS.a(15);
            WebMessageBoundaryInterface webMessageBoundaryInterface = (WebMessageBoundaryInterface) AbstractC0183Hb.a(WebMessageBoundaryInterface.class, invocationHandler);
            C1221iP c1221iP = this.b;
            if (!AbstractC0183Hb.b("WEB_MESSAGE_ARRAY_BUFFER", webMessageBoundaryInterface.getSupportedFeatures()) || (messagePayload = C1926tS.a(webMessageBoundaryInterface.getMessagePayload())) == null) {
                messagePayload = new MessagePayload(webMessageBoundaryInterface.getData());
            }
            String uri2 = uri.toString();
            InvocationHandler[] ports = webMessageBoundaryInterface.getPorts();
            if (ports != null) {
                MessagePort[] messagePortArr2 = new MessagePort[ports.length];
                for (int i2 = 0; i2 < ports.length; i2++) {
                    InvocationHandler invocationHandler2 = ports[i2];
                    if (invocationHandler2 == null) {
                        obj = null;
                    } else {
                        obj = ((C0157Gb) invocationHandler2).a;
                    }
                    messagePortArr2[i2] = ((C2054vS) obj).a;
                }
                messagePortArr = messagePortArr2;
            }
            c1221iP.g(messagePayload, uri2, messagePortArr);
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

    @Override // org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface
    public final void prerenderUrl(String str, CancellationSignal cancellationSignal, Executor executor, ValueCallback valueCallback, ValueCallback valueCallback2) {
        try {
            TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.PRERENDER_URL", null);
            try {
                try {
                    GS.a(115);
                    try {
                        this.b.c.L(str, null, cancellationSignal, executor, AbstractC1489mc.a(valueCallback), AbstractC1489mc.a(valueCallback2));
                        if (i != null) {
                            i.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        Throwable th2 = th;
                        if (i == null) {
                            throw th2;
                        }
                        try {
                            i.close();
                            throw th2;
                        } catch (Throwable unused) {
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception e) {
                e = e;
                executor.execute(new CS(valueCallback2, e, 0));
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    @Override // org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface
    public final void removeWebMessageListener(String str) {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.REMOVE_WEB_MESSAGE_LISTENER", null);
        try {
            GS.a(16);
            this.b.h(str);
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

    @Override // org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface
    public final void setAudioMuted(boolean z) {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.SET_AUDIO_MUTED", null);
        try {
            GS.a(100);
            AwContents awContents = this.b.c;
            awContents.getClass();
            if (C0686a8.b.b("WebViewMuteAudio")) {
                awContents.j.setAudioMuted(z);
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

    @Override // org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface
    public final void setProfile(String str) {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.SET_WEBVIEW_PROFILE", null);
        try {
            GS.a(93);
            this.b.i(str);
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

    /* JADX WARN: Type inference failed for: r1v2, types: [WV.KS, java.lang.Object] */
    @Override // org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface
    public final void setWebViewRendererClient(InvocationHandler invocationHandler) {
        AbstractC1348kP abstractC1348kP = null;
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.SET_WEBVIEW_RENDERER_CLIENT", null);
        try {
            GS.a(28);
            C1221iP c1221iP = this.b;
            if (invocationHandler != null) {
                ?? obj = new Object();
                WebViewRendererClientBoundaryInterface webViewRendererClientBoundaryInterface = (WebViewRendererClientBoundaryInterface) AbstractC0183Hb.a(WebViewRendererClientBoundaryInterface.class, invocationHandler);
                obj.a = webViewRendererClientBoundaryInterface;
                obj.b = webViewRendererClientBoundaryInterface.getSupportedFeatures();
                abstractC1348kP = obj;
            }
            c1221iP.j(abstractC1348kP);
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

    @Override // org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface
    public final void prerenderUrl(String str, CancellationSignal cancellationSignal, Executor executor, InvocationHandler invocationHandler, ValueCallback valueCallback, ValueCallback valueCallback2) {
        try {
            TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.PRERENDER_URL_WITH_PARAMS", null);
            try {
                try {
                    GS.a(116);
                    try {
                        this.b.c.L(str, AbstractC1543nS.a((SpeculativeLoadingParametersBoundaryInterface) AbstractC0183Hb.a(SpeculativeLoadingParametersBoundaryInterface.class, invocationHandler)).a(), cancellationSignal, executor, AbstractC1489mc.a(valueCallback), AbstractC1489mc.a(valueCallback2));
                        if (i != null) {
                            i.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        Throwable th2 = th;
                        if (i == null) {
                            throw th2;
                        }
                        try {
                            i.close();
                            throw th2;
                        } catch (Throwable unused) {
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception e) {
                e = e;
                executor.execute(new CS(valueCallback2, e, 1));
            }
        } catch (Exception e2) {
            e = e2;
        }
    }
}

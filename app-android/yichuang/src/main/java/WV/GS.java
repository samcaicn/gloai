package WV;

import android.webkit.WebView;
import com.android.webview.chromium.WebViewChromiumFactoryProvider;
import java.lang.reflect.InvocationHandler;
import org.chromium.android_webview.AwProxyController;
import org.chromium.base.ThreadUtils;
import org.chromium.base.TraceEvent;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewStartUpCallbackBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewStartUpConfigBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class GS implements WebViewProviderFactoryBoundaryInterface {
    public static final String[] i = {"VISUAL_STATE_CALLBACK", "OFF_SCREEN_PRERASTER", "SAFE_BROWSING_ENABLE", "DISABLED_ACTION_MODE_MENU_ITEMS", "START_SAFE_BROWSING", "SAFE_BROWSING_ALLOWLIST", "SAFE_BROWSING_WHITELIST", "SAFE_BROWSING_PRIVACY_POLICY_URL", "SERVICE_WORKER_BASIC_USAGE", "SERVICE_WORKER_CACHE_MODE", "SERVICE_WORKER_CONTENT_ACCESS", "SERVICE_WORKER_FILE_ACCESS", "SERVICE_WORKER_BLOCK_NETWORK_LOADS", "SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST", "RECEIVE_WEB_RESOURCE_ERROR", "RECEIVE_HTTP_ERROR", "SAFE_BROWSING_HIT", "SHOULD_OVERRIDE_WITH_REDIRECTS", "WEB_RESOURCE_REQUEST_IS_REDIRECT", "WEB_RESOURCE_ERROR_GET_DESCRIPTION", "WEB_RESOURCE_ERROR_GET_CODE", "SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY", "SAFE_BROWSING_RESPONSE_PROCEED", "SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL", "WEB_MESSAGE_PORT_POST_MESSAGE", "WEB_MESSAGE_PORT_CLOSE", "WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK", "CREATE_WEB_MESSAGE_CHANNEL", "POST_WEB_MESSAGE", "WEB_MESSAGE_CALLBACK_ON_MESSAGE", "GET_WEB_VIEW_CLIENT", "GET_WEB_CHROME_CLIENT", "PROXY_OVERRIDE:3", "SUPPRESS_ERROR_PAGE:dev", "GET_WEB_VIEW_RENDERER", "WEB_VIEW_RENDERER_TERMINATE", "TRACING_CONTROLLER_BASIC_USAGE", "WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE", "MULTI_PROCESS_QUERY", "FORCE_DARK", "FORCE_DARK_BEHAVIOR", "WEB_MESSAGE_LISTENER", "DOCUMENT_START_SCRIPT:1", "PROXY_OVERRIDE_REVERSE_BYPASS", "GET_VARIATIONS_HEADER", "ALGORITHMIC_DARKENING", "ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY", "GET_COOKIE_INFO", "WEB_MESSAGE_ARRAY_BUFFER", "REQUESTED_WITH_HEADER_ALLOW_LIST", "IMAGE_DRAG_DROP", "USER_AGENT_METADATA", "MULTI_PROFILE", "ATTRIBUTION_BEHAVIOR", "WEBVIEW_INTEGRITY_API_STATUS", "MUTE_AUDIO", "WEB_AUTHENTICATION", "SPECULATIVE_LOADING", "BACK_FORWARD_CACHE", "PREFETCH_URL_V3", "DEFAULT_TRAFFICSTATS_TAGGING", "ASYNC_WEBVIEW_STARTUP", "PRERENDER_URL_V2:dev", "WEB_STORAGE_DELETE_BROWSING_DATA", "SPECULATIVE_LOADING_CONFIG:dev"};
    public final C0157Gb a = AbstractC0183Hb.c(new Object());
    public final com.android.webview.chromium.N b = WebViewChromiumFactoryProvider.e().b;
    public C0157Gb c;
    public C0157Gb d;
    public C0157Gb e;
    public C0157Gb f;
    public C0157Gb g;
    public C0157Gb h;

    public static void a(int i2) {
        AbstractC1663pK.h(i2, 120, "Android.WebView.AndroidX.ApiCall");
    }

    @Override // org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface
    public final InvocationHandler createWebView(WebView webView) {
        TraceEvent i2 = TraceEvent.i("WebView.APICall.AndroidX.CREATE_WEBVIEW", null);
        try {
            a(81);
            C0157Gb c = AbstractC0183Hb.c(new ES(webView));
            if (i2 != null) {
                i2.close();
            }
            return c;
        } catch (Throwable th) {
            if (i2 != null) {
                try {
                    i2.close();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }

    @Override // org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface
    public final InvocationHandler getDropDataProvider() {
        TraceEvent i2 = TraceEvent.i("WebView.APICall.AndroidX.GET_IMAGE_DRAG_DROP_IMPLEMENTATION", null);
        try {
            a(72);
            synchronized (this.b.g) {
                try {
                    if (this.g == null) {
                        this.g = AbstractC0183Hb.c(new Object());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            C0157Gb c0157Gb = this.g;
            if (i2 != null) {
                i2.close();
            }
            return c0157Gb;
        } catch (Throwable th2) {
            if (i2 != null) {
                try {
                    i2.close();
                } catch (Throwable unused) {
                }
            }
            throw th2;
        }
    }

    @Override // org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface
    public final InvocationHandler getProfileStore() {
        TraceEvent i2 = TraceEvent.i("WebView.APICall.AndroidX.GET_PROFILE_STORE", null);
        try {
            a(83);
            synchronized (this.b.g) {
                try {
                    if (this.h == null) {
                        ThreadUtils.a();
                        if (ZI.b == null) {
                            ZI.b = new ZI();
                        }
                        this.h = AbstractC0183Hb.c(new C0964eS(ZI.b));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            C0157Gb c0157Gb = this.h;
            if (i2 != null) {
                i2.close();
            }
            return c0157Gb;
        } catch (Throwable th2) {
            if (i2 != null) {
                try {
                    i2.close();
                } catch (Throwable unused) {
                }
            }
            throw th2;
        }
    }

    @Override // org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface
    public final InvocationHandler getProxyController() {
        AwProxyController awProxyController;
        TraceEvent i2 = TraceEvent.i("WebView.APICall.AndroidX.GET_PROXY_CONTROLLER", null);
        try {
            a(2);
            synchronized (this.b.g) {
                if (this.f == null) {
                    com.android.webview.chromium.N n = this.b;
                    WZ wz = n.k.a;
                    synchronized (n.g) {
                        try {
                            if (n.d == null) {
                                n.b(1, true);
                            }
                            awProxyController = n.d.f;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    this.f = AbstractC0183Hb.c(new C1159hS(wz, awProxyController));
                }
            }
            C0157Gb c0157Gb = this.f;
            if (i2 != null) {
                i2.close();
            }
            return c0157Gb;
        } catch (Throwable th2) {
            if (i2 != null) {
                try {
                    i2.close();
                } catch (Throwable unused) {
                }
            }
            throw th2;
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [WV.lS, java.lang.Object] */
    @Override // org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface
    public final InvocationHandler getServiceWorkerController() {
        TraceEvent i2 = TraceEvent.i("WebView.APICall.AndroidX.GET_SERVICE_WORKER_CONTROLLER", null);
        try {
            a(4);
            synchronized (this.b.g) {
                try {
                    if (this.d == null) {
                        C0752b9 e = this.b.e();
                        ?? obj = new Object();
                        obj.a = e;
                        this.d = AbstractC0183Hb.c(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            C0157Gb c0157Gb = this.d;
            if (i2 != null) {
                i2.close();
            }
            return c0157Gb;
        } catch (Throwable th2) {
            if (i2 != null) {
                try {
                    i2.close();
                } catch (Throwable unused) {
                }
            }
            throw th2;
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, WV.FS] */
    @Override // org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface
    public final InvocationHandler getStatics() {
        TraceEvent i2 = TraceEvent.i("WebView.APICall.AndroidX.GET_STATICS", null);
        try {
            a(82);
            synchronized (this.b.g) {
                try {
                    if (this.c == null) {
                        SO f = WebViewChromiumFactoryProvider.e().b.f();
                        ?? obj = new Object();
                        obj.a = f;
                        this.c = AbstractC0183Hb.c(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            C0157Gb c0157Gb = this.c;
            if (i2 != null) {
                i2.close();
            }
            return c0157Gb;
        } catch (Throwable th2) {
            if (i2 != null) {
                try {
                    i2.close();
                } catch (Throwable unused) {
                }
            }
            throw th2;
        }
    }

    @Override // org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface
    public final String[] getSupportedFeatures() {
        return i;
    }

    @Override // org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface
    public final InvocationHandler getTracingController() {
        TraceEvent i2 = TraceEvent.i("WebView.APICall.AndroidX.GET_TRACING_CONTROLLER", null);
        try {
            a(6);
            synchronized (this.b.g) {
                try {
                    if (this.e == null) {
                        com.android.webview.chromium.N n = this.b;
                        this.e = AbstractC0183Hb.c(new C1671pS(new ZO(n.k.a, n.d())));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            C0157Gb c0157Gb = this.e;
            if (i2 != null) {
                i2.close();
            }
            return c0157Gb;
        } catch (Throwable th2) {
            if (i2 != null) {
                try {
                    i2.close();
                } catch (Throwable unused) {
                }
            }
            throw th2;
        }
    }

    @Override // org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface
    public final InvocationHandler getWebkitToCompatConverter() {
        return this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, WV.FS] */
    @Override // org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface
    public final void startUpWebView(InvocationHandler invocationHandler, InvocationHandler invocationHandler2) {
        TraceEvent i2 = TraceEvent.i("WebView.APICall.AndroidX.START_UP_WEBVIEW", null);
        try {
            a(114);
            WebViewStartUpConfigBoundaryInterface webViewStartUpConfigBoundaryInterface = (WebViewStartUpConfigBoundaryInterface) AbstractC0183Hb.a(WebViewStartUpConfigBoundaryInterface.class, invocationHandler);
            WebViewStartUpCallbackBoundaryInterface webViewStartUpCallbackBoundaryInterface = (WebViewStartUpCallbackBoundaryInterface) AbstractC0183Hb.a(WebViewStartUpCallbackBoundaryInterface.class, invocationHandler2);
            ?? obj = new Object();
            obj.a = webViewStartUpCallbackBoundaryInterface;
            this.b.h(obj, webViewStartUpConfigBoundaryInterface.shouldRunUiThreadStartUpTasks());
            if (i2 != null) {
                i2.close();
            }
        } catch (Throwable th) {
            if (i2 != null) {
                try {
                    i2.close();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }
}

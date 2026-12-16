package com.android.webview.chromium;

import WV.AbstractC0763bK;
import WV.AbstractC1348kP;
import WV.AbstractC1410lN;
import WV.AbstractC1427le;
import WV.AbstractC1455m4;
import WV.AbstractC1489mc;
import WV.AbstractC1663pK;
import WV.AbstractC2163x9;
import WV.C0109Ef;
import WV.C0778bZ;
import WV.C1221iP;
import WV.C1299je;
import WV.C1323k00;
import WV.C1425lc;
import WV.C1529nE;
import WV.C1997uZ;
import WV.DR;
import WV.F00;
import WV.H00;
import WV.H6;
import WV.HQ;
import WV.IZ;
import WV.L6;
import WV.N2;
import WV.O2;
import WV.P2;
import WV.Q2;
import WV.RunnableC0881d9;
import WV.RunnableC1361kc;
import WV.S8;
import WV.W6;
import WV.X7;
import WV.Z6;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.net.http.SslCertificate;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import android.print.PrintDocumentAdapter;
import android.util.Log;
import android.util.SparseArray;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.webkit.DownloadListener;
import android.webkit.FindActionModeCallback;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebBackForwardList;
import android.webkit.WebChromeClient;
import android.webkit.WebMessage;
import android.webkit.WebMessagePort;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebViewProvider;
import android.webkit.WebViewRenderProcess;
import android.webkit.WebViewRenderProcessClient;
import android.widget.TextView;
import android.widget.ZoomButtonsController;
import java.io.BufferedWriter;
import java.io.File;
import java.lang.reflect.Field;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import org.chromium.android_webview.AwContents;
import org.chromium.android_webview.AwPdfExporter;
import org.chromium.android_webview.AwSettings;
import org.chromium.base.EarlyTraceEvent;
import org.chromium.base.ThreadUtils;
import org.chromium.base.TraceEvent;
import org.chromium.components.autofill.AutofillProvider;
import org.chromium.components.content_capture.OnscreenContentProvider;
import org.chromium.content.browser.JavascriptInjectorImpl;
import org.chromium.content.browser.selection.SelectionPopupControllerImpl;
import org.chromium.content.browser.selection.SmartSelectionClient;
import org.chromium.content.browser.webcontents.WebContentsImpl;
import org.chromium.content_public.browser.MessagePayload;
import org.chromium.content_public.browser.MessagePort;
import org.chromium.content_public.browser.SmartClipProvider;
import org.chromium.net.NetworkChangeNotifier;
import org.chromium.ui.base.EventForwarder;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class WebViewChromium implements WebViewProvider, WebViewProvider.ScrollDelegate, WebViewProvider.ViewDelegate, SmartClipProvider {
    public static boolean l;
    public final WebView a;
    public final WebView.PrivateAccess b;
    public C1323k00 c;
    public final C1299je d;
    public ContentSettingsAdapter e;
    public AwContents f;
    public final WebView.HitTestResult g;
    public final int h;
    public final WebViewChromiumFactoryProvider i;
    public final C1221iP j;
    public final boolean k;

    public WebViewChromium(WebViewChromiumFactoryProvider webViewChromiumFactoryProvider, WebView webView, WebView.PrivateAccess privateAccess, boolean z) {
        AbstractC1410lN.a("WebViewChromium.constructor");
        try {
            Context context = webView.getContext();
            if (!"com.android.pacprocessor".equals(context.getPackageName()) && context.isDeviceProtectedStorage()) {
                throw new IllegalArgumentException("WebView cannot be used with device protected storage");
            }
            this.a = webView;
            this.b = privateAccess;
            this.g = new WebView.HitTestResult();
            C1299je a = AbstractC1427le.a(webView.getContext());
            this.d = a;
            this.h = a.getApplicationInfo().targetSdkVersion;
            this.i = webViewChromiumFactoryProvider;
            this.k = z;
            webViewChromiumFactoryProvider.addWebViewAssetPath(webView.getContext());
            this.j = new C1221iP(webViewChromiumFactoryProvider.a, webViewChromiumFactoryProvider.b);
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable unused) {
            }
            throw th;
        }
    }

    public static void a() {
        if (ThreadUtils.f()) {
            return;
        }
        final IllegalStateException illegalStateException = new IllegalStateException("Calling View methods on another thread than the UI thread.");
        AbstractC2163x9.b(new Runnable() { // from class: com.android.webview.chromium.i
            @Override // java.lang.Runnable
            public final void run() {
                boolean z = WebViewChromium.l;
                throw illegalStateException;
            }
        });
        throw new IllegalStateException("Calling View methods on another thread than the UI thread.");
    }

    public static void b(WebView webView, WebView webView2) {
        AwContents awContents;
        AwContents awContents2 = ((WebViewChromium) webView.getWebViewProvider()).f;
        if (webView2 == null) {
            awContents = null;
        } else {
            awContents = ((WebViewChromium) webView2.getWebViewProvider()).f;
        }
        if (!awContents2.p(1)) {
            long JJ = J.N.JJ(2, awContents2.b);
            if (JJ == 0) {
                Log.w("cr_AwContents", "Popup WebView bind failed: no pending content.");
                if (awContents != null) {
                    awContents.j();
                    return;
                }
                return;
            }
            if (awContents == null) {
                J.N.VJ(3, JJ);
                return;
            }
            if (awContents.p(1)) {
                return;
            }
            Z6 i = awContents.i();
            awContents.G(JJ);
            J.N.VJ(11, awContents.b);
            awContents.D(i);
            awContents.U = true;
        }
    }

    public static boolean c(WebChromeClient webChromeClient) {
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.DOES_SUPPORT_FULLSCREEN", null);
        try {
            recordWebViewApiCall(18);
            boolean z = false;
            if (webChromeClient == null) {
                if (i != null) {
                    i.close();
                }
                return false;
            }
            boolean z2 = false;
            boolean z3 = false;
            for (Class<?> cls = webChromeClient.getClass(); cls != WebChromeClient.class && (!z2 || !z3); cls = cls.getSuperclass()) {
                if (!z2) {
                    try {
                        cls.getDeclaredMethod("onShowCustomView", View.class, WebChromeClient.CustomViewCallback.class);
                        z2 = true;
                    } catch (NoSuchMethodException unused) {
                    }
                }
                if (!z3) {
                    try {
                        cls.getDeclaredMethod("onHideCustomView", null);
                        z3 = true;
                    } catch (NoSuchMethodException unused2) {
                    }
                }
            }
            if (z2 && z3) {
                z = true;
            }
            if (i != null) {
                i.close();
            }
            return z;
        } catch (Throwable th) {
            if (i != null) {
                try {
                    i.close();
                } catch (Throwable unused3) {
                }
            }
            throw th;
        }
    }

    public static void recordWebViewApiCall(int i) {
        AbstractC1663pK.h(i, 235, "Android.WebView.ApiCall");
    }

    public static void recordWebViewSystemApiCall(int i) {
        AbstractC1663pK.h(i, 15, "Android.WebView.ApiCall.System");
    }

    public void addJavascriptInterface(Object obj, String str) {
        if (this.j.a()) {
            this.i.a(new RunnableC2357n(this, obj, str));
            return;
        }
        Class<JavascriptInterface> cls = null;
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.ADD_JAVASCRIPT_INTERFACE", null);
        try {
            recordWebViewApiCall(0);
            AwContents awContents = this.f;
            if (!awContents.p(1)) {
                if (awContents.g >= 17) {
                    cls = JavascriptInterface.class;
                }
                awContents.n().a(obj, str, cls);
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

    public void autofill(SparseArray sparseArray) {
        this.i.m(false);
        if (this.j.a()) {
            this.i.h(new w(this, sparseArray, 1));
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.AUTOFILL", null);
        try {
            recordWebViewApiCall(1);
            this.f.e(sparseArray);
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

    public boolean canGoBack() {
        boolean canGoBack;
        this.i.m(true);
        if (this.j.a()) {
            return ((Boolean) this.i.g(new CallableC2353j(this, 1))).booleanValue();
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.CAN_GO_BACK", null);
        try {
            recordWebViewApiCall(2);
            AwContents awContents = this.f;
            if (awContents.p(1)) {
                canGoBack = false;
            } else {
                canGoBack = awContents.m.canGoBack();
            }
            if (i != null) {
                i.close();
            }
            return canGoBack;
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

    public boolean canGoBackOrForward(int i) {
        boolean b;
        this.i.m(true);
        if (this.j.a()) {
            return ((Boolean) this.i.g(new CallableC2361s(this, i))).booleanValue();
        }
        TraceEvent i2 = TraceEvent.i("WebView.APICall.Framework.CAN_GO_BACK_OR_FORWARD", null);
        try {
            recordWebViewApiCall(3);
            AwContents awContents = this.f;
            if (awContents.p(1)) {
                b = false;
            } else {
                b = awContents.m.b(i);
            }
            if (i2 != null) {
                i2.close();
            }
            return b;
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

    public boolean canGoForward() {
        boolean canGoForward;
        this.i.m(true);
        if (this.j.a()) {
            return ((Boolean) this.i.g(new CallableC2353j(this, 2))).booleanValue();
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.CAN_GO_FORWARD", null);
        try {
            recordWebViewApiCall(4);
            AwContents awContents = this.f;
            if (awContents.p(1)) {
                canGoForward = false;
            } else {
                canGoForward = awContents.m.canGoForward();
            }
            if (i != null) {
                i.close();
            }
            return canGoForward;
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

    public boolean canZoomIn() {
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.CAN_ZOOM_IN", null);
        try {
            recordWebViewApiCall(5);
            if (this.j.a()) {
                if (i != null) {
                    i.close();
                }
                return false;
            }
            boolean f = this.f.f();
            if (i != null) {
                i.close();
            }
            return f;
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

    public boolean canZoomOut() {
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.CAN_ZOOM_OUT", null);
        try {
            recordWebViewApiCall(6);
            if (this.j.a()) {
                if (i != null) {
                    i.close();
                }
                return false;
            }
            boolean g = this.f.g();
            if (i != null) {
                i.close();
            }
            return g;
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

    public Picture capturePicture() {
        this.i.m(true);
        if (this.j.a()) {
            return (Picture) this.i.g(new CallableC2353j(this, 3));
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.CAPTURE_PICTURE", null);
        try {
            recordWebViewApiCall(7);
            Picture h = this.f.h();
            if (i != null) {
                i.close();
            }
            return h;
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

    public void clearCache(boolean z) {
        if (this.j.a()) {
            this.i.a(new RunnableC2355l(this, z, 4));
            return;
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.CLEAR_CACHE", null);
        try {
            recordWebViewApiCall(8);
            AwContents awContents = this.f;
            if (!awContents.p(1)) {
                J.N.VJZ(0, awContents.b, z);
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

    public void clearFormData() {
        if (this.j.a()) {
            this.i.a(new RunnableC2354k(this, 11));
            return;
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.CLEAR_FORM_DATA", null);
        try {
            recordWebViewApiCall(9);
            AutofillProvider autofillProvider = this.f.m0;
            if (autofillProvider != null) {
                autofillProvider.hideDatalistPopup();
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

    public void clearHistory() {
        if (this.j.a()) {
            this.i.a(new RunnableC2354k(this, 12));
            return;
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.CLEAR_HISTORY", null);
        try {
            recordWebViewApiCall(10);
            AwContents awContents = this.f;
            if (!awContents.p(1)) {
                awContents.m.clearHistory();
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

    public void clearMatches() {
        if (this.j.a()) {
            this.i.a(new RunnableC2354k(this, 15));
            return;
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.CLEAR_MATCHES", null);
        try {
            recordWebViewApiCall(11);
            AwContents awContents = this.f;
            if (!awContents.p(1)) {
                J.N.VJ(1, awContents.b);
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

    public void clearSslPreferences() {
        if (this.j.a()) {
            this.i.a(new RunnableC2354k(this, 13));
            return;
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.CLEAR_SSL_PREFERENCES", null);
        try {
            recordWebViewApiCall(12);
            AwContents awContents = this.f;
            if (!awContents.p(1)) {
                awContents.m.clearSslPreferences();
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

    public void clearView() {
        if (this.j.a()) {
            this.i.a(new RunnableC2354k(this, 5));
            return;
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.CLEAR_VIEW", null);
        try {
            recordWebViewApiCall(13);
            AwContents awContents = this.f;
            if (!awContents.p(1)) {
                J.N.VJ(2, awContents.b);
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

    public int computeHorizontalScrollOffset() {
        this.i.m(false);
        if (this.j.a()) {
            return ((Integer) this.i.g(new CallableC2353j(this, 20))).intValue();
        }
        return this.f.i0.computeHorizontalScrollOffset();
    }

    public int computeHorizontalScrollRange() {
        this.i.m(false);
        if (this.j.a()) {
            return ((Integer) this.i.g(new CallableC2353j(this, 19))).intValue();
        }
        return this.f.i0.computeHorizontalScrollRange();
    }

    public void computeScroll() {
        this.i.m(false);
        if (this.j.a()) {
            this.i.h(new RunnableC2354k(this, 0));
        } else {
            this.f.i0.computeScroll();
        }
    }

    public int computeVerticalScrollExtent() {
        this.i.m(false);
        if (this.j.a()) {
            return ((Integer) this.i.g(new CallableC2353j(this, 0))).intValue();
        }
        return this.f.i0.computeVerticalScrollExtent();
    }

    public int computeVerticalScrollOffset() {
        this.i.m(false);
        if (this.j.a()) {
            return ((Integer) this.i.g(new CallableC2353j(this, 22))).intValue();
        }
        return this.f.i0.computeVerticalScrollOffset();
    }

    public int computeVerticalScrollRange() {
        this.i.m(false);
        if (this.j.a()) {
            return ((Integer) this.i.g(new CallableC2353j(this, 21))).intValue();
        }
        return this.f.i0.computeVerticalScrollRange();
    }

    public WebBackForwardList copyBackForwardList() {
        this.i.m(true);
        if (this.j.a()) {
            return (WebBackForwardList) this.i.g(new CallableC2353j(this, 11));
        }
        C1529nE c1529nE = null;
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.COPY_BACK_FORWARD_LIST", null);
        try {
            recordWebViewApiCall(14);
            AwContents awContents = this.f;
            if (!awContents.p(1)) {
                c1529nE = awContents.m.f();
            }
            if (c1529nE == null) {
                c1529nE = new C1529nE();
            }
            C0778bZ c0778bZ = new C0778bZ(c1529nE);
            if (i != null) {
                i.close();
            }
            return c0778bZ;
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

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, org.chromium.android_webview.AwPdfExporter] */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.print.PrintDocumentAdapter, WV.K8] */
    public PrintDocumentAdapter createPrintDocumentAdapter(String str) {
        AwPdfExporter awPdfExporter = null;
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.CREATE_PRINT_DOCUMENT_ADAPTER", null);
        try {
            recordWebViewApiCall(15);
            a();
            AwContents awContents = this.f;
            if (!awContents.p(1)) {
                if (awContents.h0 == null) {
                    ViewGroup viewGroup = awContents.d;
                    ?? obj = new Object();
                    obj.d = viewGroup;
                    awContents.h0 = obj;
                    J.N.VJO(2, awContents.b, obj);
                }
                awPdfExporter = awContents.h0;
            }
            ?? printDocumentAdapter = new PrintDocumentAdapter();
            printDocumentAdapter.a = awPdfExporter;
            printDocumentAdapter.c = str;
            if (i != null) {
                i.close();
            }
            return printDocumentAdapter;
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

    public WebMessagePort[] createWebMessageChannel() {
        WebMessagePort[] webMessagePortArr = null;
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.CREATE_WEBMESSAGE_CHANNEL", null);
        try {
            recordWebViewApiCall(16);
            MessagePort[] b = this.j.b();
            int i2 = C1997uZ.b;
            if (b != null) {
                webMessagePortArr = new WebMessagePort[b.length];
                for (int i3 = 0; i3 < b.length; i3++) {
                    webMessagePortArr[i3] = new C1997uZ(b[i3]);
                }
            }
            if (i != null) {
                i.close();
            }
            return webMessagePortArr;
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

    public final void d(String str, String str2, String str3, String str4, String str5) {
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.LOAD_DATA_WITH_BASE_URL", null);
        try {
            recordWebViewApiCall(45);
            long uptimeMillis = SystemClock.uptimeMillis();
            this.f.r(str, str2, str3, str4, str5);
            AbstractC1663pK.k(SystemClock.uptimeMillis() - uptimeMillis, "Android.WebView.ApiCall.Duration.Framework.LOAD_DATA_WITH_BASE_URL");
            if (i != null) {
                i.close();
            }
        } finally {
        }
    }

    public void destroy() {
        if (this.j.a()) {
            this.i.a(new RunnableC2354k(this, 18));
            return;
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.DESTROY", null);
        try {
            recordWebViewApiCall(192);
            setWebChromeClient(null);
            setWebViewClient(null);
            C1323k00 c1323k00 = this.c;
            c1323k00.m = null;
            c1323k00.n = true;
            c1323k00.l = null;
            c1323k00.o = null;
            this.f.j();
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

    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        this.i.m(false);
        if (this.j.a()) {
            return ((Boolean) this.i.g(new C(this, keyEvent, 1))).booleanValue();
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.DISPATCH_KEY_EVENT", null);
        try {
            recordWebViewSystemApiCall(7);
            boolean dispatchKeyEvent = this.f.i0.dispatchKeyEvent(keyEvent);
            if (i != null) {
                i.close();
            }
            return dispatchKeyEvent;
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

    public void documentHasImages(Message message) {
        if (this.j.a()) {
            this.i.a(new v(this, message, 2));
            return;
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.DOCUMENT_HAS_IMAGES", null);
        try {
            recordWebViewApiCall(17);
            AwContents awContents = this.f;
            if (!awContents.p(1)) {
                J.N.VJO(3, awContents.b, message);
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

    public final void e(String str) {
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.LOAD_URL", null);
        try {
            recordWebViewApiCall(190);
            long uptimeMillis = SystemClock.uptimeMillis();
            AwContents awContents = this.f;
            if (!awContents.p(1) && str != null) {
                awContents.t(str, null);
            }
            AbstractC1663pK.k(SystemClock.uptimeMillis() - uptimeMillis, "Android.WebView.ApiCall.Duration.Framework.LOAD_URL");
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

    public void evaluateJavaScript(String str, ValueCallback valueCallback) {
        if (this.k && this.j.a()) {
            this.i.a(new RunnableC2357n(this, str, valueCallback, 2));
            return;
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.EVALUATE_JAVASCRIPT", null);
        try {
            recordWebViewApiCall(19);
            a();
            this.f.l(str, AbstractC1489mc.a(valueCallback));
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

    @Override // org.chromium.content_public.browser.SmartClipProvider
    public void extractSmartClipData(int i, int i2, int i3, int i4) {
        TraceEvent i5 = TraceEvent.i("WebView.APICall.Framework.EXTRACT_SMART_CLIP_DATA", null);
        try {
            recordWebViewApiCall(20);
            a();
            this.f.extractSmartClipData(i, i2, i3, i4);
            if (i5 != null) {
                i5.close();
            }
        } catch (Throwable th) {
            if (i5 != null) {
                try {
                    i5.close();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }

    public final void f(String str, Map map) {
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.LOAD_URL_ADDITIONAL_HEADERS", null);
        try {
            recordWebViewApiCall(191);
            long uptimeMillis = SystemClock.uptimeMillis();
            this.f.t(str, map);
            AbstractC1663pK.k(SystemClock.uptimeMillis() - uptimeMillis, "Android.WebView.ApiCall.Duration.Framework.LOAD_URL_ADDITIONAL_HEADERS");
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

    public int findAll(String str) {
        findAllAsync(str);
        return 0;
    }

    public void findAllAsync(String str) {
        if (this.j.a()) {
            this.i.a(new RunnableC2358o(this, str, 1));
            return;
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.FIND_ALL_ASYNC", null);
        try {
            recordWebViewApiCall(194);
            AwContents awContents = this.f;
            if (!awContents.p(1)) {
                if (str != null) {
                    J.N.VJO(4, awContents.b, str);
                } else {
                    throw new IllegalArgumentException("Search string shouldn't be null");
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

    public View findFocus(View view) {
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.FIND_FOCUS", null);
        try {
            recordWebViewApiCall(214);
            if (i != null) {
                i.close();
            }
            return view;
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

    public View findHierarchyView(String str, int i) {
        return null;
    }

    public void findNext(boolean z) {
        if (this.j.a()) {
            this.i.a(new RunnableC2355l(this, z, 5));
            return;
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.FIND_NEXT", null);
        try {
            recordWebViewApiCall(21);
            AwContents awContents = this.f;
            if (!awContents.p(1)) {
                J.N.VJZ(2, awContents.b, z);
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

    public void flingScroll(int i, int i2) {
        if (this.j.a()) {
            this.i.a(new x(this, i, i2, 0));
            return;
        }
        TraceEvent i3 = TraceEvent.i("WebView.APICall.Framework.FLING_SCROLL", null);
        try {
            recordWebViewApiCall(198);
            AwContents awContents = this.f;
            if (!awContents.p(1)) {
                EventForwarder I = awContents.j.I();
                long uptimeMillis = SystemClock.uptimeMillis();
                float f = -i;
                float f2 = -i2;
                long j = I.c;
                if (j != 0) {
                    J.N.VFFJJOZZ(0, f, f2, j, uptimeMillis, I, false, true);
                }
            }
            if (i3 != null) {
                i3.close();
            }
        } finally {
        }
    }

    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        this.i.m(false);
        if (this.j.a()) {
            return (AccessibilityNodeProvider) this.i.g(new CallableC2353j(this, 16));
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.GET_ACCESSIBILITY_NODE_PROVIDER", null);
        try {
            recordWebViewApiCall(203);
            AccessibilityNodeProvider accessibilityNodeProvider = this.f.i0.getAccessibilityNodeProvider();
            if (i != null) {
                i.close();
            }
            return accessibilityNodeProvider;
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

    public SslCertificate getCertificate() {
        this.i.m(true);
        if (this.j.a()) {
            return (SslCertificate) this.i.g(new CallableC2353j(this, 17));
        }
        SslCertificate sslCertificate = null;
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.GET_CERTIFICATE", null);
        try {
            recordWebViewApiCall(22);
            AwContents awContents = this.f;
            if (!awContents.p(1)) {
                sslCertificate = HQ.a((byte[]) J.N.OJ(1, awContents.b));
            }
            if (i != null) {
                i.close();
            }
            return sslCertificate;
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

    public int getContentHeight() {
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.GET_CONTENT_HEIGHT", null);
        try {
            recordWebViewApiCall(23);
            AwContents awContents = this.f;
            int i2 = 0;
            if (awContents == null) {
                if (i != null) {
                    i.close();
                }
                return 0;
            }
            if (!awContents.p(1)) {
                i2 = (int) Math.ceil(awContents.g0);
            }
            if (i != null) {
                i.close();
            }
            return i2;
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

    public int getContentWidth() {
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.GET_CONTENT_WIDTH", null);
        try {
            recordWebViewApiCall(24);
            AwContents awContents = this.f;
            int i2 = 0;
            if (awContents == null) {
                if (i != null) {
                    i.close();
                }
                return 0;
            }
            if (!awContents.p(1)) {
                i2 = (int) Math.ceil(awContents.f0);
            }
            if (i != null) {
                i.close();
            }
            return i2;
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

    public Bitmap getFavicon() {
        this.i.m(true);
        if (this.j.a()) {
            return (Bitmap) this.i.g(new CallableC2353j(this, 8));
        }
        Bitmap bitmap = null;
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.GET_FAVICON", null);
        try {
            recordWebViewApiCall(25);
            AwContents awContents = this.f;
            if (!awContents.p(1)) {
                bitmap = awContents.S;
            }
            if (i != null) {
                i.close();
            }
            return bitmap;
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

    public Handler getHandler(Handler handler) {
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.GET_HANDLER", null);
        try {
            recordWebViewApiCall(213);
            if (i != null) {
                i.close();
            }
            return handler;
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

    public WebView.HitTestResult getHitTestResult() {
        this.i.m(true);
        if (this.j.a()) {
            return (WebView.HitTestResult) this.i.g(new CallableC2353j(this, 4));
        }
        W6 w6 = null;
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.GET_HIT_TEST_RESULT", null);
        try {
            recordWebViewApiCall(26);
            AwContents awContents = this.f;
            if (!awContents.p(1)) {
                J.N.VJ(14, awContents.b);
                w6 = awContents.X;
            }
            this.g.setType(w6.a);
            this.g.setExtra(w6.b);
            WebView.HitTestResult hitTestResult = this.g;
            if (i != null) {
                i.close();
            }
            return hitTestResult;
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

    public String[] getHttpAuthUsernamePassword(String str, String str2) {
        this.i.m(true);
        if (this.j.a()) {
            return (String[]) this.i.g(new J(this, str, str2));
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.GET_HTTP_AUTH_USERNAME_PASSWORD", null);
        try {
            recordWebViewApiCall(27);
            String[] httpAuthUsernamePassword = ((WebViewDatabaseAdapter) this.i.getWebViewDatabase(this.d)).getHttpAuthUsernamePassword(str, str2);
            if (i != null) {
                i.close();
            }
            return httpAuthUsernamePassword;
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

    public String getOriginalUrl() {
        this.i.m(true);
        if (this.j.a()) {
            return (String) this.i.g(new CallableC2353j(this, 6));
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.GET_ORIGINAL_URL", null);
        try {
            recordWebViewApiCall(28);
            String o = this.f.o();
            if (i != null) {
                i.close();
            }
            return o;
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

    public int getProgress() {
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.GET_PROGRESS", null);
        try {
            recordWebViewApiCall(29);
            AwContents awContents = this.f;
            int i2 = 100;
            if (awContents == null) {
                if (i != null) {
                    i.close();
                }
                return 100;
            }
            if (awContents.p(1)) {
                i2 = 0;
            } else if (awContents.j.e()) {
                i2 = Math.round(awContents.j.t() * 100.0f);
            }
            if (i != null) {
                i.close();
            }
            return i2;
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

    public boolean getRendererPriorityWaivedWhenNotVisible() {
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.GET_RENDERER_PRIORITY_WAIVED_WHEN_NOT_VISIBLE", null);
        try {
            recordWebViewApiCall(188);
            boolean z = this.f.R;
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

    public int getRendererRequestedPriority() {
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.GET_RENDERER_REQUESTED_PRIORITY", null);
        try {
            recordWebViewApiCall(187);
            int i2 = this.f.Q;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i != null) {
                        i.close();
                    }
                    return 2;
                }
                if (i != null) {
                    i.close();
                }
                return 1;
            }
            if (i != null) {
                i.close();
            }
            return 0;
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

    public float getScale() {
        float f;
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.GET_SCALE", null);
        try {
            recordWebViewApiCall(30);
            this.i.m(true);
            AwContents awContents = this.f;
            if (awContents.p(1)) {
                f = 1.0f;
            } else {
                f = awContents.i.a.c.f * awContents.c0;
            }
            if (i != null) {
                i.close();
            }
            return f;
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

    public WebSettings getSettings() {
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.GET_SETTINGS", null);
        try {
            recordWebViewApiCall(31);
            ContentSettingsAdapter contentSettingsAdapter = this.e;
            if (i != null) {
                i.close();
            }
            return contentSettingsAdapter;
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

    public TextClassifier getTextClassifier() {
        TextClassifier textClassifier = null;
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.GET_TEXT_CLASSIFIER", null);
        try {
            recordWebViewApiCall(32);
            SmartSelectionClient smartSelectionClient = SelectionPopupControllerImpl.k(this.f.j).F;
            if (smartSelectionClient != null) {
                textClassifier = smartSelectionClient.b.a();
            }
            if (i != null) {
                i.close();
            }
            return textClassifier;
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

    public String getTitle() {
        this.i.m(true);
        if (this.j.a()) {
            return (String) this.i.g(new CallableC2353j(this, 7));
        }
        String str = null;
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.GET_TITLE", null);
        try {
            recordWebViewApiCall(33);
            AwContents awContents = this.f;
            if (!awContents.p(1)) {
                str = awContents.j.getTitle();
            }
            if (i != null) {
                i.close();
            }
            return str;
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

    public String getTouchIconUrl() {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004d A[Catch: all -> 0x0057, TRY_LEAVE, TryCatch #0 {all -> 0x0057, blocks: (B:8:0x0026, B:16:0x004d, B:18:0x0033, B:20:0x003b), top: B:7:0x0026 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getUrl() {
        /*
            r4 = this;
            com.android.webview.chromium.WebViewChromiumFactoryProvider r0 = r4.i
            r1 = 1
            r0.m(r1)
            WV.iP r0 = r4.j
            boolean r0 = r0.a()
            if (r0 == 0) goto L1d
            com.android.webview.chromium.WebViewChromiumFactoryProvider r0 = r4.i
            com.android.webview.chromium.j r1 = new com.android.webview.chromium.j
            r2 = 5
            r1.<init>(r4, r2)
            java.lang.Object r4 = r0.g(r1)
            java.lang.String r4 = (java.lang.String) r4
            return r4
        L1d:
            java.lang.String r0 = "WebView.APICall.Framework.GET_URL"
            r2 = 0
            org.chromium.base.TraceEvent r0 = org.chromium.base.TraceEvent.i(r0, r2)
            r3 = 34
            recordWebViewApiCall(r3)     // Catch: java.lang.Throwable -> L57
            org.chromium.android_webview.AwContents r4 = r4.f     // Catch: java.lang.Throwable -> L57
            boolean r1 = r4.p(r1)     // Catch: java.lang.Throwable -> L57
            if (r1 == 0) goto L33
        L31:
            r4 = r2
            goto L4a
        L33:
            org.chromium.content_public.browser.WebContents r4 = r4.j     // Catch: java.lang.Throwable -> L57
            org.chromium.url.GURL r4 = r4.s()     // Catch: java.lang.Throwable -> L57
            if (r4 == 0) goto L31
            java.lang.String r1 = r4.b()     // Catch: java.lang.Throwable -> L57
            java.lang.String r1 = r1.trim()     // Catch: java.lang.Throwable -> L57
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L57
            if (r1 == 0) goto L4a
            goto L31
        L4a:
            if (r4 != 0) goto L4d
            goto L51
        L4d:
            java.lang.String r2 = r4.b()     // Catch: java.lang.Throwable -> L57
        L51:
            if (r0 == 0) goto L56
            r0.close()
        L56:
            return r2
        L57:
            r4 = move-exception
            if (r0 == 0) goto L5d
            r0.close()     // Catch: java.lang.Throwable -> L5d
        L5d:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.webview.chromium.WebViewChromium.getUrl():java.lang.String");
    }

    public int getVisibleTitleHeight() {
        return 0;
    }

    public WebChromeClient getWebChromeClient() {
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.GET_WEBCHROME_CLIENT", null);
        try {
            recordWebViewApiCall(35);
            WebChromeClient webChromeClient = this.j.f;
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

    public WebViewClient getWebViewClient() {
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.GET_WEBVIEW_CLIENT", null);
        try {
            recordWebViewApiCall(36);
            WebViewClient webViewClient = this.j.e;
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

    public WebViewRenderProcess getWebViewRenderProcess() {
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.GET_WEBVIEW_RENDER_PROCESS", null);
        try {
            recordWebViewApiCall(195);
            F00 a = F00.a(this.j.d());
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

    public WebViewRenderProcessClient getWebViewRenderProcessClient() {
        AbstractC1348kP e = this.j.e();
        if (e == null || !(e instanceof H00)) {
            return null;
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.GET_WEBVIEW_RENDER_PROCESS_CLIENT", null);
        try {
            recordWebViewApiCall(197);
            WebViewRenderProcessClient webViewRenderProcessClient = ((H00) e).b;
            if (i != null) {
                i.close();
            }
            return webViewRenderProcessClient;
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

    public View getZoomControls() {
        this.i.m(false);
        if (!this.j.a()) {
            Log.w("WebViewChromium", "WebView doesn't support getZoomControls");
            if (this.f.A.r()) {
                return new View(this.d);
            }
            return null;
        }
        return null;
    }

    public void goBack() {
        if (this.j.a()) {
            this.i.a(new RunnableC2354k(this, 3));
            return;
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.GO_BACK", null);
        try {
            recordWebViewApiCall(37);
            AwContents awContents = this.f;
            if (!awContents.p(1) && awContents.m.canGoBack()) {
                awContents.m.goBack();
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

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
    
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0044, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void goBackOrForward(int r4) {
        /*
            r3 = this;
            WV.iP r0 = r3.j
            boolean r0 = r0.a()
            if (r0 == 0) goto L14
            com.android.webview.chromium.WebViewChromiumFactoryProvider r0 = r3.i
            com.android.webview.chromium.t r1 = new com.android.webview.chromium.t
            r2 = 0
            r1.<init>(r3, r4, r2)
            r0.a(r1)
            return
        L14:
            r0 = 0
            java.lang.String r1 = "WebView.APICall.Framework.GO_BACK_OR_FORWARD"
            org.chromium.base.TraceEvent r0 = org.chromium.base.TraceEvent.i(r1, r0)
            r1 = 38
            recordWebViewApiCall(r1)     // Catch: java.lang.Throwable -> L45
            org.chromium.android_webview.AwContents r3 = r3.f     // Catch: java.lang.Throwable -> L45
            r1 = 1
            boolean r2 = r3.p(r1)     // Catch: java.lang.Throwable -> L45
            if (r2 == 0) goto L2b
            r2 = 0
            goto L31
        L2b:
            org.chromium.content_public.browser.NavigationController r2 = r3.m     // Catch: java.lang.Throwable -> L45
            boolean r2 = r2.b(r4)     // Catch: java.lang.Throwable -> L45
        L31:
            if (r2 != 0) goto L34
            goto L3f
        L34:
            boolean r1 = r3.p(r1)     // Catch: java.lang.Throwable -> L45
            if (r1 != 0) goto L3f
            org.chromium.content_public.browser.NavigationController r3 = r3.m     // Catch: java.lang.Throwable -> L45
            r3.a(r4)     // Catch: java.lang.Throwable -> L45
        L3f:
            if (r0 == 0) goto L44
            r0.close()
        L44:
            return
        L45:
            r3 = move-exception
            if (r0 == 0) goto L4b
            r0.close()     // Catch: java.lang.Throwable -> L4b
        L4b:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.webview.chromium.WebViewChromium.goBackOrForward(int):void");
    }

    public void goForward() {
        if (this.j.a()) {
            this.i.a(new RunnableC2354k(this, 4));
            return;
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.GO_FORWARD", null);
        try {
            recordWebViewApiCall(39);
            AwContents awContents = this.f;
            if (!awContents.p(1) && awContents.m.canGoForward()) {
                awContents.m.goForward();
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

    public void init(Map map, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        int i = 1;
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.i.b.j.get() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        AbstractC1410lN.a("WebViewChromium.init");
        if (z) {
            try {
                this.i.m(true);
                if (this.h < 19) {
                    Log.w("WebViewChromium", "Private browsing is not supported in WebView.");
                    TextView textView = new TextView(this.d);
                    textView.setText(this.d.getString(AbstractC0763bK.k0));
                    this.a.addView(textView);
                } else {
                    throw new IllegalArgumentException("Private browsing is not supported in WebView.");
                }
            } finally {
            }
        }
        this.a.setDefaultFocusHighlightEnabled(false);
        if (this.h >= 18) {
            this.i.m(false);
            a();
        } else {
            this.i.m(true);
        }
        int i2 = this.h;
        if (i2 < 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (i2 < 19) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (i2 <= 23) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (i2 <= 23) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (i2 <= 23) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.c = this.i.b(this.a, this.d);
        AbstractC1410lN.a("WebViewChromium.ContentSettingsAdapter");
        try {
            WebViewChromiumFactoryProvider webViewChromiumFactoryProvider = this.i;
            AwSettings awSettings = new AwSettings(this.d, z3, z4, z5, z6, z7);
            webViewChromiumFactoryProvider.getClass();
            this.e = new ContentSettingsAdapter(awSettings);
            Trace.endSection();
            if (this.h < 21) {
                this.e.setMixedContentMode(0);
                this.e.setAcceptThirdPartyCookies(true);
                AwSettings awSettings2 = this.e.a;
                synchronized (awSettings2.j) {
                    try {
                        if (!awSettings2.K) {
                            awSettings2.K = true;
                            awSettings2.y0.b();
                        }
                    } finally {
                    }
                }
            }
            if (this.h >= 28) {
                AwSettings awSettings3 = this.e.a;
                synchronized (awSettings3.j) {
                    try {
                        if (!awSettings3.Y) {
                            awSettings3.Y = true;
                            awSettings3.y0.b();
                        }
                    } finally {
                    }
                }
                AwSettings awSettings4 = this.e.a;
                synchronized (awSettings4.j) {
                    try {
                        if (!awSettings4.Z) {
                            awSettings4.Z = true;
                            awSettings4.y0.b();
                        }
                    } finally {
                    }
                }
            }
            if (this.k) {
                try {
                    Field declaredField = Class.forName("android.webkit.WebView").getDeclaredField("sEnforceThreadChecking");
                    declaredField.setAccessible(true);
                    declaredField.setBoolean(null, false);
                    declaredField.setAccessible(false);
                } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoSuchFieldException unused) {
                    Log.w("WebViewChromium", "Failed to disable thread checking.");
                }
            }
            this.j.d = this.c;
            this.i.a(new RunnableC2355l(this, z, i));
            Trace.endSection();
            if (this.i.b.j.get() == 1) {
                if (!z2) {
                    AbstractC1663pK.k(SystemClock.uptimeMillis() - uptimeMillis, "Android.WebView.Startup.CreationTime.Stage2.ProviderInit.Cold");
                    long j = this.i.getInitInfo().c;
                    long j2 = this.i.getInitInfo().d;
                    if (TraceEvent.b) {
                        J.N.VJJ(6, j, j2);
                    }
                    long j3 = this.i.getInitInfo().a;
                    long j4 = this.i.getInitInfo().b;
                    if (TraceEvent.b) {
                        J.N.VJJ(5, j3, j4);
                    }
                    long uptimeMillis2 = SystemClock.uptimeMillis() - uptimeMillis;
                    if (TraceEvent.b) {
                        J.N.VJJZ(0, uptimeMillis, uptimeMillis2, true);
                        return;
                    }
                    return;
                }
                AbstractC1663pK.k(SystemClock.uptimeMillis() - uptimeMillis, "Android.WebView.Startup.CreationTime.Stage2.ProviderInit.Warm");
                long uptimeMillis3 = SystemClock.uptimeMillis() - uptimeMillis;
                if (TraceEvent.b) {
                    J.N.VJJZ(0, uptimeMillis, uptimeMillis3, false);
                }
            }
        } finally {
        }
    }

    public void insertVisualStateCallback(long j, WebView.VisualStateCallback visualStateCallback) {
        IZ iz = null;
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.INSERT_VISUAL_STATE_CALLBACK", null);
        try {
            recordWebViewApiCall(40);
            C1221iP c1221iP = this.j;
            if (visualStateCallback != null) {
                iz = new IZ(visualStateCallback);
            }
            c1221iP.f(iz, j);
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

    public void invokeZoomPicker() {
        ZoomButtonsController a;
        if (this.j.a()) {
            this.i.a(new RunnableC2354k(this, 6));
            return;
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.INVOKE_ZOOM_PICKER", null);
        try {
            recordWebViewApiCall(41);
            AwContents awContents = this.f;
            if (!awContents.p(1) && (a = awContents.w.a()) != null) {
                a.setVisible(true);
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

    public boolean isPaused() {
        boolean z;
        this.i.m(true);
        if (this.j.a()) {
            return ((Boolean) this.i.g(new CallableC2353j(this, 9))).booleanValue();
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.IS_PAUSED", null);
        try {
            recordWebViewApiCall(42);
            AwContents awContents = this.f;
            if (awContents.p(1)) {
                z = false;
            } else {
                z = awContents.D;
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

    public boolean isPrivateBrowsingEnabled() {
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.IS_PRIVATE_BROWSING_ENABLED", null);
        try {
            recordWebViewApiCall(43);
            if (i != null) {
                i.close();
            }
            return false;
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

    public void loadData(String str, String str2, String str3) {
        this.i.m(true);
        if (this.j.a()) {
            this.i.a(new RunnableC2359p(this, str, str2, str3));
            return;
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.LOAD_DATA", null);
        try {
            recordWebViewApiCall(44);
            this.f.q(str, str2, str3);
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

    public void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        this.i.m(true);
        if (this.j.a()) {
            this.i.a(new RunnableC2360q(this, str, str2, str3, str4, str5));
        } else {
            d(str, str2, str3, str4, str5);
        }
    }

    public void loadUrl(String str, Map map) {
        this.i.m(true);
        if (this.j.a()) {
            this.i.a(new RunnableC2357n(this, str, map, 0));
        } else {
            f(str, map);
        }
    }

    public void notifyFindDialogDismissed() {
        if (this.j.a()) {
            this.i.a(new RunnableC2354k(this, 14));
            return;
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.NOTIFY_FIND_DIALOG_DISMISSED", null);
        try {
            recordWebViewApiCall(46);
            clearMatches();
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

    public void onActivityResult(int i, int i2, Intent intent) {
        String charSequence;
        if (this.j.a()) {
            this.i.a(new B(this, i, i2, intent));
            return;
        }
        AwContents awContents = this.f;
        if (!awContents.p(0)) {
            SelectionPopupControllerImpl k = SelectionPopupControllerImpl.k(awContents.j);
            if (i == 100 && i2 == -1 && intent != null) {
                CharSequence charSequenceExtra = intent.getCharSequenceExtra("android.intent.extra.PROCESS_TEXT");
                if (charSequenceExtra == null) {
                    charSequence = null;
                } else {
                    charSequence = charSequenceExtra.toString();
                }
                WebContentsImpl webContentsImpl = k.e;
                if (webContentsImpl != null && charSequence != null) {
                    if ((k.B || !k.x) && k.q) {
                        webContentsImpl.u();
                        J.N.VJO(109, webContentsImpl.b, charSequence);
                        return;
                    }
                    return;
                }
                return;
            }
            Log.e("cr_AwContents", "Received activity result for an unknown request code " + i);
        }
    }

    public void onAttachedToWindow() {
        this.i.m(false);
        a();
        this.f.u();
    }

    public boolean onCheckIsTextEditor() {
        this.i.m(false);
        if (this.j.a()) {
            return ((Boolean) this.i.g(new CallableC2353j(this, 18))).booleanValue();
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.ON_CHECK_IS_TEXT_EDITOR", null);
        try {
            recordWebViewSystemApiCall(13);
            boolean onCheckIsTextEditor = this.f.i0.onCheckIsTextEditor();
            if (i != null) {
                i.close();
            }
            return onCheckIsTextEditor;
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

    public void onConfigurationChanged(Configuration configuration) {
        if (this.j.a()) {
            this.i.a(new w(this, configuration, 4));
            return;
        }
        AwContents awContents = this.f;
        awContents.i0.onConfigurationChanged(configuration);
        if (!awContents.p(0)) {
            J.N.VJ(8, awContents.b);
        }
    }

    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        this.i.m(false);
        if (this.j.a()) {
            return null;
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.ON_CREATE_INPUT_CONNECTION", null);
        try {
            recordWebViewSystemApiCall(2);
            InputConnection onCreateInputConnection = this.f.i0.onCreateInputConnection(editorInfo);
            if (i != null) {
                i.close();
            }
            return onCreateInputConnection;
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

    public void onDetachedFromWindow() {
        if (this.j.a()) {
            this.i.a(new RunnableC2354k(this, 17));
        } else {
            this.f.w();
        }
    }

    public boolean onDragEvent(DragEvent dragEvent) {
        this.i.m(false);
        if (this.j.a()) {
            return ((Boolean) this.i.g(new C(this, dragEvent, 0))).booleanValue();
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.ON_DRAG_EVENT", null);
        try {
            recordWebViewSystemApiCall(1);
            boolean onDragEvent = this.f.i0.onDragEvent(dragEvent);
            if (i != null) {
                i.close();
            }
            return onDragEvent;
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

    public void onDraw(Canvas canvas) {
        this.i.m(true);
        if (this.j.a()) {
            this.i.h(new w(this, canvas, 3));
            return;
        }
        AwContents awContents = this.f;
        awContents.getClass();
        try {
            TraceEvent.a("AwContents.onDraw", null);
            awContents.i0.onDraw(canvas);
        } finally {
            TraceEvent.b("AwContents.onDraw");
        }
    }

    public void onDrawVerticalScrollBar(Canvas canvas, Drawable drawable, int i, int i2, int i3, int i4) {
        this.b.super_onDrawVerticalScrollBar(canvas, drawable, i, i2, i3, i4);
    }

    public void onFinishTemporaryDetach() {
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.ON_FINISH_TEMPORARY_DETACH", null);
        try {
            recordWebViewSystemApiCall(12);
            this.f.k0 = false;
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

    public void onFocusChanged(boolean z, int i, Rect rect) {
        if (this.j.a()) {
            this.i.a(new G(this, z, i, rect));
            return;
        }
        TraceEvent i2 = TraceEvent.i("WebView.APICall.Framework.ON_FOCUS_CHANGED", null);
        try {
            recordWebViewSystemApiCall(6);
            AwContents awContents = this.f;
            if (!awContents.k0) {
                awContents.i0.a(z);
            }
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

    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        boolean z = false;
        this.i.m(false);
        if (this.j.a()) {
            return ((Boolean) this.i.g(new I(this, motionEvent, 2))).booleanValue();
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.ON_GENERIC_MOTION_EVENT", null);
        try {
            recordWebViewSystemApiCall(9);
            AwContents awContents = this.f;
            if (!awContents.p(0)) {
                z = awContents.i0.onGenericMotionEvent(motionEvent);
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

    public boolean onHoverEvent(MotionEvent motionEvent) {
        this.i.m(false);
        if (this.j.a()) {
            return ((Boolean) this.i.g(new I(this, motionEvent, 1))).booleanValue();
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.ON_HOVER_EVENT", null);
        try {
            recordWebViewSystemApiCall(8);
            boolean onHoverEvent = this.f.i0.onHoverEvent(motionEvent);
            if (i != null) {
                i.close();
            }
            return onHoverEvent;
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

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        this.i.m(false);
        if (this.j.a()) {
            return ((Boolean) this.i.g(new E(i, 0, keyEvent, this))).booleanValue();
        }
        TraceEvent i2 = TraceEvent.i("WebView.APICall.Framework.ON_KEY_DOWN", null);
        try {
            recordWebViewSystemApiCall(4);
            if (i2 != null) {
                i2.close();
            }
            return false;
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

    public boolean onKeyMultiple(int i, int i2, KeyEvent keyEvent) {
        this.i.m(false);
        if (this.j.a()) {
            return ((Boolean) this.i.g(new D(i, i2, keyEvent, this))).booleanValue();
        }
        TraceEvent i3 = TraceEvent.i("WebView.APICall.Framework.ON_KEY_MULTIPLE", null);
        try {
            recordWebViewSystemApiCall(3);
            if (i3 != null) {
                i3.close();
            }
            return false;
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

    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        this.i.m(false);
        if (this.j.a()) {
            return ((Boolean) this.i.g(new E(i, 1, keyEvent, this))).booleanValue();
        }
        TraceEvent i2 = TraceEvent.i("WebView.APICall.Framework.ON_KEY_UP", null);
        try {
            recordWebViewSystemApiCall(5);
            boolean onKeyUp = this.f.i0.onKeyUp(i, keyEvent);
            if (i2 != null) {
                i2.close();
            }
            return onKeyUp;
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

    public void onMeasure(int i, int i2) {
        this.i.m(false);
        if (this.j.a()) {
            this.i.h(new x(this, i, i2, 1));
        } else {
            this.f.i0.onMeasure(i, i2);
        }
    }

    public void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        if (this.j.a()) {
            this.i.a(new A(this, i, i2, z, z2));
        } else {
            this.f.i0.f(i, i2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003d, code lost:
    
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0040, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onPause() {
        /*
            r5 = this;
            WV.iP r0 = r5.j
            boolean r0 = r0.a()
            if (r0 == 0) goto L15
            com.android.webview.chromium.WebViewChromiumFactoryProvider r0 = r5.i
            com.android.webview.chromium.k r1 = new com.android.webview.chromium.k
            r2 = 9
            r1.<init>(r5, r2)
            r0.a(r1)
            return
        L15:
            r0 = 0
            java.lang.String r1 = "WebView.APICall.Framework.ON_PAUSE"
            org.chromium.base.TraceEvent r0 = org.chromium.base.TraceEvent.i(r1, r0)
            r1 = 47
            recordWebViewApiCall(r1)     // Catch: java.lang.Throwable -> L41
            org.chromium.android_webview.AwContents r5 = r5.f     // Catch: java.lang.Throwable -> L41
            boolean r1 = r5.D     // Catch: java.lang.Throwable -> L41
            if (r1 != 0) goto L3b
            r1 = 0
            boolean r1 = r5.p(r1)     // Catch: java.lang.Throwable -> L41
            if (r1 == 0) goto L2f
            goto L3b
        L2f:
            r1 = 1
            r5.D = r1     // Catch: java.lang.Throwable -> L41
            long r2 = r5.b     // Catch: java.lang.Throwable -> L41
            r4 = 3
            J.N.VJZ(r4, r2, r1)     // Catch: java.lang.Throwable -> L41
            r5.N()     // Catch: java.lang.Throwable -> L41
        L3b:
            if (r0 == 0) goto L40
            r0.close()
        L40:
            return
        L41:
            r5 = move-exception
            if (r0 == 0) goto L47
            r0.close()     // Catch: java.lang.Throwable -> L47
        L47:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.webview.chromium.WebViewChromium.onPause():void");
    }

    public void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i) {
        this.i.m(false);
        if (this.j.a()) {
            this.i.h(new y(this, viewStructure, i, 0));
            return;
        }
        TraceEvent i2 = TraceEvent.i("WebView.APICall.Framework.ON_PROVIDE_AUTOFILL_VIRTUAL_STRUCTURE", null);
        try {
            recordWebViewApiCall(48);
            this.f.x(viewStructure);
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

    public void onProvideContentCaptureStructure(ViewStructure viewStructure, int i) {
        if (C0109Ef.d.c("dump-captured-content-to-logcat-for-testing")) {
            Log.i("ContentCapture", "onProvideContentCaptureStructure");
        }
        TraceEvent i2 = TraceEvent.i("WebView.APICall.Framework.ON_PROVIDE_CONTENT_CAPTURE_STRUCTURE", null);
        try {
            recordWebViewApiCall(202);
            AwContents awContents = this.f;
            OnscreenContentProvider onscreenContentProvider = new OnscreenContentProvider(AbstractC1427le.a(this.a.getContext()), this.a, viewStructure, this.f.j);
            OnscreenContentProvider onscreenContentProvider2 = awContents.p0;
            if (onscreenContentProvider2 != null) {
                long j = onscreenContentProvider2.a;
                if (j != 0) {
                    J.N.VJ(28, j);
                    onscreenContentProvider2.a = 0L;
                }
            }
            awContents.p0 = onscreenContentProvider;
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

    public void onProvideVirtualStructure(ViewStructure viewStructure) {
        this.i.m(false);
        if (this.j.a()) {
            this.i.h(new w(this, viewStructure, 2));
            return;
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.ON_PROVIDE_VIRTUAL_STRUCTURE", null);
        try {
            recordWebViewApiCall(204);
            this.f.y(viewStructure);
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

    public PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        DR dr = this.f.x0;
        if (dr.g) {
            if (dr.f) {
                if (!dr.e) {
                    int g = dr.b().g();
                    if (g != 0) {
                        dr.c = PointerIcon.getSystemIcon(dr.a, g);
                    }
                    dr.e = true;
                }
                return dr.c;
            }
            return dr.c;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
    
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003f, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onResume() {
        /*
            r5 = this;
            WV.iP r0 = r5.j
            boolean r0 = r0.a()
            if (r0 == 0) goto L15
            com.android.webview.chromium.WebViewChromiumFactoryProvider r0 = r5.i
            com.android.webview.chromium.k r1 = new com.android.webview.chromium.k
            r2 = 10
            r1.<init>(r5, r2)
            r0.a(r1)
            return
        L15:
            r0 = 0
            java.lang.String r1 = "WebView.APICall.Framework.ON_RESUME"
            org.chromium.base.TraceEvent r0 = org.chromium.base.TraceEvent.i(r1, r0)
            r1 = 49
            recordWebViewApiCall(r1)     // Catch: java.lang.Throwable -> L40
            org.chromium.android_webview.AwContents r5 = r5.f     // Catch: java.lang.Throwable -> L40
            boolean r1 = r5.D     // Catch: java.lang.Throwable -> L40
            if (r1 == 0) goto L3a
            r1 = 0
            boolean r2 = r5.p(r1)     // Catch: java.lang.Throwable -> L40
            if (r2 == 0) goto L2f
            goto L3a
        L2f:
            r5.D = r1     // Catch: java.lang.Throwable -> L40
            long r2 = r5.b     // Catch: java.lang.Throwable -> L40
            r4 = 3
            J.N.VJZ(r4, r2, r1)     // Catch: java.lang.Throwable -> L40
            r5.N()     // Catch: java.lang.Throwable -> L40
        L3a:
            if (r0 == 0) goto L3f
            r0.close()
        L3f:
            return
        L40:
            r5 = move-exception
            if (r0 == 0) goto L46
            r0.close()     // Catch: java.lang.Throwable -> L46
        L46:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.webview.chromium.WebViewChromium.onResume():void");
    }

    public void onScrollChanged(int i, int i2, int i3, int i4) {
        if (this.j.a()) {
            this.i.a(new H(this, i, i2, i3, i4, 1));
        } else {
            this.f.i0.b(i, i2);
        }
    }

    public void onSizeChanged(int i, int i2, int i3, int i4) {
        if (this.j.a()) {
            this.i.a(new H(this, i, i2, i3, i4, 0));
            return;
        }
        AwContents awContents = this.f;
        awContents.i0.onSizeChanged(i, i2, i3, i4);
        X7 x7 = awContents.q0;
        if (x7 != null) {
            x7.b.requestApplyInsets();
        }
    }

    public void onStartTemporaryDetach() {
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.ON_START_TEMPORARY_DETACH", null);
        try {
            recordWebViewSystemApiCall(11);
            this.f.k0 = true;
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

    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.i.m(false);
        if (this.j.a()) {
            return ((Boolean) this.i.g(new I(this, motionEvent, 0))).booleanValue();
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.ON_TOUCH_EVENT", null);
        try {
            recordWebViewSystemApiCall(0);
            boolean onTouchEvent = this.f.i0.onTouchEvent(motionEvent);
            if (i != null) {
                i.close();
            }
            return onTouchEvent;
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

    public boolean onTrackballEvent(MotionEvent motionEvent) {
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.ON_TRACKBALL_EVENT", null);
        try {
            recordWebViewSystemApiCall(10);
            if (i != null) {
                i.close();
            }
            return false;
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

    public void onVisibilityChanged(View view, int i) {
        if (this.f == null) {
            return;
        }
        if (this.j.a()) {
            this.i.a(new y(this, view, i, 1));
        } else {
            this.f.i0.c();
        }
    }

    public void onWindowFocusChanged(boolean z) {
        if (this.j.a()) {
            this.i.a(new RunnableC2355l(this, z, 6));
            return;
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.ON_WINDOW_FOCUS_CHANGED", null);
        try {
            recordWebViewSystemApiCall(14);
            this.f.i0.onWindowFocusChanged(z);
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

    public void onWindowVisibilityChanged(int i) {
        if (this.j.a()) {
            this.i.a(new RunnableC2362t(this, i, 3));
        } else {
            this.f.i0.onWindowVisibilityChanged(i);
        }
    }

    public boolean overlayHorizontalScrollbar() {
        this.i.m(false);
        if (this.j.a()) {
            return ((Boolean) this.i.g(new CallableC2353j(this, 10))).booleanValue();
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.OVERLAY_HORIZONTAL_SCROLLBAR", null);
        try {
            recordWebViewApiCall(50);
            boolean z = this.f.A0;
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

    public boolean overlayVerticalScrollbar() {
        this.i.m(false);
        if (this.j.a()) {
            return ((Boolean) this.i.g(new CallableC2353j(this, 12))).booleanValue();
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.OVERLAY_VERTICAL_SCROLLBAR", null);
        try {
            recordWebViewApiCall(51);
            boolean z = this.f.B0;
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

    public boolean pageDown(boolean z) {
        boolean a;
        this.i.m(true);
        if (this.j.a()) {
            return ((Boolean) this.i.g(new CallableC2363u(this, z, 1))).booleanValue();
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.PAGE_DOWN", null);
        try {
            recordWebViewApiCall(52);
            AwContents awContents = this.f;
            if (awContents.p(1)) {
                a = false;
            } else {
                S8 s8 = awContents.x;
                H6 h6 = s8.a;
                int b = h6.b();
                int c = h6.c();
                if (z) {
                    a = s8.a(b, s8.g + s8.e);
                } else {
                    int i2 = s8.g;
                    int i3 = i2 / 2;
                    if (i2 > 48) {
                        i3 = i2 - 24;
                    }
                    a = s8.a(b, c + i3);
                }
            }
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

    public boolean pageUp(boolean z) {
        this.i.m(true);
        if (this.j.a()) {
            return ((Boolean) this.i.g(new CallableC2363u(this, z, 0))).booleanValue();
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.PAGE_UP", null);
        try {
            recordWebViewApiCall(53);
            AwContents awContents = this.f;
            boolean z2 = false;
            if (!awContents.p(1)) {
                S8 s8 = awContents.x;
                H6 h6 = s8.a;
                int b = h6.b();
                int c = h6.c();
                if (z) {
                    z2 = s8.a(b, 0);
                } else {
                    int i2 = s8.g;
                    int i3 = -i2;
                    int i4 = i3 / 2;
                    if (i2 > 48) {
                        i4 = i3 + 24;
                    }
                    z2 = s8.a(b, c + i4);
                }
            }
            if (i != null) {
                i.close();
            }
            return z2;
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

    public void pauseTimers() {
        if (this.j.a()) {
            this.i.a(new RunnableC2354k(this, 7));
            return;
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.PAUSE_TIMERS", null);
        try {
            recordWebViewApiCall(54);
            if (!this.f.p(1)) {
                J.N.VZ(4, true);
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

    public boolean performAccessibilityAction(int i, Bundle bundle) {
        this.i.m(false);
        if (this.j.a()) {
            return ((Boolean) this.i.g(new z(this, i, bundle, 0))).booleanValue();
        }
        return this.b.super_performAccessibilityAction(i, bundle);
    }

    public boolean performLongClick() {
        boolean z;
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.PERFORM_LONG_CLICK", null);
        try {
            recordWebViewApiCall(208);
            if (this.a.getParent() != null) {
                z = this.b.super_performLongClick();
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

    public void postMessageToMainFrame(WebMessage webMessage, Uri uri) {
        MessagePort[] messagePortArr = null;
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.POST_MESSAGE_TO_MAIN_FRAME", null);
        try {
            recordWebViewApiCall(55);
            C1221iP c1221iP = this.j;
            MessagePayload messagePayload = new MessagePayload(webMessage.getData());
            String uri2 = uri.toString();
            WebMessagePort[] ports = webMessage.getPorts();
            int i2 = C1997uZ.b;
            if (ports != null) {
                messagePortArr = new MessagePort[ports.length];
                for (int i3 = 0; i3 < ports.length; i3++) {
                    messagePortArr[i3] = ((C1997uZ) ports[i3]).a;
                }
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

    public void postUrl(String str, byte[] bArr) {
        this.i.m(true);
        if (this.j.a()) {
            this.i.a(new RunnableC2357n(this, str, bArr, 1));
            return;
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.POST_URL", null);
        try {
            recordWebViewApiCall(56);
            this.f.A(str, bArr);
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

    public void reload() {
        if (this.j.a()) {
            this.i.a(new RunnableC2354k(this, 2));
            return;
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.RELOAD", null);
        try {
            recordWebViewApiCall(57);
            AwContents awContents = this.f;
            if (!awContents.p(1)) {
                awContents.m.reload();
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

    public void removeJavascriptInterface(String str) {
        if (this.j.a()) {
            this.i.a(new RunnableC2358o(this, str, 2));
            return;
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.REMOVE_JAVASCRIPT_INTERFACE", null);
        try {
            recordWebViewApiCall(58);
            AwContents awContents = this.f;
            if (!awContents.p(1)) {
                JavascriptInjectorImpl n = awContents.n();
                n.b.remove(str);
                long j = n.c;
                if (j != 0) {
                    J.N.VJOO(19, j, n, str);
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

    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        this.i.m(false);
        if (this.j.a()) {
            return ((Boolean) this.i.g(new K(this, view, rect, z))).booleanValue();
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.REQUEST_CHILD_RECTANGLE_ON_SCREEN", null);
        try {
            recordWebViewApiCall(210);
            boolean B = this.f.B(view, rect, z);
            if (i != null) {
                i.close();
            }
            return B;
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

    public boolean requestFocus(int i, Rect rect) {
        this.i.m(false);
        if (this.j.a()) {
            return ((Boolean) this.i.g(new z(this, i, rect, 1))).booleanValue();
        }
        TraceEvent i2 = TraceEvent.i("WebView.APICall.Framework.REQUEST_FOCUS", null);
        try {
            recordWebViewApiCall(209);
            this.f.i0.e();
            boolean super_requestFocus = this.b.super_requestFocus(i, rect);
            if (i2 != null) {
                i2.close();
            }
            return super_requestFocus;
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

    public void requestFocusNodeHref(Message message) {
        if (this.j.a()) {
            this.i.a(new v(this, message, 0));
            return;
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.REQUEST_FOCUS_NODE_HREF", null);
        try {
            recordWebViewApiCall(59);
            this.f.C(message);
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

    public void requestImageRef(Message message) {
        if (this.j.a()) {
            this.i.a(new v(this, message, 1));
            return;
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.REQUEST_IMAGE_REF", null);
        try {
            recordWebViewApiCall(60);
            AwContents awContents = this.f;
            if (message != null) {
                if (!awContents.p(1)) {
                    J.N.VJ(14, awContents.b);
                    Bundle data = message.getData();
                    data.putString("url", awContents.X.e);
                    message.setData(data);
                    message.sendToTarget();
                }
            } else {
                awContents.getClass();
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

    public boolean restorePicture(Bundle bundle, File file) {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0058, code lost:
    
        if (r0 == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005a, code lost:
    
        r0.close();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.webkit.WebBackForwardList restoreState(android.os.Bundle r8) {
        /*
            r7 = this;
            com.android.webview.chromium.WebViewChromiumFactoryProvider r0 = r7.i
            r1 = 1
            r0.m(r1)
            WV.iP r0 = r7.j
            boolean r0 = r0.a()
            if (r0 == 0) goto L1d
            com.android.webview.chromium.WebViewChromiumFactoryProvider r0 = r7.i
            com.android.webview.chromium.m r1 = new com.android.webview.chromium.m
            r2 = 1
            r1.<init>(r7, r8, r2)
            java.lang.Object r7 = r0.g(r1)
            android.webkit.WebBackForwardList r7 = (android.webkit.WebBackForwardList) r7
            return r7
        L1d:
            java.lang.String r0 = "WebView.APICall.Framework.RESTORE_STATE"
            r2 = 0
            org.chromium.base.TraceEvent r0 = org.chromium.base.TraceEvent.i(r0, r2)
            r3 = 61
            recordWebViewApiCall(r3)     // Catch: java.lang.Throwable -> L68
            if (r8 != 0) goto L31
            if (r0 == 0) goto L5d
            r0.close()
            return r2
        L31:
            org.chromium.android_webview.AwContents r3 = r7.f     // Catch: java.lang.Throwable -> L68
            boolean r1 = r3.p(r1)     // Catch: java.lang.Throwable -> L68
            r4 = 0
            if (r1 != 0) goto L56
            java.lang.String r1 = "WEBVIEW_CHROMIUM_STATE"
            byte[] r8 = r8.getByteArray(r1)     // Catch: java.lang.Throwable -> L68
            if (r8 != 0) goto L43
            goto L56
        L43:
            long r5 = r3.b     // Catch: java.lang.Throwable -> L68
            boolean r4 = J.N.ZJO(r4, r5, r8)     // Catch: java.lang.Throwable -> L68
            if (r4 == 0) goto L56
            org.chromium.content_public.browser.WebContents r8 = r3.j     // Catch: java.lang.Throwable -> L68
            java.lang.String r8 = r8.getTitle()     // Catch: java.lang.Throwable -> L68
            WV.g7 r1 = r3.n     // Catch: java.lang.Throwable -> L68
            r1.g(r8)     // Catch: java.lang.Throwable -> L68
        L56:
            if (r4 != 0) goto L5e
            if (r0 == 0) goto L5d
            r0.close()
        L5d:
            return r2
        L5e:
            android.webkit.WebBackForwardList r7 = r7.copyBackForwardList()     // Catch: java.lang.Throwable -> L68
            if (r0 == 0) goto L67
            r0.close()
        L67:
            return r7
        L68:
            r7 = move-exception
            if (r0 == 0) goto L6e
            r0.close()     // Catch: java.lang.Throwable -> L6e
        L6e:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.webview.chromium.WebViewChromium.restoreState(android.os.Bundle):android.webkit.WebBackForwardList");
    }

    public void resumeTimers() {
        if (this.j.a()) {
            this.i.a(new RunnableC2354k(this, 8));
            return;
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.RESUME_TIMERS", null);
        try {
            recordWebViewApiCall(62);
            if (!this.f.p(1)) {
                J.N.VZ(4, false);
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

    public boolean savePicture(Bundle bundle, File file) {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0060, code lost:
    
        r0.close();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.webkit.WebBackForwardList saveState(android.os.Bundle r6) {
        /*
            r5 = this;
            com.android.webview.chromium.WebViewChromiumFactoryProvider r0 = r5.i
            r1 = 1
            r0.m(r1)
            WV.iP r0 = r5.j
            boolean r0 = r0.a()
            if (r0 == 0) goto L1d
            com.android.webview.chromium.WebViewChromiumFactoryProvider r0 = r5.i
            com.android.webview.chromium.m r1 = new com.android.webview.chromium.m
            r2 = 0
            r1.<init>(r5, r6, r2)
            java.lang.Object r5 = r0.g(r1)
            android.webkit.WebBackForwardList r5 = (android.webkit.WebBackForwardList) r5
            return r5
        L1d:
            java.lang.String r0 = "WebView.APICall.Framework.SAVE_STATE"
            r2 = 0
            org.chromium.base.TraceEvent r0 = org.chromium.base.TraceEvent.i(r0, r2)
            r3 = 63
            recordWebViewApiCall(r3)     // Catch: java.lang.Throwable -> L5c
            if (r6 != 0) goto L31
            if (r0 == 0) goto L63
            r0.close()
            return r2
        L31:
            org.chromium.android_webview.AwContents r3 = r5.f     // Catch: java.lang.Throwable -> L5c
            boolean r1 = r3.p(r1)     // Catch: java.lang.Throwable -> L5c
            if (r1 != 0) goto L5e
            long r3 = r3.b     // Catch: java.lang.Throwable -> L5c
            r1 = 2
            java.lang.Object r1 = J.N.OJ(r1, r3)     // Catch: java.lang.Throwable -> L5c
            byte[] r1 = (byte[]) r1     // Catch: java.lang.Throwable -> L5c
            if (r1 != 0) goto L45
            goto L5e
        L45:
            int r2 = r1.length     // Catch: java.lang.Throwable -> L5c
            int r2 = r2 / 1024
            java.lang.String r3 = "Android.WebView.SaveState.Size"
            WV.AbstractC1663pK.d(r2, r3)     // Catch: java.lang.Throwable -> L5c
            java.lang.String r2 = "WEBVIEW_CHROMIUM_STATE"
            r6.putByteArray(r2, r1)     // Catch: java.lang.Throwable -> L5c
            android.webkit.WebBackForwardList r5 = r5.copyBackForwardList()     // Catch: java.lang.Throwable -> L5c
            if (r0 == 0) goto L5b
            r0.close()
        L5b:
            return r5
        L5c:
            r5 = move-exception
            goto L64
        L5e:
            if (r0 == 0) goto L63
            r0.close()
        L63:
            return r2
        L64:
            if (r0 == 0) goto L69
            r0.close()     // Catch: java.lang.Throwable -> L69
        L69:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.webview.chromium.WebViewChromium.saveState(android.os.Bundle):android.webkit.WebBackForwardList");
    }

    public void saveWebArchive(String str, boolean z, ValueCallback valueCallback) {
        if (this.j.a()) {
            this.i.a(new r(this, str, z, valueCallback));
            return;
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.SAVE_WEB_ARCHIVE", null);
        try {
            recordWebViewApiCall(193);
            AwContents awContents = this.f;
            C1425lc a = AbstractC1489mc.a(valueCallback);
            if (z) {
                awContents.getClass();
                new L6(awContents, str, a).c(AbstractC1455m4.e);
            } else {
                if (str != null) {
                    if (!awContents.p(1)) {
                        J.N.VJOO(0, awContents.b, str, a);
                    }
                } else {
                    awContents.getClass();
                }
                if (a != null) {
                    AbstractC2163x9.b(new RunnableC1361kc(a, null));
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

    public void setBackgroundColor(int i) {
        this.i.m(false);
        if (this.j.a()) {
            this.i.a(new RunnableC2362t(this, i, 4));
            return;
        }
        TraceEvent i2 = TraceEvent.i("WebView.APICall.Framework.SET_BACKGROUND_COLOR", null);
        try {
            recordWebViewApiCall(211);
            AwContents awContents = this.f;
            awContents.V = i;
            awContents.W = true;
            if (!awContents.p(1)) {
                J.N.VIJ(3, i, awContents.b);
            }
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

    public void setDownloadListener(DownloadListener downloadListener) {
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.SET_DOWNLOAD_LISTENER", null);
        try {
            recordWebViewApiCall(64);
            this.c.o = downloadListener;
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

    public void setFindListener(WebView.FindListener findListener) {
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.SET_FIND_LISTENER", null);
        try {
            recordWebViewApiCall(65);
            this.c.l = findListener;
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

    public boolean setFrame(int i, int i2, int i3, int i4) {
        return this.b.super_setFrame(i, i2, i3, i4);
    }

    public void setHorizontalScrollbarOverlay(boolean z) {
        if (this.j.a()) {
            this.i.a(new RunnableC2355l(this, z, 2));
            return;
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.SET_HORIZONTAL_SCROLLBAR_OVERLAY", null);
        try {
            recordWebViewApiCall(66);
            this.f.A0 = z;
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

    public void setHttpAuthUsernamePassword(String str, String str2, String str3, String str4) {
        if (this.j.a()) {
            this.i.a(new F(this, str, str2, str3, str4));
            return;
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.SET_HTTP_AUTH_USERNAME_PASSWORD", null);
        try {
            recordWebViewApiCall(67);
            ((WebViewDatabaseAdapter) this.i.getWebViewDatabase(this.d)).setHttpAuthUsernamePassword(str, str2, str3, str4);
            if (i != null) {
                i.close();
            }
        } finally {
        }
    }

    public void setInitialScale(int i) {
        TraceEvent i2 = TraceEvent.i("WebView.APICall.Framework.SET_INITIAL_SCALE", null);
        try {
            recordWebViewApiCall(68);
            AwSettings awSettings = this.e.a;
            float f = i;
            synchronized (awSettings.j) {
                try {
                    if (awSettings.P != f) {
                        awSettings.P = f;
                        awSettings.y0.a(new RunnableC0881d9(awSettings, 6));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (i2 != null) {
                i2.close();
            }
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

    public void setLayerType(int i, Paint paint) {
        if (this.f != null) {
            if (this.j.a()) {
                this.i.a(new y(this, i, paint));
                return;
            }
            TraceEvent i2 = TraceEvent.i("WebView.APICall.Framework.SET_LAYER_TYPE", null);
            try {
                recordWebViewApiCall(212);
                this.f.i0.d(i);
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

    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        this.i.m(false);
        a();
        this.b.super_setLayoutParams(layoutParams);
        if (this.j.a()) {
            this.i.h(new RunnableC2354k(this, layoutParams));
            return;
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.SET_LAYOUT_PARAMS", null);
        try {
            recordWebViewApiCall(207);
            this.f.v.b();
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

    public void setNetworkAvailable(boolean z) {
        if (this.j.a()) {
            this.i.a(new RunnableC2355l(this, z, 0));
            return;
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.SET_NETWORK_AVAILABLE", null);
        try {
            recordWebViewApiCall(69);
            AwContents awContents = this.f;
            if (!awContents.p(1)) {
                NetworkChangeNotifier.setAutoDetectConnectivityState(false);
                J.N.VJZ(4, awContents.b, z);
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

    public void setOverScrollMode(int i) {
        if (this.f != null) {
            if (this.j.a()) {
                this.i.a(new RunnableC2362t(this, i, 1));
                return;
            }
            TraceEvent i2 = TraceEvent.i("WebView.APICall.Framework.SET_OVERSCROLL_MODE", null);
            try {
                recordWebViewApiCall(205);
                this.f.H(i);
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

    /* JADX WARN: Type inference failed for: r7v3, types: [WV.C6] */
    public void setPictureListener(WebView.PictureListener pictureListener) {
        boolean z;
        if (this.j.a()) {
            this.i.a(new w(this, pictureListener, 0));
            return;
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.SET_PICTURE_LISTENER", null);
        try {
            recordWebViewApiCall(70);
            boolean z2 = false;
            if (this.h >= 18) {
                z = true;
            } else {
                z = false;
            }
            C1323k00 c1323k00 = this.c;
            c1323k00.m = pictureListener;
            c1323k00.n = z;
            final AwContents awContents = this.f;
            if (pictureListener != null) {
                z2 = true;
            }
            if (!awContents.p(1)) {
                if (z) {
                    awContents.Z = null;
                } else if (z2 && awContents.Z == null) {
                    awContents.Z = new Callable() { // from class: WV.C6
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            String str = AwContents.C0;
                            return AwContents.this.h();
                        }
                    };
                }
                J.N.VJZ(1, awContents.b, z2);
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

    public void setRendererPriorityPolicy(int i, boolean z) {
        TraceEvent traceEvent;
        int i2;
        if (!EarlyTraceEvent.c() && !TraceEvent.b) {
            traceEvent = null;
        } else {
            traceEvent = new TraceEvent(i, "WebView.APICall.Framework.SET_RENDERER_PRIORITY_POLICY");
        }
        try {
            recordWebViewApiCall(189);
            int i3 = 0;
            if (i != 0) {
                if (i != 1) {
                    i2 = 2;
                } else {
                    i2 = 1;
                }
            } else {
                i2 = 0;
            }
            AwContents awContents = this.f;
            awContents.Q = i2;
            awContents.R = z;
            if ((!z || awContents.I) && i2 != 0) {
                i3 = i2 != 1 ? 2 : 1;
            }
            awContents.j.K(i3);
            if (traceEvent != null) {
                traceEvent.close();
            }
        } catch (Throwable th) {
            if (traceEvent != null) {
                try {
                    traceEvent.close();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setScrollBarStyle(int r4) {
        /*
            r3 = this;
            WV.iP r0 = r3.j
            boolean r0 = r0.a()
            if (r0 == 0) goto L14
            com.android.webview.chromium.WebViewChromiumFactoryProvider r0 = r3.i
            com.android.webview.chromium.t r1 = new com.android.webview.chromium.t
            r2 = 2
            r1.<init>(r3, r4, r2)
            r0.a(r1)
            return
        L14:
            r0 = 0
            java.lang.String r1 = "WebView.APICall.Framework.SET_SCROLL_BAR_STYLE"
            org.chromium.base.TraceEvent r0 = org.chromium.base.TraceEvent.i(r1, r0)
            r1 = 206(0xce, float:2.89E-43)
            recordWebViewApiCall(r1)     // Catch: java.lang.Throwable -> L39
            org.chromium.android_webview.AwContents r3 = r3.f     // Catch: java.lang.Throwable -> L39
            r3.getClass()     // Catch: java.lang.Throwable -> L39
            if (r4 == 0) goto L2e
            r1 = 33554432(0x2000000, float:9.403955E-38)
            if (r4 != r1) goto L2c
            goto L2e
        L2c:
            r4 = 0
            goto L2f
        L2e:
            r4 = 1
        L2f:
            r3.A0 = r4     // Catch: java.lang.Throwable -> L39
            r3.B0 = r4     // Catch: java.lang.Throwable -> L39
            if (r0 == 0) goto L38
            r0.close()
        L38:
            return
        L39:
            r3 = move-exception
            if (r0 == 0) goto L3f
            r0.close()     // Catch: java.lang.Throwable -> L3f
        L3f:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.webview.chromium.WebViewChromium.setScrollBarStyle(int):void");
    }

    @Override // org.chromium.content_public.browser.SmartClipProvider
    public void setSmartClipResultHandler(Handler handler) {
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.SET_SMART_CLIP_RESULT_HANDLER", null);
        try {
            recordWebViewApiCall(71);
            a();
            this.f.setSmartClipResultHandler(handler);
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

    public void setTextClassifier(TextClassifier textClassifier) {
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.SET_TEXT_CLASSIFIER", null);
        try {
            recordWebViewApiCall(72);
            this.f.I(textClassifier);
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

    public void setVerticalScrollbarOverlay(boolean z) {
        if (this.j.a()) {
            this.i.a(new RunnableC2355l(this, z, 3));
            return;
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.SET_VERTICAL_SCROLLBAR_OVERLAY", null);
        try {
            recordWebViewApiCall(73);
            this.f.B0 = z;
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

    public void setWebChromeClient(WebChromeClient webChromeClient) {
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.SET_WEBCHROME_CLIENT", null);
        try {
            recordWebViewApiCall(74);
            AwContents awContents = this.f;
            if (!awContents.p(0)) {
                J.N.VJ(0, awContents.b);
            }
            AwSettings awSettings = this.e.a;
            boolean c = c(webChromeClient);
            synchronized (awSettings.j) {
                try {
                    if (awSettings.r0 != c) {
                        awSettings.r0 = c;
                        awSettings.y0.b();
                    }
                } finally {
                }
            }
            this.j.f = webChromeClient;
            this.c.k = webChromeClient;
            if (webChromeClient != null) {
                Q2.a(WebChromeClient.class, webChromeClient, new N2(0), new O2(0), new P2(0));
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

    public void setWebViewClient(WebViewClient webViewClient) {
        WebViewClient webViewClient2;
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.SET_WEBVIEW_CLIENT", null);
        try {
            recordWebViewApiCall(75);
            AwContents awContents = this.f;
            if (!awContents.p(0)) {
                J.N.VJ(0, awContents.b);
            }
            C1221iP c1221iP = this.j;
            c1221iP.getClass();
            if (webViewClient != null) {
                webViewClient2 = webViewClient;
            } else {
                webViewClient2 = C1221iP.g;
            }
            c1221iP.e = webViewClient2;
            this.c.i(this.j.e);
            if (webViewClient != null) {
                Q2.a(WebViewClient.class, webViewClient, new N2(1), new O2(1), new P2(1));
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [WV.kP, java.lang.Object, WV.H00] */
    public void setWebViewRenderProcessClient(Executor executor, WebViewRenderProcessClient webViewRenderProcessClient) {
        Executor executor2 = executor;
        if (webViewRenderProcessClient == null) {
            this.j.j(null);
            return;
        }
        if (executor == null) {
            executor2 = new Object();
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.SET_WEBVIEW_RENDER_PROCESS_CLIENT", null);
        try {
            recordWebViewApiCall(196);
            C1221iP c1221iP = this.j;
            ?? obj = new Object();
            obj.a = executor2;
            obj.b = webViewRenderProcessClient;
            c1221iP.j(obj);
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

    public boolean shouldDelayChildPressedState() {
        this.i.m(false);
        if (this.j.a()) {
            return ((Boolean) this.i.g(new CallableC2353j(this, 15))).booleanValue();
        }
        return true;
    }

    public boolean showFindDialog(String str, boolean z) {
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.SHOW_FIND_DIALOG", null);
        try {
            recordWebViewApiCall(76);
            this.i.m(false);
            if (this.j.a()) {
                if (i != null) {
                    i.close();
                    return false;
                }
            } else if (this.a.getParent() == null) {
                if (i != null) {
                    i.close();
                }
            } else {
                ActionMode.Callback findActionModeCallback = new FindActionModeCallback(this.d);
                this.a.startActionMode(findActionModeCallback);
                findActionModeCallback.setWebView(this.a);
                if (z) {
                    findActionModeCallback.showSoftInput();
                }
                if (str != null) {
                    findActionModeCallback.setText(str);
                    findActionModeCallback.findAll();
                }
                if (i != null) {
                    i.close();
                }
                return true;
            }
            return false;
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

    public void stopLoading() {
        if (this.j.a()) {
            this.i.a(new RunnableC2354k(this, 1));
            return;
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.STOP_LOADING", null);
        try {
            recordWebViewApiCall(77);
            AwContents awContents = this.f;
            if (!awContents.p(1)) {
                awContents.j.a();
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

    public boolean zoomBy(float f) {
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.ZOOM_BY", null);
        try {
            recordWebViewApiCall(201);
            this.i.m(true);
            a();
            this.f.O(f);
            if (i != null) {
                i.close();
            }
            return true;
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

    public boolean zoomIn() {
        this.i.m(true);
        if (this.j.a()) {
            return ((Boolean) this.i.g(new CallableC2353j(this, 13))).booleanValue();
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.ZOOM_IN", null);
        try {
            recordWebViewApiCall(199);
            boolean P = this.f.P();
            if (i != null) {
                i.close();
            }
            return P;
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

    public boolean zoomOut() {
        this.i.m(true);
        if (this.j.a()) {
            return ((Boolean) this.i.g(new CallableC2353j(this, 14))).booleanValue();
        }
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.ZOOM_OUT", null);
        try {
            recordWebViewApiCall(200);
            boolean Q = this.f.Q();
            if (i != null) {
                i.close();
            }
            return Q;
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

    public void loadUrl(String str) {
        this.i.m(true);
        if (this.j.a()) {
            this.i.a(new RunnableC2358o(this, str, 0));
        } else {
            e(str);
        }
    }

    public void saveWebArchive(String str) {
        saveWebArchive(str, false, null);
    }

    public void freeMemory() {
    }

    public WebViewProvider.ScrollDelegate getScrollDelegate() {
        return this;
    }

    public WebViewProvider.ViewDelegate getViewDelegate() {
        return this;
    }

    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
    }

    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
    }

    public void preDispatchDraw(Canvas canvas) {
    }

    public void setCertificate(SslCertificate sslCertificate) {
    }

    public void setMapTrackballToArrowKeys(boolean z) {
    }

    public void dumpViewHierarchyWithProperties(BufferedWriter bufferedWriter, int i) {
    }

    public void savePassword(String str, String str2, String str3) {
    }
}

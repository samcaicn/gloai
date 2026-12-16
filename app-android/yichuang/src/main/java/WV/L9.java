package WV;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.URLUtil;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.FrameLayout;
import java.util.Objects;
import org.chromium.android_webview.AwContents;
import org.chromium.android_webview.AwSettings;
import org.chromium.android_webview.AwWebContentsDelegate;
import org.chromium.base.ThreadUtils;
import org.chromium.base.TraceEvent;
import org.chromium.content_public.common.ResourceRequestBody;
import org.chromium.url.GURL;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class L9 extends AwWebContentsDelegate {
    public final AwContents a;
    public final AbstractC1073g7 b;
    public final AwSettings c;
    public final C1299je d;
    public View e;
    public FrameLayout f;
    public boolean g = false;

    public L9(AwContents awContents, AbstractC1073g7 abstractC1073g7, AwSettings awSettings, C1299je c1299je, View view) {
        this.a = awContents;
        this.b = abstractC1073g7;
        this.c = awSettings;
        this.d = c1299je;
        this.e = view;
        view.setClickable(true);
    }

    @Override // org.chromium.components.embedder_support.delegate.WebContentsDelegateAndroid
    public final int a() {
        boolean z;
        Y7 y7 = this.a.r0;
        View view = y7.b;
        Rect rect = Y7.d;
        Y7.a(view, rect);
        View rootView = y7.b.getRootView();
        Rect rect2 = Y7.e;
        Y7.a(rootView, rect2);
        H6 h6 = y7.a;
        int width = ((AwContents) h6.a).i.a.c.d.width();
        int height = ((AwContents) h6.a).i.a.c.d.height();
        Rect rect3 = Y7.f;
        boolean z2 = false;
        rect3.set(0, 0, width, height);
        if (rect.equals(rect3) && rect.equals(rect2)) {
            Matrix matrix = Y7.g;
            matrix.reset();
            try {
                y7.b.transformMatrixToGlobal(matrix);
                z = !matrix.isIdentity();
            } catch (Throwable th) {
                Log.w("cr_DisplayMode", "Error checking transform for display mode: ", th);
                z = true;
            }
            if (!z) {
                z2 = true;
            }
        }
        if (!z2) {
            return 1;
        }
        return 4;
    }

    @Override // org.chromium.android_webview.AwWebContentsDelegate, org.chromium.components.embedder_support.delegate.WebContentsDelegateAndroid
    public final void activateContents() {
        C1323k00 c1323k00 = (C1323k00) this.b;
        c1323k00.getClass();
        TraceEvent i = TraceEvent.i("WebView.APICallback.WebViewClient.onRequestFocus", null);
        try {
            AbstractC1009f8.a(20);
            WebChromeClient webChromeClient = c1323k00.k;
            if (webChromeClient != null) {
                webChromeClient.onRequestFocus(c1323k00.e);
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

    @Override // org.chromium.components.embedder_support.delegate.WebContentsDelegateAndroid
    public final boolean addMessageToConsole(int i, String str, int i2, String str2) {
        int i3;
        ConsoleMessage.MessageLevel messageLevel;
        boolean z = false;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        Log.w("AwWebContentsDelegateAdapter", "Unknown message level, defaulting to DEBUG");
                        i3 = 4;
                    } else {
                        i3 = 3;
                    }
                } else {
                    i3 = 2;
                }
            } else {
                i3 = 1;
            }
        } else {
            i3 = 0;
        }
        C1323k00 c1323k00 = (C1323k00) this.b;
        c1323k00.getClass();
        TraceEvent i4 = TraceEvent.i("WebView.APICallback.WebViewClient.onConsoleMessage", null);
        try {
            AbstractC1009f8.a(17);
            WebChromeClient webChromeClient = c1323k00.k;
            if (webChromeClient != null) {
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                if (i3 == 4) {
                                    messageLevel = ConsoleMessage.MessageLevel.DEBUG;
                                } else {
                                    throw new IllegalArgumentException("Unsupported value: " + i3);
                                }
                            } else {
                                messageLevel = ConsoleMessage.MessageLevel.ERROR;
                            }
                        } else {
                            messageLevel = ConsoleMessage.MessageLevel.WARNING;
                        }
                    } else {
                        messageLevel = ConsoleMessage.MessageLevel.LOG;
                    }
                } else {
                    messageLevel = ConsoleMessage.MessageLevel.TIP;
                }
                z = webChromeClient.onConsoleMessage(new ConsoleMessage(str, str2, i2, messageLevel));
            }
            if (i4 != null) {
                i4.close();
            }
            return z;
        } catch (Throwable th) {
            if (i4 != null) {
                try {
                    i4.close();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }

    @Override // org.chromium.android_webview.AwWebContentsDelegate
    public final boolean addNewContents(boolean z, boolean z2) {
        boolean z3;
        C1323k00 c1323k00 = (C1323k00) this.b;
        WebView webView = c1323k00.e;
        TraceEvent i = TraceEvent.i("WebView.APICallback.WebViewClient.onCreateWindow", null);
        try {
            AbstractC1009f8.a(18);
            com.android.webview.chromium.O o = c1323k00.p;
            Objects.requireNonNull(webView);
            Message obtainMessage = o.obtainMessage(100, new WebView.WebViewTransport(webView));
            WebChromeClient webChromeClient = c1323k00.k;
            if (webChromeClient != null) {
                z3 = webChromeClient.onCreateWindow(webView, z, z2, obtainMessage);
            } else {
                z3 = false;
            }
            if (i != null) {
                i.close();
            }
            return z3;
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

    public final boolean b(int i) {
        View focusSearch = this.e.focusSearch(i);
        if (focusSearch != null && focusSearch != this.e && focusSearch.requestFocus()) {
            return true;
        }
        return false;
    }

    @Override // org.chromium.android_webview.AwWebContentsDelegate, org.chromium.components.embedder_support.delegate.WebContentsDelegateAndroid
    public final void closeContents() {
        C1323k00 c1323k00 = (C1323k00) this.b;
        c1323k00.getClass();
        TraceEvent i = TraceEvent.i("WebView.APICallback.WebViewClient.onCloseWindow", null);
        try {
            AbstractC1009f8.a(19);
            WebChromeClient webChromeClient = c1323k00.k;
            if (webChromeClient != null) {
                webChromeClient.onCloseWindow(c1323k00.e);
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

    @Override // org.chromium.components.embedder_support.delegate.WebContentsDelegateAndroid
    public final void contentsZoomChange(boolean z) {
        AwContents awContents = this.a;
        if (awContents.A.r()) {
            if (z) {
                awContents.P();
            } else {
                awContents.Q();
            }
        }
    }

    @Override // org.chromium.components.embedder_support.delegate.WebContentsDelegateAndroid
    public final void enterFullscreenModeForTab(boolean z, boolean z2) {
        C1631oq c1631oq;
        AwContents awContents = this.a;
        if (awContents.j0.d != null) {
            return;
        }
        if (awContents.p(0)) {
            c1631oq = null;
        } else {
            awContents.w();
            c1631oq = new C1631oq(awContents.f, awContents.i0, awContents);
            c1631oq.setFocusable(true);
            c1631oq.setFocusableInTouchMode(true);
            boolean isFocused = awContents.d.isFocused();
            if (isFocused) {
                c1631oq.requestFocus();
            }
            S8 s8 = awContents.x;
            int i = s8.b;
            int i2 = s8.c;
            V6 v6 = awContents.j0;
            v6.d = c1631oq;
            v6.e = isFocused;
            v6.f = i;
            v6.g = i2;
            awContents.i0 = new C0823cG(awContents, awContents.t, awContents.d);
            C1567nq c1567nq = c1631oq.c;
            awContents.t = c1567nq;
            awContents.k.b(c1567nq);
            awContents.E(c1631oq);
        }
        if (c1631oq != null) {
            final H9 h9 = new H9(this);
            FrameLayout frameLayout = new FrameLayout(this.d);
            this.f = frameLayout;
            frameLayout.addView(c1631oq);
            FrameLayout frameLayout2 = this.f;
            C1323k00 c1323k00 = (C1323k00) this.b;
            c1323k00.getClass();
            TraceEvent i3 = TraceEvent.i("WebView.APICallback.WebViewClient.onShowCustomView", null);
            try {
                AbstractC1009f8.a(35);
                WebChromeClient webChromeClient = c1323k00.k;
                if (webChromeClient != null) {
                    webChromeClient.onShowCustomView(frameLayout2, new WebChromeClient.CustomViewCallback() { // from class: WV.a00
                        @Override // android.webkit.WebChromeClient.CustomViewCallback
                        public final void onCustomViewHidden() {
                            L9 l9 = H9.this.a;
                            if (l9.f != null) {
                                AwContents awContents2 = l9.a;
                                if (!awContents2.p(0)) {
                                    awContents2.j.y();
                                }
                            }
                        }
                    });
                }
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
    }

    @Override // org.chromium.components.embedder_support.delegate.WebContentsDelegateAndroid
    public final void exitFullscreenModeForTab() {
        if (this.f != null) {
            this.f = null;
            AwContents awContents = this.a;
            if (awContents.j0.d != null && !awContents.p(0)) {
                V6 v6 = awContents.j0;
                R6 r6 = v6.c;
                r6.onDetachedFromWindow();
                C1631oq c1631oq = v6.d;
                c1631oq.a = new C0823cG(awContents, c1631oq.c, c1631oq);
                awContents.i0 = r6;
                Y6 y6 = v6.b;
                awContents.t = y6;
                awContents.k.b(y6);
                awContents.E(v6.a);
                if (v6.e) {
                    awContents.d.requestFocus();
                }
                if (!awContents.p(0)) {
                    J.N.VIIJ(1, v6.f, v6.g, awContents.b);
                }
                v6.d = null;
            }
            C1323k00 c1323k00 = (C1323k00) this.b;
            c1323k00.getClass();
            TraceEvent i = TraceEvent.i("WebView.APICallback.WebViewClient.onHideCustomView", null);
            try {
                AbstractC1009f8.a(36);
                WebChromeClient webChromeClient = c1323k00.k;
                if (webChromeClient != null) {
                    webChromeClient.onHideCustomView();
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
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    @Override // org.chromium.components.embedder_support.delegate.WebContentsDelegateAndroid
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleKeyboardEvent(android.view.KeyEvent r8) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.L9.handleKeyboardEvent(android.view.KeyEvent):void");
    }

    @Override // org.chromium.android_webview.AwWebContentsDelegate
    public final void loadingStateChanged() {
        String title;
        AwContents awContents = this.a;
        if (awContents.p(1)) {
            title = null;
        } else {
            title = awContents.j.getTitle();
        }
        AbstractC1073g7 abstractC1073g7 = this.b;
        if (TextUtils.equals(abstractC1073g7.c, title)) {
            return;
        }
        abstractC1073g7.c = title;
        HandlerC1777r7 handlerC1777r7 = abstractC1073g7.a.d;
        handlerC1777r7.sendMessage(handlerC1777r7.obtainMessage(10, title));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    @Override // org.chromium.android_webview.AwWebContentsDelegate, org.chromium.components.embedder_support.delegate.WebContentsDelegateAndroid
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void navigationStateChanged(int r5) {
        /*
            r4 = this;
            org.chromium.android_webview.AwContents r0 = r4.a
            boolean r1 = r0.U
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L20
            boolean r1 = r0.p(r3)
            if (r1 == 0) goto L10
            r1 = r3
            goto L16
        L10:
            org.chromium.content_public.browser.WebContents r1 = r0.j
            boolean r1 = r1.P()
        L16:
            if (r1 == 0) goto L20
            if (r5 != r2) goto L20
            boolean r5 = r4.g
            if (r5 != 0) goto L20
            r5 = r2
            goto L21
        L20:
            r5 = r3
        L21:
            if (r5 == 0) goto L59
            boolean r5 = r0.p(r3)
            r1 = 0
            if (r5 == 0) goto L2b
            goto L40
        L2b:
            org.chromium.content_public.browser.WebContents r5 = r0.j
            org.chromium.url.GURL r5 = r5.h()
            if (r5 == 0) goto L40
            java.lang.String r0 = r5.a
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L3c
            goto L40
        L3c:
            java.lang.String r1 = r5.b()
        L40:
            boolean r5 = android.text.TextUtils.isEmpty(r1)
            if (r5 == 0) goto L48
            java.lang.String r1 = "about:blank"
        L48:
            WV.g7 r5 = r4.b
            WV.w7 r5 = r5.a
            WV.r7 r5 = r5.d
            r0 = 12
            android.os.Message r0 = r5.obtainMessage(r0, r1)
            r5.sendMessage(r0)
            r4.g = r2
        L59:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.L9.navigationStateChanged(int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [WV.f7, java.lang.Object] */
    @Override // org.chromium.android_webview.AwWebContentsDelegate
    public final void runFileChooser(int i, int i2, int i3, boolean z, String str, String str2, String str3, boolean z2) {
        int i4 = 0;
        if (i3 != 0) {
            if (i3 != 1 && i3 != 2) {
                if (i3 != 3) {
                    if (i3 == 4) {
                        i4 = 3;
                    }
                } else if (C0686a8.b.b("WebViewFileSystemAccess")) {
                    i4 = 2;
                }
            }
            i4 = 1;
        }
        ?? obj = new Object();
        obj.a = i4;
        obj.b = z;
        obj.c = str;
        obj.d = str2;
        obj.e = str3;
        obj.f = z2;
        this.b.h(new J9(this, i, i2, i4), obj);
    }

    @Override // org.chromium.components.embedder_support.delegate.WebContentsDelegateAndroid
    public final boolean shouldBlockMediaRequest(GURL gurl) {
        boolean z;
        AwSettings awSettings = this.c;
        if (awSettings != null) {
            synchronized (awSettings.j) {
                z = awSettings.l0;
            }
            if (!z || !URLUtil.isNetworkUrl(gurl.b())) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // org.chromium.components.embedder_support.delegate.WebContentsDelegateAndroid
    public final void showRepostFormWarningDialog() {
        I9 i9 = new I9(this, ThreadUtils.c());
        Message obtainMessage = i9.obtainMessage(1);
        Message obtainMessage2 = i9.obtainMessage(2);
        C2097w7 c2097w7 = this.b.a;
        c2097w7.getClass();
        C1841s7 c1841s7 = new C1841s7(obtainMessage2, obtainMessage);
        HandlerC1777r7 handlerC1777r7 = c2097w7.d;
        handlerC1777r7.sendMessage(handlerC1777r7.obtainMessage(14, c1841s7));
    }

    @Override // org.chromium.components.embedder_support.delegate.WebContentsDelegateAndroid
    public final boolean takeFocus(boolean z) {
        boolean z2;
        int i;
        int i2 = 1;
        if (this.e.getLayoutDirection() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z == z2) {
            i = 66;
        } else {
            i = 17;
        }
        if (b(i)) {
            return true;
        }
        if (!z) {
            i2 = 2;
        }
        return b(i2);
    }

    @Override // org.chromium.components.embedder_support.delegate.WebContentsDelegateAndroid
    public final void onUpdateUrl(GURL gurl) {
    }

    @Override // org.chromium.components.embedder_support.delegate.WebContentsDelegateAndroid
    public final void openNewTab(GURL gurl, String str, ResourceRequestBody resourceRequestBody, int i, boolean z) {
    }
}

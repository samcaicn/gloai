package org.chromium.android_webview;

import J.N;
import WV.AI;
import WV.AbstractC0153Fx;
import WV.AbstractC0613Xq;
import WV.AbstractC0721ah;
import WV.AbstractC1009f8;
import WV.AbstractC1073g7;
import WV.AbstractC1455m4;
import WV.AbstractC1663pK;
import WV.AbstractC1960u;
import WV.AbstractC2163x9;
import WV.AbstractC2289z7;
import WV.BK;
import WV.C0051Bz;
import WV.C0179Gx;
import WV.C0205Hx;
import WV.C0231Ix;
import WV.C0257Jx;
import WV.C0395Pg;
import WV.C0686a8;
import WV.C0750b7;
import WV.C0751b8;
import WV.C0760bH;
import WV.C0935e00;
import WV.C0944e8;
import WV.C0971eZ;
import WV.C0988eq;
import WV.C1111gj;
import WV.C1139h8;
import WV.C1258j00;
import WV.C1299je;
import WV.C1323k00;
import WV.C1339kG;
import WV.C1403lG;
import WV.C1425lc;
import WV.C1529nE;
import WV.C1550nZ;
import WV.C1602oN;
import WV.C1631oq;
import WV.C1747qe;
import WV.C1793rN;
import WV.C1862sS;
import WV.C1867sX;
import WV.C2097w7;
import WV.C2161x7;
import WV.C2288z6;
import WV.C6;
import WV.DR;
import WV.E5;
import WV.E6;
import WV.E9;
import WV.EY;
import WV.ExecutorC1263j4;
import WV.F6;
import WV.F9;
import WV.G9;
import WV.H6;
import WV.HandlerC1777r7;
import WV.I5;
import WV.InterfaceC0842cZ;
import WV.InterfaceC1803rX;
import WV.InterfaceC2124wY;
import WV.K6;
import WV.L9;
import WV.M9;
import WV.N8;
import WV.O6;
import WV.P5;
import WV.P9;
import WV.Q5;
import WV.Q6;
import WV.QY;
import WV.R5;
import WV.R6;
import WV.R9;
import WV.RunnableC0101Dx;
import WV.RunnableC0127Ex;
import WV.RunnableC0881d9;
import WV.RunnableC1904t6;
import WV.RunnableC1968u6;
import WV.RunnableC2096w6;
import WV.S2;
import WV.S5;
import WV.S8;
import WV.T5;
import WV.T9;
import WV.TY;
import WV.UP;
import WV.V6;
import WV.W6;
import WV.WK;
import WV.WindowOnFrameMetricsAvailableListenerC0923dq;
import WV.X6;
import WV.X7;
import WV.Y6;
import WV.Y7;
import WV.Z6;
import WV.Z7;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Picture;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import android.view.DragAndDropPermissions;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.Window;
import android.view.WindowManager;
import android.view.autofill.AutofillValue;
import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.webkit.GeolocationPermissions;
import android.webkit.HttpAuthHandler;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.EdgeEffect;
import com.android.webview.chromium.M;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.chromium.android_webview.AwContents;
import org.chromium.android_webview.permission.AwPermissionRequest;
import org.chromium.base.Callback;
import org.chromium.base.LocaleUtils;
import org.chromium.base.TraceEvent;
import org.chromium.base.task.PostTask;
import org.chromium.components.autofill.AutofillProvider;
import org.chromium.components.autofill.FormData;
import org.chromium.components.autofill.FormFieldData;
import org.chromium.components.content_capture.OnscreenContentProvider;
import org.chromium.content.browser.JavascriptInjectorImpl;
import org.chromium.content.browser.accessibility.WebContentsAccessibilityImpl;
import org.chromium.content.browser.selection.SelectionPopupControllerImpl;
import org.chromium.content.browser.selection.SmartSelectionClient;
import org.chromium.content.browser.webcontents.WebContentsImpl;
import org.chromium.content_public.browser.NavigationController;
import org.chromium.content_public.browser.NavigationEntry;
import org.chromium.content_public.browser.SmartClipProvider;
import org.chromium.content_public.browser.WebContents;
import org.chromium.content_public.common.ResourceRequestBody;
import org.chromium.ui.base.WindowAndroid;
import org.chromium.url.GURL;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class AwContents implements SmartClipProvider {
    public static int D0;
    public static WeakHashMap I0;
    public final AwSettings A;
    public boolean A0;
    public final C1793rN B;
    public boolean B0;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public long H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f9J;
    public final RunnableC1968u6 K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean P;
    public int Q;
    public boolean R;
    public Bitmap S;
    public boolean T;
    public boolean U;
    public boolean W;
    public final C1111gj Y;
    public C6 Z;
    public final int a;
    public boolean a0;
    public long b;
    public boolean b0;
    public AwBrowserContext c;
    public ViewGroup d;
    public Z7 e;
    public final C1299je f;
    public float f0;
    public final int g;
    public float g0;
    public F9 h;
    public AwPdfExporter h0;
    public C0750b7 i;
    public G9 i0;
    public WebContents j;
    public final V6 j0;
    public EY k;
    public boolean k0;
    public H6 l;
    public boolean l0;
    public NavigationController m;
    public AutofillProvider m0;
    public final AbstractC1073g7 n;
    public C1550nZ n0;
    public P9 o;
    public JavascriptInjectorImpl o0;
    public final AwContentsClientBridge p;
    public OnscreenContentProvider p0;
    public final L9 q;
    public final X7 q0;
    public final C2161x7 r;
    public final Y7 r0;
    public final X6 s;
    public Y6 t;
    public R9 t0;
    public final M u;
    public C0751b8 u0;
    public final C1139h8 v;
    public AwDarkMode v0;
    public final T9 w;
    public M9 w0;
    public final S8 x;
    public final DR x0;
    public C0760bH y;
    public DragAndDropPermissions y0;
    public final O6 z;
    public C1747qe z0;
    public static final String C0 = (String) N.O(7);
    public static final Pattern E0 = Pattern.compile("^file:/*android_(asset|res).*");
    public static final Pattern F0 = Pattern.compile("^[^#]*(#[A-Za-z][A-Za-z0-9\\-_:.]*)$");
    public static long G0 = -300000;
    public static String H0 = "";
    public static final Rect J0 = new Rect();
    public final C1403lG C = new C1403lG();
    public long O = -1;
    public int V = -1;
    public final W6 X = new Object();
    public float c0 = 1.0f;
    public float d0 = 1.0f;
    public float e0 = 1.0f;
    public final Rect s0 = new Rect();

    /* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
    public abstract class VisualStateCallback {
        public abstract void a(long j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0148, code lost:
    
        if (r5 != null) goto L25;
     */
    /* JADX WARN: Type inference failed for: r0v10, types: [WV.T9, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v17, types: [WV.gj, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, WV.h8] */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.lang.Object, org.chromium.android_webview.AwDarkMode] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, WV.W6] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object, WV.Y7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AwContents(org.chromium.android_webview.AwBrowserContext r13, android.view.ViewGroup r14, WV.C1299je r15, com.android.webview.chromium.L r16, com.android.webview.chromium.M r17, WV.AbstractC1073g7 r18, org.chromium.android_webview.AwSettings r19, WV.T6 r20) {
        /*
            Method dump skipped, instructions count: 457
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.chromium.android_webview.AwContents.<init>(org.chromium.android_webview.AwBrowserContext, android.view.ViewGroup, WV.je, com.android.webview.chromium.L, com.android.webview.chromium.M, WV.g7, org.chromium.android_webview.AwSettings, WV.T6):void");
    }

    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object, java.lang.Runnable] */
    public static void a(AwContents awContents) {
        awContents.getClass();
        if (AbstractC2289z7.a.a == 2) {
            long uptimeMillis = SystemClock.uptimeMillis();
            if (uptimeMillis - G0 < 300000) {
                return;
            }
            G0 = uptimeMillis;
            ?? obj = new Object();
            ExecutorC1263j4 executorC1263j4 = AbstractC1455m4.e;
            PostTask.c(1, obj);
        }
    }

    public static void generateMHTMLCallback(final String str, final long j, final Callback callback) {
        if (callback == null) {
            return;
        }
        AbstractC2163x9.b(new Runnable() { // from class: WV.G6
            @Override // java.lang.Runnable
            public final void run() {
                String str2;
                String str3 = AwContents.C0;
                if (j < 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                callback.a(str2);
            }
        });
    }

    public static void onDocumentHasImagesResponse(boolean z, Message message) {
        message.arg1 = z ? 1 : 0;
        message.sendToTarget();
    }

    public final void A(String str, byte[] bArr) {
        if (p(1)) {
            return;
        }
        C0051Bz c0051Bz = new C0051Bz(0, str);
        c0051Bz.b = 1;
        c0051Bz.c = 1;
        c0051Bz.g = ResourceRequestBody.createFromEncodedNativeForm((byte[]) N.OO(23, bArr));
        c0051Bz.b = 1;
        HashMap hashMap = new HashMap();
        hashMap.put("Content-Type", "application/x-www-form-urlencoded");
        c0051Bz.e = hashMap;
        s(c0051Bz);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean B(android.view.View r17, android.graphics.Rect r18, boolean r19) {
        /*
            r16 = this;
            r0 = r16
            r1 = r18
            r2 = 1
            boolean r3 = r0.p(r2)
            r4 = 0
            if (r3 == 0) goto Le
            goto L7c
        Le:
            int r3 = r17.getLeft()
            int r5 = r17.getScrollX()
            int r3 = r3 - r5
            int r5 = r17.getTop()
            int r6 = r17.getScrollY()
            int r5 = r5 - r6
            WV.S8 r0 = r0.x
            WV.H6 r6 = r0.a
            int r7 = r6.b()
            int r6 = r6.c()
            r1.offset(r3, r5)
            int r3 = r0.g
            int r5 = r6 + r3
            int r8 = r1.bottom
            if (r8 <= r5) goto L4b
            int r3 = r3 / 3
            int r5 = r1.height()
            int r8 = r3 * 2
            if (r5 <= r8) goto L44
            int r3 = r1.top
            goto L4f
        L44:
            int r5 = r1.top
            int r3 = r3 + r6
            int r3 = r5 - r3
        L49:
            r10 = r3
            goto L52
        L4b:
            int r3 = r1.top
            if (r3 >= r6) goto L51
        L4f:
            int r3 = r3 - r6
            goto L49
        L51:
            r10 = r4
        L52:
            int r3 = r0.f
            int r3 = r3 + r7
            int r5 = r1.right
            if (r5 <= r3) goto L6e
            int r5 = r1.left
            if (r5 <= r7) goto L6e
            int r5 = r1.width()
            int r8 = r0.f
            if (r5 <= r8) goto L6a
            int r1 = r1.left
            int r1 = r1 - r7
        L68:
            r9 = r1
            goto L78
        L6a:
            int r1 = r1.right
            int r1 = r1 - r3
            goto L68
        L6e:
            int r1 = r1.left
            if (r1 >= r7) goto L77
            int r1 = r7 - r1
            int r1 = 0 - r1
            goto L68
        L77:
            r9 = r4
        L78:
            if (r10 != 0) goto L7d
            if (r9 != 0) goto L7d
        L7c:
            return r4
        L7d:
            if (r19 == 0) goto L9e
            if (r9 != 0) goto L84
            if (r10 != 0) goto L84
            return r2
        L84:
            WV.H6 r1 = r0.a
            int r11 = r1.b()
            int r12 = r1.c()
            int r13 = r0.d
            int r14 = r0.e
            boolean r15 = r0.h
            java.lang.Object r0 = r1.a
            org.chromium.android_webview.AwContents r0 = (org.chromium.android_webview.AwContents) r0
            WV.Y6 r8 = r0.t
            r8.e(r9, r10, r11, r12, r13, r14, r15)
            return r2
        L9e:
            int r7 = r7 + r9
            int r6 = r6 + r10
            boolean r0 = r0.a(r7, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.chromium.android_webview.AwContents.B(android.view.View, android.graphics.Rect, boolean):boolean");
    }

    public final void C(Message message) {
        if (message != null && !p(1)) {
            N.VJ(14, this.b);
            Bundle data = message.getData();
            W6 w6 = this.X;
            data.putString("url", w6.c);
            data.putString("title", w6.d);
            data.putString("src", w6.e);
            message.setData(data);
            message.sendToTarget();
        }
    }

    public final void D(Z6 z6) {
        if (!z6.d && this.D && !p(0)) {
            this.D = false;
            N.VJZ(3, this.b, false);
            N();
        }
        if (z6.a) {
            u();
            this.d.postInvalidateOnAnimation();
        }
        this.i0.onSizeChanged(this.d.getWidth(), this.d.getHeight(), 0, 0);
        X7 x7 = this.q0;
        if (x7 != null) {
            x7.b.requestApplyInsets();
        }
        if (z6.c) {
            K(true);
        }
        if (z6.b) {
            J(true);
        }
        if (z6.f) {
            this.i0.onWindowFocusChanged(true);
        }
        if (z6.e && !this.k0) {
            this.i0.a(true);
        }
        for (Map.Entry entry : z6.g.entrySet()) {
            n().a(((Pair) entry.getValue()).first, (String) entry.getKey(), (Class) ((Pair) entry.getValue()).second);
        }
        WebMessageListenerInfo[] webMessageListenerInfoArr = z6.h;
        if (webMessageListenerInfoArr != null) {
            for (WebMessageListenerInfo webMessageListenerInfo : webMessageListenerInfoArr) {
                c(webMessageListenerInfo.a, webMessageListenerInfo.b, webMessageListenerInfo.c.a);
            }
        }
        StartupJavascriptInfo[] startupJavascriptInfoArr = z6.i;
        if (startupJavascriptInfoArr != null) {
            for (StartupJavascriptInfo startupJavascriptInfo : startupJavascriptInfoArr) {
                b(startupJavascriptInfo.a, startupJavascriptInfo.b);
            }
        }
    }

    public final void E(ViewGroup viewGroup) {
        this.d = viewGroup;
        viewGroup.setWillNotDraw(false);
        F9 f9 = this.h;
        ViewGroup viewGroup2 = this.d;
        ViewGroup viewGroup3 = f9.b;
        f9.b = viewGroup2;
        for (Map.Entry entry : f9.g.entrySet()) {
            View view = (View) entry.getKey();
            E9 e9 = (E9) entry.getValue();
            if (viewGroup3 != null) {
                viewGroup3.removeView(view);
            }
            f9.b.addView(view);
            if (e9 != null) {
                f9.setViewPosition(view, e9.a, e9.b, e9.c, e9.d, e9.e, e9.f);
            }
        }
        C1403lG c1403lG = f9.d;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            ((InterfaceC2124wY) a.next()).a(viewGroup2);
        }
        AwPdfExporter awPdfExporter = this.h0;
        if (awPdfExporter != null) {
            awPdfExporter.d = this.d;
        }
        ViewGroup viewGroup4 = this.d;
        this.q.e = viewGroup4;
        viewGroup4.setClickable(true);
        C1403lG c1403lG2 = this.C;
        C1339kG a2 = Q6.a(c1403lG2, c1403lG2);
        while (a2.hasNext()) {
            PopupTouchHandleDrawable popupTouchHandleDrawable = (PopupTouchHandleDrawable) a2.next();
            QY qy = popupTouchHandleDrawable.e;
            ArrayList arrayList = qy.c;
            AI ai = popupTouchHandleDrawable.b;
            if (arrayList.contains(ai)) {
                arrayList.remove(ai);
                if (arrayList.isEmpty()) {
                    qy.a.getViewTreeObserver().removeOnPreDrawListener(qy.d);
                }
            }
            popupTouchHandleDrawable.e = new QY(viewGroup);
            if (popupTouchHandleDrawable.a.isShowing()) {
                popupTouchHandleDrawable.e.a(ai);
            }
            popupTouchHandleDrawable.d = viewGroup;
        }
        v();
    }

    public final void F(Z7 z7) {
        long j;
        Z7 z72 = this.e;
        if (z72 != z7) {
            this.e = z7;
            long j2 = this.b;
            if (z7 != null) {
                j = N.JJO(0, z7.a, z7);
            } else {
                j = 0;
            }
            N.VJJ(1, j2, j);
            if (z72 != null) {
                N.VJO(31, z72.a, z72);
                z72.a = 0L;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0233 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v18, types: [WV.pZ, WV.M9] */
    /* JADX WARN: Type inference failed for: r0v32, types: [java.lang.Object, org.chromium.components.autofill.AutofillProvider] */
    /* JADX WARN: Type inference failed for: r0v9, types: [WV.U5] */
    /* JADX WARN: Type inference failed for: r2v24, types: [java.lang.Object, WV.X8] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void G(long r24) {
        /*
            Method dump skipped, instructions count: 967
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.chromium.android_webview.AwContents.G(long):void");
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [WV.bH, java.lang.Object] */
    public final void H(int i) {
        if (i != 2) {
            ViewGroup viewGroup = this.d;
            ?? obj = new Object();
            obj.a = viewGroup;
            C1299je c1299je = this.f;
            obj.b = new EdgeEffect(c1299je);
            obj.c = new EdgeEffect(c1299je);
            obj.d = new EdgeEffect(c1299je);
            obj.e = new EdgeEffect(c1299je);
            this.y = obj;
            return;
        }
        this.y = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void I(TextClassifier textClassifier) {
        SmartSelectionClient smartSelectionClient = SelectionPopupControllerImpl.k(this.j).F;
        if (smartSelectionClient != null) {
            UP up = smartSelectionClient.b;
            WindowAndroid windowAndroid = up.b;
            up.d = textClassifier;
            Context context = (Context) windowAndroid.d.get();
            if (context != null) {
                ((TextClassificationManager) context.getSystemService("textclassification")).setTextClassifier(textClassifier);
            }
        }
    }

    public final void J(boolean z) {
        this.E = z;
        if (!p(0)) {
            N.VJZ(5, this.b, this.E);
        }
        z();
    }

    public final void K(boolean z) {
        long uptimeMillis;
        this.F = z;
        if (!p(0)) {
            N.VJZ(6, this.b, this.F);
            C0751b8 c0751b8 = this.u0;
            if (c0751b8 != null) {
                if (this.F) {
                    if (c0751b8.a) {
                        int i = c0751b8.f + 1;
                        c0751b8.f = i;
                        if (i <= 1) {
                            C0257Jx c0257Jx = c0751b8.b;
                            C0179Gx c0179Gx = c0257Jx.b;
                            if (!c0179Gx.c.getAndSet(true)) {
                                C0205Hx c0205Hx = C0205Hx.c;
                                Handler handler = AbstractC0153Fx.a;
                                handler.post(new RunnableC0101Dx(c0179Gx.a, c0205Hx, true, handler, null));
                                handler.postDelayed(c0179Gx.b, 5000L);
                            }
                            c0257Jx.a.b.set(true);
                        }
                    }
                } else if (c0751b8.a) {
                    int i2 = c0751b8.f - 1;
                    c0751b8.f = i2;
                    if (i2 == 0) {
                        C0257Jx c0257Jx2 = c0751b8.b;
                        c0257Jx2.a(null);
                        C0179Gx c0179Gx2 = c0257Jx2.b;
                        if (c0179Gx2.c.getAndSet(false)) {
                            Handler handler2 = AbstractC0153Fx.a;
                            RunnableC0127Ex runnableC0127Ex = c0179Gx2.b;
                            handler2.removeCallbacks(runnableC0127Ex);
                            handler2.post(runnableC0127Ex);
                        }
                    }
                }
            }
        }
        if (z) {
            uptimeMillis = -1;
        } else {
            uptimeMillis = SystemClock.uptimeMillis();
        }
        this.O = uptimeMillis;
        if (!z) {
            d();
        }
        z();
    }

    public final void L(String str, AwPrefetchParameters awPrefetchParameters, CancellationSignal cancellationSignal, final Executor executor, final C1425lc c1425lc, final C1425lc c1425lc2) {
        if (!p(0)) {
            if (awPrefetchParameters != null) {
                Optional g = AwBrowserContext.g(awPrefetchParameters.a);
                if (g.isPresent()) {
                    throw ((IllegalArgumentException) g.get());
                }
            }
            long j = this.b;
            final int i = 0;
            Runnable runnable = new Runnable() { // from class: WV.x6
                @Override // java.lang.Runnable
                public final void run() {
                    Executor executor2 = executor;
                    C1425lc c1425lc3 = c1425lc;
                    switch (i) {
                        case 0:
                            String str2 = AwContents.C0;
                            c1425lc3.getClass();
                            executor2.execute(new RunnableC1361kc(c1425lc3, null));
                            return;
                        default:
                            String str3 = AwContents.C0;
                            Exception exc = new Exception("Prerendering fails.");
                            c1425lc3.getClass();
                            executor2.execute(new RunnableC1361kc(c1425lc3, exc));
                            return;
                    }
                }
            };
            final int i2 = 1;
            int IJOOOO = N.IJOOOO(0, j, str, awPrefetchParameters, runnable, new Runnable() { // from class: WV.x6
                @Override // java.lang.Runnable
                public final void run() {
                    Executor executor2 = executor;
                    C1425lc c1425lc3 = c1425lc2;
                    switch (i2) {
                        case 0:
                            String str2 = AwContents.C0;
                            c1425lc3.getClass();
                            executor2.execute(new RunnableC1361kc(c1425lc3, null));
                            return;
                        default:
                            String str3 = AwContents.C0;
                            Exception exc = new Exception("Prerendering fails.");
                            c1425lc3.getClass();
                            executor2.execute(new RunnableC1361kc(c1425lc3, exc));
                            return;
                    }
                }
            });
            if (IJOOOO > 0 && cancellationSignal != null) {
                cancellationSignal.setOnCancelListener(new K6(this, IJOOOO));
            }
        }
    }

    public final void M() {
        String defaultLocaleListString = LocaleUtils.getDefaultLocaleListString();
        if (!H0.equals(defaultLocaleListString)) {
            H0 = defaultLocaleListString;
            N.VOO(0, LocaleUtils.getDefaultLocaleString(), H0);
            AwSettings awSettings = this.A;
            synchronized (awSettings.j) {
                awSettings.y0.a(new RunnableC0881d9(awSettings, 1));
            }
        }
    }

    public final void N() {
        int i;
        int i2 = 0;
        this.f9J = false;
        if (p(0)) {
            return;
        }
        boolean ZJ = N.ZJ(0, this.b);
        if (ZJ && !this.I) {
            this.j.w(2);
        } else if (!ZJ && this.I) {
            this.j.w(0);
        }
        this.I = ZJ;
        if ((!this.R || ZJ) && (i = this.Q) != 0) {
            i2 = 1;
            if (i != 1) {
                i2 = 2;
            }
        }
        this.j.K(i2);
    }

    public final void O(float f) {
        if (f >= 0.01f && f <= 100.0f) {
            if (p(1)) {
                return;
            }
            N.VFJ(1, f, this.b);
            return;
        }
        throw new IllegalStateException("zoom delta value outside [0.01, 100] range.");
    }

    public final boolean P() {
        if (!f()) {
            return false;
        }
        O(1.25f);
        return true;
    }

    public final boolean Q() {
        if (!g()) {
            return false;
        }
        O(0.8f);
        return true;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, WV.oN] */
    public final C1602oN b(String str, String[] strArr) {
        if (p(1)) {
            return null;
        }
        if (str != null) {
            for (int i = 0; i < strArr.length; i++) {
                if (TextUtils.isEmpty(strArr[i])) {
                    throw new IllegalArgumentException(S2.b("allowedOriginRules[", i, "] shouldn't be null or empty"));
                }
            }
            int IJOO = N.IJOO(0, this.b, str, strArr);
            ?? obj = new Object();
            obj.a = new WeakReference(this);
            obj.b = IJOO;
            return obj;
        }
        throw new IllegalArgumentException("script shouldn't be null.");
    }

    public final void c(String str, String[] strArr, C1862sS c1862sS) {
        if (!p(1)) {
            if (!TextUtils.isEmpty(str)) {
                for (int i = 0; i < strArr.length; i++) {
                    if (TextUtils.isEmpty(strArr[i])) {
                        throw new IllegalArgumentException(S2.b("allowedOriginRules[", i, "] is null or empty"));
                    }
                }
                String str2 = (String) N.OJOOO(0, this.b, new WebMessageListenerHolder(c1862sS), str, strArr);
                if (TextUtils.isEmpty(str2)) {
                    return;
                } else {
                    throw new IllegalArgumentException(str2);
                }
            }
            throw new IllegalArgumentException("jsObjectName shouldn't be null or empty string");
        }
    }

    public final boolean canShowInterstitial() {
        if (this.G && this.E) {
            return true;
        }
        return false;
    }

    public final void d() {
        TraceEvent i = TraceEvent.i("afterWindowHiddenTask", null);
        try {
            if (p(0)) {
                if (i != null) {
                    i.close();
                    return;
                }
                return;
            }
            if (this.O == -1) {
                if (i != null) {
                    i.close();
                    return;
                }
                return;
            }
            long uptimeMillis = SystemClock.uptimeMillis() - this.O;
            if (uptimeMillis < 10000) {
                if (this.P) {
                    if (i != null) {
                        i.close();
                        return;
                    }
                    return;
                } else {
                    this.P = true;
                    PostTask.b(7, new RunnableC1904t6(0, new WeakReference(this)), 10000 - uptimeMillis);
                    if (i != null) {
                        i.close();
                        return;
                    }
                    return;
                }
            }
            if (this.e != null) {
                F(null);
                N.VIJZ(0, 80, this.b, false);
            }
            PostTask.b(7, new RunnableC1968u6(this, 0), 1000L);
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

    public final void didOverscroll(int i, int i2, float f, float f2, boolean z) {
        int i3;
        int i4;
        S8 s8 = this.x;
        s8.getClass();
        if (i == 0 && i2 == 0) {
            i3 = i;
            i4 = i2;
        } else {
            H6 h6 = s8.a;
            i3 = i;
            i4 = i2;
            ((AwContents) h6.a).t.e(i3, i4, h6.b(), h6.c(), s8.d, s8.e, s8.h);
        }
        C0760bH c0760bH = this.y;
        if (c0760bH != null) {
            c0760bH.f += i3;
            c0760bH.g += i4;
            int scrollX = this.d.getScrollX();
            int scrollY = this.d.getScrollY();
            int i5 = scrollX + i3;
            int i6 = scrollY + i4;
            int i7 = s8.d;
            int i8 = s8.e;
            C0760bH c0760bH2 = this.y;
            float hypot = (float) Math.hypot(f, f2);
            if (!c0760bH2.h) {
                if (i8 > 0 || c0760bH2.a.getOverScrollMode() == 0) {
                    EdgeEffect edgeEffect = c0760bH2.c;
                    EdgeEffect edgeEffect2 = c0760bH2.b;
                    if (i6 < 0 && scrollY >= 0) {
                        edgeEffect2.onAbsorb((int) hypot);
                        if (!edgeEffect.isFinished()) {
                            edgeEffect.onRelease();
                        }
                    } else if (i6 > i8 && scrollY <= i8) {
                        edgeEffect.onAbsorb((int) hypot);
                        if (!edgeEffect2.isFinished()) {
                            edgeEffect2.onRelease();
                        }
                    }
                }
                if (i7 > 0) {
                    EdgeEffect edgeEffect3 = c0760bH2.e;
                    EdgeEffect edgeEffect4 = c0760bH2.d;
                    if (i5 < 0 && scrollX >= 0) {
                        edgeEffect4.onAbsorb((int) hypot);
                        if (!edgeEffect3.isFinished()) {
                            edgeEffect3.onRelease();
                        }
                    } else if (i5 > i7 && scrollX <= i7) {
                        edgeEffect3.onAbsorb((int) hypot);
                        if (!edgeEffect4.isFinished()) {
                            edgeEffect4.onRelease();
                        }
                    }
                }
            }
            C0760bH c0760bH3 = this.y;
            if (c0760bH3.b.isFinished() && c0760bH3.c.isFinished() && c0760bH3.d.isFinished() && c0760bH3.e.isFinished()) {
                return;
            }
            postInvalidate(z);
        }
    }

    public final void e(SparseArray sparseArray) {
        T5 t5;
        AutofillValue autofillValue;
        FormFieldData formFieldData;
        AutofillProvider autofillProvider = this.m0;
        if (autofillProvider != null && autofillProvider.e != 0 && (t5 = autofillProvider.d) != null) {
            int i = 0;
            for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                int keyAt = sparseArray.keyAt(i2);
                int i3 = ((-65536) & keyAt) >> 16;
                FormData formData = t5.a;
                if (i3 == formData.a && (autofillValue = (AutofillValue) sparseArray.get(keyAt)) != null) {
                    short s = (short) (keyAt & 65535);
                    if (s >= 0) {
                        List list = formData.d;
                        if (s < list.size() && (formFieldData = (FormFieldData) list.get(s)) != null) {
                            try {
                                int i4 = formFieldData.i;
                                if (i4 != 0) {
                                    if (i4 != 1) {
                                        if (i4 != 2) {
                                            if (i4 != 3) {
                                            }
                                        } else {
                                            int listValue = autofillValue.getListValue();
                                            if (listValue >= 0) {
                                                String[] strArr = formFieldData.g;
                                                if (listValue < strArr.length) {
                                                    formFieldData.p = strArr[listValue];
                                                    formFieldData.r = true;
                                                }
                                            }
                                        }
                                    } else {
                                        formFieldData.o = autofillValue.getToggleValue();
                                        formFieldData.r = true;
                                    }
                                    i++;
                                }
                                formFieldData.p = (String) autofillValue.getTextValue();
                                formFieldData.r = true;
                                i++;
                            } catch (IllegalStateException e) {
                                Log.e("cr_AutofillRequest", "The given AutofillValue wasn't expected, abort autofill.", e);
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
            }
            if (i != 0) {
                N.VJ(26, autofillProvider.e);
                if (I5.i) {
                    I5.b("autofill values:" + sparseArray.size());
                }
                R5 r5 = autofillProvider.f;
                Q5 q5 = r5.a;
                if (q5 != null) {
                    q5.a(4);
                }
                P5 p5 = r5.d;
                if (p5 != null) {
                    p5.b = true;
                }
            }
        }
    }

    @Override // org.chromium.content_public.browser.SmartClipProvider
    public final void extractSmartClipData(int i, int i2, int i3, int i4) {
        if (!p(1)) {
            this.j.Q(i, i2, i3, i4);
        }
    }

    public final boolean f() {
        if (!p(1) && this.e0 - this.c0 > 0.007f) {
            return true;
        }
        return false;
    }

    public final boolean g() {
        if (!p(1) && this.c0 - this.d0 > 0.007f) {
            return true;
        }
        return false;
    }

    public final int getErrorUiType() {
        int[] iArr = new int[2];
        this.d.getLocationOnScreen(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        this.d.getRootView().getLocationOnScreen(iArr);
        int i3 = i - iArr[0];
        int i4 = i2 - iArr[1];
        if (i3 < 0 || i4 < 0 || this.d.getWidth() + i3 > this.d.getRootView().getWidth() || this.d.getHeight() + i4 > this.d.getRootView().getHeight()) {
            return 2;
        }
        double height = this.d.getHeight() / this.d.getRootView().getHeight();
        if (this.d.getWidth() == this.d.getRootView().getWidth() && height >= 0.7d) {
            return 0;
        }
        return 1;
    }

    public final int[] getLocationOnScreen() {
        int[] iArr = new int[2];
        this.d.getLocationOnScreen(iArr);
        return iArr;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [android.graphics.Picture, java.lang.Object, WV.H8] */
    /* JADX WARN: Type inference failed for: r3v2, types: [WV.G8, java.lang.Object, java.lang.Runnable] */
    public final Picture h() {
        if (p(1)) {
            return null;
        }
        long j = this.b;
        S8 s8 = this.x;
        long JIIJ = N.JIIJ(0, s8.f + s8.d, s8.g + s8.e, j);
        ?? picture = new Picture();
        picture.a = JIIJ;
        ?? obj = new Object();
        obj.a = JIIJ;
        new C1747qe(picture, obj);
        return picture;
    }

    public final Z6 i() {
        Z6 z6 = new Z6(this);
        if (z6.e && !this.k0) {
            this.i0.a(false);
        }
        if (z6.f) {
            this.i0.onWindowFocusChanged(false);
        }
        if (z6.b) {
            J(false);
        }
        if (z6.c) {
            K(false);
        }
        if (z6.a) {
            w();
        }
        if (!z6.d && !this.D && !p(0)) {
            this.D = true;
            N.VJZ(3, this.b, true);
            N();
        }
        return z6;
    }

    public final void invokeVisualStateCallback(final VisualStateCallback visualStateCallback, final long j) {
        if (p(0)) {
            return;
        }
        AbstractC2163x9.b(new Runnable() { // from class: WV.v6
            @Override // java.lang.Runnable
            public final void run() {
                String str = AwContents.C0;
                AwContents.VisualStateCallback.this.a(j);
            }
        });
    }

    public final void j() {
        if (p(0)) {
            return;
        }
        OnscreenContentProvider onscreenContentProvider = this.p0;
        if (onscreenContentProvider != null) {
            long j = onscreenContentProvider.a;
            if (j != 0) {
                N.VJ(28, j);
                onscreenContentProvider.a = 0L;
            }
            this.p0 = null;
        }
        AutofillProvider autofillProvider = this.m0;
        if (autofillProvider != null) {
            autofillProvider.f.b();
            long j2 = autofillProvider.e;
            if (j2 != 0) {
                autofillProvider.e = 0L;
                N.VJ(25, j2);
            }
            I5 i5 = autofillProvider.a;
            if (!i5.f && !i5.a()) {
                if (I5.i) {
                    I5.b("destroy");
                }
                try {
                    i5.b.unregisterCallback(i5.d);
                } catch (RuntimeException unused) {
                } catch (Throwable th) {
                    i5.b = null;
                    i5.e = true;
                    throw th;
                }
                i5.b = null;
                i5.e = true;
            }
            this.m0 = null;
        }
        AwDarkMode awDarkMode = this.v0;
        if (awDarkMode != null) {
            long j3 = awDarkMode.b;
            if (j3 != 0) {
                N.VJO(10, j3, awDarkMode);
                awDarkMode.b = 0L;
            }
            this.v0 = null;
        }
        this.n.a.d.removeCallbacksAndMessages(null);
        if (this.G) {
            Log.w("cr_AwContents", "WebView.destroy() called while WebView is still attached to window.");
            w();
        }
        this.l0 = true;
        PostTask.c(7, new RunnableC1968u6(this, 2));
    }

    public final void k() {
        if (this.z0 != null) {
            this.o.c(null);
            this.o = null;
            this.w0.c(null);
            this.w0 = null;
            this.b = 0L;
            this.j = null;
            this.n0 = null;
            this.m = null;
            this.z0.a(2);
            this.z0 = null;
        }
    }

    public final void l(String str, C1425lc c1425lc) {
        C2288z6 c2288z6;
        if (p(1)) {
            return;
        }
        if (c1425lc != null) {
            c2288z6 = new C2288z6(c1425lc);
        } else {
            c2288z6 = null;
        }
        this.N = true;
        this.j.i(str, c2288z6);
    }

    public final void logOriginVisit(final long j) {
        if (p(0)) {
            return;
        }
        PostTask.c(1, new Runnable() { // from class: WV.D6
            @Override // java.lang.Runnable
            public final void run() {
                long j2 = j;
                String str = AwContents.C0;
                C1670pR c = C1670pR.c();
                try {
                    SharedPreferences sharedPreferences = AbstractC0721ah.a.getSharedPreferences("AwOriginVisitLoggerPrefs", 0);
                    String format = DateFormat.getDateInstance(3, Locale.US).format(new Date(System.currentTimeMillis()));
                    String string = sharedPreferences.getString("origins_visited_date", null);
                    HashSet hashSet = new HashSet(sharedPreferences.getStringSet("origins_visited_set", Collections.EMPTY_SET));
                    if (!hashSet.isEmpty() && string != null && !string.equals(format)) {
                        FW.a.f(3, "Android.WebView.OriginsVisited", hashSet.size(), 1, 99, 100);
                        hashSet.clear();
                    }
                    hashSet.add(Long.toString(j2));
                    sharedPreferences.edit().putString("origins_visited_date", format).putStringSet("origins_visited_set", hashSet).apply();
                    c.close();
                } finally {
                }
            }
        });
    }

    public final int m() {
        boolean ZJO;
        boolean ZJO2;
        if (p(0)) {
            return this.V;
        }
        int i = this.n.b;
        if (i != 0) {
            return i;
        }
        AwSettings awSettings = this.A;
        synchronized (awSettings.j) {
            ZJO = N.ZJO(7, awSettings.x0, awSettings);
        }
        if (!ZJO) {
            AwSettings awSettings2 = this.A;
            synchronized (awSettings2.j) {
                ZJO2 = N.ZJO(8, awSettings2.x0, awSettings2);
            }
            if (ZJO2) {
            }
            return this.V;
        }
        if (!this.W) {
            return -16777216;
        }
        return this.V;
    }

    public final JavascriptInjectorImpl n() {
        C1550nZ a;
        C1867sX c1867sX;
        if (this.o0 == null) {
            WebContentsImpl webContentsImpl = (WebContentsImpl) this.j;
            InterfaceC1803rX interfaceC1803rX = null;
            if (webContentsImpl.k) {
                H6 h6 = webContentsImpl.i;
                if (h6 == null || (a = h6.a()) == null) {
                    c1867sX = null;
                } else {
                    c1867sX = a.a;
                }
                if (c1867sX != null) {
                    InterfaceC1803rX b = c1867sX.b(JavascriptInjectorImpl.class);
                    if (b == null) {
                        JavascriptInjectorImpl javascriptInjectorImpl = new JavascriptInjectorImpl(webContentsImpl);
                        c1867sX.a();
                        c1867sX.a.put(JavascriptInjectorImpl.class, javascriptInjectorImpl);
                        b = c1867sX.b(JavascriptInjectorImpl.class);
                    }
                    interfaceC1803rX = (InterfaceC1803rX) JavascriptInjectorImpl.class.cast(b);
                }
            }
            this.o0 = (JavascriptInjectorImpl) interfaceC1803rX;
        }
        return this.o0;
    }

    public final String o() {
        C1529nE f;
        if (!p(1)) {
            if (p(1)) {
                f = null;
            } else {
                f = this.m.f();
            }
            int i = f.b;
            ArrayList arrayList = f.a;
            if (!((NavigationEntry) arrayList.get(i)).e) {
                return ((NavigationEntry) arrayList.get(i)).b.b();
            }
        }
        return null;
    }

    public final long onCreateTouchHandle() {
        return new PopupTouchHandleDrawable(this.C, this.j, this.d).g;
    }

    public final void onFindResultReceived(int i, int i2, boolean z) {
        C1323k00 c1323k00 = (C1323k00) this.n;
        c1323k00.getClass();
        TraceEvent i3 = TraceEvent.i("WebView.APICallback.WebViewClient.onFindResultReceived", null);
        try {
            WebView.FindListener findListener = c1323k00.l;
            if (findListener == null) {
                if (i3 != null) {
                    i3.close();
                }
            } else {
                findListener.onFindResultReceived(i, i2, z);
                if (i3 != null) {
                    i3.close();
                }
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

    public final void onGeolocationPermissionsHidePrompt() {
        C1323k00 c1323k00 = (C1323k00) this.n;
        c1323k00.getClass();
        TraceEvent i = TraceEvent.i("WebView.APICallback.WebViewClient.onGeolocationPermissionsHidePrompt", null);
        try {
            AbstractC1009f8.a(26);
            WebChromeClient webChromeClient = c1323k00.k;
            if (webChromeClient != null) {
                webChromeClient.onGeolocationPermissionsHidePrompt();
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

    /* JADX WARN: Type inference failed for: r1v3, types: [WV.d8, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3, types: [WV.c8, java.lang.Object] */
    public final void onGeolocationPermissionsShowPrompt(String str) {
        boolean z;
        if (!p(0)) {
            C0944e8 b = this.c.b();
            if (!this.A.getGeolocationEnabled()) {
                N.VJOZ(0, this.b, str, false);
                return;
            }
            b.getClass();
            String c = C0944e8.c(str);
            boolean z2 = true;
            if (c != null) {
                SharedPreferences sharedPreferences = b.a;
                if (sharedPreferences.contains(c)) {
                    long j = this.b;
                    String c2 = C0944e8.c(str);
                    if (c2 == null || !sharedPreferences.getBoolean(c2, false)) {
                        z2 = false;
                    }
                    N.VJOZ(0, j, str, z2);
                    return;
                }
            }
            final ?? obj = new Object();
            ?? obj2 = new Object();
            obj2.a = new WeakReference(this);
            obj2.d = str;
            obj.a = obj2;
            obj.b = new C1747qe(obj, obj.a);
            C1323k00 c1323k00 = (C1323k00) this.n;
            c1323k00.getClass();
            TraceEvent i = TraceEvent.i("WebView.APICallback.WebViewClient.onGeolocationPermissionsShowPrompt", null);
            try {
                AbstractC1009f8.a(25);
                WebChromeClient webChromeClient = c1323k00.k;
                if (webChromeClient == null) {
                    obj.a(str, false, false);
                    if (i != null) {
                        i.close();
                        return;
                    }
                    return;
                }
                try {
                    z = true ^ webChromeClient.getClass().getMethod("onGeolocationPermissionsShowPrompt", String.class, GeolocationPermissions.Callback.class).getDeclaringClass().equals(WebChromeClient.class);
                } catch (NoSuchMethodException | SecurityException unused) {
                    z = false;
                }
                if (!z) {
                    obj.a(str, false, false);
                    if (i == null) {
                        return;
                    }
                } else {
                    final long currentTimeMillis = System.currentTimeMillis();
                    c1323k00.k.onGeolocationPermissionsShowPrompt(str, new GeolocationPermissions.Callback() { // from class: WV.XZ
                        @Override // android.webkit.GeolocationPermissions.Callback
                        public final void invoke(String str2, boolean z3, boolean z4) {
                            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                            AbstractC1663pK.k(currentTimeMillis2, "Android.WebView.OnGeolocationPermissionsShowPrompt.ResponseTime");
                            AbstractC1663pK.c("Android.WebView.OnGeolocationPermissionsShowPrompt.Granted", z3);
                            AbstractC1663pK.c("Android.WebView.OnGeolocationPermissionsShowPrompt.Retain", z4);
                            if (z4) {
                                AbstractC1663pK.k(currentTimeMillis2, "Android.WebView.GeolocationRetained.ResponseTime");
                                AbstractC1663pK.c("Android.WebView.GeolocationRetained.Granted", z3);
                            }
                            obj.a(str2, z3, z4);
                        }
                    });
                    if (i == null) {
                        return;
                    }
                }
                i.close();
            } catch (Throwable th) {
                if (i != null) {
                    try {
                        i.close();
                    } catch (Throwable unused2) {
                    }
                }
                throw th;
            }
        }
    }

    public final void onNewPicture() {
        C2097w7 c2097w7 = this.n.a;
        C6 c6 = this.Z;
        if (c2097w7.b) {
            return;
        }
        c2097w7.b = true;
        long max = Math.max(c2097w7.a + 500, SystemClock.uptimeMillis());
        HandlerC1777r7 handlerC1777r7 = c2097w7.d;
        handlerC1777r7.sendMessageAtTime(handlerC1777r7.obtainMessage(6, c6), max);
    }

    public final void onPermissionRequest(AwPermissionRequest awPermissionRequest) {
        C1323k00 c1323k00 = (C1323k00) this.n;
        c1323k00.getClass();
        TraceEvent i = TraceEvent.i("WebView.APICallback.WebViewClient.onPermissionRequest", null);
        try {
            AbstractC1009f8.a(27);
            if (c1323k00.k != null) {
                if (c1323k00.q == null) {
                    c1323k00.q = new WeakHashMap();
                }
                C1258j00 c1258j00 = new C1258j00(awPermissionRequest);
                c1323k00.q.put(awPermissionRequest, new WeakReference(c1258j00));
                c1323k00.k.onPermissionRequest(c1258j00);
            } else {
                awPermissionRequest.a();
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

    public final void onPermissionRequestCanceled(AwPermissionRequest awPermissionRequest) {
        WeakHashMap weakHashMap;
        WeakReference weakReference;
        C1258j00 c1258j00;
        C1323k00 c1323k00 = (C1323k00) this.n;
        c1323k00.getClass();
        TraceEvent i = TraceEvent.i("WebView.APICallback.WebViewClient.onPermissionRequestCanceled", null);
        try {
            AbstractC1009f8.a(28);
            if (c1323k00.k != null && (weakHashMap = c1323k00.q) != null && (weakReference = (WeakReference) weakHashMap.get(awPermissionRequest)) != null && (c1258j00 = (C1258j00) weakReference.get()) != null) {
                c1323k00.k.onPermissionRequestCanceled(c1258j00);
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

    public final void onPreferredFrameIntervalChanged(long j) {
        this.H = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [android.webkit.HttpAuthHandler, WV.g00] */
    public final void onReceivedHttpAuthRequest(AwHttpAuthHandler awHttpAuthHandler, String str, String str2) {
        TraceEvent i = TraceEvent.i("WebView.APICallback.ON_RECEIVED_HTTP_AUTH_REQUEST", null);
        try {
            C1323k00 c1323k00 = (C1323k00) this.n;
            c1323k00.getClass();
            TraceEvent i2 = TraceEvent.i("WebView.APICallback.WebViewClient.onReceivedHttpAuthRequest", null);
            try {
                AbstractC1009f8.a(2);
                WebViewClient webViewClient = c1323k00.h;
                WebView webView = c1323k00.e;
                ?? httpAuthHandler = new HttpAuthHandler();
                httpAuthHandler.a = awHttpAuthHandler;
                webViewClient.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
                if (i2 != null) {
                    i2.close();
                }
                AbstractC1009f8.a(2);
                if (i != null) {
                    i.close();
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
        } catch (Throwable th2) {
            if (i != null) {
                try {
                    i.close();
                } catch (Throwable unused2) {
                }
            }
            throw th2;
        }
    }

    public final void onReceivedIcon(Bitmap bitmap) {
        C1323k00 c1323k00 = (C1323k00) this.n;
        c1323k00.getClass();
        TraceEvent i = TraceEvent.i("WebView.APICallback.WebViewClient.onReceivedIcon", null);
        try {
            AbstractC1009f8.a(22);
            WebChromeClient webChromeClient = c1323k00.k;
            if (webChromeClient != null) {
                webChromeClient.onReceivedIcon(c1323k00.e, bitmap);
            }
            if (i != null) {
                i.close();
            }
            this.S = bitmap;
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

    public final void onReceivedTouchIconUrl(String str, boolean z) {
        C1323k00 c1323k00 = (C1323k00) this.n;
        c1323k00.getClass();
        TraceEvent i = TraceEvent.i("WebView.APICallback.WebViewClient.onReceivedTouchIconUrl", null);
        try {
            AbstractC1009f8.a(21);
            WebChromeClient webChromeClient = c1323k00.k;
            if (webChromeClient != null) {
                webChromeClient.onReceivedTouchIconUrl(c1323k00.e, str, z);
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

    public final boolean onRenderProcessGone(int i, boolean z) {
        if (p(0)) {
            return true;
        }
        N8 n8 = new N8(N.IJ(0, this.b), z);
        C1323k00 c1323k00 = (C1323k00) this.n;
        c1323k00.getClass();
        TraceEvent i2 = TraceEvent.i("WebView.APICallback.WebViewClient.onRenderProcessGone", null);
        try {
            AbstractC1009f8.a(38);
            boolean onRenderProcessGone = c1323k00.h.onRenderProcessGone(c1323k00.e, new C0935e00(n8));
            if (i2 != null) {
                i2.close();
            }
            return onRenderProcessGone;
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

    public final void onRendererResponsive(AwRenderProcess awRenderProcess) {
        if (p(0)) {
            return;
        }
        AbstractC2163x9.a(new E6(this, awRenderProcess, 0));
    }

    public final void onRendererUnresponsive(AwRenderProcess awRenderProcess) {
        if (p(0)) {
            return;
        }
        AbstractC2163x9.a(new E6(this, awRenderProcess, 1));
    }

    public final void onWebLayoutContentsSizeChanged(int i, int i2) {
        C1139h8 c1139h8 = this.v;
        c1139h8.a(i, i2, c1139h8.e);
    }

    public final void onWebLayoutPageScaleFactorChanged(float f) {
        C1139h8 c1139h8 = this.v;
        c1139h8.a(c1139h8.d, c1139h8.c, f);
    }

    public final boolean p(int i) {
        boolean z;
        boolean z2;
        if (this.l0 && i == 1) {
            Log.w("cr_AwContents", "Application attempted to call on a destroyed WebView", new Throwable());
        }
        C1747qe c1747qe = this.z0;
        if (c1747qe != null && c1747qe.a == null) {
            z = true;
        } else {
            z = false;
        }
        H6 h6 = this.l;
        if (h6 != null && ((WeakReference) h6.a).get() == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.l0 || z || z2) {
            return true;
        }
        return false;
    }

    public final void postInvalidate(boolean z) {
        if (z) {
            this.d.invalidate();
        } else {
            this.d.postInvalidateOnAnimation();
        }
    }

    public final void q(String str, String str2, String str3) {
        String str4;
        if (p(1)) {
            return;
        }
        String str5 = "";
        if (str != null && str.contains("#") && AbstractC0721ah.a.getApplicationInfo().targetSdkVersion < 29 && !"base64".equals(str3)) {
            Matcher matcher = F0.matcher(str);
            if (!matcher.matches()) {
                str4 = "";
            } else {
                str4 = matcher.group(1);
            }
            str = AbstractC1960u.a(str.replace("#", "%23"), str4);
        }
        if (!TextUtils.isEmpty(str)) {
            str5 = str;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = "text/html";
        }
        C0051Bz c0051Bz = new C0051Bz(0, C0051Bz.a(str5, str2, null, "base64".equals(str3)));
        c0051Bz.b = 2;
        c0051Bz.c = 1;
        s(c0051Bz);
    }

    public final void r(String str, String str2, String str3, String str4, String str5) {
        String str6;
        String str7;
        C0051Bz b;
        if (!p(1)) {
            if (TextUtils.isEmpty(str2)) {
                str2 = "";
            }
            String str8 = str2;
            if (TextUtils.isEmpty(str3)) {
                str3 = "text/html";
            }
            String str9 = str3;
            if (TextUtils.isEmpty(str)) {
                str6 = "about:blank";
            } else {
                str6 = str;
            }
            if (TextUtils.isEmpty(str5)) {
                str7 = "about:blank";
            } else {
                str7 = str5;
            }
            if (str6.startsWith("data:")) {
                boolean equals = "base64".equals(str4);
                if (equals) {
                    str4 = null;
                }
                b = C0051Bz.b(str8, str9, equals, str6, str7, str4);
            } else {
                try {
                    b = C0051Bz.b(Base64.encodeToString(str8.getBytes("utf-8"), 0), str9, true, str6, str7, "utf-8");
                } catch (UnsupportedEncodingException e) {
                    Log.wtf("cr_AwContents", "Unable to load data string " + str8, e);
                    return;
                }
            }
            String packageName = this.f.getPackageName();
            if (("com.android.email".equals(packageName) || "com.samsung.android.email.composer".equals(packageName)) && "email://".equals(b.h)) {
                PostTask.b(7, new RunnableC2096w6(this, b, 1), 200L);
            } else {
                s(b);
            }
        }
    }

    public final void s(C0051Bz c0051Bz) {
        GURL gurl;
        boolean ZO;
        int i;
        if (c0051Bz.h == null) {
            String str = c0051Bz.a;
            if (str != null && !str.equals("about:blank")) {
                if (str.startsWith("http:")) {
                    i = 2;
                } else if (str.startsWith("https:")) {
                    i = 3;
                } else if (E0.matcher(str).matches()) {
                    i = 13;
                } else if (str.startsWith("file:")) {
                    i = 4;
                } else if (str.startsWith("ftp:")) {
                    i = 5;
                } else if (str.startsWith("data:")) {
                    i = 6;
                } else if (str.startsWith("javascript:")) {
                    i = 7;
                } else if (str.startsWith("about:")) {
                    i = 8;
                } else if (str.startsWith("chrome:")) {
                    i = 9;
                } else if (str.startsWith("blob:")) {
                    i = 10;
                } else if (str.startsWith("content:")) {
                    i = 11;
                } else if (str.startsWith("intent:")) {
                    i = 12;
                } else {
                    i = 1;
                }
            } else {
                i = 0;
            }
            AbstractC1663pK.h(i, 14, "Android.WebView.LoadUrl.UrlScheme");
        }
        int i2 = c0051Bz.b;
        if (i2 == 2) {
            String str2 = c0051Bz.h;
            if (str2 == null && i2 == 2) {
                ZO = true;
            } else {
                ZO = N.ZO(10, str2);
            }
            if (!ZO) {
                c0051Bz.k = true;
                N.VJ(5, this.b);
            }
        }
        String str3 = c0051Bz.a;
        if (str3 != null && str3.equals(this.j.h().b()) && c0051Bz.c == 1) {
            c0051Bz.c = 8;
        }
        c0051Bz.c |= 134217728;
        c0051Bz.f = 2;
        HashMap hashMap = c0051Bz.e;
        if (hashMap != null) {
            Iterator it = hashMap.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String str4 = (String) it.next();
                if ("referer".equals(str4.toLowerCase(Locale.US))) {
                    c0051Bz.d = new BK(1, (String) hashMap.remove(str4));
                    c0051Bz.e = hashMap;
                    break;
                }
            }
        }
        N.VJOO(1, this.b, c0051Bz.a, c0051Bz.c("\r\n", true));
        c0051Bz.e = new HashMap();
        String str5 = c0051Bz.a;
        if (TextUtils.isEmpty(str5)) {
            gurl = AbstractC0613Xq.a;
        } else {
            GURL.a();
            gurl = (GURL) N.OO(10, str5);
        }
        c0051Bz.a = gurl.a;
        this.m.d(c0051Bz);
        if (!this.T) {
            this.T = true;
            final F6 f6 = new F6(this);
            C1323k00 c1323k00 = (C1323k00) this.n;
            c1323k00.getClass();
            TraceEvent i3 = TraceEvent.i("WebView.APICallback.WebViewClient.getVisitedHistory", null);
            try {
                AbstractC1009f8.a(13);
                WebChromeClient webChromeClient = c1323k00.k;
                if (webChromeClient != null) {
                    webChromeClient.getVisitedHistory(new ValueCallback() { // from class: WV.YZ
                        @Override // android.webkit.ValueCallback
                        public final void onReceiveValue(Object obj) {
                            F6.this.a((String[]) obj);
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

    public final void scrollContainerViewTo(int i, int i2) {
        S8 s8 = this.x;
        s8.b = i;
        s8.c = i2;
        H6 h6 = s8.a;
        int b = h6.b();
        int c = h6.c();
        int i3 = s8.d;
        int i4 = s8.e;
        boolean z = s8.h;
        ((AwContents) h6.a).t.e(i - b, i2 - c, b, c, i3, i4, z);
    }

    @Override // org.chromium.content_public.browser.SmartClipProvider
    public final void setSmartClipResultHandler(Handler handler) {
        if (p(1)) {
            return;
        }
        this.j.setSmartClipResultHandler(handler);
    }

    public final void t(String str, Map map) {
        if (p(1) || str == null) {
            return;
        }
        if (this.g < 19 && str.startsWith("javascript:")) {
            l(str.substring(11), null);
            return;
        }
        C0051Bz c0051Bz = new C0051Bz(1, str);
        if (map != null) {
            Optional g = AwBrowserContext.g(map);
            if (!g.isPresent()) {
                c0051Bz.e = new HashMap(map);
            } else {
                throw ((IllegalArgumentException) g.get());
            }
        }
        s(c0051Bz);
    }

    /* JADX WARN: Type inference failed for: r4v6, types: [WV.b8, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, WV.Ix] */
    public final void u() {
        Window c;
        this.k0 = false;
        this.i0.onAttachedToWindow();
        C0751b8 c0751b8 = null;
        this.i.a.c.a.put(this.z, null);
        View rootView = this.d.getRootView();
        R9 r9 = (R9) R9.e.get(rootView);
        if (r9 == null) {
            r9 = new R9(rootView);
        }
        this.t0 = r9;
        r9.b.add(this);
        X7 x7 = this.q0;
        if (x7 != null) {
            x7.b.requestApplyInsets();
        }
        ViewGroup viewGroup = this.d;
        WindowAndroid windowAndroid = this.i.a;
        WeakHashMap weakHashMap = C0751b8.g;
        if (C0686a8.b.b("CollectAndroidFrameTimelineMetrics") && (c = windowAndroid.c()) != null && viewGroup.isHardwareAccelerated()) {
            WeakHashMap weakHashMap2 = C0751b8.g;
            C0751b8 c0751b82 = (C0751b8) weakHashMap2.get(c);
            C0751b8 c0751b83 = c0751b82;
            if (c0751b82 == null) {
                ?? obj = new Object();
                C0988eq c0988eq = new C0988eq();
                WindowOnFrameMetricsAvailableListenerC0923dq windowOnFrameMetricsAvailableListenerC0923dq = new WindowOnFrameMetricsAvailableListenerC0923dq(c0988eq);
                C0179Gx c0179Gx = new C0179Gx(c0988eq);
                C0257Jx c0257Jx = new C0257Jx(windowOnFrameMetricsAvailableListenerC0923dq, c0179Gx);
                obj.b = c0257Jx;
                ?? obj2 = new Object();
                if (!C0231Ix.c) {
                    obj2.b = null;
                    obj2.a = null;
                } else {
                    obj2.b = c0179Gx;
                    obj2.a = c0257Jx;
                }
                obj.c = obj2;
                obj.a = false;
                obj.d = new WeakReference(c);
                windowOnFrameMetricsAvailableListenerC0923dq.b.set(true);
                c.addOnFrameMetricsAvailableListener(windowOnFrameMetricsAvailableListenerC0923dq, AbstractC0153Fx.a);
                obj.a = true;
                weakHashMap2.put(c, obj);
                c0751b83 = obj;
            }
            c0751b8 = c0751b83;
            c0751b8.e++;
        }
        this.u0 = c0751b8;
        ViewGroup.LayoutParams layoutParams = this.d.getRootView().getLayoutParams();
        if (layoutParams instanceof WindowManager.LayoutParams) {
            int i = ((WindowManager.LayoutParams) layoutParams).type;
            if (i != 1000 && i != 1003) {
                AbstractC1663pK.h(0, 3, "Android.WebView.UsedInPopupWindow");
                return;
            } else {
                AbstractC1663pK.h(1, 3, "Android.WebView.UsedInPopupWindow");
                return;
            }
        }
        AbstractC1663pK.h(2, 3, "Android.WebView.UsedInPopupWindow");
    }

    public final void updateHitTestData(int i, String str, String str2, String str3, String str4) {
        W6 w6 = this.X;
        w6.a = i;
        w6.b = str;
        w6.c = str2;
        w6.d = str3;
        w6.e = str4;
    }

    public final void updateScrollState(int i, int i2, float f, float f2, float f3, float f4, float f5) {
        this.f0 = f;
        this.g0 = f2;
        S8 s8 = this.x;
        s8.d = i;
        s8.e = i2;
        float f6 = this.c0;
        if (f6 == f3 && this.d0 == f4 && this.e0 == f5) {
            return;
        }
        this.d0 = f4;
        this.e0 = f5;
        if (f6 != f3) {
            this.c0 = f3;
            float f7 = this.i.a.c.f;
            float f8 = f6 * f7;
            float f9 = f3 * f7;
            HandlerC1777r7 handlerC1777r7 = this.n.a.d;
            handlerC1777r7.sendMessage(handlerC1777r7.obtainMessage(7, Float.floatToIntBits(f8), Float.floatToIntBits(f9)));
        }
        this.w.b();
    }

    public final boolean useLegacyGeolocationPermissionAPI() {
        return true;
    }

    public final void v() {
        R6 r6 = this.j0.c;
        this.d.getVisibility();
        r6.c();
        r6.onWindowVisibilityChanged(this.d.getWindowVisibility());
        boolean isAttachedToWindow = this.d.isAttachedToWindow();
        if (isAttachedToWindow && !this.G) {
            r6.onAttachedToWindow();
        } else if (!isAttachedToWindow && this.G) {
            r6.onDetachedFromWindow();
        }
        ViewGroup viewGroup = this.d;
        if (!(viewGroup instanceof C1631oq)) {
            r6.onSizeChanged(viewGroup.getWidth(), this.d.getHeight(), 0, 0);
        }
        r6.onWindowFocusChanged(this.d.hasWindowFocus());
        r6.a(this.d.hasFocus());
        TY.a(this.d, "AwContents.onContainerViewChanged");
        AutofillProvider autofillProvider = this.m0;
        if (autofillProvider != null) {
            autofillProvider.b = this.d;
        }
        ViewGroup viewGroup2 = this.d;
        this.r0.b = viewGroup2;
        X7 x7 = this.q0;
        if (x7 != null) {
            x7.b = viewGroup2;
            viewGroup2.requestApplyInsets();
        }
    }

    public final void w() {
        Window c;
        R9 r9 = this.t0;
        C0751b8 c0751b8 = null;
        if (r9 != null) {
            ArrayList arrayList = r9.b;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                R9.e.remove(r9.a);
            }
            this.t0 = null;
        }
        this.i.a.c.a.remove(this.z);
        this.i0.onDetachedFromWindow();
        C0751b8 c0751b82 = this.u0;
        ViewGroup viewGroup = this.d;
        WindowAndroid windowAndroid = this.i.a;
        WeakHashMap weakHashMap = C0751b8.g;
        if (c0751b82 != null && (c = windowAndroid.c()) != null && viewGroup.isHardwareAccelerated()) {
            WeakHashMap weakHashMap2 = C0751b8.g;
            C0751b8 c0751b83 = (C0751b8) weakHashMap2.get(c);
            int i = c0751b83.e - 1;
            c0751b83.e = i;
            if (i < 1) {
                if (c0751b83.a && c == c0751b83.d.get()) {
                    c0751b83.b.a(c);
                    c0751b83.a = false;
                }
                weakHashMap2.remove(c);
            }
        } else {
            c0751b8 = c0751b82;
        }
        this.u0 = c0751b8;
    }

    public final void x(ViewStructure viewStructure) {
        FormData formData;
        short s;
        int i;
        int i2;
        E5 e5;
        AutofillProvider autofillProvider = this.m0;
        if (autofillProvider != null) {
            if (autofillProvider.d != null || autofillProvider.m != null) {
                Bundle extras = viewStructure.getExtras();
                if (extras != null) {
                    extras.putCharSequence("VIRTUAL_STRUCTURE_PROVIDER_NAME", "Android WebView");
                    extras.putCharSequence("VIRTUAL_STRUCTURE_PROVIDER_VERSION", "134.0.6998.135");
                    T5 t5 = autofillProvider.d;
                    if (t5 != null && (e5 = t5.c) != null) {
                        extras.putBinder("AUTOFILL_HINTS_SERVICE", e5.a);
                    }
                }
                T5 t52 = autofillProvider.d;
                int i3 = -1;
                if (t52 != null) {
                    S5 s5 = t52.b;
                    if (s5 != null) {
                        s = s5.a;
                    } else {
                        s = -1;
                    }
                    Q5 q5 = autofillProvider.f.a;
                    if (q5 != null) {
                        q5.a(1);
                    }
                    formData = t52.a;
                } else {
                    FormData formData2 = autofillProvider.m.a;
                    autofillProvider.n = true;
                    formData = formData2;
                    s = -1;
                }
                viewStructure.setWebDomain(formData.c);
                viewStructure.setHtmlInfo(viewStructure.newHtmlInfoBuilder("form").addAttribute("name", formData.b).build());
                List<FormFieldData> list = formData.d;
                int addChildCount = viewStructure.addChildCount(list.size());
                short s2 = 0;
                for (FormFieldData formFieldData : list) {
                    int i4 = addChildCount + 1;
                    ViewStructure newChild = viewStructure.newChild(addChildCount);
                    if (s == s2) {
                        newChild.setFocused(true);
                    }
                    short s3 = (short) (s2 + 1);
                    newChild.setAutofillId(viewStructure.getAutofillId(), s2 | (formData.a << 16));
                    formFieldData.w = newChild.getAutofillId();
                    String str = formFieldData.c;
                    if (str != null && !str.isEmpty()) {
                        newChild.setAutofillHints(str.split(" +"));
                    }
                    newChild.setHint(formFieldData.d);
                    RectF rectF = formFieldData.n;
                    newChild.setDimens((int) rectF.left, (int) rectF.top, 0, 0, (int) rectF.width(), (int) rectF.height());
                    if (formFieldData.q) {
                        i = 0;
                    } else {
                        i = 4;
                    }
                    newChild.setVisibility(i);
                    ViewStructure.HtmlInfo.Builder addAttribute = newChild.newHtmlInfoBuilder("input").addAttribute("name", formFieldData.b).addAttribute("type", formFieldData.e).addAttribute("label", formFieldData.a).addAttribute("ua-autofill-hints", formFieldData.k).addAttribute("id", formFieldData.f);
                    addAttribute.addAttribute("crowdsourcing-autofill-hints", formFieldData.t);
                    addAttribute.addAttribute("computed-autofill-hints", formFieldData.u);
                    String[] strArr = formFieldData.v;
                    if (strArr != null && strArr.length > 0) {
                        addAttribute.addAttribute("crowdsourcing-predictions-autofill-hints", String.join(",", strArr));
                    }
                    int i5 = formFieldData.i;
                    if (i5 != 0) {
                        if (i5 != 1) {
                            if (i5 != 2) {
                                if (i5 != 3) {
                                }
                            } else {
                                newChild.setAutofillType(3);
                                newChild.setAutofillOptions(formFieldData.h);
                                String str2 = formFieldData.p;
                                String[] strArr2 = formFieldData.g;
                                if (strArr2 != null && str2 != null) {
                                    i2 = 0;
                                    while (i2 < strArr2.length) {
                                        if (str2.equals(strArr2[i2])) {
                                            break;
                                        } else {
                                            i2++;
                                        }
                                    }
                                }
                                i2 = i3;
                                if (i2 != i3) {
                                    newChild.setAutofillValue(AutofillValue.forList(i2));
                                }
                            }
                        } else {
                            newChild.setAutofillType(2);
                            newChild.setAutofillValue(AutofillValue.forToggle(formFieldData.o));
                        }
                        newChild.setHtmlInfo(addAttribute.build());
                        s2 = s3;
                        addChildCount = i4;
                        i3 = -1;
                    }
                    newChild.setAutofillType(1);
                    newChild.setAutofillValue(AutofillValue.forText(formFieldData.p));
                    int i6 = formFieldData.j;
                    if (i6 != 0) {
                        addAttribute.addAttribute("maxlength", String.valueOf(i6));
                    }
                    if (i5 == 3) {
                        newChild.setAutofillOptions(formFieldData.l);
                    }
                    newChild.setHtmlInfo(addAttribute.build());
                    s2 = s3;
                    addChildCount = i4;
                    i3 = -1;
                }
                if (I5.i) {
                    I5.b("onProvideAutoFillVirtualStructure fields:" + viewStructure.getChildCount());
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [org.chromium.content.browser.accessibility.ViewStructureBuilder, java.lang.Object] */
    public final void y(ViewStructure viewStructure) {
        if (p(1)) {
            return;
        }
        if (!this.o.d) {
            viewStructure.setChildCount(0);
            return;
        }
        final WebContentsAccessibilityImpl b = InterfaceC0842cZ.b(this.j);
        C0971eZ c0971eZ = b.b;
        if (c0971eZ.a.F()) {
            viewStructure.setChildCount(0);
            return;
        }
        viewStructure.setChildCount(1);
        final ViewStructure asyncNewChild = viewStructure.asyncNewChild(0);
        asyncNewChild.setClassName("");
        asyncNewChild.setHint(b.e);
        WebContentsImpl webContentsImpl = c0971eZ.a;
        if (webContentsImpl != null && !webContentsImpl.z()) {
            asyncNewChild.getExtras().putCharSequence("url", webContentsImpl.s().b());
        }
        if (C0395Pg.b.b("AccessibilityUnifiedSnapshots")) {
            long JOOO = N.JOOO(2, b, webContentsImpl, new Object());
            b.g = JOOO;
            final int i = 0;
            N.VJOOOO(4, JOOO, asyncNewChild, c0971eZ.b, b.k, new Runnable() { // from class: WV.fZ
                @Override // java.lang.Runnable
                public final void run() {
                    ViewStructure viewStructure2 = asyncNewChild;
                    WebContentsAccessibilityImpl webContentsAccessibilityImpl = b;
                    switch (i) {
                        case 0:
                            InterfaceC1025fO interfaceC1025fO = WebContentsAccessibilityImpl.L;
                            webContentsAccessibilityImpl.u(viewStructure2);
                            return;
                        default:
                            InterfaceC1025fO interfaceC1025fO2 = WebContentsAccessibilityImpl.L;
                            webContentsAccessibilityImpl.u(viewStructure2);
                            return;
                    }
                }
            });
            return;
        }
        final int i2 = 1;
        Runnable runnable = new Runnable() { // from class: WV.fZ
            @Override // java.lang.Runnable
            public final void run() {
                ViewStructure viewStructure2 = asyncNewChild;
                WebContentsAccessibilityImpl webContentsAccessibilityImpl = b;
                switch (i2) {
                    case 0:
                        InterfaceC1025fO interfaceC1025fO = WebContentsAccessibilityImpl.L;
                        webContentsAccessibilityImpl.u(viewStructure2);
                        return;
                    default:
                        InterfaceC1025fO interfaceC1025fO2 = WebContentsAccessibilityImpl.L;
                        webContentsAccessibilityImpl.u(viewStructure2);
                        return;
                }
            }
        };
        webContentsImpl.u();
        WK wk = webContentsImpl.h;
        ?? obj = new Object();
        obj.a = wk;
        N.VJOOO(6, webContentsImpl.b, asyncNewChild, obj, runnable);
    }

    public final void z() {
        if (this.f9J) {
            return;
        }
        this.f9J = true;
        PostTask.c(7, this.K);
    }
}

package WV;

import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeProvider;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.ZoomButtonsController;
import org.chromium.android_webview.AwContents;
import org.chromium.android_webview.AwSettings;
import org.chromium.base.TraceEvent;
import org.chromium.base.task.PostTask;
import org.chromium.components.autofill.AutofillProvider;
import org.chromium.content.browser.accessibility.WebContentsAccessibilityImpl;
import org.chromium.content.browser.input.ImeAdapterImpl;
import org.chromium.content.browser.webcontents.WebContentsImpl;
import org.chromium.ui.base.Clipboard;
import org.chromium.ui.base.EventForwarder;
import org.chromium.ui.base.ViewAndroidDelegate;
import org.chromium.ui.base.WindowAndroid;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class R6 implements G9 {
    public M6 b;
    public boolean e;
    public final /* synthetic */ AwContents g;
    public int a = 0;
    public final Rect c = new Rect();
    public final Rect d = new Rect();
    public String f = "";

    public R6(AwContents awContents) {
        this.g = awContents;
    }

    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object, WV.FR] */
    @Override // WV.G9
    public final void a(boolean z) {
        String str = AwContents.C0;
        AwContents awContents = this.g;
        if (!awContents.p(0)) {
            awContents.a0 = z;
            EY ey = awContents.k;
            Boolean bool = ey.b;
            if (bool == null || bool.booleanValue() != z) {
                Boolean valueOf = Boolean.valueOf(z);
                ey.b = valueOf;
                boolean booleanValue = valueOf.booleanValue();
                Boolean bool2 = ey.c;
                WebContentsImpl webContentsImpl = ey.a;
                if (bool2 == null || bool2.booleanValue() != booleanValue) {
                    ey.c = valueOf;
                    if (webContentsImpl != null) {
                        Q00 c = Q00.c(webContentsImpl);
                        boolean booleanValue2 = ey.c.booleanValue();
                        C1403lG c1403lG = c.a;
                        C1339kG a = Q6.a(c1403lG, c1403lG);
                        while (a.hasNext()) {
                            ((P00) a.next()).r(booleanValue2);
                        }
                        boolean booleanValue3 = ey.c.booleanValue();
                        long j = webContentsImpl.b;
                        if (j != 0) {
                            J.N.VJZ(15, j, booleanValue3);
                        }
                    }
                }
                ?? r6 = webContentsImpl.g;
                if (r6 != 0) {
                    r6.a(z);
                }
            }
        }
    }

    @Override // WV.G9
    public final void b(int i, int i2) {
        AwContents awContents = this.g;
        C1793rN c1793rN = awContents.B;
        c1793rN.d = true;
        if (c1793rN.b) {
            c1793rN.b = false;
            c1793rN.a.removeMessages(1);
        }
        awContents.x.b(i, i2);
    }

    @Override // WV.G9
    public final void c() {
        boolean z;
        AwContents awContents = this.g;
        if (awContents.d.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (awContents.E == z) {
            return;
        }
        awContents.J(z);
    }

    @Override // WV.G9
    public final int computeHorizontalScrollOffset() {
        return this.g.x.a.b();
    }

    @Override // WV.G9
    public final int computeHorizontalScrollRange() {
        S8 s8 = this.g.x;
        return s8.f + s8.d;
    }

    @Override // WV.G9
    public final void computeScroll() {
        String str = AwContents.C0;
        AwContents awContents = this.g;
        if (awContents.p(0)) {
            return;
        }
        J.N.VJJ(0, awContents.b, AnimationUtils.currentAnimationTimeMillis());
    }

    @Override // WV.G9
    public final int computeVerticalScrollExtent() {
        return this.g.x.g;
    }

    @Override // WV.G9
    public final int computeVerticalScrollOffset() {
        return this.g.x.a.c();
    }

    @Override // WV.G9
    public final int computeVerticalScrollRange() {
        S8 s8 = this.g.x;
        return s8.g + s8.e;
    }

    @Override // WV.G9
    public final void d(int i) {
        this.a = i;
        g();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    @Override // WV.G9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchKeyEvent(android.view.KeyEvent r6) {
        /*
            r5 = this;
            java.lang.String r0 = org.chromium.android_webview.AwContents.C0
            org.chromium.android_webview.AwContents r5 = r5.g
            r0 = 0
            boolean r1 = r5.p(r0)
            if (r1 == 0) goto Lc
            goto L73
        Lc:
            int r1 = r6.getAction()
            r2 = 1
            if (r1 != 0) goto L1d
            int r1 = r6.getKeyCode()
            switch(r1) {
                case 19: goto L1b;
                case 20: goto L1b;
                case 21: goto L1b;
                case 22: goto L1b;
                case 23: goto L1b;
                default: goto L1a;
            }
        L1a:
            goto L1d
        L1b:
            r1 = r2
            goto L1e
        L1d:
            r1 = r0
        L1e:
            if (r1 == 0) goto L25
            org.chromium.android_webview.AwSettings r1 = r5.A
            r1.m(r2)
        L25:
            boolean r1 = org.chromium.device.gamepad.GamepadList.a(r6)
            if (r1 == 0) goto L2c
            return r2
        L2c:
            WV.g7 r1 = r5.n
            r2 = r1
            WV.jP r2 = (WV.AbstractC1284jP) r2
            android.webkit.WebViewClient r2 = r2.h
            android.webkit.WebViewClient r3 = WV.C1221iP.g
            if (r2 == r3) goto L65
            WV.k00 r1 = (WV.C1323k00) r1
            r1.getClass()
            r2 = 0
            java.lang.String r3 = "WebView.APICallback.WebViewClient.shouldOverrideKeyEvent"
            org.chromium.base.TraceEvent r2 = org.chromium.base.TraceEvent.i(r3, r2)
            r3 = 24
            WV.AbstractC1009f8.a(r3)     // Catch: java.lang.Throwable -> L5e
            android.webkit.WebViewClient r3 = r1.h     // Catch: java.lang.Throwable -> L5e
            android.webkit.WebView r1 = r1.e     // Catch: java.lang.Throwable -> L5e
            boolean r1 = r3.shouldOverrideKeyEvent(r1, r6)     // Catch: java.lang.Throwable -> L5e
            if (r2 == 0) goto L55
            r2.close()
        L55:
            if (r1 == 0) goto L65
            WV.Y6 r5 = r5.t
            boolean r5 = r5.b(r6)
            return r5
        L5e:
            r5 = move-exception
            if (r2 == 0) goto L64
            r2.close()     // Catch: java.lang.Throwable -> L64
        L64:
            throw r5
        L65:
            org.chromium.content_public.browser.WebContents r5 = r5.j
            org.chromium.ui.base.EventForwarder r5 = r5.I()
            long r1 = r5.c
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 != 0) goto L74
        L73:
            return r0
        L74:
            r0 = 8
            boolean r5 = J.N.ZJOO(r0, r1, r5, r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.R6.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    @Override // WV.G9
    public final void e() {
        boolean z;
        AwContents awContents = this.g;
        String str = AwContents.C0;
        if (!awContents.p(0) && !this.g.d.isInTouchMode()) {
            AwSettings awSettings = this.g.A;
            synchronized (awSettings.j) {
                z = awSettings.p0;
            }
            if (z) {
                J.N.VJ(4, this.g.b);
            }
        }
    }

    @Override // WV.G9
    public final void f(int i, int i2) {
        AwContents awContents = this.g;
        int scrollX = awContents.d.getScrollX();
        int scrollY = awContents.d.getScrollY();
        S8 s8 = awContents.x;
        s8.getClass();
        int min = Math.min(s8.d, Math.max(0, i));
        int min2 = Math.min(s8.e, Math.max(0, i2));
        H6 h6 = s8.a;
        try {
            ((AwContents) h6.a).t.h(min, min2);
        } catch (Throwable th) {
            AbstractC2163x9.a(new RunnableC1904t6(1, th));
        }
        s8.b(h6.b(), h6.c());
        C0760bH c0760bH = awContents.y;
        if (c0760bH != null) {
            awContents.d.getScrollX();
            awContents.d.getScrollY();
            int i3 = s8.d;
            int i4 = s8.e;
            if (c0760bH.h) {
                View view = c0760bH.a;
                if (scrollX == view.getScrollX() && scrollY == view.getScrollY()) {
                    if (i3 > 0) {
                        int i5 = c0760bH.f;
                        int i6 = scrollX + i5;
                        EdgeEffect edgeEffect = c0760bH.e;
                        EdgeEffect edgeEffect2 = c0760bH.d;
                        if (i6 < 0) {
                            edgeEffect2.onPull((-i5) / view.getWidth());
                            if (!edgeEffect.isFinished()) {
                                edgeEffect.onRelease();
                            }
                        } else if (i6 > i3) {
                            edgeEffect.onPull(i5 / view.getWidth());
                            if (!edgeEffect2.isFinished()) {
                                edgeEffect2.onRelease();
                            }
                        }
                        c0760bH.f = 0;
                    }
                    if (i4 > 0 || view.getOverScrollMode() == 0) {
                        int i7 = c0760bH.g;
                        int i8 = scrollY + i7;
                        EdgeEffect edgeEffect3 = c0760bH.c;
                        EdgeEffect edgeEffect4 = c0760bH.b;
                        if (i8 < 0) {
                            edgeEffect4.onPull((-i7) / view.getHeight());
                            if (!edgeEffect3.isFinished()) {
                                edgeEffect3.onRelease();
                            }
                        } else if (i8 > i4) {
                            edgeEffect3.onPull(i7 / view.getHeight());
                            if (!edgeEffect4.isFinished()) {
                                edgeEffect4.onRelease();
                            }
                        }
                        c0760bH.g = 0;
                    }
                }
            }
        }
    }

    public final void g() {
        boolean z;
        int i;
        AwContents awContents = this.g;
        AwSettings awSettings = awContents.A;
        if (awContents.G && awContents.d.isHardwareAccelerated() && ((i = this.a) == 0 || i == 2)) {
            z = true;
        } else {
            z = false;
        }
        synchronized (awSettings.j) {
            try {
                if (awSettings.R != z) {
                    awSettings.R = z;
                    awSettings.y0.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // WV.G9
    public final AccessibilityNodeProvider getAccessibilityNodeProvider() {
        WebContentsAccessibilityImpl b;
        String str = AwContents.C0;
        AwContents awContents = this.g;
        if (!awContents.p(0) && (b = InterfaceC0842cZ.b(awContents.j)) != null) {
            return b.k();
        }
        return null;
    }

    @Override // WV.G9
    public final void onAttachedToWindow() {
        String str = AwContents.C0;
        AwContents awContents = this.g;
        if (!awContents.p(0)) {
            if (awContents.G) {
                Log.w("cr_AwContents", "onAttachedToWindow called when already attached. Ignoring");
                return;
            }
            awContents.G = true;
            Q00 c = Q00.c(awContents.k.a);
            c.d = true;
            c.b();
            C1403lG c1403lG = c.a;
            C1339kG a = Q6.a(c1403lG, c1403lG);
            while (a.hasNext()) {
                ((P00) a.next()).onAttachedToWindow();
            }
            J.N.VIIJ(0, awContents.d.getWidth(), awContents.d.getHeight(), awContents.b);
            g();
            awContents.z();
            awContents.M();
            if (this.b == null) {
                M6 m6 = new M6(awContents);
                this.b = m6;
                awContents.f.registerComponentCallbacks(m6);
                if (C2245yR.b.b("CacheStylusSettings")) {
                    HR hr = HR.e;
                    hr.d.b(awContents.x0);
                }
            }
        }
    }

    @Override // WV.G9
    public final boolean onCheckIsTextEditor() {
        ImeAdapterImpl a;
        int i;
        String str = AwContents.C0;
        AwContents awContents = this.g;
        if (awContents.p(0) || (a = ImeAdapterImpl.a(awContents.j)) == null || (i = a.j) == 0 || i == 8 || i == 12 || i == 9 || i == 10 || i == 11 || i == 13) {
            return false;
        }
        return true;
    }

    @Override // WV.G9
    public final void onConfigurationChanged(Configuration configuration) {
        String str = AwContents.C0;
        AwContents awContents = this.g;
        if (!awContents.p(0)) {
            WebContentsImpl webContentsImpl = awContents.k.a;
            try {
                TraceEvent.a("ViewEventSink.onConfigurationChanged", null);
                C1403lG c1403lG = Q00.c(webContentsImpl).a;
                c1403lG.getClass();
                C1339kG c1339kG = new C1339kG(c1403lG);
                while (c1339kG.hasNext()) {
                    ((P00) c1339kG.next()).onConfigurationChanged(configuration);
                }
                ViewAndroidDelegate H = webContentsImpl.H();
                if (H != null) {
                    TY.a(H.b, "ViewEventSinkImpl.onConfigurationChanged");
                }
                TraceEvent.b("ViewEventSink.onConfigurationChanged");
                awContents.t.getClass();
            } catch (Throwable th) {
                TraceEvent.b("ViewEventSink.onConfigurationChanged");
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x0113, code lost:
    
        if ((r13 & 1024) != 0) goto L86;
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0136  */
    /* JADX WARN: Type inference failed for: r0v26, types: [WV.aV, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, WV.FR] */
    @Override // WV.G9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.inputmethod.InputConnection onCreateInputConnection(android.view.inputmethod.EditorInfo r21) {
        /*
            Method dump skipped, instructions count: 696
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.R6.onCreateInputConnection(android.view.inputmethod.EditorInfo):android.view.inputmethod.InputConnection");
    }

    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Object, WV.FR] */
    @Override // WV.G9
    public final void onDetachedFromWindow() {
        ViewAndroidDelegate H;
        WindowAndroid windowAndroid;
        String str = AwContents.C0;
        AwContents awContents = this.g;
        if (!awContents.p(0)) {
            if (!awContents.G) {
                Log.w("cr_AwContents", "onDetachedFromWindow called when already detached. Ignoring");
                return;
            }
            awContents.G = false;
            AutofillProvider autofillProvider = awContents.m0;
            if (autofillProvider != null) {
                autofillProvider.hideDatalistPopup();
            }
            J.N.VJ(9, awContents.b);
            WebContentsImpl webContentsImpl = awContents.k.a;
            Q00 c = Q00.c(webContentsImpl);
            WindowAndroid windowAndroid2 = c.b;
            if (windowAndroid2 != null) {
                windowAndroid2.c.a.remove(c);
            }
            if (c.d && (windowAndroid = c.b) != null) {
                windowAndroid.k.c(c.c);
            }
            c.d = false;
            C1403lG c1403lG = c.a;
            C1339kG a = Q6.a(c1403lG, c1403lG);
            while (a.hasNext()) {
                ((P00) a.next()).onDetachedFromWindow();
            }
            if (webContentsImpl.g != null && (H = webContentsImpl.H()) != null) {
                webContentsImpl.g.e(H.b.getContext());
            }
            g();
            awContents.z();
            awContents.F(null);
            M6 m6 = this.b;
            if (m6 != null) {
                awContents.f.unregisterComponentCallbacks(m6);
                this.b = null;
            }
            if (C2245yR.b.b("CacheStylusSettings")) {
                HR.e.d.c(awContents.x0);
            }
            C1793rN c1793rN = awContents.B;
            c1793rN.d = true;
            if (c1793rN.b) {
                c1793rN.b = false;
                c1793rN.a.removeMessages(1);
            }
            c1793rN.a.removeCallbacks(c1793rN.e);
            ZoomButtonsController a2 = awContents.w.a();
            if (a2 != null) {
                a2.setVisible(false);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006a A[LOOP:0: B:18:0x0068->B:19:0x006a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0102 A[Catch: UndeclaredThrowableException -> 0x0109, TRY_LEAVE, TryCatch #3 {UndeclaredThrowableException -> 0x0109, blocks: (B:63:0x00fc, B:65:0x0102), top: B:62:0x00fc }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0064  */
    @Override // WV.G9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onDragEvent(android.view.DragEvent r22) {
        /*
            Method dump skipped, instructions count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.R6.onDragEvent(android.view.DragEvent):boolean");
    }

    @Override // WV.G9
    public final void onDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        float f;
        String str = AwContents.C0;
        AwContents awContents = this.g;
        if (awContents.p(0)) {
            TraceEvent.e("EarlyOut_destroyed");
            canvas.drawColor(awContents.m());
            return;
        }
        if (!canvas.isHardwareAccelerated() && !canvas.getClipBounds(this.c)) {
            TraceEvent.e("EarlyOut_software_empty_clip");
            return;
        }
        if (canvas.isHardwareAccelerated() && awContents.e == null) {
            awContents.F(new Z7(awContents.u.a()));
        }
        if (Build.VERSION.SDK_INT >= 35 && C0686a8.b.b("WebViewFrameRateHints")) {
            long j = awContents.H;
            if (j > 0) {
                f = 1.0E9f / ((float) j);
            } else {
                f = Float.NaN;
            }
            awContents.d.setRequestedFrameRate(f);
            awContents.d.setFrameContentVelocity(J.N.FJ(0, awContents.b));
        }
        S8 s8 = awContents.x;
        H6 h6 = s8.a;
        s8.b(h6.b(), h6.c());
        int scrollX = awContents.d.getScrollX();
        int scrollY = awContents.d.getScrollY();
        ViewGroup viewGroup = awContents.d;
        Rect rect = AwContents.J0;
        if (!viewGroup.getGlobalVisibleRect(rect)) {
            rect.setEmpty();
        }
        boolean z3 = true;
        if (awContents.t0 != null) {
            if (awContents.G && awContents.E && awContents.F) {
                z2 = true;
            } else {
                z2 = false;
            }
            String str2 = (String) J.N.OJ(4, awContents.b);
            Rect rect2 = this.d;
            if (!rect.equals(rect2) || this.e != z2 || !this.f.equals(str2)) {
                rect2.set(rect);
                this.e = z2;
                this.f = str2;
                final R9 r9 = awContents.t0;
                r9.getClass();
                long uptimeMillis = SystemClock.uptimeMillis();
                if (!r9.d) {
                    r9.d = true;
                    long j2 = r9.c + 200;
                    if (uptimeMillis > j2) {
                        r9.c = uptimeMillis;
                    } else {
                        r9.c = j2;
                    }
                    PostTask.b(7, new Runnable() { // from class: WV.Q9
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Removed duplicated region for block: B:81:0x0183  */
                        /* JADX WARN: Removed duplicated region for block: B:84:0x0185  */
                        /* JADX WARN: Type inference failed for: r7v15, types: [WV.vK, java.lang.Object] */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void run() {
                            /*
                                Method dump skipped, instructions count: 512
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: WV.Q9.run():void");
                        }
                    }, r9.c - uptimeMillis);
                }
            }
        }
        long j3 = awContents.b;
        boolean isHardwareAccelerated = canvas.isHardwareAccelerated();
        int i = rect.left;
        int i2 = rect.top;
        int i3 = rect.right;
        int i4 = rect.bottom;
        boolean z4 = U6.a;
        boolean ZIIIIIIJOZZ = J.N.ZIIIIIIJOZZ(0, scrollX, scrollY, i, i2, i3, i4, j3, canvas, isHardwareAccelerated, z4);
        if (canvas.isHardwareAccelerated() && !z4 && J.N.ZJ(1, awContents.b)) {
            TraceEvent.e("DrawBackgroundColor");
            canvas.drawColor(awContents.m());
        }
        if (ZIIIIIIJOZZ && canvas.isHardwareAccelerated() && !z4) {
            Z7 z7 = awContents.e;
            z7.b.a(canvas, z7.c);
        } else {
            z3 = ZIIIIIIJOZZ;
        }
        if (z3) {
            canvas.translate(-(awContents.d.getScrollX() - scrollX), -(awContents.d.getScrollY() - scrollY));
        } else {
            TraceEvent.e("NativeDrawFailed");
            canvas.drawColor(awContents.m());
        }
        C0760bH c0760bH = awContents.y;
        if (c0760bH != null) {
            int i5 = s8.d;
            int i6 = s8.e;
            View view = c0760bH.a;
            int scrollX2 = view.getScrollX();
            int scrollY2 = view.getScrollY();
            int width = view.getWidth();
            int height = view.getHeight();
            EdgeEffect edgeEffect = c0760bH.b;
            if (!edgeEffect.isFinished()) {
                int save = canvas.save();
                canvas.translate(scrollX2, Math.min(0, scrollY2));
                edgeEffect.setSize(width, height);
                z = edgeEffect.draw(canvas);
                canvas.restoreToCount(save);
            } else {
                z = false;
            }
            EdgeEffect edgeEffect2 = c0760bH.c;
            if (!edgeEffect2.isFinished()) {
                int save2 = canvas.save();
                canvas.translate((-width) + scrollX2, Math.max(i6, scrollY2) + height);
                canvas.rotate(180.0f, width, 0.0f);
                edgeEffect2.setSize(width, height);
                z |= edgeEffect2.draw(canvas);
                canvas.restoreToCount(save2);
            }
            EdgeEffect edgeEffect3 = c0760bH.d;
            if (!edgeEffect3.isFinished()) {
                int save3 = canvas.save();
                canvas.rotate(270.0f);
                canvas.translate((-height) - scrollY2, Math.min(0, scrollX2));
                edgeEffect3.setSize(height, width);
                z |= edgeEffect3.draw(canvas);
                canvas.restoreToCount(save3);
            }
            EdgeEffect edgeEffect4 = c0760bH.e;
            if (!edgeEffect4.isFinished()) {
                int save4 = canvas.save();
                canvas.rotate(90.0f);
                canvas.translate(scrollY2, -(Math.max(scrollX2, i5) + width));
                edgeEffect4.setSize(height, width);
                z |= edgeEffect4.draw(canvas);
                canvas.restoreToCount(save4);
            }
            if (z) {
                awContents.d.postInvalidateOnAnimation();
            }
        }
        if (C0109Ef.d.c("highlight-all-webviews")) {
            canvas.drawColor(Color.argb(80, 252, 252, 109));
        }
    }

    @Override // WV.G9
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked;
        String str = AwContents.C0;
        AwContents awContents = this.g;
        boolean z2 = false;
        if (!awContents.p(0)) {
            EventForwarder I = awContents.j.I();
            if (I.c != 0) {
                if ((motionEvent.getSource() & 2) != 0 && motionEvent.getToolType(0) == 3) {
                    z = true;
                } else {
                    z = false;
                }
                if (I.b && EventForwarder.a(motionEvent)) {
                    z2 = true;
                }
                if ((z || z2) && ((actionMasked = motionEvent.getActionMasked()) == 11 || actionMasked == 12)) {
                    I.d = motionEvent.getButtonState();
                }
                motionEvent.getActionMasked();
                return J.N.ZJJJOO(0, I.c, AbstractC0821cE.a(motionEvent), motionEvent.getDownTime(), I, motionEvent);
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object, WV.FR] */
    @Override // WV.G9
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        String str;
        EventForwarder eventForwarder;
        WebContentsImpl webContentsImpl;
        ?? r5;
        String str2 = AwContents.C0;
        AwContents awContents = this.g;
        if (awContents.p(0)) {
            return false;
        }
        EventForwarder I = awContents.j.I();
        I.getClass();
        TraceEvent.a("onHoverEvent", null);
        C1422lZ c1422lZ = I.f;
        if (c1422lZ != null && (r5 = (webContentsImpl = c1422lZ.a).g) != 0) {
            r5.l(motionEvent, webContentsImpl.H().b);
        }
        try {
            if (motionEvent.getActionMasked() == 9) {
                if (I.d == 1) {
                    long j = I.c;
                    try {
                        str = "onHoverEvent";
                    } catch (Throwable th) {
                        th = th;
                        str = "onHoverEvent";
                        TraceEvent.b(str);
                        throw th;
                    }
                    try {
                        J.N.VFFFFFIIIIIIJJO(1, motionEvent.getX(), motionEvent.getY(), motionEvent.getPressure(0), motionEvent.getOrientation(0), motionEvent.getAxisValue(25, 0), 12, motionEvent.getPointerId(0), 1, motionEvent.getButtonState(), motionEvent.getMetaState(), motionEvent.getToolType(0), j, AbstractC0821cE.a(motionEvent), I);
                        eventForwarder = I;
                    } catch (Throwable th2) {
                        th = th2;
                        TraceEvent.b(str);
                        throw th;
                    }
                } else {
                    eventForwarder = I;
                    str = "onHoverEvent";
                }
                eventForwarder.d = 0;
            } else {
                eventForwarder = I;
                str = "onHoverEvent";
            }
            boolean b = eventForwarder.b(motionEvent);
            TraceEvent.b(str);
            return b;
        } catch (Throwable th3) {
            th = th3;
            str = "onHoverEvent";
        }
    }

    @Override // WV.G9
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        String str = AwContents.C0;
        AwContents awContents = this.g;
        if (awContents.p(0)) {
            return false;
        }
        EventForwarder I = awContents.j.I();
        long j = I.c;
        if (j == 0) {
            return false;
        }
        return J.N.ZIJOO(1, i, j, I, keyEvent);
    }

    @Override // WV.G9
    public final void onMeasure(int i, int i2) {
        boolean z;
        boolean z2;
        C1139h8 c1139h8 = this.g.v;
        c1139h8.getClass();
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i);
        float f = c1139h8.c;
        float f2 = c1139h8.e;
        double d = c1139h8.h;
        int i3 = (int) (f * f2 * d);
        int i4 = (int) (c1139h8.d * f2 * d);
        boolean z3 = false;
        if (mode2 != 0) {
            z = true;
        } else {
            z = false;
        }
        c1139h8.a = z;
        if (mode == 1073741824) {
            z2 = true;
        } else {
            z2 = false;
        }
        c1139h8.b = z2;
        if (mode == Integer.MIN_VALUE && i3 > size) {
            z3 = true;
        }
        c1139h8.i = z3;
        c1139h8.j = size;
        if (!z2 && !z3) {
            size = i3;
        }
        if (!z) {
            size2 = i4;
        }
        if (size < i3) {
            size |= 16777216;
        }
        if (size2 < i4) {
            size2 |= 16777216;
        }
        ((AwContents) c1139h8.k.a).t.c(size2, size);
    }

    @Override // WV.G9
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        String str = AwContents.C0;
        AwContents awContents = this.g;
        if (awContents.p(0)) {
            return;
        }
        S8 s8 = awContents.x;
        s8.f = i;
        s8.g = i2;
        awContents.v.b();
        J.N.VIIIIJ(0, i, i2, i3, i4, awContents.b);
    }

    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Object, WV.FR] */
    @Override // WV.G9
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        boolean z;
        boolean c;
        WebContentsImpl webContentsImpl;
        ?? r8;
        int i2 = 0;
        boolean z2 = false;
        while (true) {
            i = 4;
            if (i2 >= motionEvent.getPointerCount()) {
                break;
            }
            AbstractC1663pK.j(motionEvent.getToolType(i2), "Input.ToolType.Android");
            if (motionEvent.getToolType(i2) < 0 || motionEvent.getToolType(i2) > 4) {
                z2 = true;
            }
            i2++;
        }
        if (!z2) {
            String str = AwContents.C0;
            AwContents awContents = this.g;
            if (!awContents.p(0)) {
                if (motionEvent.getActionMasked() == 0) {
                    awContents.A.m(false);
                }
                J.N.VJ(10, awContents.b);
                S8 s8 = awContents.x;
                s8.h = true;
                EventForwarder I = awContents.j.I();
                I.getClass();
                if (motionEvent.getAction() == 0) {
                    I.e = motionEvent.getToolType(0);
                    if (motionEvent.isFromSource(8194) && motionEvent.getToolType(0) == 1) {
                        i = 2;
                    } else if (motionEvent.isFromSource(8194) && motionEvent.getToolType(0) == 3) {
                        i = 3;
                    } else if (!motionEvent.isFromSource(16386)) {
                        if (motionEvent.isFromSource(4098)) {
                            i = 1;
                        } else {
                            i = 0;
                        }
                    }
                    AbstractC1663pK.h(i, 5, "Android.Event.ActionDown");
                }
                C1422lZ c1422lZ = I.f;
                W6 w6 = null;
                if (c1422lZ != null && (r8 = (webContentsImpl = c1422lZ.a).g) != 0 && r8.h(motionEvent, webContentsImpl.H().b)) {
                    z = true;
                } else {
                    if (I.b && EventForwarder.a(motionEvent)) {
                        TraceEvent.a("sendMouseEvent", null);
                        try {
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked == 11 || actionMasked == 12) {
                                I.d = motionEvent.getButtonState();
                            }
                            z = I.b(motionEvent);
                        } finally {
                        }
                    } else if (motionEvent.getToolType(0) == 3 && (motionEvent.getButtonState() != 0 || (motionEvent.getActionMasked() != 0 && motionEvent.getActionMasked() != 2 && motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3))) {
                        TraceEvent.a("sendMouseEvent", null);
                        try {
                            int actionMasked2 = motionEvent.getActionMasked();
                            if (actionMasked2 == 11 || actionMasked2 == 12) {
                                I.d = motionEvent.getButtonState();
                            }
                            z = I.b(motionEvent);
                        } finally {
                        }
                    } else {
                        z = false;
                    }
                }
                if (z) {
                    c = true;
                } else {
                    c = I.c(motionEvent, false);
                }
                s8.h = false;
                if (s8.i) {
                    s8.i = false;
                    s8.b(s8.j, s8.k);
                }
                if (motionEvent.getActionMasked() == 0 && motionEvent.getPointerCount() == 1 && motionEvent.getToolType(0) == 2) {
                    if (!awContents.p(1)) {
                        J.N.VJ(14, awContents.b);
                        w6 = awContents.X;
                    }
                    if (w6.a == 9) {
                        awContents.d.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                }
                if (awContents.y != null) {
                    if (motionEvent.getActionMasked() == 0) {
                        awContents.y.h = true;
                        return c;
                    }
                    if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                        C0760bH c0760bH = awContents.y;
                        c0760bH.h = false;
                        c0760bH.b.onRelease();
                        c0760bH.c.onRelease();
                        c0760bH.d.onRelease();
                        c0760bH.e.onRelease();
                    }
                }
                return c;
            }
        }
        return false;
    }

    @Override // WV.G9
    public final void onWindowFocusChanged(boolean z) {
        String str = AwContents.C0;
        AwContents awContents = this.g;
        if (awContents.p(0)) {
            return;
        }
        awContents.b0 = z;
        C1403lG c1403lG = Q00.c(awContents.k.a).a;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            ((P00) a.next()).onWindowFocusChanged(z);
        }
        DR dr = awContents.x0;
        dr.h = z;
        dr.c();
        Clipboard.getInstance().b(z);
    }

    @Override // WV.G9
    public final void onWindowVisibilityChanged(int i) {
        boolean z;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        AwContents awContents = this.g;
        if (awContents.F == z) {
            return;
        }
        awContents.K(z);
    }
}

package org.chromium.content.browser.androidoverlay;

import J.N;
import WV.AbstractC0721ah;
import WV.C0113Ej;
import WV.C1381kw;
import WV.C1403lG;
import WV.InterfaceC0148Fs;
import WV.InterfaceC1637ow;
import WV.JW;
import WV.O1;
import WV.PC;
import WV.RunnableC0139Fj;
import WV.U1;
import WV.X1;
import WV.Y1;
import android.R;
import android.app.Dialog;
import android.content.Context;
import android.os.IBinder;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import org.chromium.content.browser.androidoverlay.DialogOverlayImpl;
import org.chromium.content.browser.webcontents.WebContentsImpl;
import org.chromium.gfx.mojom.Rect;
import org.chromium.mojo.system.MojoException;
import org.chromium.ui.base.WindowAndroid;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class DialogOverlayImpl implements ViewTreeObserver.OnPreDrawListener, InterfaceC1637ow {
    public U1 a;
    public final Y1 b;
    public C0113Ej c;
    public long d;
    public int e;
    public boolean f;
    public Rect g;
    public ViewTreeObserver h;
    public final X1 i;
    public final RunnableC0139Fj j = new Runnable() { // from class: WV.Fj
        @Override // java.lang.Runnable
        public final void run() {
            DialogOverlayImpl dialogOverlayImpl = DialogOverlayImpl.this;
            if (dialogOverlayImpl.c == null) {
                return;
            }
            dialogOverlayImpl.c();
            dialogOverlayImpl.b();
        }
    };
    public WebContentsImpl k;

    /* JADX WARN: Type inference failed for: r0v0, types: [WV.Fj] */
    public DialogOverlayImpl(U1 u1, X1 x1, Y1 y1) {
        this.a = u1;
        this.b = y1;
        Rect rect = x1.c;
        Rect rect2 = new Rect();
        rect2.b = rect.b;
        rect2.c = rect.c;
        rect2.d = rect.d;
        rect2.e = rect.e;
        this.g = rect2;
        this.i = x1;
        JW jw = x1.b;
        long JJJOZ = N.JJJOZ(0, jw.b, jw.c, this, x1.e);
        this.d = JJJOZ;
        if (JJJOZ == 0) {
            c();
            b();
        } else {
            N.VJOO(20, JJJOZ, this, x1.c);
            N.VJO(91, this.d, this);
        }
    }

    public static void receiveCompositorOffset(Rect rect, int i, int i2) {
        rect.b += i;
        rect.c += i2;
    }

    @Override // WV.InterfaceC1876sg
    public final void a(MojoException mojoException) {
        close();
    }

    public final void b() {
        int i = this.e;
        if (i != 0) {
            N.VI(6, i);
            this.e = 0;
        }
        long j = this.d;
        if (j != 0) {
            N.VJO(92, j, this);
            this.d = 0L;
        }
        this.c = null;
        U1 u1 = this.a;
        if (u1 != null) {
            u1.close();
        }
        this.a = null;
        WebContentsImpl webContentsImpl = this.k;
        if (webContentsImpl != null) {
            webContentsImpl.m.c(this.j);
            this.k = null;
        }
    }

    public final void c() {
        U1 u1 = this.a;
        if (u1 == null) {
            return;
        }
        this.a = null;
        if (this.e == 0) {
            u1.c();
        } else {
            N.VJ(53, ((InterfaceC0148Fs) u1.a.b).E().p());
        }
    }

    @Override // WV.InterfaceC1637ow, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f) {
            return;
        }
        this.f = true;
        C0113Ej c0113Ej = this.c;
        if (c0113Ej != null) {
            c0113Ej.b();
            c0113Ej.c.token = null;
            c0113Ej.a = null;
            b();
        }
        this.b.run();
    }

    public final void e(Rect rect) {
        Rect rect2 = new Rect();
        rect2.b = rect.b;
        rect2.c = rect.c;
        rect2.d = rect.d;
        rect2.e = rect.e;
        this.g = rect2;
        if (this.c != null) {
            N.VJOO(20, this.d, this, rect);
            C0113Ej c0113Ej = this.c;
            if (c0113Ej.b != null && c0113Ej.c.token != null && c0113Ej.a(rect)) {
                c0113Ej.b.getWindow().setAttributes(c0113Ej.c);
            }
        }
    }

    public final void observeContainerView(View view) {
        ViewTreeObserver viewTreeObserver = this.h;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            this.h.removeOnPreDrawListener(this);
        }
        this.h = null;
        if (view != null) {
            ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
            this.h = viewTreeObserver2;
            viewTreeObserver2.addOnPreDrawListener(this);
        }
    }

    public final void onDismissed() {
        c();
        C0113Ej c0113Ej = this.c;
        if (c0113Ej != null) {
            c0113Ej.c(null);
        }
        b();
    }

    public final void onPowerEfficientState(boolean z) {
        U1 u1;
        if (this.c == null || (u1 = this.a) == null) {
            return;
        }
        O1 o1 = new O1();
        o1.b = z;
        C1381kw c1381kw = u1.a;
        c1381kw.b.R(o1.c(c1381kw.a, new PC(3)));
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        e(this.g);
        return true;
    }

    public final void onWebContents(WebContentsImpl webContentsImpl) {
        this.k = webContentsImpl;
        RunnableC0139Fj runnableC0139Fj = this.j;
        if (webContentsImpl.m == null) {
            webContentsImpl.m = new C1403lG();
        }
        webContentsImpl.m.b(runnableC0139Fj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [WV.Ej, java.lang.Object] */
    public final void onWindowAndroid(WindowAndroid windowAndroid) {
        Window c;
        View peekDecorView;
        View peekDecorView2;
        IBinder iBinder = null;
        if (this.c == null) {
            if (windowAndroid != null) {
                Context context = (Context) windowAndroid.d.get();
                if (AbstractC0721ah.a(context) != null) {
                    ?? obj = new Object();
                    this.c = obj;
                    obj.a = this;
                    Dialog dialog = new Dialog(context, R.style.Theme.NoDisplay);
                    obj.b = dialog;
                    dialog.requestWindowFeature(1);
                    obj.b.setCancelable(false);
                    X1 x1 = this.i;
                    boolean z = x1.d;
                    WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                    layoutParams.gravity = 51;
                    layoutParams.type = 1001;
                    layoutParams.flags = 568;
                    if (z) {
                        layoutParams.flags = 8760;
                    }
                    try {
                        layoutParams.getClass().getField("privateFlags").set(layoutParams, Integer.valueOf(((Integer) layoutParams.getClass().getField("privateFlags").get(layoutParams)).intValue() | 64));
                    } catch (ExceptionInInitializerError | IllegalAccessException | IllegalArgumentException | NoSuchFieldException | NullPointerException | SecurityException unused) {
                    }
                    obj.c = layoutParams;
                    obj.a(x1.c);
                    C0113Ej c0113Ej = this.c;
                    Window c2 = windowAndroid.c();
                    if (c2 != null && (peekDecorView2 = c2.peekDecorView()) != null) {
                        iBinder = peekDecorView2.getWindowToken();
                    }
                    c0113Ej.c(iBinder);
                    return;
                }
                return;
            }
            return;
        }
        if (windowAndroid != null && (c = windowAndroid.c()) != null && (peekDecorView = c.peekDecorView()) != null) {
            iBinder = peekDecorView.getWindowToken();
        }
        this.c.c(iBinder);
    }
}

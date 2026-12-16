package org.chromium.content.browser;

import J.N;
import WV.AbstractC2335zr;
import WV.C0395Pg;
import WV.C1339kG;
import WV.C1403lG;
import WV.C1550nZ;
import WV.C1867sX;
import WV.C2300zI;
import WV.DY;
import WV.H6;
import WV.InterfaceC1803rX;
import WV.P00;
import WV.Q00;
import WV.WK;
import android.view.ViewGroup;
import java.util.Collections;
import java.util.HashMap;
import org.chromium.base.TraceEvent;
import org.chromium.content.browser.input.ImeAdapterImpl;
import org.chromium.content.browser.selection.SelectionPopupControllerImpl;
import org.chromium.content.browser.webcontents.WebContentsImpl;
import org.chromium.content_public.browser.WebContents;
import org.chromium.ui.base.ViewAndroidDelegate;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class GestureListenerManagerImpl implements P00, InterfaceC1803rX {
    public final WebContentsImpl a;
    public final C1403lG b;
    public final C1339kG c;
    public final HashMap d;
    public SelectionPopupControllerImpl e;
    public final ViewAndroidDelegate f;
    public DY g;
    public final boolean h;
    public final boolean i;
    public long j;
    public boolean k;
    public boolean l;
    public Integer m;

    public GestureListenerManagerImpl(WebContents webContents) {
        WebContentsImpl webContentsImpl = (WebContentsImpl) webContents;
        this.a = webContentsImpl;
        C1403lG c1403lG = new C1403lG();
        this.b = c1403lG;
        this.c = new C1339kG(c1403lG);
        this.d = new HashMap();
        ViewAndroidDelegate H = webContentsImpl.H();
        this.f = H;
        H.e.b(this);
        Q00.c(webContentsImpl).a(this);
        this.j = N.JOO(6, this, webContentsImpl);
        this.h = C0395Pg.b.b("HidePastePopupOnGSB");
        this.i = !r3.b("ContinueGestureOnLosingFocus");
    }

    public static GestureListenerManagerImpl c(WebContents webContents) {
        C1550nZ a;
        C1867sX c1867sX;
        WebContentsImpl webContentsImpl = (WebContentsImpl) webContents;
        InterfaceC1803rX interfaceC1803rX = null;
        if (webContentsImpl.k) {
            H6 h6 = webContentsImpl.i;
            if (h6 == null || (a = h6.a()) == null) {
                c1867sX = null;
            } else {
                c1867sX = a.a;
            }
            if (c1867sX != null) {
                InterfaceC1803rX b = c1867sX.b(GestureListenerManagerImpl.class);
                if (b == null) {
                    GestureListenerManagerImpl gestureListenerManagerImpl = new GestureListenerManagerImpl(webContentsImpl);
                    c1867sX.a();
                    c1867sX.a.put(GestureListenerManagerImpl.class, gestureListenerManagerImpl);
                    b = c1867sX.b(GestureListenerManagerImpl.class);
                }
                interfaceC1803rX = (InterfaceC1803rX) GestureListenerManagerImpl.class.cast(b);
            }
        }
        return (GestureListenerManagerImpl) interfaceC1803rX;
    }

    public final void a(AbstractC2335zr abstractC2335zr, int i) {
        boolean b = this.b.b(abstractC2335zr);
        if (this.j != 0 && b) {
            this.d.put(abstractC2335zr, Integer.valueOf(i));
            if (!i()) {
                m();
                k();
                abstractC2335zr.g();
            }
        }
    }

    public final void b() {
        if (this.e == null) {
            int i = SelectionPopupControllerImpl.O;
            this.e = (SelectionPopupControllerImpl) this.a.A(SelectionPopupControllerImpl.class, null);
        }
        SelectionPopupControllerImpl selectionPopupControllerImpl = this.e;
        if (selectionPopupControllerImpl != null && selectionPopupControllerImpl.w()) {
            this.e.h();
        }
    }

    public final void e(float f, float f2, float f3) {
        TraceEvent.a("GestureListenerManagerImpl:onRootScrollOffsetChanged", null);
        DY dy = this.g;
        WebContentsImpl webContentsImpl = this.a;
        WK wk = webContentsImpl.h;
        dy.onScrollChanged((int) wk.a(f2), (int) wk.a(f3), (int) wk.a(wk.a), (int) wk.a(wk.b));
        WK wk2 = webContentsImpl.h;
        wk2.g = f;
        wk2.a = f2;
        wk2.b = f3;
        m();
        k();
        C1339kG c1339kG = this.c;
        c1339kG.b();
        while (c1339kG.hasNext()) {
            ((AbstractC2335zr) c1339kG.next()).g();
        }
        TraceEvent.b("GestureListenerManagerImpl:onRootScrollOffsetChanged");
    }

    public final boolean filterTapOrPressEvent(int i, int i2, int i3) {
        if (i == 5 && this.f.b.performLongClick()) {
            return true;
        }
        return false;
    }

    public final void g(boolean z) {
        this.k = z;
        if (this.e == null) {
            this.e = SelectionPopupControllerImpl.k(this.a);
        }
        this.e.u(this.k);
    }

    public final void h() {
        g(false);
        C1339kG c1339kG = this.c;
        c1339kG.b();
        while (c1339kG.hasNext()) {
            AbstractC2335zr abstractC2335zr = (AbstractC2335zr) c1339kG.next();
            m();
            k();
            abstractC2335zr.f();
        }
    }

    public final boolean i() {
        int intValue;
        boolean z;
        HashMap hashMap = this.d;
        if (hashMap.isEmpty()) {
            intValue = 0;
        } else {
            intValue = ((Integer) Collections.max(hashMap.values())).intValue();
        }
        Integer num = this.m;
        if (num != null && num.equals(Integer.valueOf(intValue))) {
            z = false;
        } else {
            z = true;
        }
        Integer valueOf = Integer.valueOf(intValue);
        this.m = valueOf;
        if (!z) {
            return false;
        }
        N.VIJ(15, valueOf.intValue(), this.j);
        return true;
    }

    public final boolean isScrollInProgress() {
        return this.k;
    }

    public final int k() {
        WK wk = this.a.h;
        return (int) Math.ceil(wk.a(wk.f));
    }

    public final int m() {
        WK wk = this.a.h;
        return (int) Math.floor(wk.a(wk.b));
    }

    public final void onEventAck(int i, boolean z) {
        C1339kG c1339kG = this.c;
        if (i != 16) {
            if (i != 17) {
                if (i != 19) {
                    if (i != 22) {
                        if (i != 25) {
                            if (i != 30) {
                                switch (i) {
                                    case 12:
                                        h();
                                        return;
                                    case 13:
                                        if (z) {
                                            if (!this.h) {
                                                b();
                                            }
                                            c1339kG.b();
                                            while (c1339kG.hasNext()) {
                                                ((AbstractC2335zr) c1339kG.next()).i();
                                            }
                                            return;
                                        }
                                        return;
                                    case 14:
                                        h();
                                        return;
                                    default:
                                        return;
                                }
                            }
                            c1339kG.b();
                            while (c1339kG.hasNext()) {
                                ((AbstractC2335zr) c1339kG.next()).getClass();
                            }
                            return;
                        }
                        if (z) {
                            this.f.b.performHapticFeedback(0);
                            return;
                        }
                        return;
                    }
                    b();
                    c1339kG.b();
                    while (c1339kG.hasNext()) {
                        ((AbstractC2335zr) c1339kG.next()).getClass();
                    }
                    return;
                }
                c1339kG.b();
                while (c1339kG.hasNext()) {
                    ((AbstractC2335zr) c1339kG.next()).getClass();
                }
                return;
            }
            c1339kG.b();
            while (c1339kG.hasNext()) {
                ((AbstractC2335zr) c1339kG.next()).c();
            }
            return;
        }
        c1339kG.b();
        while (c1339kG.hasNext()) {
            ((AbstractC2335zr) c1339kG.next()).d();
        }
    }

    public final void onFlingEnd() {
        this.l = false;
        C1339kG c1339kG = this.c;
        c1339kG.b();
        while (c1339kG.hasNext()) {
            AbstractC2335zr abstractC2335zr = (AbstractC2335zr) c1339kG.next();
            m();
            k();
            abstractC2335zr.getClass();
        }
    }

    public final void onFlingStart(boolean z) {
        this.l = true;
        C1339kG c1339kG = this.c;
        c1339kG.b();
        while (c1339kG.hasNext()) {
            AbstractC2335zr abstractC2335zr = (AbstractC2335zr) c1339kG.next();
            m();
            k();
            abstractC2335zr.b();
        }
    }

    public final void onNativeDestroyed() {
        C1339kG c1339kG = this.c;
        c1339kG.b();
        while (c1339kG.hasNext()) {
            ((AbstractC2335zr) c1339kG.next()).a();
        }
        this.b.clear();
        this.d.clear();
        this.f.e.c(this);
        this.j = 0L;
    }

    public final void onRootScrollOffsetChanged(float f, float f2) {
        e(this.a.h.g, f, f2);
    }

    public final void onScrollBegin(boolean z) {
        g(true);
        if (this.h) {
            b();
        }
        C1339kG c1339kG = this.c;
        c1339kG.b();
        while (c1339kG.hasNext()) {
            AbstractC2335zr abstractC2335zr = (AbstractC2335zr) c1339kG.next();
            m();
            k();
            abstractC2335zr.h();
        }
    }

    @Override // WV.P00
    public final void onWindowFocusChanged(boolean z) {
        if (this.i && !z) {
            long j = this.j;
            if (j != 0) {
                N.VJO(77, j, this);
            }
        }
        C1339kG c1339kG = this.c;
        c1339kG.b();
        while (c1339kG.hasNext()) {
            ((AbstractC2335zr) c1339kG.next()).j(z);
        }
    }

    public final void resetPopupsAndInput(boolean z) {
        ImeAdapterImpl a;
        C1550nZ a2;
        C1867sX c1867sX;
        WebContentsImpl webContentsImpl = this.a;
        if (webContentsImpl != null) {
            int i = SelectionPopupControllerImpl.O;
            InterfaceC1803rX interfaceC1803rX = null;
            SelectionPopupControllerImpl selectionPopupControllerImpl = (SelectionPopupControllerImpl) webContentsImpl.A(SelectionPopupControllerImpl.class, null);
            if (selectionPopupControllerImpl != null) {
                selectionPopupControllerImpl.x = true;
                selectionPopupControllerImpl.i();
            }
            if (webContentsImpl.k) {
                H6 h6 = webContentsImpl.i;
                if (h6 == null || (a2 = h6.a()) == null) {
                    c1867sX = null;
                } else {
                    c1867sX = a2.a;
                }
                if (c1867sX != null) {
                    InterfaceC1803rX b = c1867sX.b(C2300zI.class);
                    if (b == null) {
                        C2300zI c2300zI = new C2300zI();
                        c1867sX.a();
                        c1867sX.a.put(C2300zI.class, c2300zI);
                        b = c1867sX.b(C2300zI.class);
                    }
                    interfaceC1803rX = (InterfaceC1803rX) C2300zI.class.cast(b);
                }
            }
            C2300zI c2300zI2 = (C2300zI) interfaceC1803rX;
            if (c2300zI2 != null) {
                c2300zI2.b();
            }
        }
        boolean z2 = this.k;
        if (z2) {
            g(false);
            if (z2) {
                h();
            }
            if (this.l) {
                onFlingEnd();
                this.l = false;
            }
        }
        if (z && (a = ImeAdapterImpl.a(webContentsImpl)) != null) {
            a.h();
        }
    }

    public final void updateOnTouchDown() {
        C1339kG c1339kG = this.c;
        c1339kG.b();
        while (c1339kG.hasNext()) {
            ((AbstractC2335zr) c1339kG.next()).getClass();
        }
    }

    public final void updateScrollInfo(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, boolean z) {
        boolean z2;
        TraceEvent.a("GestureListenerManagerImpl:updateScrollInfo", null);
        WK wk = this.a.h;
        float f11 = wk.j;
        ViewGroup viewGroup = this.f.b;
        float f12 = f11 * f3;
        float max = Math.max(f6, viewGroup.getWidth() / f12);
        float max2 = Math.max(f7, viewGroup.getHeight() / f12);
        boolean z3 = true;
        if (f4 == wk.h && f5 == wk.i) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (f3 == wk.g && f == wk.a && f2 == wk.b) {
            z3 = false;
        }
        if (z3) {
            e(f3, f, f2);
        }
        wk.h = f4;
        wk.i = f5;
        wk.k = f10;
        wk.c = max;
        wk.d = max2;
        wk.e = f8;
        wk.f = f9;
        C1339kG c1339kG = this.c;
        if (!z3 && z) {
            m();
            k();
            c1339kG.b();
            while (c1339kG.hasNext()) {
                ((AbstractC2335zr) c1339kG.next()).g();
            }
        }
        if (z2) {
            c1339kG.b();
            while (c1339kG.hasNext()) {
                ((AbstractC2335zr) c1339kG.next()).e();
            }
        }
        TraceEvent.b("GestureListenerManagerImpl:updateScrollInfo");
    }
}

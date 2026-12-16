package org.chromium.content.browser.input;

import J.N;
import WV.AbstractC2236yI;
import WV.C1550nZ;
import WV.C1867sX;
import WV.C2300zI;
import WV.CN;
import WV.DN;
import WV.H6;
import WV.InterfaceC1803rX;
import WV.InterfaceC2108wI;
import WV.InterfaceC2124wY;
import WV.JN;
import WV.NN;
import WV.ON;
import WV.P00;
import WV.Q00;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.chromium.content.browser.selection.SelectionPopupControllerImpl;
import org.chromium.content.browser.webcontents.WebContentsImpl;
import org.chromium.content_public.browser.WebContents;
import org.chromium.ui.accessibility.AccessibilityState;
import org.chromium.ui.base.DeviceFormFactor;
import org.chromium.ui.base.ViewAndroidDelegate;
import org.chromium.ui.base.WindowAndroid;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class SelectPopup implements InterfaceC2108wI, InterfaceC2124wY, P00, InterfaceC1803rX {
    public final WebContentsImpl a;
    public ViewGroup b;
    public DN c;
    public long d;
    public long e;

    public SelectPopup(WebContentsImpl webContentsImpl) {
        this.a = webContentsImpl;
        ViewAndroidDelegate H = webContentsImpl.H();
        this.b = H.b;
        H.d.b(this);
        ((C2300zI) webContentsImpl.A(C2300zI.class, AbstractC2236yI.a)).a.add(this);
        Q00.c(webContentsImpl).a(this);
    }

    public static SelectPopup create(WebContents webContents, long j) {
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
                InterfaceC1803rX b = c1867sX.b(SelectPopup.class);
                if (b == null) {
                    SelectPopup selectPopup = new SelectPopup(webContentsImpl);
                    c1867sX.a();
                    c1867sX.a.put(SelectPopup.class, selectPopup);
                    b = c1867sX.b(SelectPopup.class);
                }
                interfaceC1803rX = (InterfaceC1803rX) SelectPopup.class.cast(b);
            }
        }
        SelectPopup selectPopup2 = (SelectPopup) interfaceC1803rX;
        selectPopup2.d = j;
        return selectPopup2;
    }

    private void onNativeDestroyed() {
        this.d = 0L;
    }

    @Override // WV.InterfaceC2124wY
    public final void a(ViewGroup viewGroup) {
        this.b = viewGroup;
        e();
    }

    public final void b(int[] iArr) {
        SelectPopup selectPopup;
        long j = this.d;
        if (j != 0) {
            selectPopup = this;
            N.VJJOO(0, j, this.e, selectPopup, iArr);
        } else {
            selectPopup = this;
        }
        selectPopup.e = 0L;
        selectPopup.c = null;
    }

    @Override // WV.InterfaceC2108wI
    public final void e() {
        DN dn = this.c;
        if (dn != null) {
            dn.b(true);
        }
    }

    public final void hideWithoutCancel() {
        DN dn = this.c;
        if (dn == null) {
            return;
        }
        dn.b(false);
        this.c = null;
        this.e = 0L;
    }

    @Override // WV.P00
    public final void l(WindowAndroid windowAndroid) {
        this.c = null;
    }

    public final void show(View view, long j, String[] strArr, int[] iArr, boolean z, int[] iArr2, boolean z2) {
        boolean z3;
        C1550nZ a;
        C1867sX c1867sX;
        InterfaceC1803rX interfaceC1803rX = null;
        if (this.b.getParent() != null && this.b.getVisibility() == 0) {
            WebContentsImpl webContentsImpl = this.a;
            int i = SelectionPopupControllerImpl.O;
            SelectionPopupControllerImpl selectionPopupControllerImpl = (SelectionPopupControllerImpl) webContentsImpl.A(SelectionPopupControllerImpl.class, null);
            if (selectionPopupControllerImpl != null) {
                selectionPopupControllerImpl.x = true;
                selectionPopupControllerImpl.i();
            }
            if (webContentsImpl.k) {
                H6 h6 = webContentsImpl.i;
                if (h6 == null || (a = h6.a()) == null) {
                    c1867sX = null;
                } else {
                    c1867sX = a.a;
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
            Context v = webContentsImpl.v();
            if (v == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < strArr.length; i2++) {
                arrayList.add(new ON(iArr[i2], strArr[i2]));
            }
            if (DeviceFormFactor.isTablet() && !z) {
                if (!AccessibilityState.k) {
                    z3 = AccessibilityState.a().isTouchExplorationEnabled();
                } else {
                    z3 = AccessibilityState.j.b;
                }
                if (!z3) {
                    this.c = new NN(v, new CN(this), view, arrayList, iArr2, z2, webContentsImpl);
                    this.e = j;
                    this.c.a();
                    return;
                }
            }
            this.c = new JN(v, new CN(this), arrayList, z, iArr2);
            this.e = j;
            this.c.a();
            return;
        }
        this.e = j;
        b(null);
    }
}

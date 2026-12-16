package org.chromium.content.browser.input;

import J.N;
import WV.AbstractC0827cK;
import WV.AbstractC2236yI;
import WV.C1550nZ;
import WV.C1867sX;
import WV.C2056vU;
import WV.C2300zI;
import WV.CQ;
import WV.H6;
import WV.InterfaceC1803rX;
import WV.InterfaceC2108wI;
import WV.P00;
import WV.PR;
import WV.Q00;
import android.content.Context;
import android.text.style.TextAppearanceSpan;
import android.view.ViewGroup;
import org.chromium.content.browser.webcontents.WebContentsImpl;
import org.chromium.content_public.browser.WebContents;
import org.chromium.ui.base.ViewAndroidDelegate;
import org.chromium.ui.base.WindowAndroid;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class TextSuggestionHost implements P00, InterfaceC2108wI, InterfaceC1803rX {
    public long a;
    public final WebContentsImpl b;
    public final Context c;
    public final ViewAndroidDelegate d;
    public boolean e;
    public WindowAndroid f;
    public CQ g;
    public C2056vU h;

    public TextSuggestionHost(WebContentsImpl webContentsImpl) {
        this.b = webContentsImpl;
        this.c = webContentsImpl.v();
        this.f = webContentsImpl.O();
        this.d = webContentsImpl.H();
        ((C2300zI) webContentsImpl.A(C2300zI.class, AbstractC2236yI.a)).a.add(this);
        Q00.c(webContentsImpl).a(this);
    }

    public static TextSuggestionHost create(WebContents webContents, long j) {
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
                InterfaceC1803rX b = c1867sX.b(TextSuggestionHost.class);
                if (b == null) {
                    TextSuggestionHost textSuggestionHost = new TextSuggestionHost(webContentsImpl);
                    c1867sX.a();
                    c1867sX.a.put(TextSuggestionHost.class, textSuggestionHost);
                    b = c1867sX.b(TextSuggestionHost.class);
                }
                interfaceC1803rX = (InterfaceC1803rX) TextSuggestionHost.class.cast(b);
            }
        }
        TextSuggestionHost textSuggestionHost2 = (TextSuggestionHost) interfaceC1803rX;
        textSuggestionHost2.a = j;
        return textSuggestionHost2;
    }

    private void onNativeDestroyed() {
        hidePopups();
        this.a = 0L;
    }

    @Override // WV.InterfaceC2108wI
    public final void e() {
        hidePopups();
    }

    public final void hidePopups() {
        C2056vU c2056vU = this.h;
        if (c2056vU != null && c2056vU.g.isShowing()) {
            this.h.g.dismiss();
            this.h = null;
        }
        CQ cq = this.g;
        if (cq != null && cq.g.isShowing()) {
            this.g.g.dismiss();
            this.g = null;
        }
    }

    @Override // WV.P00
    public final void l(WindowAndroid windowAndroid) {
        this.f = windowAndroid;
        CQ cq = this.g;
        if (cq != null) {
            cq.d = windowAndroid;
        }
        C2056vU c2056vU = this.h;
        if (c2056vU != null) {
            c2056vU.d = windowAndroid;
        }
    }

    @Override // WV.InterfaceC0982ek
    public final void o(int i) {
        hidePopups();
    }

    @Override // WV.P00
    public final void onAttachedToWindow() {
        this.e = true;
    }

    @Override // WV.P00
    public final void onDetachedFromWindow() {
        this.e = false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [WV.PR, WV.CQ] */
    public final void showSpellCheckSuggestionMenu(double d, double d2, String str, String[] strArr) {
        if (!this.e) {
            N.VJO(107, this.a, this);
            this.g = null;
            this.h = null;
            return;
        }
        hidePopups();
        ?? pr = new PR(this.c, this, this.f, this.d.b);
        pr.r = new String[0];
        this.g = pr;
        pr.r = (String[]) strArr.clone();
        pr.k.setVisibility(0);
        pr.e(d, d2 + this.b.h.k, str);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [WV.PR, WV.vU] */
    public final void showTextSuggestionMenu(double d, double d2, String str, SuggestionInfo[] suggestionInfoArr) {
        if (!this.e) {
            N.VJO(107, this.a, this);
            this.g = null;
            this.h = null;
            return;
        }
        hidePopups();
        WindowAndroid windowAndroid = this.f;
        ViewGroup viewGroup = this.d.b;
        Context context = this.c;
        ?? pr = new PR(context, this, windowAndroid, viewGroup);
        pr.s = new TextAppearanceSpan(context, AbstractC0827cK.f);
        pr.t = new TextAppearanceSpan(context, AbstractC0827cK.f);
        this.h = pr;
        pr.r = (SuggestionInfo[]) suggestionInfoArr.clone();
        pr.k.setVisibility(8);
        pr.e(d, d2 + this.b.h.k, str);
    }
}

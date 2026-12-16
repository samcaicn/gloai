package WV;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import org.chromium.content_public.browser.WebContents;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.p2, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1645p2 implements FR, InterfaceC1989uR {
    public final InputMethodManager a;
    public final BR b;

    public C1645p2(C1299je c1299je) {
        InputMethodManager inputMethodManager = (InputMethodManager) c1299je.getSystemService(InputMethodManager.class);
        this.a = inputMethodManager;
        this.b = new BR(inputMethodManager);
    }

    @Override // WV.FR
    public final boolean b() {
        return true;
    }

    @Override // WV.InterfaceC1989uR
    public final void d(C1299je c1299je, WebContents webContents) {
        webContents.n(this);
        webContents.H();
        if (webContents.H() != null) {
            webContents.H().b.setAutoHandwritingEnabled(false);
        }
    }

    @Override // WV.InterfaceC1989uR
    public final int g() {
        return 1022;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003c, code lost:
    
        if (r0 != 6) goto L28;
     */
    @Override // WV.FR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean h(android.view.MotionEvent r7, android.view.ViewGroup r8) {
        /*
            r6 = this;
            WV.BR r6 = r6.b
            r6.getClass()
            WV.yR r0 = WV.C2245yR.b
            java.lang.String r1 = "UseHandwritingInitiator"
            boolean r0 = r0.b(r1)
            r1 = 0
            if (r0 != 0) goto L11
            goto L62
        L11:
            int r0 = r7.getActionIndex()
            int r0 = r7.getToolType(r0)
            r2 = 2
            r3 = 0
            if (r2 != r0) goto L7e
            int r0 = r7.getDeviceId()
            WV.AR r4 = r6.a
            if (r4 == 0) goto L2a
            int r4 = r4.c
            if (r4 == r0) goto L2a
            goto L62
        L2a:
            int r0 = r7.getActionMasked()
            if (r0 == 0) goto L66
            r4 = 1
            if (r0 == r4) goto L63
            if (r0 == r2) goto L3f
            r8 = 3
            if (r0 == r8) goto L63
            r8 = 5
            if (r0 == r8) goto L66
            r7 = 6
            if (r0 == r7) goto L63
            goto L62
        L3f:
            float r0 = r7.getX()
            float r7 = r7.getY()
            WV.AR r2 = r6.a
            float r5 = r2.a
            float r0 = r0 - r5
            float r2 = r2.b
            float r7 = r7 - r2
            float r0 = r0 * r0
            float r7 = r7 * r7
            float r7 = r7 + r0
            int r0 = r6.b
            int r0 = r0 * r0
            float r0 = (float) r0
            int r7 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r7 < 0) goto L62
            android.view.inputmethod.InputMethodManager r7 = r6.c
            WV.AbstractC2309zR.a(r7, r8)
            r6.a = r3
            return r4
        L62:
            return r1
        L63:
            r6.a = r3
            return r1
        L66:
            int r8 = r7.getActionIndex()
            WV.AR r0 = new WV.AR
            int r2 = r7.getDeviceId()
            float r3 = r7.getX(r8)
            float r7 = r7.getY(r8)
            r0.<init>(r2, r3, r7)
            r6.a = r0
            return r1
        L7e:
            r6.a = r3
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C1645p2.h(android.view.MotionEvent, android.view.ViewGroup):boolean");
    }

    @Override // WV.FR
    public final boolean j() {
        return true;
    }

    @Override // WV.FR
    public final void m(Rect rect, Point point, int i, View view) {
        AbstractC1663pK.h(0, 2, "InputMethod.StylusHandwriting.Triggered");
        this.a.startStylusHandwriting(view);
    }
}

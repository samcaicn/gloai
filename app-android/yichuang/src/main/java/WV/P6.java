package WV;

import android.os.Handler;
import android.widget.ZoomButtonsController;
import org.chromium.android_webview.AwContents;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class P6 extends AbstractC2335zr {
    public final /* synthetic */ AwContents a;

    public P6(AwContents awContents) {
        this.a = awContents;
    }

    @Override // WV.AbstractC2335zr
    public final void c() {
        C1139h8 c1139h8 = this.a.v;
        c1139h8.f = false;
        if (c1139h8.g) {
            c1139h8.g = false;
            TY.a(((AwContents) c1139h8.k.a).d, "AwContents.AwLayoutSizerDelegate.requestLayout");
        }
    }

    @Override // WV.AbstractC2335zr
    public final void d() {
        C1139h8 c1139h8 = this.a.v;
        c1139h8.f = true;
        c1139h8.g = false;
    }

    @Override // WV.AbstractC2335zr
    public final void e() {
        this.a.w.b();
    }

    @Override // WV.AbstractC2335zr
    public final void f() {
        C0686a8 c0686a8 = C0686a8.b;
        boolean b = c0686a8.b("WebViewInvokeZoomPickerOnGSU");
        AwContents awContents = this.a;
        if (!b) {
            ZoomButtonsController a = awContents.w.a();
            if (a != null) {
                a.setAutoDismissed(true);
            }
            ZoomButtonsController a2 = awContents.w.a();
            if (a2 != null) {
                a2.setVisible(true);
            }
        }
        C0751b8 c0751b8 = awContents.u0;
        if (c0751b8 != null) {
            c0751b8.a(awContents.a, false);
        }
        if (c0686a8.b("WebViewDoNotSendAccessibilityEventsOnGSU")) {
            awContents.B.c = false;
        }
    }

    @Override // WV.AbstractC2335zr
    public final void h() {
        ZoomButtonsController a;
        C0686a8 c0686a8 = C0686a8.b;
        boolean b = c0686a8.b("WebViewInvokeZoomPickerOnGSU");
        AwContents awContents = this.a;
        if (!b && (a = awContents.w.a()) != null) {
            a.setAutoDismissed(false);
        }
        ZoomButtonsController a2 = awContents.w.a();
        if (a2 != null) {
            a2.setVisible(true);
        }
        C0751b8 c0751b8 = awContents.u0;
        if (c0751b8 != null) {
            c0751b8.a(awContents.a, true);
        }
        if (c0686a8.b("WebViewDoNotSendAccessibilityEventsOnGSU")) {
            C1793rN c1793rN = awContents.B;
            c1793rN.c = true;
            c1793rN.a.postDelayed(c1793rN.e, 100L);
        }
    }

    @Override // WV.AbstractC2335zr
    public final void i() {
        ZoomButtonsController a;
        C0686a8 c0686a8 = C0686a8.b;
        boolean b = c0686a8.b("WebViewDoNotSendAccessibilityEventsOnGSU");
        AwContents awContents = this.a;
        if (!b) {
            C1793rN c1793rN = awContents.B;
            if (!c1793rN.b) {
                c1793rN.b = true;
                c1793rN.d = false;
                Handler handler = c1793rN.a;
                handler.sendMessageDelayed(handler.obtainMessage(1), 100L);
            }
        }
        if (c0686a8.b("WebViewInvokeZoomPickerOnGSU") && (a = awContents.w.a()) != null) {
            a.setVisible(true);
        }
    }
}

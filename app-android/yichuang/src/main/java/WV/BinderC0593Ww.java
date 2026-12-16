package WV;

import com.google.android.gms.common.api.Status;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ww, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class BinderC0593Ww extends AbstractBinderC0643Yu {
    public final /* synthetic */ C2183xT a;

    public BinderC0593Ww(C2183xT c2183xT) {
        this.a = c2183xT;
    }

    @Override // WV.InterfaceC0669Zu
    public final void f(Status status) {
        int i = status.a;
        C2183xT c2183xT = this.a;
        if (i == 6) {
            c2183xT.c(M2.a(status));
        } else {
            IT.a(status, null, c2183xT);
        }
    }
}

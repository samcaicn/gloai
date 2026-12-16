package WV;

import com.google.android.gms.common.api.Status;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Jz, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class BinderC0259Jz extends AbstractBinderC0643Yu {
    public final /* synthetic */ Boolean a;
    public final /* synthetic */ C2183xT b;

    public BinderC0259Jz(Boolean bool, C2183xT c2183xT) {
        this.a = bool;
        this.b = c2183xT;
    }

    @Override // WV.InterfaceC0669Zu
    public final void f(Status status) {
        IT.a(status, this.a, this.b);
    }
}

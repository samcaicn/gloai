package WV;

import android.window.OnBackInvokedDispatcher;
import org.chromium.android_webview.devui.MainActivity;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Qf, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class C0420Qf implements InterfaceC0465Ry {
    public final /* synthetic */ C2042vG a;
    public final /* synthetic */ MainActivity b;

    public /* synthetic */ C0420Qf(C2042vG c2042vG, MainActivity mainActivity) {
        this.a = c2042vG;
        this.b = mainActivity;
    }

    @Override // WV.InterfaceC0465Ry
    public final void a(InterfaceC0517Ty interfaceC0517Ty, EnumC0413Py enumC0413Py) {
        if (enumC0413Py == EnumC0413Py.ON_CREATE) {
            OnBackInvokedDispatcher a = AbstractC0472Sf.a(this.b);
            C2042vG c2042vG = this.a;
            c2042vG.e = a;
            c2042vG.c(c2042vG.g);
        }
    }
}

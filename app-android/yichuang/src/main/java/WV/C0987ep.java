package WV;

import android.view.View;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.ep, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0987ep implements InterfaceC0465Ry {
    public final /* synthetic */ AbstractComponentCallbacksC1117gp a;

    public C0987ep(AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp) {
        this.a = abstractComponentCallbacksC1117gp;
    }

    @Override // WV.InterfaceC0465Ry
    public final void a(InterfaceC0517Ty interfaceC0517Ty, EnumC0413Py enumC0413Py) {
        View view;
        if (enumC0413Py == EnumC0413Py.ON_STOP && (view = this.a.H) != null) {
            view.cancelPendingInputEvents();
        }
    }
}

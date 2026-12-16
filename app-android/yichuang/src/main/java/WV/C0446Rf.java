package WV;

import org.chromium.android_webview.devui.MainActivity;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Rf, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0446Rf implements InterfaceC0465Ry {
    public final /* synthetic */ MainActivity a;

    public C0446Rf(MainActivity mainActivity) {
        this.a = mainActivity;
    }

    @Override // WV.InterfaceC0465Ry
    public final void a(InterfaceC0517Ty interfaceC0517Ty, EnumC0413Py enumC0413Py) {
        MainActivity mainActivity = this.a;
        if (mainActivity.e == null) {
            C0498Tf c0498Tf = (C0498Tf) mainActivity.getLastNonConfigurationInstance();
            if (c0498Tf != null) {
                mainActivity.e = c0498Tf.a;
            }
            if (mainActivity.e == null) {
                mainActivity.e = new NY();
            }
        }
        mainActivity.a.f(this);
    }
}

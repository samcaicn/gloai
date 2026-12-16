package WV;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.eT, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0965eT implements InterfaceC0100Dw {
    public static final C0965eT b = new C0965eT(0);
    public static final C0965eT c = new C0965eT(1);
    public static final C0965eT d = new C0965eT(2);
    public static final C0965eT e = new C0965eT(3);
    public static final C0965eT f = new C0965eT(4);
    public static final C0965eT g = new C0965eT(5);
    public final /* synthetic */ int a;

    public /* synthetic */ C0965eT(int i) {
        this.a = i;
    }

    @Override // WV.InterfaceC0100Dw
    public final boolean a(int i) {
        switch (this.a) {
            case 0:
                if (i == 0 || i == 1 || i == 3) {
                    return true;
                }
                return false;
            case 1:
                if (i == 0 || i == 1 || i == 2 || i == 3 || i == 4) {
                    return true;
                }
                return false;
            case 2:
                if (i == 0 || i == 1 || i == 2) {
                    return true;
                }
                return false;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                if (i == 0 || i == 1 || i == 2 || i == 3) {
                    return true;
                }
                return false;
            case 4:
                if (i == 0 || i == 1 || i == 2) {
                    return true;
                }
                return false;
            default:
                if (i == 0 || i == 1 || i == 2 || i == 3) {
                    return true;
                }
                return false;
        }
    }
}

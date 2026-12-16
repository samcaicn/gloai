package WV;

import org.chromium.content.browser.androidoverlay.AndroidOverlayProviderImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class Z1 implements InterfaceC1765qw {
    public static AndroidOverlayProviderImpl a;

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, org.chromium.content.browser.androidoverlay.AndroidOverlayProviderImpl] */
    @Override // WV.InterfaceC1765qw
    public final InterfaceC1637ow a() {
        if (a == null) {
            ?? obj = new Object();
            obj.b = new Y1(obj);
            a = obj;
        }
        return a;
    }
}

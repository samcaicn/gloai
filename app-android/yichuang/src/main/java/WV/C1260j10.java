package WV;

import androidx.window.extensions.core.util.function.Consumer;
import androidx.window.extensions.layout.WindowLayoutInfo;
import org.chromium.content.browser.device_posture.DevicePosturePlatformProviderAndroid;
import org.chromium.ui.base.WindowAndroid;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.j10, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1260j10 implements RW {
    public static final UW e = new UW();
    public WindowAndroid b;
    public WindowLayoutInfo d;
    public final C1403lG c = new C1403lG();
    public final C1197i10 a = new Consumer() { // from class: WV.i10
        public final void accept(Object obj) {
            C1260j10 c1260j10 = C1260j10.this;
            c1260j10.d = (WindowLayoutInfo) obj;
            C1403lG c1403lG = c1260j10.c;
            C1339kG a = Q6.a(c1403lG, c1403lG);
            while (a.hasNext()) {
                ((DevicePosturePlatformProviderAndroid) a.next()).b(c1260j10.d);
            }
        }
    };

    /* JADX WARN: Type inference failed for: r0v1, types: [WV.i10] */
    public C1260j10(WindowAndroid windowAndroid) {
        this.b = windowAndroid;
    }
}

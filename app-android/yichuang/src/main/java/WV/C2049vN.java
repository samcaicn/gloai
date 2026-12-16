package WV;

import android.os.Build;
import androidx.core.widget.NestedScrollView;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.vN, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2049vN {
    public final InterfaceC1985uN a;

    /* JADX WARN: Type inference failed for: r3v1, types: [WV.uN, java.lang.Object] */
    public C2049vN(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.a = new C1857sN(nestedScrollView);
        } else {
            this.a = new Object();
        }
    }
}

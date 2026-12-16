package WV;

import java.util.concurrent.CancellationException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.w, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2088w {
    public static final C2088w b;
    public static final C2088w c;
    public final CancellationException a;

    static {
        if (C.d) {
            c = null;
            b = null;
        } else {
            c = new C2088w(false, null);
            b = new C2088w(true, null);
        }
    }

    public C2088w(boolean z, CancellationException cancellationException) {
        this.a = cancellationException;
    }
}

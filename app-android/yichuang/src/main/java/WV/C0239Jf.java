package WV;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Jf, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class C0239Jf {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(C0239Jf.class, "_handled$volatile");
    private volatile /* synthetic */ int _handled$volatile = 0;
    public final Throwable a;

    public C0239Jf(Throwable th) {
        this.a = th;
    }

    public final String toString() {
        return getClass().getSimpleName() + '[' + this.a + ']';
    }
}

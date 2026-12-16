package WV;

import android.os.SystemClock;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.kV, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1354kV implements AutoCloseable {
    public final String a;
    public long b;

    public C1354kV(String str) {
        this.a = str;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        long j = this.b;
        if (j == 0) {
            return;
        }
        this.b = 0L;
        AbstractC1663pK.k(SystemClock.uptimeMillis() - j, this.a);
    }
}

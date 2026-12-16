package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ki, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0268Ki {
    public int a;
    public long b;
    public long c = 0;
    public final long d;
    public final long e;

    public C0268Ki(int i, long j) {
        this.d = j;
        this.e = i;
    }

    public final void a(long j, long j2) {
        if (j % 8 == 0) {
            if (j >= this.b) {
                if (j2 >= j) {
                    if (j2 <= this.d) {
                        this.b = (-8) & (j2 + 7);
                        return;
                    }
                    throw new RuntimeException("Trying to access out of range memory.");
                }
                throw new RuntimeException("Incorrect memory range.");
            }
            throw new RuntimeException("Trying to access memory out of order.");
        }
        throw new RuntimeException("Incorrect starting alignment: " + j + ".");
    }
}

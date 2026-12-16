package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ri, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0449Ri extends AbstractC1089gN {
    public static final C0449Ri c;

    /* JADX WARN: Type inference failed for: r0v0, types: [WV.gN, WV.Ri, WV.xh] */
    static {
        int i = NT.c;
        int i2 = NT.d;
        long j = NT.e;
        String str = NT.a;
        ?? abstractC2197xh = new AbstractC2197xh();
        abstractC2197xh.b = new ExecutorC0085Dh(i, i2, j, str);
        c = abstractC2197xh;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // WV.AbstractC2197xh
    public final String toString() {
        return "Dispatchers.Default";
    }
}

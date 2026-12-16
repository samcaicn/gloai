package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Aw, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0022Aw implements InterfaceC0148Fs {
    public final ZC a;

    public C0022Aw(ZC zc) {
        this.a = zc;
    }

    @Override // WV.InterfaceC0148Fs
    public final ZC E() {
        return this.a.q();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }
}

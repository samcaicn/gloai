package WV;

import java.nio.ByteBuffer;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.sb, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1871sb implements AutoCloseable {
    public final KO a;
    public final ByteBuffer b;

    public C1871sb(KO ko, ByteBuffer byteBuffer) {
        this.a = ko;
        this.b = byteBuffer;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        KO ko = this.a;
        if (ko != null) {
            ko.N(this.b);
        }
    }
}

package WV;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class CO extends NC {
    public final PC d;
    public NC e;

    public CO(NC nc, PC pc) {
        super(nc.a, nc.b);
        this.d = pc;
    }

    public final NC b() {
        if (this.e == null) {
            ByteBuffer slice = this.a.position(this.d.a.a).slice();
            slice.order(ByteOrder.LITTLE_ENDIAN);
            this.e = new NC(slice, this.b);
        }
        return this.e;
    }

    @Override // WV.NC
    public final CO a() {
        return this;
    }
}

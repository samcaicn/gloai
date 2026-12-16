package f.a0.a.p;

import java.nio.ByteBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class g implements j {
    public final ByteBuffer a;

    public g(ByteBuffer byteBuffer) {
        this.a = byteBuffer.slice();
    }

    @Override // f.a0.a.p.j
    public final long a() {
        return this.a.capacity();
    }

    @Override // f.a0.a.p.j
    public final void a(i iVar, long j2, int i2) {
        ByteBuffer slice;
        synchronized (this.a) {
            this.a.position(0);
            int i3 = (int) j2;
            this.a.limit(i2 + i3);
            this.a.position(i3);
            slice = this.a.slice();
        }
        iVar.a(slice);
    }
}

package f.a0.a.w.a;

import java.io.InputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class e extends j {
    public long a;

    public e(InputStream inputStream) {
        super(inputStream);
    }

    @Override // f.a0.a.w.a.j
    public final synchronized void a(int i2) {
        if (i2 != -1) {
            this.a += i2;
        }
    }

    public final int c() {
        long d = d();
        if (d <= 2147483647L) {
            return (int) d;
        }
        throw new ArithmeticException("The byte count " + d + " is too large to be converted to an int");
    }

    public final synchronized long d() {
        return this.a;
    }

    @Override // f.a0.a.w.a.j, java.io.FilterInputStream, java.io.InputStream
    public final synchronized long skip(long j2) {
        long skip;
        skip = super.skip(j2);
        this.a += skip;
        return skip;
    }
}

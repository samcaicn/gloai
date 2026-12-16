package l.n;

import java.util.NoSuchElementException;
import l.i.s;

/* compiled from: ProgressionIterators.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class b extends s {
    public final int a;
    public boolean b;
    public int c;
    public final int d;

    public b(int i2, int i3, int i4) {
        this.d = i4;
        this.a = i3;
        boolean z = true;
        if (i4 <= 0 ? i2 < i3 : i2 > i3) {
            z = false;
        }
        this.b = z;
        this.c = z ? i2 : i3;
    }

    @Override // l.i.s
    public int b() {
        int i2 = this.c;
        if (i2 == this.a) {
            if (this.b) {
                this.b = false;
            } else {
                throw new NoSuchElementException();
            }
        } else {
            this.c = this.d + i2;
        }
        return i2;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.b;
    }
}

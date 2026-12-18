package glide.m_.c;

import com.google.zxing.NotFoundException;

/* compiled from: BinaryBitmap.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class b {
    public final a a;
    public glide.m_.c.k.b b;

    public b(a aVar) {
        if (aVar != null) {
            this.a = aVar;
            return;
        }
        throw new IllegalArgumentException("Binarizer must be non-null.");
    }

    public glide.m_.c.k.b a() {
        if (this.b == null) {
            this.b = this.a.a();
        }
        return this.b;
    }

    public glide.m_.c.k.a b(int i, glide.m_.c.k.a aVar) {
        return this.a.b(i, aVar);
    }

    public int c() {
        return this.a.c();
    }

    public int d() {
        return this.a.e();
    }

    public boolean e() {
        return this.a.d().e();
    }

    public b f() {
        this.a.d().f();
        throw null;
    }

    public String toString() {
        try {
            return a().toString();
        } catch (NotFoundException unused) {
            return "";
        }
    }
}

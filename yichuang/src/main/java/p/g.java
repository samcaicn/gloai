package p;

/* compiled from: ForwardingSource.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class g implements r {
    public final r a;

    public g(r rVar) {
        if (rVar != null) {
            this.a = rVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    public final r a() {
        return this.a;
    }

    @Override // p.r
    public long b(c cVar, long j2) {
        return this.a.b(cVar, j2);
    }

    @Override // p.r, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }

    @Override // p.r
    public s e() {
        return this.a.e();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.a.toString() + ")";
    }
}

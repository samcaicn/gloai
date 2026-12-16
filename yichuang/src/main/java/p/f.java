package p;

/* compiled from: ForwardingSink.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class f implements q {
    public final q a;

    public f(q qVar) {
        if (qVar != null) {
            this.a = qVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    @Override // p.q, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }

    @Override // p.q
    public s e() {
        return this.a.e();
    }

    @Override // p.q, java.io.Flushable
    public void flush() {
        this.a.flush();
    }

    @Override // p.q
    public void t(c cVar, long j2) {
        this.a.t(cVar, j2);
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.a.toString() + ")";
    }
}

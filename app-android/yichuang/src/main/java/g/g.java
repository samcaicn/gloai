package g;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;

/* compiled from: ForwardingSink.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class g implements r {
    private final r a;

    public g(r rVar) {
        r rVar2 = (r) ZeusTransformUtils.wrapperContextForParams(rVar, r.class, "com.byted.broadcast.lite");
        if (rVar2 == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.a = rVar2;
    }

    @Override // g.r
    public void a_(c cVar, long j) throws IOException {
        this.a.a_(cVar, j);
    }

    @Override // g.r, java.io.Flushable
    public void flush() throws IOException {
        this.a.flush();
    }

    @Override // g.r
    public t a() {
        return this.a.a();
    }

    @Override // g.r, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.a.toString() + ")";
    }
}

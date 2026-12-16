package g;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;

/* compiled from: ForwardingSource.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class h implements s {
    private final s a;

    public h(s sVar) {
        s sVar2 = (s) ZeusTransformUtils.wrapperContextForParams(sVar, s.class, "com.byted.broadcast.lite");
        if (sVar2 == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.a = sVar2;
    }

    public final s b() {
        return this.a;
    }

    @Override // g.s
    public long a(c cVar, long j) throws IOException {
        return this.a.a(cVar, j);
    }

    @Override // g.s
    public t a() {
        return this.a.a();
    }

    @Override // g.s, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.a.toString() + ")";
    }
}

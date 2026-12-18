package glide.a_.a_;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import g.g;
import g.r;
import java.io.IOException;

/* compiled from: FaultHidingSink.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
class e extends g {
    private boolean a;

    public void a(IOException iOException) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(r rVar) {
        super((r) ZeusTransformUtils.wrapperContextForParams(rVar, r.class, "com.byted.broadcast.lite"));
    }

    @Override // g.g, g.r
    public void a_(g.c cVar, long j) throws IOException {
        if (this.a) {
            cVar.h(j);
            return;
        }
        try {
            super.a_(cVar, j);
        } catch (IOException e2) {
            this.a = true;
            a(e2);
        }
    }

    @Override // g.g, g.r, java.io.Flushable
    public void flush() throws IOException {
        if (this.a) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e2) {
            this.a = true;
            a(e2);
        }
    }

    @Override // g.g, g.r, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.a) {
            return;
        }
        try {
            super.close();
        } catch (IOException e2) {
            this.a = true;
            a(e2);
        }
    }
}

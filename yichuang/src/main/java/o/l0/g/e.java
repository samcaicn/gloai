package o.l0.g;

import java.io.IOException;
import p.q;

/* compiled from: FaultHidingSink.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class e extends p.f {
    public boolean b;

    public e(q qVar) {
        super(qVar);
    }

    public void a(IOException iOException) {
        throw null;
    }

    @Override // p.f, p.q, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.b) {
            return;
        }
        try {
            super.close();
        } catch (IOException e) {
            this.b = true;
            a(e);
        }
    }

    @Override // p.f, p.q, java.io.Flushable
    public void flush() {
        if (this.b) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e) {
            this.b = true;
            a(e);
        }
    }

    @Override // p.f, p.q
    public void t(p.c cVar, long j2) {
        if (this.b) {
            cVar.skip(j2);
            return;
        }
        try {
            super.t(cVar, j2);
        } catch (IOException e) {
            this.b = true;
            a(e);
        }
    }
}

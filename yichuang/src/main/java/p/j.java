package p;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* compiled from: InflaterSource.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class j implements r {
    public final e a;
    public final Inflater b;
    public int c;
    public boolean d;

    public j(e eVar, Inflater inflater) {
        if (eVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (inflater != null) {
            this.a = eVar;
            this.b = inflater;
            return;
        }
        throw new IllegalArgumentException("inflater == null");
    }

    public final boolean a() {
        if (!this.b.needsInput()) {
            return false;
        }
        c();
        if (this.b.getRemaining() == 0) {
            if (this.a.m()) {
                return true;
            }
            o oVar = this.a.buffer().a;
            int i2 = oVar.c;
            int i3 = oVar.b;
            int i4 = i2 - i3;
            this.c = i4;
            this.b.setInput(oVar.a, i3, i4);
            return false;
        }
        throw new IllegalStateException("?");
    }

    @Override // p.r
    public long b(c cVar, long j2) {
        boolean a;
        if (j2 >= 0) {
            if (this.d) {
                throw new IllegalStateException("closed");
            }
            if (j2 == 0) {
                return 0L;
            }
            do {
                a = a();
                try {
                    o h0 = cVar.h0(1);
                    int inflate = this.b.inflate(h0.a, h0.c, (int) Math.min(j2, 8192 - h0.c));
                    if (inflate > 0) {
                        h0.c += inflate;
                        long j3 = inflate;
                        cVar.b += j3;
                        return j3;
                    }
                    if (!this.b.finished() && !this.b.needsDictionary()) {
                    }
                    c();
                    if (h0.b != h0.c) {
                        return -1L;
                    }
                    cVar.a = h0.b();
                    p.a(h0);
                    return -1L;
                } catch (DataFormatException e) {
                    throw new IOException(e);
                }
            } while (!a);
            throw new EOFException("source exhausted prematurely");
        }
        throw new IllegalArgumentException("byteCount < 0: " + j2);
    }

    public final void c() {
        int i2 = this.c;
        if (i2 == 0) {
            return;
        }
        int remaining = i2 - this.b.getRemaining();
        this.c -= remaining;
        this.a.skip(remaining);
    }

    @Override // p.r, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.d) {
            return;
        }
        this.b.end();
        this.d = true;
        this.a.close();
    }

    @Override // p.r
    public s e() {
        return this.a.e();
    }
}

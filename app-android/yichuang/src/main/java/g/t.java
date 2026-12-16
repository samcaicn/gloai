package g;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* compiled from: Timeout.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class t {
    public static final t c = new t() { // from class: g.t.1
        @Override // g.t
        public t a(long j) {
            return this;
        }

        @Override // g.t
        public t a(long j, TimeUnit timeUnit) {
            return this;
        }

        @Override // g.t
        public void g() throws IOException {
        }
    };
    private boolean a;
    private long b;

    /* renamed from: d, reason: collision with root package name */
    private long f1636d;

    public t a(long j, TimeUnit timeUnit) {
        if (j >= 0) {
            if (timeUnit == null) {
                throw new IllegalArgumentException("unit == null");
            }
            this.f1636d = timeUnit.toNanos(j);
            return this;
        }
        throw new IllegalArgumentException("timeout < 0: " + j);
    }

    public long Z_() {
        return this.f1636d;
    }

    public boolean aa_() {
        return this.a;
    }

    public long d() {
        if (!this.a) {
            throw new IllegalStateException("No deadline");
        }
        return this.b;
    }

    public t a(long j) {
        this.a = true;
        this.b = j;
        return this;
    }

    public t ab_() {
        this.f1636d = 0L;
        return this;
    }

    public t f() {
        this.a = false;
        return this;
    }

    public void g() throws IOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException("thread interrupted");
        }
        if (this.a && this.b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }
}

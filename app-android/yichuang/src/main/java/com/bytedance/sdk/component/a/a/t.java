package com.bytedance.sdk.component.a.a;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* compiled from: Timeout.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class t {
    public static final t c = new t() { // from class: com.bytedance.sdk.component.a.a.t.1
        @Override // com.bytedance.sdk.component.a.a.t
        public t a(long j) {
            return this;
        }

        @Override // com.bytedance.sdk.component.a.a.t
        public t a(long j, TimeUnit timeUnit) {
            return this;
        }

        @Override // com.bytedance.sdk.component.a.a.t
        public void g() throws IOException {
        }
    };
    private boolean a;
    private long b;
    private long d;

    public t a(long j, TimeUnit timeUnit) {
        if (j >= 0) {
            if (timeUnit == null) {
                throw new IllegalArgumentException("unit == null");
            }
            this.d = timeUnit.toNanos(j);
            return this;
        }
        throw new IllegalArgumentException("timeout < 0: " + j);
    }

    public long S_() {
        return this.d;
    }

    public boolean c() {
        return this.a;
    }

    public long T_() {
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

    public t e() {
        this.d = 0L;
        return this;
    }

    public t f() {
        this.a = false;
        return this;
    }

    public void g() throws IOException {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
        if (this.a && this.b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }
}

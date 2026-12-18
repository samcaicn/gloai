package com.bytedance.sdk.component.b;

import com.bytedance.sdk.component.a.b.t;
import com.bytedance.sdk.component.a.b.v;
import com.bytedance.sdk.component.b.b_.c;
import com.bytedance.sdk.component.b.c.f;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* compiled from: NetClient.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private v a;
    private f b;

    private a(C0089a c0089a) {
        v.a b = new v.a().a(c0089a.a, TimeUnit.MILLISECONDS).c(c0089a.c, TimeUnit.MILLISECONDS).b(c0089a.b, TimeUnit.MILLISECONDS);
        if (c0089a.d) {
            f fVar = new f();
            this.b = fVar;
            b.a(fVar);
        }
        this.a = b.a();
    }

    public c a() {
        return new c(this.a);
    }

    public com.bytedance.sdk.component.b.b_.a b() {
        return new com.bytedance.sdk.component.b.b_.a(this.a);
    }

    /* compiled from: NetClient.java */
    /* renamed from: com.bytedance.sdk.component.b.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class C0089a {
        boolean d = true;
        final List<t> e = new ArrayList();
        int a = 10000;
        int b = 10000;
        int c = 10000;

        public C0089a a(long j, TimeUnit timeUnit) {
            this.a = a("timeout", j, timeUnit);
            return this;
        }

        public C0089a b(long j, TimeUnit timeUnit) {
            this.b = a("timeout", j, timeUnit);
            return this;
        }

        public C0089a c(long j, TimeUnit timeUnit) {
            this.c = a("timeout", j, timeUnit);
            return this;
        }

        public C0089a a(boolean z) {
            this.d = z;
            return this;
        }

        private static int a(String str, long j, TimeUnit timeUnit) {
            if (j < 0) {
                throw new IllegalArgumentException(str + " < 0");
            }
            Objects.requireNonNull(timeUnit, "unit == null");
            long millis = timeUnit.toMillis(j);
            if (millis > 2147483647L) {
                throw new IllegalArgumentException(str + " too large.");
            }
            if (millis != 0 || j <= 0) {
                return (int) millis;
            }
            throw new IllegalArgumentException(str + " too small.");
        }

        public a a() {
            return new a(this);
        }
    }
}

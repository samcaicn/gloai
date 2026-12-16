package o;

import io.netty.handler.codec.http.HttpHeaders;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;

/* compiled from: FormBody.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class w extends h0 {
    public static final c0 c = c0.c(HttpHeaders.Values.APPLICATION_X_WWW_FORM_URLENCODED);
    public final List<String> a;
    public final List<String> b;

    /* compiled from: FormBody.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class a {
        public final List<String> a;
        public final List<String> b;

        @Nullable
        public final Charset c;

        public a() {
            this(null);
        }

        public a a(String str, String str2) {
            Objects.requireNonNull(str, "name == null");
            Objects.requireNonNull(str2, "value == null");
            this.a.add(z.c(str, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true, this.c));
            this.b.add(z.c(str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true, this.c));
            return this;
        }

        public a b(String str, String str2) {
            Objects.requireNonNull(str, "name == null");
            Objects.requireNonNull(str2, "value == null");
            this.a.add(z.c(str, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, true, this.c));
            this.b.add(z.c(str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, true, this.c));
            return this;
        }

        public w c() {
            return new w(this.a, this.b);
        }

        public a(@Nullable Charset charset) {
            this.a = new ArrayList();
            this.b = new ArrayList();
            this.c = charset;
        }
    }

    public w(List<String> list, List<String> list2) {
        this.a = o.l0.e.s(list);
        this.b = o.l0.e.s(list2);
    }

    @Override // o.h0
    public long a() {
        return k(null, true);
    }

    @Override // o.h0
    public c0 b() {
        return c;
    }

    @Override // o.h0
    public void j(p.d dVar) {
        k(dVar, false);
    }

    public final long k(@Nullable p.d dVar, boolean z) {
        p.c buffer;
        if (z) {
            buffer = new p.c();
        } else {
            buffer = dVar.buffer();
        }
        int size = this.a.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (i2 > 0) {
                buffer.l0(38);
            }
            buffer.v0(this.a.get(i2));
            buffer.l0(61);
            buffer.v0(this.b.get(i2));
        }
        if (!z) {
            return 0L;
        }
        long e0 = buffer.e0();
        buffer.c();
        return e0;
    }
}

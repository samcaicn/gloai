package o;

import io.netty.handler.codec.http.HttpHeaders;
import io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import javax.annotation.Nullable;
import o.y;
import okio.ByteString;

/* compiled from: MultipartBody.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class d0 extends h0 {
    public static final c0 e = c0.c("multipart/mixed");

    /* renamed from: f, reason: collision with root package name */
    public static final c0 f212f;

    /* renamed from: g, reason: collision with root package name */
    public static final byte[] f213g;

    /* renamed from: h, reason: collision with root package name */
    public static final byte[] f214h;

    /* renamed from: i, reason: collision with root package name */
    public static final byte[] f215i;
    public final ByteString a;
    public final c0 b;
    public final List<b> c;
    public long d = -1;

    /* compiled from: MultipartBody.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class a {
        public final ByteString a;
        public c0 b;
        public final List<b> c;

        public a() {
            this(UUID.randomUUID().toString());
        }

        public a a(String str, String str2) {
            d(b.b(str, str2));
            return this;
        }

        public a b(String str, @Nullable String str2, h0 h0Var) {
            d(b.c(str, str2, h0Var));
            return this;
        }

        public a c(@Nullable y yVar, h0 h0Var) {
            d(b.a(yVar, h0Var));
            return this;
        }

        public a d(b bVar) {
            Objects.requireNonNull(bVar, "part == null");
            this.c.add(bVar);
            return this;
        }

        public d0 e() {
            if (!this.c.isEmpty()) {
                return new d0(this.a, this.b, this.c);
            }
            throw new IllegalStateException("Multipart body must have at least one part.");
        }

        public a f(c0 c0Var) {
            Objects.requireNonNull(c0Var, "type == null");
            if (c0Var.e().equals("multipart")) {
                this.b = c0Var;
                return this;
            }
            throw new IllegalArgumentException("multipart != " + c0Var);
        }

        public a(String str) {
            this.b = d0.e;
            this.c = new ArrayList();
            this.a = ByteString.encodeUtf8(str);
        }
    }

    /* compiled from: MultipartBody.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class b {

        @Nullable
        public final y a;
        public final h0 b;

        public b(@Nullable y yVar, h0 h0Var) {
            this.a = yVar;
            this.b = h0Var;
        }

        public static b a(@Nullable y yVar, h0 h0Var) {
            Objects.requireNonNull(h0Var, "body == null");
            if (yVar != null && yVar.c("Content-Type") != null) {
                throw new IllegalArgumentException("Unexpected header: Content-Type");
            }
            if (yVar != null && yVar.c("Content-Length") != null) {
                throw new IllegalArgumentException("Unexpected header: Content-Length");
            }
            return new b(yVar, h0Var);
        }

        public static b b(String str, String str2) {
            return c(str, null, h0.d(null, str2));
        }

        public static b c(String str, @Nullable String str2, h0 h0Var) {
            Objects.requireNonNull(str, "name == null");
            StringBuilder sb = new StringBuilder("form-data; name=");
            d0.k(sb, str);
            if (str2 != null) {
                sb.append("; filename=");
                d0.k(sb, str2);
            }
            y.a aVar = new y.a();
            aVar.e("Content-Disposition", sb.toString());
            return a(aVar.f(), h0Var);
        }
    }

    static {
        c0.c("multipart/alternative");
        c0.c("multipart/digest");
        c0.c("multipart/parallel");
        f212f = c0.c(HttpHeaders.Values.MULTIPART_FORM_DATA);
        f213g = new byte[]{58, 32};
        f214h = new byte[]{13, 10};
        f215i = new byte[]{45, 45};
    }

    public d0(ByteString byteString, c0 c0Var, List<b> list) {
        this.a = byteString;
        this.b = c0.c(c0Var + "; boundary=" + byteString.utf8());
        this.c = o.l0.e.s(list);
    }

    public static void k(StringBuilder sb, String str) {
        sb.append(StringUtil.DOUBLE_QUOTE);
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if (charAt == '\n') {
                sb.append("%0A");
            } else if (charAt == '\r') {
                sb.append("%0D");
            } else if (charAt != '\"') {
                sb.append(charAt);
            } else {
                sb.append("%22");
            }
        }
        sb.append(StringUtil.DOUBLE_QUOTE);
    }

    @Override // o.h0
    public long a() {
        long j2 = this.d;
        if (j2 != -1) {
            return j2;
        }
        long l2 = l(null, true);
        this.d = l2;
        return l2;
    }

    @Override // o.h0
    public c0 b() {
        return this.b;
    }

    @Override // o.h0
    public void j(p.d dVar) {
        l(dVar, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long l(@Nullable p.d dVar, boolean z) {
        p.c cVar;
        if (z) {
            dVar = new p.c();
            cVar = dVar;
        } else {
            cVar = 0;
        }
        int size = this.c.size();
        long j2 = 0;
        for (int i2 = 0; i2 < size; i2++) {
            b bVar = this.c.get(i2);
            y yVar = bVar.a;
            h0 h0Var = bVar.b;
            dVar.write(f215i);
            dVar.B(this.a);
            dVar.write(f214h);
            if (yVar != null) {
                int h2 = yVar.h();
                for (int i3 = 0; i3 < h2; i3++) {
                    dVar.r(yVar.e(i3)).write(f213g).r(yVar.i(i3)).write(f214h);
                }
            }
            c0 b2 = h0Var.b();
            if (b2 != null) {
                dVar.r("Content-Type: ").r(b2.toString()).write(f214h);
            }
            long a2 = h0Var.a();
            if (a2 != -1) {
                dVar.r("Content-Length: ").G(a2).write(f214h);
            } else if (z) {
                cVar.c();
                return -1L;
            }
            byte[] bArr = f214h;
            dVar.write(bArr);
            if (z) {
                j2 += a2;
            } else {
                h0Var.j(dVar);
            }
            dVar.write(bArr);
        }
        byte[] bArr2 = f215i;
        dVar.write(bArr2);
        dVar.B(this.a);
        dVar.write(bArr2);
        dVar.write(f214h);
        if (!z) {
            return j2;
        }
        long e0 = j2 + cVar.e0();
        cVar.c();
        return e0;
    }
}

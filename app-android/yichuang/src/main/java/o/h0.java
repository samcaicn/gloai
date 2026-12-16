package o;

import java.io.File;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import javax.annotation.Nullable;
import okio.ByteString;

/* compiled from: RequestBody.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class h0 {

    /* compiled from: RequestBody.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class a extends h0 {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c0 f83460a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ByteString f83461b;

        public a(c0 c0Var, ByteString byteString) {
            this.f83460a = c0Var;
            this.f83461b = byteString;
        }

        @Override // o.h0
        public long a() {
            return this.f83461b.size();
        }

        @Override // o.h0
        @Nullable
        public c0 b() {
            return this.f83460a;
        }

        @Override // o.h0
        public void j(p.d dVar) {
            dVar.B(this.f83461b);
        }
    }

    /* compiled from: RequestBody.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class b extends h0 {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c0 f83462a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f83463b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ byte[] f83464c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f83465d;

        public b(c0 c0Var, int i2, byte[] bArr, int i3) {
            this.f83462a = c0Var;
            this.f83463b = i2;
            this.f83464c = bArr;
            this.f83465d = i3;
        }

        @Override // o.h0
        public long a() {
            return this.f83463b;
        }

        @Override // o.h0
        @Nullable
        public c0 b() {
            return this.f83462a;
        }

        @Override // o.h0
        public void j(p.d dVar) {
            dVar.write(this.f83464c, this.f83465d, this.f83463b);
        }
    }

    /* compiled from: RequestBody.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class c extends h0 {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c0 f83466a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ File f83467b;

        public c(c0 c0Var, File file) {
            this.f83466a = c0Var;
            this.f83467b = file;
        }

        @Override // o.h0
        public long a() {
            return this.f83467b.length();
        }

        @Override // o.h0
        @Nullable
        public c0 b() {
            return this.f83466a;
        }

        @Override // o.h0
        public void j(p.d dVar) {
            p.r j2 = p.k.j(this.f83467b);
            try {
                dVar.v(j2);
                if (j2 != null) {
                    j2.close();
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    if (j2 != null) {
                        try {
                            j2.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            }
        }
    }

    public static h0 c(@Nullable c0 c0Var, File file) {
        Objects.requireNonNull(file, "file == null");
        return new c(c0Var, file);
    }

    public static h0 d(@Nullable c0 c0Var, String str) {
        Charset charset = StandardCharsets.UTF_8;
        if (c0Var != null && (charset = c0Var.a()) == null) {
            charset = StandardCharsets.UTF_8;
            c0Var = c0.d(((Object) c0Var) + "; charset=utf-8");
        }
        return f(c0Var, str.getBytes(charset));
    }

    public static h0 e(@Nullable c0 c0Var, ByteString byteString) {
        return new a(c0Var, byteString);
    }

    public static h0 f(@Nullable c0 c0Var, byte[] bArr) {
        return g(c0Var, bArr, 0, bArr.length);
    }

    public static h0 g(@Nullable c0 c0Var, byte[] bArr, int i2, int i3) {
        Objects.requireNonNull(bArr, "content == null");
        o.l0.e.e(bArr.length, i2, i3);
        return new b(c0Var, i3, bArr, i2);
    }

    public long a() {
        return -1L;
    }

    @Nullable
    public abstract c0 b();

    public boolean h() {
        return false;
    }

    public boolean i() {
        return false;
    }

    public abstract void j(p.d dVar);
}

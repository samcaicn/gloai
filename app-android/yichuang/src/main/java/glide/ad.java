package glide;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import java.util.Objects;
import javax.annotation.Nullable;

/* compiled from: ResponseBody.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class ad implements Closeable {
    private Reader a;

    @Nullable
    public abstract v a();

    public abstract long b();

    public abstract g.e c();

    public final InputStream d() {
        return c().h();
    }

    public final Reader e() {
        Reader reader = this.a;
        if (reader != null) {
            return reader;
        }
        a aVar = new a(c(), g());
        this.a = aVar;
        return aVar;
    }

    public final String f() throws IOException {
        g.e c = c();
        try {
            return c.a(glide.a_.c_.a(c, g()));
        } finally {
            glide.a_.c_.a(c);
        }
    }

    private Charset g() {
        v a2 = a();
        return a2 != null ? a2.a(glide.a_.c_.f1421e) : glide.a_.c_.f1421e;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        glide.a_.c_.a(c());
    }

    public static ad a(@Nullable v vVar, byte[] bArr) {
        return a(vVar, bArr.length, new g.c().c(bArr));
    }

    public static ad a(@Nullable v vVar, long j, g.e eVar) {
        g.e eVar2 = (g.e) ZeusTransformUtils.wrapperContextForParams(eVar, g.e.class, "com.byted.broadcast.lite");
        Objects.requireNonNull(eVar2, "source == null");
        return new ad(j, eVar2) { // from class: glide.ad.1
            final /* synthetic */ long b;
            final /* synthetic */ g.e c;

            {
                this.c = (g.e) ZeusTransformUtils.wrapperContextForParams(eVar2, g.e.class, "com.byted.broadcast.lite");
            }

            @Override // glide.ad
            @Nullable
            public v a() {
                return v.this;
            }

            @Override // glide.ad
            public long b() {
                return this.b;
            }

            @Override // glide.ad
            public g.e c() {
                return this.c;
            }
        };
    }

    /* compiled from: ResponseBody.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class a extends Reader {
        private final g.e a;
        private final Charset b;
        private boolean c;

        /* renamed from: d, reason: collision with root package name */
        private Reader f1543d;

        a(g.e eVar, Charset charset) {
            this.a = (g.e) ZeusTransformUtils.wrapperContextForParams(eVar, g.e.class, "com.byted.broadcast.lite");
            this.b = charset;
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i, int i2) throws IOException {
            if (this.c) {
                throw new IOException("Stream closed");
            }
            Reader reader = this.f1543d;
            if (reader == null) {
                InputStreamReader inputStreamReader = new InputStreamReader(this.a.h(), glide.a_.c_.a(this.a, this.b));
                this.f1543d = inputStreamReader;
                reader = inputStreamReader;
            }
            return reader.read(cArr, i, i2);
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.c = true;
            Reader reader = this.f1543d;
            if (reader != null) {
                reader.close();
            } else {
                this.a.close();
            }
        }
    }
}

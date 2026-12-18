package glide;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Objects;
import javax.annotation.Nullable;

/* compiled from: RequestBody.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class ab {
    public long contentLength() throws IOException {
        return -1L;
    }

    @Nullable
    public abstract v contentType();

    public abstract void writeTo(g.d dVar) throws IOException;

    public static ab create(@Nullable v vVar, String str) {
        Charset charset = glide.a_.c_.f1421e;
        if (vVar != null && (charset = vVar.c()) == null) {
            charset = glide.a_.c_.f1421e;
            vVar = v.a(vVar + "; charset=utf-8");
        }
        return create(vVar, str.getBytes(charset));
    }

    public static ab create(@Nullable final v vVar, final g.f fVar) {
        return new ab() { // from class: glide.ab.1
            @Override // glide.ab
            @Nullable
            public v contentType() {
                return v.this;
            }

            @Override // glide.ab
            public long contentLength() throws IOException {
                return fVar.g();
            }

            @Override // glide.ab
            public void writeTo(g.d dVar) throws IOException {
                ((g.d) ZeusTransformUtils.wrapperContextForParams(dVar, g.d.class, "com.byted.broadcast.lite")).b(fVar);
            }
        };
    }

    public static ab create(@Nullable v vVar, byte[] bArr) {
        return create(vVar, bArr, 0, bArr.length);
    }

    public static ab create(@Nullable final v vVar, final byte[] bArr, final int i, final int i2) {
        Objects.requireNonNull(bArr, "content == null");
        glide.a_.c_.a(bArr.length, i, i2);
        return new ab() { // from class: glide.ab.2
            @Override // glide.ab
            @Nullable
            public v contentType() {
                return v.this;
            }

            @Override // glide.ab
            public long contentLength() {
                return i2;
            }

            @Override // glide.ab
            public void writeTo(g.d dVar) throws IOException {
                ((g.d) ZeusTransformUtils.wrapperContextForParams(dVar, g.d.class, "com.byted.broadcast.lite")).c(bArr, i, i2);
            }
        };
    }

    public static ab create(@Nullable final v vVar, final File file) {
        Objects.requireNonNull(file, "content == null");
        return new ab() { // from class: glide.ab.3
            @Override // glide.ab
            @Nullable
            public v contentType() {
                return v.this;
            }

            @Override // glide.ab
            public long contentLength() {
                return file.length();
            }

            @Override // glide.ab
            public void writeTo(g.d dVar) throws IOException {
                g.d dVar2 = (g.d) ZeusTransformUtils.wrapperContextForParams(dVar, g.d.class, "com.byted.broadcast.lite");
                g.s sVar = null;
                try {
                    sVar = g.l.a(file);
                    dVar2.a(sVar);
                } finally {
                    glide.a_.c_.a(sVar);
                }
            }
        };
    }
}

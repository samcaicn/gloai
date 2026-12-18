package glide;

import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import javax.annotation.Nullable;

/* compiled from: MultipartBody.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class w extends ab {
    public static final v a = v.a("multipart/mixed");
    public static final v b = v.a("multipart/alternative");
    public static final v c = v.a("multipart/digest");

    /* renamed from: d, reason: collision with root package name */
    public static final v f1598d = v.a("multipart/parallel");

    /* renamed from: e, reason: collision with root package name */
    public static final v f1599e = v.a("multipart/form-data");

    /* renamed from: f, reason: collision with root package name */
    private static final byte[] f1600f = {58, 32};

    /* renamed from: g, reason: collision with root package name */
    private static final byte[] f1601g = {13, 10};
    private static final byte[] h = {45, 45};
    private final g.f i;
    private final v j;
    private final v k;
    private final List<b> l;
    private long m;

    w(g.f fVar, v vVar, List<b> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.m = -1L;
        this.i = fVar;
        this.j = vVar;
        this.k = v.a(vVar + "; boundary=" + fVar.a());
        this.l = glide.a_.c_.a(list2);
    }

    @Override // glide.ab
    public v contentType() {
        return this.k;
    }

    @Override // glide.ab
    public long contentLength() throws IOException {
        long j = this.m;
        if (j != -1) {
            return j;
        }
        long a2 = a(null, true);
        this.m = a2;
        return a2;
    }

    @Override // glide.ab
    public void writeTo(g.d dVar) throws IOException {
        a((g.d) ZeusTransformUtils.wrapperContextForParams(dVar, g.d.class, "com.byted.broadcast.lite"), false);
    }

    private long a(@Nullable g.d dVar, boolean z) throws IOException {
        g.c cVar;
        g.d dVar2;
        g.d dVar3 = (g.d) ZeusTransformUtils.wrapperContextForParams(dVar, g.d.class, "com.byted.broadcast.lite");
        if (z) {
            g.c cVar2 = new g.c();
            cVar = cVar2;
            dVar2 = cVar2;
        } else {
            cVar = null;
            dVar2 = dVar3;
        }
        int size = this.l.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            b bVar = (b) ZeusTransformUtils.preCheckCast(this.l.get(i), b.class, "com.byted.broadcast.lite");
            s sVar = bVar.a;
            ab abVar = bVar.b;
            dVar2.c(h);
            dVar2.b(this.i);
            dVar2.c(f1601g);
            if (sVar != null) {
                int a2 = sVar.a();
                for (int i2 = 0; i2 < a2; i2++) {
                    dVar2.b(sVar.a(i2)).c(f1600f).b(sVar.b(i2)).c(f1601g);
                }
            }
            v contentType = abVar.contentType();
            if (contentType != null) {
                dVar2.b("Content-Type: ").b(contentType.toString()).c(f1601g);
            }
            long contentLength = abVar.contentLength();
            if (contentLength != -1) {
                dVar2.b("Content-Length: ").n(contentLength).c(f1601g);
            } else if (z) {
                cVar.v();
                return -1L;
            }
            byte[] bArr = f1601g;
            dVar2.c(bArr);
            if (z) {
                j += contentLength;
            } else {
                abVar.writeTo(dVar2);
            }
            dVar2.c(bArr);
        }
        byte[] bArr2 = h;
        dVar2.c(bArr2);
        dVar2.b(this.i);
        dVar2.c(bArr2);
        dVar2.c(f1601g);
        if (!z) {
            return j;
        }
        long b2 = j + cVar.b();
        cVar.v();
        return b2;
    }

    /* compiled from: MultipartBody.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class b {

        @Nullable
        final s a;
        final ab b;

        public static b a(@Nullable s sVar, ab abVar) {
            Objects.requireNonNull(abVar, "body == null");
            if (sVar != null && sVar.a(DownloadUtils.CONTENT_TYPE) != null) {
                throw new IllegalArgumentException("Unexpected header: Content-Type");
            }
            if (sVar != null && sVar.a(DownloadUtils.CONTENT_LENGTH) != null) {
                throw new IllegalArgumentException("Unexpected header: Content-Length");
            }
            return new b(sVar, abVar);
        }

        private b(@Nullable s sVar, ab abVar) {
            this.a = sVar;
            this.b = abVar;
        }
    }

    /* compiled from: MultipartBody.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a {
        private final g.f a;
        private v b;
        private final List<b> c;

        public a() {
            this(UUID.randomUUID().toString());
        }

        public a(String str) {
            this.b = w.a;
            this.c = new ArrayList();
            this.a = g.f.a(str);
        }

        public a a(v vVar) {
            Objects.requireNonNull(vVar, "type == null");
            if (!vVar.a().equals("multipart")) {
                throw new IllegalArgumentException("multipart != " + vVar);
            }
            this.b = vVar;
            return this;
        }

        public a a(@Nullable s sVar, ab abVar) {
            return a(b.a(sVar, abVar));
        }

        public a a(b bVar) {
            Objects.requireNonNull(bVar, "part == null");
            this.c.add(bVar);
            return this;
        }

        public w a() {
            if (this.c.isEmpty()) {
                throw new IllegalStateException("Multipart body must have at least one part.");
            }
            return new w(this.a, this.b, this.c);
        }
    }
}

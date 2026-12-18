package glide;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;

/* compiled from: FormBody.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class q extends ab {
    private static final v a = v.a("application/x-www-form-urlencoded");
    private final List<String> b;
    private final List<String> c;

    q(List<String> list, List<String> list2) {
        List list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
        this.b = glide.a_.c_.a(list3);
        this.c = glide.a_.c_.a(list4);
    }

    @Override // glide.ab
    public v contentType() {
        return a;
    }

    @Override // glide.ab
    public long contentLength() {
        return a(null, true);
    }

    @Override // glide.ab
    public void writeTo(g.d dVar) throws IOException {
        a((g.d) ZeusTransformUtils.wrapperContextForParams(dVar, g.d.class, "com.byted.broadcast.lite"), false);
    }

    private long a(@Nullable g.d dVar, boolean z) {
        g.c c;
        g.d dVar2 = (g.d) ZeusTransformUtils.wrapperContextForParams(dVar, g.d.class, "com.byted.broadcast.lite");
        if (z) {
            c = new g.c();
        } else {
            c = dVar2.c();
        }
        int size = this.b.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                c.k(38);
            }
            c.b((String) ZeusTransformUtils.preCheckCast(this.b.get(i), String.class, "com.byted.broadcast.lite"));
            c.k(61);
            c.b((String) ZeusTransformUtils.preCheckCast(this.c.get(i), String.class, "com.byted.broadcast.lite"));
        }
        if (!z) {
            return 0L;
        }
        long b = c.b();
        c.v();
        return b;
    }

    /* compiled from: FormBody.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a {
        private final List<String> a;
        private final List<String> b;
        private final Charset c;

        public a() {
            this(null);
        }

        public a(Charset charset) {
            this.a = new ArrayList();
            this.b = new ArrayList();
            this.c = charset;
        }

        public a a(String str, String str2) {
            Objects.requireNonNull(str, "name == null");
            Objects.requireNonNull(str2, "value == null");
            this.a.add(t.a(str, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true, this.c));
            this.b.add(t.a(str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true, this.c));
            return this;
        }

        public q a() {
            return new q(this.a, this.b);
        }
    }
}

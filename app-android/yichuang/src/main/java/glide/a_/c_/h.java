package glide.a_.c_;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import glide.ad;
import glide.v_;
import javax.annotation.Nullable;

/* compiled from: RealResponseBody.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class h extends ad {

    @Nullable
    private final String a;
    private final long b;
    private final g.e c;

    public h(@Nullable String str, long j, g.e eVar) {
        g.e eVar2 = (g.e) ZeusTransformUtils.wrapperContextForParams(eVar, g.e.class, "com.byted.broadcast.lite");
        this.a = str;
        this.b = j;
        this.c = eVar2;
    }

    @Override // glide.ad
    public v a() {
        String str = this.a;
        if (str != null) {
            return v.a(str);
        }
        return null;
    }

    @Override // glide.ad
    public long b() {
        return this.b;
    }

    @Override // glide.ad
    public g.e c() {
        return this.c;
    }
}

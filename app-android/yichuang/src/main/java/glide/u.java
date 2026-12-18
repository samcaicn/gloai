package glide;

import java.io.IOException;
import javax.annotation.Nullable;

/* compiled from: Interceptor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public interface u {

    /* compiled from: Interceptor.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface a {
        aa a();

        ac a(aa aaVar) throws IOException;

        @Nullable
        i b();

        int c();

        e call();

        int d();

        int e();
    }

    ac intercept(a aVar) throws IOException;
}

package ms.bd.c;

import java.util.Arrays;
import ms.bd.c.b;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
final class g1 extends b.a {
    @Override // ms.bd.c.b.a
    public Object a(int i, long j, String str, Object obj) throws Throwable {
        Throwable c = n3.a().c();
        return c != null ? Arrays.toString(c.getStackTrace()) : "";
    }
}

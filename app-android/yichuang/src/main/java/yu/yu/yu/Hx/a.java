package yu.yu.yu.Hx;

import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public final class a {
    public final b d;
    public int a = -1;
    public int b = -1;
    public String c = null;
    public final Map<String, String> e = new HashMap();

    public a(String str) {
        yu.yu.yu.ab.d.e("report protocol=%d", Integer.valueOf(yu.yu.yu.ZP.a.f ? 1 : 0));
        this.d = yu.yu.yu.ZP.a.f ? new c(str) : new d();
    }

    public static a a(String str) {
        return new a(str);
    }
}

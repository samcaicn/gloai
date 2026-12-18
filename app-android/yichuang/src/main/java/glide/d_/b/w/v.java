package glide.d_.b.w;

import android.content.Context;
import android.text.TextUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class v {
    public String a = null;
    public String b = null;

    public v(Context context) {
    }

    public String a() {
        if (!TextUtils.isEmpty(this.a) && !"0".equals(this.a)) {
            return this.a;
        }
        if (!TextUtils.isEmpty(this.b) && !"0".equals(this.b)) {
            return this.b;
        }
        String f2 = glide.d_.b.n.b().f();
        this.a = f2;
        if (!TextUtils.isEmpty(f2) && !"0".equals(this.a)) {
            return this.a;
        }
        String g = u.b().g();
        this.b = g;
        return g;
    }

    public void b(String str) {
        this.a = str;
        u.b().i(str);
    }

    public boolean c() {
        return this.a != null;
    }
}

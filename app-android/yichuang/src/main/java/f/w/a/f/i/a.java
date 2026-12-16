package f.w.a.f.i;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import o.a0;
import o.g0;
import o.i0;

/* compiled from: HttpCacheInterceptor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a implements a0 {
    public i0 a(@NonNull a0.a aVar) {
        g0 S = aVar.S();
        i0 c = aVar.c(S);
        if (!TextUtils.isEmpty(c.L("Cache-Control"))) {
            return c;
        }
        String iVar = S.b().toString();
        if (TextUtils.isEmpty(iVar)) {
            return c;
        }
        i0.a R = c.R();
        R.i("Cache-Control", iVar);
        R.q("Pragma");
        return R.c();
    }
}

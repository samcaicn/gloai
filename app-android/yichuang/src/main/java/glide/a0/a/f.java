package glide.a0.a;

import android.os.Build;
import com.volcengine.zeus.flipped.FlippedV2Impl;
import glide.a0.a.n.a;
import glide.a0.a.n.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class f {
    public static void a() {
        c aVar;
        int i2 = Build.VERSION.SDK_INT;
        boolean z = false;
        if (i2 >= 30 || (i2 == 29 && Build.VERSION.PREVIEW_SDK_INT > 0)) {
            aVar = new FlippedV2Impl();
        } else {
            if (i2 >= 28 || (i2 == 27 && Build.VERSION.PREVIEW_SDK_INT > 0)) {
                z = true;
            }
            if (z) {
                aVar = new glide.a0.a.n.b();
            } else {
                aVar = new a();
            }
        }
        aVar.invokeHiddenApiRestrictions();
    }
}

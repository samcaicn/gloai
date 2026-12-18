package glide.c_.b.h;

import android.content.Context;
import cn.sharesdk.onekeyshare.BuildConfig;
import com.ta.utdid2.device.UTDevice;
import glide.c_.b.c.c;
import glide.c_.b.j.d;
import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class b {
    public static b b;
    public Context a;

    public static b a() {
        if (b == null) {
            b = new b();
        }
        return b;
    }

    public static boolean e() {
        String[] strArr = {"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su"};
        for (int i = 0; i < 10; i++) {
            if (new File(strArr[i]).exists()) {
                return true;
            }
        }
        return false;
    }

    public void b(Context context, c cVar) {
        this.a = context.getApplicationContext();
    }

    public Context c() {
        return this.a;
    }

    public c d() {
        return c.f();
    }

    public String f() {
        try {
            return UTDevice.getUtdid(this.a);
        } catch (Throwable th) {
            d.b(th);
            glide.c_.b.a.k.a.d("third", "GetUtdidEx", th);
            return BuildConfig.FLAVOR;
        }
    }
}

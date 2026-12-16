package f.d.b.s;

import android.os.Handler;
import android.text.TextUtils;
import f.d.b.n;
import f.d.b.u.p;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class c extends a {
    public c(Handler handler, long j, long j2) {
        super(handler, j, j2);
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        if (n.q().c()) {
            p.a("[DeviceIdTask] did is done, stop check.");
            return;
        }
        String f2 = n.b().f();
        if (TextUtils.isEmpty(f2) || "0".equals(f2)) {
            b(d());
            str = "[DeviceIdTask] did is null, continue check.";
        } else {
            n.q().b(f2);
            str = "[DeviceIdTask] did is " + f2;
        }
        p.a(str);
    }
}

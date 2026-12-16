package yu.yu.yu.z;

import java.text.SimpleDateFormat;
import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public class e {
    public final long a;
    public final yu.yu.yu.Vb.d b = null;

    public e(yu.yu.yu.Vb.d dVar) {
        long a = yu.yu.yu.nz.a.a("last_forbid_day", 0L);
        this.a = a;
        a("get LAST_FORBID_TIME[%d]，watcherMode=%b", Long.valueOf(a), Boolean.valueOf(yu.yu.yu.ZP.a.e));
    }

    public final void a(String str, Object... objArr) {
        yu.yu.yu.ab.d.a(str, objArr);
    }

    public final void b() {
        yu.yu.yu.nz.a.b("last_forbid_day", 0L);
        yu.yu.yu.nz.a.a("launch_times", 0);
        yu.yu.yu.nz.a.a("forbid_times", 0);
    }

    public final boolean a() {
        if (this.a == 0 || Long.parseLong(new SimpleDateFormat("yyyyMMdd", Locale.ROOT).format(Long.valueOf(System.currentTimeMillis()))) - this.a <= 0) {
            return true;
        }
        b();
        yu.yu.yu.ZP.a.g = false;
        yu.yu.yu.ab.d.a(5, "forbidden release!");
        yu.yu.yu.Vb.d dVar = this.b;
        if (dVar != null) {
            dVar.a();
        }
        return false;
    }
}

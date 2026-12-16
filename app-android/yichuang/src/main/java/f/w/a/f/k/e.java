package f.w.a.f.k;

import android.net.wifi.WifiManager;
import com.six.common.app.CommonApp;
import f.w.a.f.k.f;

/* compiled from: NetworkUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class e {
    public static boolean a() {
        return ((WifiManager) CommonApp.e().getApplicationContext().getSystemService("wifi")).isWifiEnabled();
    }

    public static boolean b() {
        f.a a = f.a("ping -c 1 -w 1 223.5.5.5", false);
        boolean z = a.a == 0;
        if (a.c != null) {
            f.t.a.f.b("isAvailableByPing errorMsg" + a.c);
        }
        if (a.b != null) {
            f.t.a.f.b("isAvailableByPing successMsg" + a.b);
        }
        return z;
    }

    public static boolean c() {
        return a() && b();
    }
}

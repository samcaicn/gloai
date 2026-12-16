package e.b.a.m;

import android.content.Context;
import android.content.SharedPreferences;

/* compiled from: PrivateAgreement.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class m {
    public static boolean a;
    public static e.b.a.m.a<SharedPreferences> b = new a();

    /* compiled from: PrivateAgreement.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class a extends e.b.a.m.a<SharedPreferences> {
        @Override // e.b.a.m.a
        public SharedPreferences a(Object[] objArr) {
            return ((Context) objArr[0]).getSharedPreferences("ug_install_settings_pref", 0);
        }
    }

    public static boolean a(Context context) {
        if (context == null) {
            return false;
        }
        if (a) {
            return true;
        }
        return b.b(context).getBoolean("_install_started_v2", false);
    }
}

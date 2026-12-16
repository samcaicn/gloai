package ca.da.ca.ja;

import android.content.Context;
import android.content.SharedPreferences;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: PrivateAgreement.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f386a;

    /* renamed from: b, reason: collision with root package name */
    public static ca.da.ca.ja.a<SharedPreferences> f387b = new a();

    /* compiled from: PrivateAgreement.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class a extends ca.da.ca.ja.a<SharedPreferences> {
        @Override // ca.da.ca.ja.a
        public SharedPreferences a(Object[] objArr) {
            return ((Context) ZeusTransformUtils.preCheckCast(objArr[0], Context.class, "com.byted.broadcast.lite")).getSharedPreferences("ug_install_settings_pref", 0);
        }
    }

    public static boolean a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return false;
        }
        if (f386a) {
            return true;
        }
        return ((SharedPreferences) ZeusTransformUtils.preCheckCast(f387b.b(context2), SharedPreferences.class, "com.byted.broadcast.lite")).getBoolean("_install_started_v2", false);
    }
}

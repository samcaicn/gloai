package ca.da.da;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Pair;
import ca.da.da.n;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: HWOaidImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class h implements n {

    /* renamed from: a, reason: collision with root package name */
    public static final ca.da.da.b<Boolean> f410a = new a();

    /* compiled from: HWOaidImpl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class a extends ca.da.da.b<Boolean> {
        @Override // ca.da.da.b
        public Boolean a(Object[] objArr) {
            return Boolean.valueOf(ca.da.ca.ha.b.a((Context) ZeusTransformUtils.preCheckCast(objArr[0], Context.class, "com.byted.broadcast.lite"), "com.huawei.hwid"));
        }
    }

    /* compiled from: HWOaidImpl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class b extends n.a {

        /* renamed from: c, reason: collision with root package name */
        public long f411c = 0;
    }

    public static boolean c(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return false;
        }
        return ((Boolean) ZeusTransformUtils.preCheckCast(f410a.b(context2), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    @Override // ca.da.da.n
    public n.a a(Context context) {
        String string;
        String string2;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        b bVar = new b();
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                string = Settings.Global.getString(context2.getContentResolver(), "pps_oaid");
                string2 = Settings.Global.getString(context2.getContentResolver(), "pps_track_limit");
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (!TextUtils.isEmpty(string)) {
                bVar.f417a = string;
                bVar.f418b = Boolean.parseBoolean(string2);
                bVar.f411c = 202003021704L;
                return bVar;
            }
        }
        Pair pair = (Pair) ZeusTransformUtils.preCheckCast(new v(context2, new Intent("com.uodis.opendevice.OPENIDS_SERVICE").setPackage("com.huawei.hwid"), new i()).a(), Pair.class, "com.byted.broadcast.lite");
        if (pair != null) {
            bVar.f417a = (String) ZeusTransformUtils.preCheckCast(pair.first, String.class, "com.byted.broadcast.lite");
            bVar.f418b = ((Boolean) ZeusTransformUtils.preCheckCast(pair.second, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
            int i = 0;
            try {
                PackageInfo packageInfo = context2.getPackageManager().getPackageInfo("com.huawei.hwid", 0);
                if (packageInfo != null) {
                    i = packageInfo.versionCode;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            bVar.f411c = i;
        }
        return bVar;
    }

    @Override // ca.da.da.n
    public boolean b(Context context) {
        return c((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }
}

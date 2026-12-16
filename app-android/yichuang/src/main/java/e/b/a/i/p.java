package e.b.a.i;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import cn.sharesdk.onekeyshare.BuildConfig;
import org.json.JSONObject;

/* compiled from: PackageLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class p extends c {

    /* renamed from: e, reason: collision with root package name */
    public final Context f311e;

    /* renamed from: f, reason: collision with root package name */
    public final g f312f;

    public p(Context context, g gVar) {
        super(false, false);
        this.f311e = context;
        this.f312f = gVar;
    }

    @Override // e.b.a.i.c
    public boolean a(JSONObject jSONObject) {
        int i;
        String packageName = this.f311e.getPackageName();
        if (TextUtils.isEmpty(this.f312f.b.F())) {
            jSONObject.put("package", packageName);
        } else {
            e.b.a.m.r.c("has zijie pkg", null);
            jSONObject.put("package", this.f312f.b.F());
            jSONObject.put("real_package_name", packageName);
        }
        try {
            PackageInfo packageInfo = this.f311e.getPackageManager().getPackageInfo(packageName, 0);
            int i2 = packageInfo.versionCode;
            if (!TextUtils.isEmpty(this.f312f.b.C())) {
                jSONObject.put("app_version", this.f312f.b.C());
            } else {
                jSONObject.put("app_version", packageInfo.versionName);
            }
            if (!TextUtils.isEmpty(this.f312f.b.E())) {
                jSONObject.put("app_version_minor", this.f312f.b.E());
            } else {
                jSONObject.put("app_version_minor", BuildConfig.FLAVOR);
            }
            if (this.f312f.b.D() != 0) {
                jSONObject.put("version_code", this.f312f.b.D());
            } else {
                jSONObject.put("version_code", i2);
            }
            if (this.f312f.b.A() != 0) {
                jSONObject.put("update_version_code", this.f312f.b.A());
            } else {
                jSONObject.put("update_version_code", i2);
            }
            if (this.f312f.b.q() != 0) {
                jSONObject.put("manifest_version_code", this.f312f.b.q());
            } else {
                jSONObject.put("manifest_version_code", i2);
            }
            if (!TextUtils.isEmpty(this.f312f.b.f())) {
                jSONObject.put("app_name", this.f312f.b.f());
            }
            if (!TextUtils.isEmpty(this.f312f.k())) {
                jSONObject.put("tweaked_channel", this.f312f.k());
            }
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            if (applicationInfo != null && (i = applicationInfo.labelRes) > 0) {
                jSONObject.put("display_name", this.f311e.getString(i));
            }
            return true;
        } catch (Throwable th) {
            e.b.a.m.r.d(th);
            return true;
        }
    }
}

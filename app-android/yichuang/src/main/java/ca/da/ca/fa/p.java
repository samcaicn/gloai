package ca.da.ca.fa;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: PackageLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class p extends c {
    public final Context e;
    public final g f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Context context, g gVar) {
        super(false, false);
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.e = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.f = gVar;
    }

    @Override // ca.da.ca.fa.c
    public boolean a(JSONObject jSONObject) throws JSONException {
        int i;
        String packageName = this.e.getPackageName();
        if (TextUtils.isEmpty(this.f.f336b.C())) {
            jSONObject.put("package", packageName);
        } else {
            ca.da.ca.ja.r.a("has zijie pkg", (Throwable) null);
            jSONObject.put("package", this.f.f336b.C());
            jSONObject.put("real_package_name", packageName);
        }
        try {
            PackageInfo packageInfo = this.e.getPackageManager().getPackageInfo(packageName, 0);
            int i2 = packageInfo.versionCode;
            if (!TextUtils.isEmpty(this.f.f336b.w())) {
                jSONObject.put("app_version", this.f.f336b.w());
            } else {
                jSONObject.put("app_version", packageInfo.versionName);
            }
            if (!TextUtils.isEmpty(this.f.f336b.B())) {
                jSONObject.put("app_version_minor", this.f.f336b.B());
            } else {
                jSONObject.put("app_version_minor", "");
            }
            if (this.f.f336b.y() != 0) {
                jSONObject.put("version_code", this.f.f336b.y());
            } else {
                jSONObject.put("version_code", i2);
            }
            if (this.f.f336b.z() != 0) {
                jSONObject.put("update_version_code", this.f.f336b.z());
            } else {
                jSONObject.put("update_version_code", i2);
            }
            if (this.f.f336b.A() != 0) {
                jSONObject.put("manifest_version_code", this.f.f336b.A());
            } else {
                jSONObject.put("manifest_version_code", i2);
            }
            if (!TextUtils.isEmpty(this.f.f336b.v())) {
                jSONObject.put("app_name", this.f.f336b.v());
            }
            if (!TextUtils.isEmpty(this.f.j())) {
                jSONObject.put("tweaked_channel", this.f.j());
            }
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            if (applicationInfo != null && (i = applicationInfo.labelRes) > 0) {
                jSONObject.put("display_name", this.e.getString(i));
            }
            return true;
        } catch (Throwable th) {
            ca.da.ca.ja.r.a(th);
            return true;
        }
    }
}

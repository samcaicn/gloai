package e.b.a.i;

import android.content.Context;
import android.text.TextUtils;
import cn.sharesdk.onekeyshare.BuildConfig;
import org.json.JSONObject;

/* compiled from: ConfigLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class f extends c {

    /* renamed from: e, reason: collision with root package name */
    public final Context f291e;

    /* renamed from: f, reason: collision with root package name */
    public final g f292f;

    public f(Context context, g gVar) {
        super(false, false);
        this.f291e = context;
        this.f292f = gVar;
    }

    @Override // e.b.a.i.c
    public boolean a(JSONObject jSONObject) {
        jSONObject.put("sdk_version", 10065);
        jSONObject.put("sdk_version_code", e.b.a.m.r.f341c);
        jSONObject.put("sdk_version_name", "0.1.0-rc.15");
        jSONObject.put("channel", this.f292f.f());
        jSONObject.put("not_request_sender", this.f292f.b.r() ? 1 : 0);
        h.c(jSONObject, "aid", this.f292f.e());
        h.c(jSONObject, "release_build", this.f292f.b.w());
        h.c(jSONObject, "user_agent", this.f292f.f295e.getString("user_agent", null));
        h.c(jSONObject, "ab_sdk_version", this.f292f.f293c.getString("ab_sdk_version", BuildConfig.FLAVOR));
        String l = this.f292f.b.l();
        if (TextUtils.isEmpty(l)) {
            l = e.b.a.m.j.a(this.f291e, this.f292f);
        }
        h.c(jSONObject, "google_aid", l);
        String n = this.f292f.b.n();
        if (TextUtils.isEmpty(n)) {
            n = this.f292f.f295e.getString("app_language", null);
        }
        h.c(jSONObject, "app_language", n);
        String v = this.f292f.b.v();
        if (TextUtils.isEmpty(v)) {
            v = this.f292f.f295e.getString("app_region", null);
        }
        h.c(jSONObject, "app_region", v);
        String string = this.f292f.f293c.getString("app_track", null);
        if (!TextUtils.isEmpty(string)) {
            try {
                jSONObject.put("app_track", new JSONObject(string));
            } catch (Throwable th) {
                e.b.a.m.r.d(th);
            }
        }
        String string2 = this.f292f.f293c.getString("header_custom_info", null);
        if (string2 != null && string2.length() > 0) {
            try {
                JSONObject jSONObject2 = new JSONObject(string2);
                jSONObject2.remove("_debug_flag");
                jSONObject.put("custom", jSONObject2);
            } catch (Throwable th2) {
                e.b.a.m.r.d(th2);
            }
        }
        String string3 = this.f292f.f293c.getString("user_unique_id", null);
        if (TextUtils.isEmpty(string3)) {
            return true;
        }
        h.c(jSONObject, "user_unique_id", string3);
        return true;
    }
}

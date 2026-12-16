package ca.da.ca.fa;

import android.content.Context;
import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ConfigLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class f extends c {
    public final Context e;
    public final g f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, g gVar) {
        super(false, false);
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.e = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.f = gVar;
    }

    @Override // ca.da.ca.fa.c
    public boolean a(JSONObject jSONObject) throws JSONException {
        jSONObject.put("sdk_version", 10065);
        jSONObject.put("sdk_version_code", ca.da.ca.ja.r.f396c);
        jSONObject.put("sdk_version_name", "0.1.0-rc.15");
        jSONObject.put("channel", this.f.d());
        jSONObject.put("not_request_sender", this.f.f336b.e() ? 1 : 0);
        h.a(jSONObject, "aid", this.f.c());
        h.a(jSONObject, "release_build", this.f.f336b.d());
        h.a(jSONObject, "user_agent", this.f.e.getString("user_agent", null));
        h.a(jSONObject, "ab_sdk_version", this.f.f337c.getString("ab_sdk_version", ""));
        String k = this.f.f336b.k();
        if (TextUtils.isEmpty(k)) {
            k = ca.da.ca.ja.j.a(this.e, this.f);
        }
        h.a(jSONObject, "google_aid", k);
        String l = this.f.f336b.l();
        if (TextUtils.isEmpty(l)) {
            l = this.f.e.getString("app_language", null);
        }
        h.a(jSONObject, "app_language", l);
        String m = this.f.f336b.m();
        if (TextUtils.isEmpty(m)) {
            m = this.f.e.getString("app_region", null);
        }
        h.a(jSONObject, "app_region", m);
        String string = this.f.f337c.getString("app_track", null);
        if (!TextUtils.isEmpty(string)) {
            try {
                jSONObject.put("app_track", new JSONObject(string));
            } catch (Throwable th) {
                ca.da.ca.ja.r.a(th);
            }
        }
        String string2 = this.f.f337c.getString("header_custom_info", null);
        if (string2 != null && string2.length() > 0) {
            try {
                JSONObject jSONObject2 = new JSONObject(string2);
                jSONObject2.remove("_debug_flag");
                jSONObject.put("custom", jSONObject2);
            } catch (Throwable th2) {
                ca.da.ca.ja.r.a(th2);
            }
        }
        String string3 = this.f.f337c.getString("user_unique_id", null);
        if (TextUtils.isEmpty(string3)) {
            return true;
        }
        h.a(jSONObject, "user_unique_id", string3);
        return true;
    }
}

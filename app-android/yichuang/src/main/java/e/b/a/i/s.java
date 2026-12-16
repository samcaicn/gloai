package e.b.a.i;

import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONObject;

/* compiled from: ServerIdLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class s extends c {

    /* renamed from: e, reason: collision with root package name */
    public final g f313e;

    public s(Context context, g gVar, h hVar) {
        super(true, false, false);
        this.f313e = gVar;
    }

    @Override // e.b.a.i.c
    public boolean a(JSONObject jSONObject) {
        SharedPreferences sharedPreferences = this.f313e.f295e;
        String string = sharedPreferences.getString("bd_did", null);
        h.c(jSONObject, "bd_did", string);
        String string2 = sharedPreferences.getString("install_id", null);
        String string3 = sharedPreferences.getString(this.f313e.j(), null);
        h.c(jSONObject, "install_id", string2);
        h.c(jSONObject, "ssid", string3);
        long j = 0;
        long j2 = sharedPreferences.getLong("register_time", 0L);
        if ((e.b.a.m.t.f(string2) && (e.b.a.m.t.f(null) || e.b.a.m.t.f(string))) || j2 == 0) {
            j = j2;
        } else {
            this.f313e.f295e.edit().putLong("register_time", 0L).apply();
        }
        jSONObject.put("register_time", j);
        return true;
    }
}

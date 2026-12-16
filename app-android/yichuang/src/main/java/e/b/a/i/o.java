package e.b.a.i;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: OaidLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class o extends c {

    /* renamed from: e, reason: collision with root package name */
    public final Context f309e;

    /* renamed from: f, reason: collision with root package name */
    public final g f310f;

    public o(Context context, g gVar) {
        super(true, false);
        this.f309e = context;
        this.f310f = gVar;
    }

    @Override // e.b.a.i.c
    public boolean a(JSONObject jSONObject) {
        SharedPreferences sharedPreferences = this.f310f.f295e;
        Map c2 = e.b.b.g.c(this.f309e);
        if (c2 == null) {
            return false;
        }
        jSONObject.put("oaid", new JSONObject(c2));
        return true;
    }
}

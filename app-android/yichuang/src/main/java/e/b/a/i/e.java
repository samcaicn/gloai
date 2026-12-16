package e.b.a.i;

import android.text.TextUtils;
import org.json.JSONObject;

/* compiled from: CdidLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class e extends c {

    /* renamed from: e, reason: collision with root package name */
    public final g f290e;

    public e(g gVar) {
        super(true, false);
        this.f290e = gVar;
    }

    @Override // e.b.a.i.c
    public boolean a(JSONObject jSONObject) {
        String a = e.b.b.g.a(this.f290e.f295e);
        if (TextUtils.isEmpty(a)) {
            return false;
        }
        jSONObject.put("cdid", a);
        return true;
    }
}

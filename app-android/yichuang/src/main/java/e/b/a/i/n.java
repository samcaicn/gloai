package e.b.a.i;

import android.annotation.SuppressLint;
import android.content.Context;
import org.json.JSONObject;

/* compiled from: NewUserModeLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class n extends c {

    /* renamed from: e, reason: collision with root package name */
    public Context f308e;

    public n(Context context) {
        super(true, false);
        this.f308e = context;
    }

    @Override // e.b.a.i.c
    @SuppressLint({"MissingPermission"})
    public boolean a(JSONObject jSONObject) {
        j.b(this.f308e);
        if (!e.b.a.m.r.b) {
            return true;
        }
        e.b.a.m.r.c("new user mode = false", null);
        return true;
    }
}

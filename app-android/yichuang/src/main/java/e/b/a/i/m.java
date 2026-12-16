package e.b.a.i;

import android.annotation.SuppressLint;
import android.content.Context;
import com.bytedance.apm.common.utility.NetworkUtils;
import org.json.JSONObject;

/* compiled from: NetLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class m extends c {

    /* renamed from: e, reason: collision with root package name */
    public final Context f307e;

    public m(Context context) {
        super(true, true);
        this.f307e = context;
    }

    @Override // e.b.a.i.c
    @SuppressLint({"MissingPermission"})
    public boolean a(JSONObject jSONObject) {
        h.c(jSONObject, "access", NetworkUtils.c(this.f307e));
        return true;
    }
}

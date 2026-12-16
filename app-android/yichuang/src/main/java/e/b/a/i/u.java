package e.b.a.i;

import android.content.Context;
import android.telephony.TelephonyManager;
import cn.sharesdk.onekeyshare.BuildConfig;
import org.json.JSONObject;

/* compiled from: SimCountryLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class u extends c {

    /* renamed from: f, reason: collision with root package name */
    public static volatile String f315f;

    /* renamed from: e, reason: collision with root package name */
    public final Context f316e;

    public u(Context context) {
        super(true, false);
        this.f316e = context;
    }

    @Override // e.b.a.i.c
    public boolean a(JSONObject jSONObject) {
        if (f315f == null) {
            f315f = ((TelephonyManager) this.f316e.getSystemService("phone")).getSimCountryIso();
            if (f315f == null) {
                f315f = BuildConfig.FLAVOR;
            }
        }
        h.c(jSONObject, "sim_region", f315f);
        return true;
    }
}

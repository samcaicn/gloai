package e.b.a.i;

import android.content.Context;
import android.telephony.TelephonyManager;
import cn.sharesdk.onekeyshare.BuildConfig;
import org.json.JSONObject;

/* compiled from: DeviceParamsLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class i extends c {
    public static volatile String g;
    public static volatile String h;

    /* renamed from: e, reason: collision with root package name */
    public final Context f301e;

    /* renamed from: f, reason: collision with root package name */
    public final h f302f;

    public i(Context context, h hVar) {
        super(false, false);
        this.f301e = context;
        this.f302f = hVar;
    }

    @Override // e.b.a.i.c
    public boolean a(JSONObject jSONObject) {
        if (g == null || h == null) {
            TelephonyManager telephonyManager = (TelephonyManager) this.f301e.getSystemService("phone");
            if (telephonyManager != null) {
                g = telephonyManager.getNetworkOperatorName();
                h = telephonyManager.getNetworkOperator();
            } else {
                g = BuildConfig.FLAVOR;
                h = BuildConfig.FLAVOR;
            }
            h.c(jSONObject, "carrier", g);
            h.c(jSONObject, "mcc_mnc", h);
        }
        h.c(jSONObject, "clientudid", ((e.b.a.m.f) this.f302f.g).a());
        h.c(jSONObject, "openudid", ((e.b.a.m.f) this.f302f.g).b(false));
        j.b(this.f301e);
        return true;
    }
}

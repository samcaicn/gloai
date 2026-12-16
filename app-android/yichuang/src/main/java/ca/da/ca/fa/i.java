package ca.da.ca.fa;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: DeviceParamsLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class i extends c {
    public static volatile String g;
    public static volatile String h;
    public final Context e;
    public final h f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Context context, h hVar) {
        super(false, false);
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.e = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.f = hVar;
    }

    @Override // ca.da.ca.fa.c
    public boolean a(JSONObject jSONObject) throws JSONException, SecurityException {
        if (g == null || h == null) {
            TelephonyManager telephonyManager = (TelephonyManager) ZeusTransformUtils.preCheckCast(this.e.getSystemService("phone"), TelephonyManager.class, "com.byted.broadcast.lite");
            if (telephonyManager != null) {
                g = telephonyManager.getNetworkOperatorName();
                h = telephonyManager.getNetworkOperator();
            } else {
                g = "";
                h = "";
            }
            h.a(jSONObject, "carrier", g);
            h.a(jSONObject, "mcc_mnc", h);
        }
        h.a(jSONObject, "clientudid", ((ca.da.ca.ja.f) ZeusTransformUtils.preCheckCast(this.f.g, ca.da.ca.ja.f.class, "com.byted.broadcast.lite")).a());
        h.a(jSONObject, "openudid", ((ca.da.ca.ja.f) ZeusTransformUtils.preCheckCast(this.f.g, ca.da.ca.ja.f.class, "com.byted.broadcast.lite")).a(false));
        j.a(this.e);
        return true;
    }
}

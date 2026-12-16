package ca.da.ca.fa;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: SimCountryLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class u extends c {
    public static volatile String f;
    public final Context e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(Context context) {
        super(true, false);
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.e = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
    }

    @Override // ca.da.ca.fa.c
    public boolean a(JSONObject jSONObject) throws JSONException {
        if (f == null) {
            f = ((TelephonyManager) ZeusTransformUtils.preCheckCast(this.e.getSystemService("phone"), TelephonyManager.class, "com.byted.broadcast.lite")).getSimCountryIso();
            if (f == null) {
                f = "";
            }
        }
        h.a(jSONObject, "sim_region", f);
        return true;
    }
}

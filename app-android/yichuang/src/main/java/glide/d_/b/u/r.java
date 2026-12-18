package glide.d_.b.u;

import android.text.TextUtils;
import com.apm.insight.CrashType;
import com.apm.insight.entity.Header;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class r {
    public static void a(glide.d_.b.k.a aVar, Header header, CrashType crashType) {
        if (aVar != null) {
            b(aVar.I(), header, crashType);
        }
    }

    public static void b(JSONObject jSONObject, Header header, CrashType crashType) {
        if (jSONObject == null || crashType == null) {
            return;
        }
        long optLong = jSONObject.optLong("crash_time");
        String a = glide.d_.b.n.q().a();
        if (optLong <= 0 || TextUtils.isEmpty(crashType.getName())) {
            return;
        }
        try {
            String str = "android__" + a + "_" + optLong + "_" + crashType;
            if (header == null || (jSONObject = header.s()) != null) {
                jSONObject.put("unique_key", str);
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }
}

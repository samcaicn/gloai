package f.c.b.f.f;

import android.content.Context;
import cn.sharesdk.onekeyshare.BuildConfig;
import f.c.b.f.e;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class c extends e {
    @Override // f.c.b.f.e
    public f.c.b.f.b b(Context context, String str) {
        return d(context, str, "https://mcgw.alipay.com/sdklog.do", true);
    }

    @Override // f.c.b.f.e
    public String f(String str, JSONObject jSONObject) {
        return str;
    }

    @Override // f.c.b.f.e
    public Map<String, String> h(boolean z, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("msp-gzip", String.valueOf(z));
        hashMap.put("content-type", "application/octet-stream");
        hashMap.put("des-mode", "CBC");
        return hashMap;
    }

    @Override // f.c.b.f.e
    public JSONObject i() {
        return null;
    }

    @Override // f.c.b.f.e
    public String n() {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("api_name", "/sdk/log");
        hashMap.put("api_version", "1.0.0");
        HashMap<String, String> hashMap2 = new HashMap<>();
        hashMap2.put("log_v", BuildConfig.VERSION_NAME);
        return g(hashMap, hashMap2);
    }
}

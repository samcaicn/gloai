package yu.yu.yu.ab.yu;

import android.text.TextUtils;
import android.util.Base64;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public final class g {
    public static volatile yu.yu.yu.ab.yu.a a;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
    public static class a implements yu.yu.yu.ab.yu.b {
        public final d a;
        public final String b;

        public a(d dVar, String str) {
            this.a = dVar;
            this.b = str;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
    public static class b implements yu.yu.yu.ab.yu.b {
        public final String a;
        public String b = "";
        public String c = "";
        public final byte[] d;
        public final yu.yu.yu.ab.yu.a e;
        public final d f;

        public b(String str, yu.yu.yu.ab.yu.a aVar, d dVar) {
            this.a = str;
            this.f = dVar;
            this.e = aVar;
            this.d = Base64.decode(str, 2);
        }
    }

    public static void a(String str, String str2, String str3, String str4, d dVar) {
        yu.yu.yu.ab.yu.a aVar;
        String string = yu.yu.yu.nz.a.a ? yu.yu.yu.nz.a.b.getString(str + "_iotcore_info", "") : "";
        boolean isEmpty = TextUtils.isEmpty(string);
        if (isEmpty) {
            string = "eyJkayI6InZTZ2hMdXRKYnRZMjZ0bmYxVGtmTmg5WkdDWk1RVjBVUlQxRHQ3a3MiLCJkcyI6InNKZmV1YUdvWUlKSXZWclYiLCJjb3JlX2lkIjoiYWN6d3B1dCIsImVuZF9wb2ludCI6ImFjendwdXQuaW90Lmd6LmJhaWR1YmNlLmNvbSIsImFkcF90eXBlIjoidGhpbmdpZHAiLCJhbGdvcml0aG0iOiJNRDUifQ==";
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(Base64.decode(string, 2)));
            String string2 = jSONObject.getString("dk");
            String string3 = jSONObject.getString("ds");
            String string4 = jSONObject.getString("core_id");
            String string5 = jSONObject.getString("end_point");
            String optString = jSONObject.optString("adp_type", "thingidp");
            String optString2 = jSONObject.optString("algorithm", "MD5");
            if (isEmpty) {
                aVar = new yu.yu.yu.ab.yu.a(str);
            } else {
                if (a == null) {
                    a = new yu.yu.yu.ab.yu.a(str);
                }
                aVar = a;
            }
            aVar.h = string4;
            StringBuilder sb = new StringBuilder();
            sb.append("ssl://");
            sb.append(string5);
            sb.append(":1884");
            aVar.c = sb.toString();
            if (!TextUtils.isEmpty(optString)) {
                aVar.l = optString;
            }
            if (!TextUtils.isEmpty(optString2)) {
                aVar.k = optString2;
            }
            aVar.a = str3;
            aVar.b = string2;
            aVar.j = string3;
            aVar.d = "1.1.27";
            aVar.e = str4;
            aVar.a(isEmpty ? new b(str2, aVar, dVar) : new a(dVar, string2));
        } catch (Exception e) {
            yu.yu.yu.ab.d.a(5, e.toString());
        }
    }
}

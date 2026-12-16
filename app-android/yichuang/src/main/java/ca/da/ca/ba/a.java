package ca.da.ca.ba;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import ca.da.ca.da.c;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Api.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {

    /* renamed from: b, reason: collision with root package name */
    public static JSONObject f305b;

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f304a = {"GET", "POST"};

    /* renamed from: c, reason: collision with root package name */
    public static final String[] f306c = {"aid", "app_version", "tt_data", "device_id"};
    public static final String[] d = {"aid", "version_code", "ab_version", "iid", "device_platform"};

    static {
        new String[]{"tt_data", "device_platform"};
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str) || !com.apm.applog.a.c()) {
            return str;
        }
        Uri parse = Uri.parse(str);
        String query = parse.getQuery();
        ArrayList arrayList = new ArrayList();
        for (String str2 : f306c) {
            String queryParameter = parse.getQueryParameter(str2);
            if (!TextUtils.isEmpty(queryParameter)) {
                arrayList.add(new Pair(str2, queryParameter));
            }
        }
        Uri.Builder buildUpon = parse.buildUpon();
        buildUpon.clearQuery();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) ZeusTransformUtils.preCheckCast(it.next(), Pair.class, "com.byted.broadcast.lite");
            buildUpon.appendQueryParameter((String) ZeusTransformUtils.preCheckCast(pair.first, String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(pair.second, String.class, "com.byted.broadcast.lite"));
        }
        buildUpon.appendQueryParameter("tt_info", new String(Base64.encode(ca.da.ca.ha.b.a(query), 8)));
        return buildUpon.build().toString();
    }

    public static boolean a(int i) {
        return i >= 500 && i < 600;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0209 A[Catch: all -> 0x0212, TRY_ENTER, TryCatch #0 {all -> 0x0212, blocks: (B:78:0x01f1, B:80:0x0209, B:81:0x0211), top: B:77:0x01f1 }] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v15, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(int r9, java.lang.String r10, java.util.HashMap<java.lang.String, java.lang.String> r11, byte[] r12) throws ca.da.ca.ga.b {
        /*
            Method dump skipped, instructions count: 544
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ca.da.ca.ba.a.a(int, java.lang.String, java.util.HashMap, byte[]):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int a(java.lang.String[] r11, byte[] r12, ca.da.ca.fa.g r13) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ca.da.ca.ba.a.a(java.lang.String[], byte[], ca.da.ca.fa.g):int");
    }

    public static void a(JSONObject jSONObject) {
        try {
            long optLong = jSONObject.optLong("server_time");
            if (optLong > 0) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("server_time", optLong);
                jSONObject2.put("local_time", System.currentTimeMillis() / 1000);
                f305b = jSONObject2;
            }
        } catch (Exception unused) {
        }
    }

    public static HashMap<String, String> a() {
        HashMap<String, String> hashMap = new HashMap<>(4);
        if (com.apm.applog.a.c()) {
            hashMap.put("Content-Type", "application/octet-stream;tt-data=a");
            hashMap.put("Content-Encoding", "gzip");
        } else {
            hashMap.put("Content-Type", "application/json; charset=utf-8");
        }
        return hashMap;
    }

    public static boolean a(c cVar, JSONObject jSONObject, String str) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("header", cVar.f.d());
            JSONArray jSONArray = new JSONArray();
            if (jSONObject != null) {
                jSONArray.put(jSONObject);
            }
            jSONObject2.put("event_v3", jSONArray);
        } catch (JSONException unused) {
        }
        HashMap<String, String> a2 = a();
        a2.put("Cookie", str);
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("https://databyterangers.com.cn");
            sb.append("/simulator/mobile/log");
            if (!new JSONObject(a(1, sb.toString(), a2, ca.da.ca.ha.b.a(jSONObject2.toString()))).getJSONObject("data").getBoolean("keep")) {
                com.apm.applog.a.a(cVar.f.a()).a(false, str);
            }
            return true;
        } catch (Exception unused2) {
            return false;
        }
    }
}

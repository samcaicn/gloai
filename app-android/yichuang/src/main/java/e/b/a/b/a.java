package e.b.a.b;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Api.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class a {
    public static JSONObject b;
    public static final String[] a = {"GET", "POST"};

    /* renamed from: c, reason: collision with root package name */
    public static final String[] f266c = {"aid", "app_version", "tt_data", "device_id"};

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f267d = {"aid", "version_code", "ab_version", "iid", "device_platform"};

    /* JADX WARN: Removed duplicated region for block: B:31:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int a(java.lang.String[] r11, byte[] r12, e.b.a.i.g r13) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e.b.a.b.a.a(java.lang.String[], byte[], e.b.a.i.g):int");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01c1 A[Catch: all -> 0x01c4, TRY_ENTER, TryCatch #1 {all -> 0x01c4, blocks: (B:78:0x01ad, B:80:0x01c1, B:81:0x01c3), top: B:77:0x01ad }] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v14, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String b(int r7, java.lang.String r8, java.util.HashMap<java.lang.String, java.lang.String> r9, byte[] r10) {
        /*
            Method dump skipped, instructions count: 466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e.b.a.b.a.b(int, java.lang.String, java.util.HashMap, byte[]):java.lang.String");
    }

    public static String c(String str) {
        if (TextUtils.isEmpty(str) || !f.d.a.a.g()) {
            return str;
        }
        Uri parse = Uri.parse(str);
        String query = parse.getQuery();
        ArrayList<Pair> arrayList = new ArrayList();
        for (String str2 : f266c) {
            String queryParameter = parse.getQueryParameter(str2);
            if (!TextUtils.isEmpty(queryParameter)) {
                arrayList.add(new Pair(str2, queryParameter));
            }
        }
        Uri.Builder buildUpon = parse.buildUpon();
        buildUpon.clearQuery();
        for (Pair pair : arrayList) {
            buildUpon.appendQueryParameter((String) pair.first, (String) pair.second);
        }
        buildUpon.appendQueryParameter("tt_info", new String(Base64.encode(e.b.a.k.b.c(query), 8)));
        return buildUpon.build().toString();
    }

    public static HashMap<String, String> d() {
        HashMap<String, String> hashMap = new HashMap<>(4);
        if (f.d.a.a.g()) {
            hashMap.put("Content-Type", "application/octet-stream;tt-data=a");
            hashMap.put("Content-Encoding", "gzip");
        } else {
            hashMap.put("Content-Type", "application/json; charset=utf-8");
        }
        return hashMap;
    }

    public static void e(JSONObject jSONObject) {
        try {
            long optLong = jSONObject.optLong("server_time");
            if (optLong > 0) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("server_time", optLong);
                jSONObject2.put("local_time", System.currentTimeMillis() / 1000);
                b = jSONObject2;
            }
        } catch (Exception unused) {
        }
    }

    public static boolean f(int i) {
        return i >= 500 && i < 600;
    }

    public static boolean g(e.b.a.e.b bVar, JSONObject jSONObject, String str) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("header", bVar.f279f.h());
            JSONArray jSONArray = new JSONArray();
            if (jSONObject != null) {
                jSONArray.put(jSONObject);
            }
            jSONObject2.put("event_v3", jSONArray);
        } catch (JSONException unused) {
        }
        HashMap<String, String> d2 = d();
        d2.put("Cookie", str);
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("https://databyterangers.com.cn");
            sb.append("/simulator/mobile/log");
            if (!new JSONObject(b(1, sb.toString(), d2, e.b.a.k.b.c(jSONObject2.toString()))).getJSONObject("data").getBoolean("keep")) {
                f.d.a.a.i(bVar.f279f.a()).z(false, str);
            }
            return true;
        } catch (Exception unused2) {
            return false;
        }
    }
}

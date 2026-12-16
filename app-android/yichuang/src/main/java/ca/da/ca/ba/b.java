package ca.da.ca.ba;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import ca.da.ca.c;
import ca.da.ca.i;
import ca.da.ca.ja.m;
import ca.da.ca.ja.t;
import com.bytedance.apm.common.utility.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* compiled from: ApiParamsUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public static volatile c f307a;

    /* renamed from: b, reason: collision with root package name */
    public static final a[] f308b = {new a("aid", "aid", String.class), new a("google_aid", "google_aid", String.class), new a("carrier", "carrier", String.class), new a("mcc_mnc", "mcc_mnc", String.class), new a("sim_region", "sim_region", String.class), new a("device_id", "device_id", String.class), new a("bd_did", "bd_did", String.class), new a("install_id", "iid", String.class), new a("clientudid", "clientudid", String.class), new a("app_name", "app_name", String.class), new a("app_version", "version_name", String.class), new a("version_code", "version_code", Integer.class), new a("manifest_version_code", "manifest_version_code", Integer.class), new a("update_version_code", "update_version_code", Integer.class), new a("sdk_version_code", "sdk_version_code", Integer.class)};

    /* compiled from: ApiParamsUtil.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final String f309a;

        /* renamed from: b, reason: collision with root package name */
        public final String f310b;

        /* renamed from: c, reason: collision with root package name */
        public final Class f311c;

        public a(String str, String str2, Class cls) {
            this.f309a = str;
            this.f310b = str2;
            this.f311c = cls;
        }
    }

    public static String a(Context context, JSONObject jSONObject, String str, boolean z, i iVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null || TextUtils.isEmpty(str)) {
            return str;
        }
        Uri parse = Uri.parse(str);
        Set<String> queryParameterNames = parse.getQueryParameterNames();
        Uri.Builder buildUpon = parse.buildUpon();
        HashMap hashMap = new HashMap();
        a(context2, jSONObject, z, hashMap, iVar);
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            String str2 = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite");
            String str3 = (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite");
            if (!queryParameterNames.contains(str2) && !TextUtils.isEmpty(str3)) {
                buildUpon.appendQueryParameter(str2, (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite"));
            }
        }
        return buildUpon.build().toString();
    }

    public static void a(Context context, JSONObject jSONObject, boolean z, Map<String, String> map, i iVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (context2 == null || map2 == null || iVar == null) {
            return;
        }
        map2.put("_rticket", String.valueOf(System.currentTimeMillis()));
        map2.put("device_platform", "android");
        if (z) {
            map2.put("ssmix", "a");
        }
        String a2 = e.a(context2);
        if (!TextUtils.isEmpty(a2)) {
            map2.put("resolution", a2);
        }
        int d = e.d(context2);
        if (d > 0) {
            map2.put("dpi", String.valueOf(d));
        }
        map2.put("device_type", Build.MODEL);
        map2.put("device_brand", Build.BRAND);
        map2.put("language", ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getConfiguration().locale.getLanguage());
        map2.put("os_api", String.valueOf(Build.VERSION.SDK_INT));
        map2.put("os_version", t.a());
        String a3 = com.bytedance.apm.common.utility.b.a(com.bytedance.apm.common.utility.b.b(context2));
        if (!TextUtils.isEmpty(a3)) {
            map2.put("ac", a3);
        }
        int i = 0;
        while (true) {
            a[] aVarArr = f308b;
            if (i >= aVarArr.length) {
                break;
            }
            a aVar = aVarArr[i];
            Object a4 = a(jSONObject, aVar.f309a, null, aVar.f311c);
            if (a4 != null) {
                map2.put(aVar.f310b, a4.toString());
            }
            i++;
        }
        String str = (String) ZeusTransformUtils.preCheckCast(a(jSONObject, "tweaked_channel", "", String.class), String.class, "com.byted.broadcast.lite");
        if (TextUtils.isEmpty(str)) {
            str = (String) ZeusTransformUtils.preCheckCast(a(jSONObject, "channel", "", String.class), String.class, "com.byted.broadcast.lite");
        }
        if (!TextUtils.isEmpty(str)) {
            map2.put("channel", str);
        }
        String str2 = (String) ZeusTransformUtils.preCheckCast(a(jSONObject, "cdid", null, String.class), String.class, "com.byted.broadcast.lite");
        if (!TextUtils.isEmpty(str2)) {
            map2.put("cdid", str2);
        }
        boolean a5 = m.a(context2);
        if (iVar == i.L0) {
            if (a5) {
                String str3 = (String) ZeusTransformUtils.preCheckCast(a(jSONObject, "mc", null, String.class), String.class, "com.byted.broadcast.lite");
                String str4 = (String) ZeusTransformUtils.preCheckCast(a(jSONObject, "udid", null, String.class), String.class, "com.byted.broadcast.lite");
                if (!TextUtils.isEmpty(str3)) {
                    map2.put("mac_address", str3);
                }
                if (t.a(str4)) {
                    map2.put("uuid", str4);
                }
            }
            String str5 = (String) ZeusTransformUtils.preCheckCast(a(jSONObject, "aliyun_uuid", null, String.class), String.class, "com.byted.broadcast.lite");
            if (!TextUtils.isEmpty(str5)) {
                map2.put("aliyun_uuid", str5);
            }
        }
        String str6 = (String) ZeusTransformUtils.preCheckCast(a(jSONObject, "build_serial", null, String.class), String.class, "com.byted.broadcast.lite");
        if (!TextUtils.isEmpty(str6)) {
            map2.put("build_serial", str6);
        }
        if (iVar == i.L0) {
            String str7 = (String) ZeusTransformUtils.preCheckCast(a(jSONObject, "openudid", null, String.class), String.class, "com.byted.broadcast.lite");
            if (!TextUtils.isEmpty(str7)) {
                map2.put("openudid", str7);
            }
        }
        ca.da.ca.a b2 = com.apm.applog.a.b();
        if (b2 != null) {
            map2.put("aid", String.valueOf(b2.k()));
            String e = b2.e();
            if (TextUtils.isEmpty(e)) {
                e = b2.d();
            }
            if (!TextUtils.isEmpty(e)) {
                map2.put("channel", e);
            }
            String f = b2.f();
            if (!TextUtils.isEmpty(f)) {
                map2.put("app_name", f);
            }
            map2.put("version_code", String.valueOf(b2.g()));
            String b3 = b2.b();
            if (!TextUtils.isEmpty(b3)) {
                map2.put("version_name", b3);
            }
            map2.put("manifest_version_code", String.valueOf(b2.m()));
            map2.put("update_version_code", String.valueOf(b2.a()));
            String j = b2.j();
            if (!TextUtils.isEmpty(j)) {
                map2.put("ab_version", j);
            }
            String c2 = b2.c();
            if (!TextUtils.isEmpty(c2)) {
                map2.put("ab_client", c2);
            }
            String i2 = b2.i();
            if (!TextUtils.isEmpty(i2)) {
                map2.put("ab_group", i2);
            }
            String h = b2.h();
            if (!TextUtils.isEmpty(h)) {
                map2.put("ab_feature", h);
            }
            long l = b2.l();
            if (l > 0) {
                map2.put("abflag", String.valueOf(l));
            }
        }
        if (com.apm.applog.a.a(context2)) {
            map2.putAll(ca.da.ca.ha.a.a(context2).f350c);
        }
    }

    public static String[] a(ca.da.ca.da.c cVar, JSONObject jSONObject, boolean z) {
        com.apm.applog.e c2 = cVar.c();
        String[] c3 = z ? c2.c() : c2.b();
        int length = c3.length;
        String[] strArr = new String[length];
        boolean c4 = com.apm.applog.a.c();
        for (int i = 0; i < length; i++) {
            strArr[i] = c3[i];
            if (c4) {
                strArr[i] = ca.ca.ca.ca.a.a(new StringBuilder(), strArr[i], "?tt_data=a");
            }
            strArr[i] = a((Context) cVar.f321b, jSONObject, strArr[i], true, i.L1);
            String str = strArr[i];
            String[] strArr2 = ca.da.ca.ba.a.d;
            if (!TextUtils.isEmpty(str)) {
                Uri parse = Uri.parse(str);
                HashMap hashMap = new HashMap(strArr2.length);
                for (String str2 : strArr2) {
                    String queryParameter = parse.getQueryParameter(str2);
                    if (!TextUtils.isEmpty(queryParameter)) {
                        hashMap.put(str2, queryParameter);
                    }
                }
                Uri.Builder buildUpon = parse.buildUpon();
                buildUpon.clearQuery();
                Iterator it = hashMap.keySet().iterator();
                while (it.hasNext()) {
                    String str3 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                    buildUpon.appendQueryParameter(str3, (String) ZeusTransformUtils.preCheckCast(hashMap.get(str3), String.class, "com.byted.broadcast.lite"));
                }
                str = buildUpon.build().toString();
            }
            strArr[i] = str;
        }
        return strArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static <T> T a(org.json.JSONObject r0, java.lang.String r1, T r2, java.lang.Class<T> r3) {
        /*
            java.lang.Object r0 = r0.opt(r1)
            if (r0 == 0) goto L11
            if (r3 == 0) goto L11
            java.lang.Object r0 = r3.cast(r0)     // Catch: java.lang.Throwable -> Ld
            goto L12
        Ld:
            r0 = move-exception
            ca.da.ca.ja.r.a(r0)
        L11:
            r0 = 0
        L12:
            if (r0 != 0) goto L15
            goto L16
        L15:
            r2 = r0
        L16:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ca.da.ca.ba.b.a(org.json.JSONObject, java.lang.String, java.lang.Object, java.lang.Class):java.lang.Object");
    }
}

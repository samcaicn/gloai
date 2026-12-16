package e.b.a.b;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import ca.da.ca.i;
import cn.sharesdk.onekeyshare.BuildConfig;
import com.bytedance.apm.common.utility.NetworkUtils;
import e.b.a.m.m;
import e.b.a.m.t;
import f.h.a.a.a.e;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* compiled from: ApiParamsUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class b {
    public static final a[] a = {new a("aid", "aid", String.class), new a("google_aid", "google_aid", String.class), new a("carrier", "carrier", String.class), new a("mcc_mnc", "mcc_mnc", String.class), new a("sim_region", "sim_region", String.class), new a("device_id", "device_id", String.class), new a("bd_did", "bd_did", String.class), new a("install_id", "iid", String.class), new a("clientudid", "clientudid", String.class), new a("app_name", "app_name", String.class), new a("app_version", "version_name", String.class), new a("version_code", "version_code", Integer.class), new a("manifest_version_code", "manifest_version_code", Integer.class), new a("update_version_code", "update_version_code", Integer.class), new a("sdk_version_code", "sdk_version_code", Integer.class)};

    /* compiled from: ApiParamsUtil.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class a {
        public final String a;
        public final String b;

        /* renamed from: c, reason: collision with root package name */
        public final Class f268c;

        public a(String str, String str2, Class cls) {
            this.a = str;
            this.b = str2;
            this.f268c = cls;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @androidx.annotation.Nullable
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
            e.b.a.m.r.d(r0)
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
        throw new UnsupportedOperationException("Method not decompiled: e.b.a.b.b.a(org.json.JSONObject, java.lang.String, java.lang.Object, java.lang.Class):java.lang.Object");
    }

    public static String b(Context context, JSONObject jSONObject, String str, boolean z, i iVar) {
        if (context == null || TextUtils.isEmpty(str)) {
            return str;
        }
        Uri parse = Uri.parse(str);
        Set<String> queryParameterNames = parse.getQueryParameterNames();
        Uri.Builder buildUpon = parse.buildUpon();
        HashMap hashMap = new HashMap();
        c(context, jSONObject, z, hashMap, iVar);
        for (Map.Entry entry : hashMap.entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            if (!queryParameterNames.contains(str2) && !TextUtils.isEmpty(str3)) {
                buildUpon.appendQueryParameter(str2, (String) entry.getValue());
            }
        }
        return buildUpon.build().toString();
    }

    public static void c(Context context, JSONObject jSONObject, boolean z, Map<String, String> map, i iVar) {
        if (context == null || map == null || iVar == null) {
            return;
        }
        map.put("_rticket", String.valueOf(System.currentTimeMillis()));
        map.put("device_platform", "android");
        if (z) {
            map.put("ssmix", "a");
        }
        String c2 = e.c(context);
        if (!TextUtils.isEmpty(c2)) {
            map.put("resolution", c2);
        }
        int a2 = e.a(context);
        if (a2 > 0) {
            map.put("dpi", String.valueOf(a2));
        }
        map.put("device_type", Build.MODEL);
        map.put("device_brand", Build.BRAND);
        map.put("language", context.getResources().getConfiguration().locale.getLanguage());
        map.put("os_api", String.valueOf(Build.VERSION.SDK_INT));
        map.put("os_version", t.a());
        String d2 = NetworkUtils.d(NetworkUtils.f(context));
        if (!TextUtils.isEmpty(d2)) {
            map.put("ac", d2);
        }
        int i = 0;
        while (true) {
            a[] aVarArr = a;
            if (i >= aVarArr.length) {
                break;
            }
            a aVar = aVarArr[i];
            Object a3 = a(jSONObject, aVar.a, null, aVar.f268c);
            if (a3 != null) {
                map.put(aVar.b, a3.toString());
            }
            i++;
        }
        String str = (String) a(jSONObject, "tweaked_channel", BuildConfig.FLAVOR, String.class);
        if (TextUtils.isEmpty(str)) {
            str = (String) a(jSONObject, "channel", BuildConfig.FLAVOR, String.class);
        }
        if (!TextUtils.isEmpty(str)) {
            map.put("channel", str);
        }
        String str2 = (String) a(jSONObject, "cdid", null, String.class);
        if (!TextUtils.isEmpty(str2)) {
            map.put("cdid", str2);
        }
        boolean a4 = m.a(context);
        i iVar2 = i.L0;
        if (iVar == iVar2) {
            if (a4) {
                String str3 = (String) a(jSONObject, "mc", null, String.class);
                String str4 = (String) a(jSONObject, "udid", null, String.class);
                if (!TextUtils.isEmpty(str3)) {
                    map.put("mac_address", str3);
                }
                if (t.f(str4)) {
                    map.put("uuid", str4);
                }
            }
            String str5 = (String) a(jSONObject, "aliyun_uuid", null, String.class);
            if (!TextUtils.isEmpty(str5)) {
                map.put("aliyun_uuid", str5);
            }
        }
        String str6 = (String) a(jSONObject, "build_serial", null, String.class);
        if (!TextUtils.isEmpty(str6)) {
            map.put("build_serial", str6);
        }
        if (iVar == iVar2) {
            String str7 = (String) a(jSONObject, "openudid", null, String.class);
            if (!TextUtils.isEmpty(str7)) {
                map.put("openudid", str7);
            }
        }
        e.b.a.a e2 = f.d.a.a.e();
        if (e2 != null) {
            map.put("aid", String.valueOf(e2.k()));
            String e3 = e2.e();
            if (TextUtils.isEmpty(e3)) {
                e3 = e2.d();
            }
            if (!TextUtils.isEmpty(e3)) {
                map.put("channel", e3);
            }
            String f2 = e2.f();
            if (!TextUtils.isEmpty(f2)) {
                map.put("app_name", f2);
            }
            map.put("version_code", String.valueOf(e2.g()));
            String b = e2.b();
            if (!TextUtils.isEmpty(b)) {
                map.put("version_name", b);
            }
            map.put("manifest_version_code", String.valueOf(e2.m()));
            map.put("update_version_code", String.valueOf(e2.a()));
            String j = e2.j();
            if (!TextUtils.isEmpty(j)) {
                map.put("ab_version", j);
            }
            String c3 = e2.c();
            if (!TextUtils.isEmpty(c3)) {
                map.put("ab_client", c3);
            }
            String i2 = e2.i();
            if (!TextUtils.isEmpty(i2)) {
                map.put("ab_group", i2);
            }
            String h = e2.h();
            if (!TextUtils.isEmpty(h)) {
                map.put("ab_feature", h);
            }
            long l = e2.l();
            if (l > 0) {
                map.put("abflag", String.valueOf(l));
            }
        }
        if (f.d.a.a.r(context)) {
            map.putAll(e.b.a.k.a.a(context).a);
        }
    }

    public static String[] d(e.b.a.e.b bVar, JSONObject jSONObject, boolean z) {
        f.d.a.e j = bVar.j();
        String[] a2 = z ? j.a() : j.c();
        int length = a2.length;
        String[] strArr = new String[length];
        boolean g = f.d.a.a.g();
        for (int i = 0; i < length; i++) {
            strArr[i] = a2[i];
            if (g) {
                strArr[i] = e.a.a.a.a.a(new StringBuilder(), strArr[i], "?tt_data=a");
            }
            strArr[i] = b(bVar.b, jSONObject, strArr[i], true, i.L1);
            String str = strArr[i];
            String[] strArr2 = e.b.a.b.a.f267d;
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
                for (String str3 : hashMap.keySet()) {
                    buildUpon.appendQueryParameter(str3, (String) hashMap.get(str3));
                }
                str = buildUpon.build().toString();
            }
            strArr[i] = str;
        }
        return strArr;
    }
}

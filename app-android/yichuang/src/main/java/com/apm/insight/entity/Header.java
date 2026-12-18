package com.apm.insight.entity;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import glide.d_.b.k.d;
import glide.d_.b.l;
import glide.d_.b.n;
import glide.d_.b.u.o;
import glide.d_.b.u.p;
import glide.d_.b.w.u;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class Header {
    public static final String[] b = {"version_code", "manifest_version_code", "aid", "update_version_code"};

    /* renamed from: c, reason: collision with root package name */
    public static String f228c = null;

    /* renamed from: d, reason: collision with root package name */
    public static int f229d = -1;

    /* renamed from: e, reason: collision with root package name */
    public static int f230e = -1;
    public JSONObject a = new JSONObject();

    public Header(Context context) {
    }

    public static Header a(Context context) {
        Header header = new Header(context);
        header.p(header.s());
        return header;
    }

    @Keep
    public static void addOtherHeader(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        v(jSONObject);
        r(jSONObject);
        t(jSONObject);
        try {
            jSONObject.put("os", "Android");
            jSONObject.put("device_id", n.q().a());
            jSONObject.put("os_version", w());
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            String str = Build.MODEL;
            String str2 = Build.BRAND;
            if (str == null) {
                str = str2;
            } else if (str2 != null && !str.contains(str2)) {
                str = str2 + ' ' + str;
            }
            jSONObject.put("device_model", str);
            jSONObject.put("device_brand", str2);
            jSONObject.put("device_manufacturer", Build.MANUFACTURER);
            jSONObject.put("cpu_abi", u());
            Context x = n.x();
            String packageName = x.getPackageName();
            jSONObject.put("package", packageName);
            PackageInfo packageInfo = x.getPackageManager().getPackageInfo(packageName, 0);
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            if (applicationInfo != null) {
                int i = applicationInfo.labelRes;
                jSONObject.put("display_name", i > 0 ? x.getString(i) : x.getPackageManager().getApplicationLabel(packageInfo.applicationInfo));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        d.b(jSONObject);
    }

    public static void addRuntimeHeader(JSONObject jSONObject) {
        x(jSONObject);
        y(jSONObject);
    }

    public static Header b(Context context, long j) {
        Header a;
        u b2 = u.b();
        if (j == 0) {
            j = System.currentTimeMillis();
        }
        JSONObject d2 = b2.d(j);
        if (d2 == null || d2.length() == 0) {
            a = a(n.x());
            a.k();
            try {
                a.s().put("errHeader", 1);
            } catch (Throwable unused) {
            }
        } else {
            a = new Header(n.x());
        }
        h(a);
        a.e(d2);
        return a;
    }

    public static Header c(Header header) {
        addRuntimeHeader(header.s());
        return header;
    }

    public static boolean f() {
        if (f229d == -1) {
            f229d = u().contains("64") ? 1 : 0;
        }
        return f229d == 1;
    }

    public static Header g(Context context) {
        Header a = a(context);
        c(a);
        h(a);
        a.k();
        a.m();
        a.o();
        return a;
    }

    public static void h(Header header) {
        if (header == null) {
            return;
        }
        addOtherHeader(header.s());
    }

    public static boolean i() {
        if (f230e == -1) {
            f230e = u().contains("86") ? 1 : 0;
        }
        return f230e == 1;
    }

    public static boolean j(JSONObject jSONObject) {
        return jSONObject.optInt("unauthentic_version", 0) == 1;
    }

    public static boolean l(JSONObject jSONObject) {
        return jSONObject == null || jSONObject.length() == 0 || (jSONObject.opt("app_version") == null && jSONObject.opt("version_name") == null) || jSONObject.opt("version_code") == null || jSONObject.opt("update_version_code") == null;
    }

    public static boolean n(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.length() != 0) {
            String optString = jSONObject.optString("aid");
            if (TextUtils.isEmpty(optString)) {
                return true;
            }
            try {
                return Integer.parseInt(optString) <= 0;
            } catch (Throwable unused) {
            }
        }
        return true;
    }

    public static void r(JSONObject jSONObject) {
        try {
            DisplayMetrics displayMetrics = n.x().getResources().getDisplayMetrics();
            int i = displayMetrics.densityDpi;
            String str = i != 120 ? i != 240 ? i != 320 ? "mdpi" : "xhdpi" : "hdpi" : "ldpi";
            jSONObject.put("density_dpi", i);
            jSONObject.put("display_density", str);
            jSONObject.put("resolution", displayMetrics.heightPixels + "x" + displayMetrics.widthPixels);
        } catch (Exception unused) {
        }
    }

    public static void t(JSONObject jSONObject) {
        try {
            String language = n.x().getResources().getConfiguration().locale.getLanguage();
            if (!TextUtils.isEmpty(language)) {
                jSONObject.put("language", language);
            }
            String country = Locale.getDefault().getCountry();
            if (!TextUtils.isEmpty(country)) {
                jSONObject.put("region", country);
            }
            int rawOffset = TimeZone.getDefault().getRawOffset() / 3600000;
            if (rawOffset < -12) {
                rawOffset = -12;
            }
            if (rawOffset > 12) {
                rawOffset = 12;
            }
            jSONObject.put("timezone", rawOffset);
        } catch (Exception unused) {
        }
    }

    public static String u() {
        if (f228c == null) {
            try {
                StringBuilder sb = new StringBuilder();
                if (Build.VERSION.SDK_INT >= 21 && Build.SUPPORTED_ABIS.length > 0) {
                    int i = 0;
                    while (true) {
                        String[] strArr = Build.SUPPORTED_ABIS;
                        if (i >= strArr.length) {
                            break;
                        }
                        sb.append(strArr[i]);
                        if (i != strArr.length - 1) {
                            sb.append(", ");
                        }
                        i++;
                    }
                } else {
                    sb = new StringBuilder(Build.CPU_ABI);
                }
                if (TextUtils.isEmpty(sb.toString())) {
                    f228c = "unknown";
                }
                f228c = sb.toString();
            } catch (Exception e2) {
                p.h(e2);
                f228c = "unknown";
            }
        }
        return f228c;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0040 A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:3:0x0005, B:6:0x000d, B:7:0x0035, B:9:0x0040, B:10:0x0049, B:14:0x0011, B:17:0x001a, B:19:0x0024, B:20:0x0029, B:22:0x002f), top: B:2:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void v(org.json.JSONObject r3) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            boolean r1 = glide.d_.b.u.d.f()     // Catch: java.lang.Throwable -> L52
            if (r1 == 0) goto L11
            java.lang.String r1 = "MIUI-"
        Ld:
            r0.append(r1)     // Catch: java.lang.Throwable -> L52
            goto L35
        L11:
            boolean r1 = glide.d_.b.u.d.h()     // Catch: java.lang.Throwable -> L52
            if (r1 == 0) goto L1a
            java.lang.String r1 = "FLYME-"
            goto Ld
        L1a:
            java.lang.String r1 = glide.d_.b.u.d.a()     // Catch: java.lang.Throwable -> L52
            boolean r2 = glide.d_.b.u.d.b(r1)     // Catch: java.lang.Throwable -> L52
            if (r2 == 0) goto L29
            java.lang.String r2 = "EMUI-"
            r0.append(r2)     // Catch: java.lang.Throwable -> L52
        L29:
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L52
            if (r2 != 0) goto L35
            r0.append(r1)     // Catch: java.lang.Throwable -> L52
            java.lang.String r1 = "-"
            goto Ld
        L35:
            java.lang.String r1 = android.os.Build.VERSION.INCREMENTAL     // Catch: java.lang.Throwable -> L52
            r0.append(r1)     // Catch: java.lang.Throwable -> L52
            int r1 = r0.length()     // Catch: java.lang.Throwable -> L52
            if (r1 <= 0) goto L49
            java.lang.String r1 = "rom"
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L52
            r3.put(r1, r0)     // Catch: java.lang.Throwable -> L52
        L49:
            java.lang.String r0 = "rom_version"
            java.lang.String r1 = glide.d_.b.u.s.a()     // Catch: java.lang.Throwable -> L52
            r3.put(r0, r1)     // Catch: java.lang.Throwable -> L52
        L52:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.entity.Header.v(org.json.JSONObject):void");
    }

    public static String w() {
        String str = Build.VERSION.RELEASE;
        if (str.contains(".")) {
            return str;
        }
        return str + ".0";
    }

    public static void x(JSONObject jSONObject) {
        try {
            jSONObject.put("access", o.a(n.x()));
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public static void y(JSONObject jSONObject) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) n.x().getSystemService("phone");
            if (telephonyManager != null) {
                String networkOperatorName = telephonyManager.getNetworkOperatorName();
                if (!TextUtils.isEmpty(networkOperatorName)) {
                    jSONObject.put("carrier", networkOperatorName);
                }
                String networkOperator = telephonyManager.getNetworkOperator();
                if (TextUtils.isEmpty(networkOperator)) {
                    return;
                }
                jSONObject.put("mcc_mnc", networkOperator);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public JSONObject d(@Nullable Map<String, Object> map) {
        if (map == null) {
            return this.a;
        }
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (!this.a.has(entry.getKey())) {
                this.a.put(entry.getKey(), entry.getValue());
            }
        }
        for (String str : b) {
            if (map.containsKey(str)) {
                try {
                    this.a.put(str, Integer.parseInt(String.valueOf(map.get(str))));
                } catch (Throwable unused) {
                    this.a.put(str, map.get(str));
                }
            }
        }
        if (map.containsKey("version_code") && !map.containsKey("manifest_version_code")) {
            try {
                this.a.put("manifest_version_code", Integer.parseInt(String.valueOf(map.get("version_code"))));
            } catch (Throwable unused2) {
            }
        }
        if (map.containsKey("iid")) {
            this.a.put("udid", map.get("iid"));
            this.a.remove("iid");
        }
        if (map.containsKey("version_name")) {
            this.a.put("app_version", map.get("version_name"));
            this.a.remove("version_name");
        }
        return this.a;
    }

    public JSONObject e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return this.a;
        }
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            try {
                this.a.put(next, jSONObject.opt(next));
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        return this.a;
    }

    public JSONObject k() {
        return d(n.b().b());
    }

    public JSONObject m() {
        try {
            this.a.put("device_id", n.q().a());
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return this.a;
    }

    public JSONObject o() {
        try {
            long h = n.b().h();
            if (h > 0) {
                this.a.put("user_id", h);
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return this.a;
    }

    @SuppressLint({"MissingPermission"})
    public final void p(JSONObject jSONObject) {
        try {
            jSONObject.put("sdk_version", 1040790);
            jSONObject.put("sdk_version_name", "1.4.7");
        } catch (Exception unused) {
        }
    }

    public JSONObject q() {
        try {
            String q = l.q(this.a.optString("aid"));
            if (!TextUtils.isEmpty(q)) {
                this.a.put("x-auth-token", q);
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return this.a;
    }

    public JSONObject s() {
        return this.a;
    }
}

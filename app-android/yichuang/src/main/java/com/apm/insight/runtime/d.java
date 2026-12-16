package com.apm.insight.runtime;

import android.content.Context;
import com.apm.insight.ICommonParams;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private Context f835a;

    /* renamed from: b, reason: collision with root package name */
    private ICommonParams f836b;

    /* renamed from: c, reason: collision with root package name */
    private ICommonParams f837c;

    public d(Context context, ICommonParams iCommonParams) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (ICommonParams) ZeusTransformUtils.wrapperContextForParams(iCommonParams, ICommonParams.class, "com.byted.broadcast.lite"), null);
    }

    public d(Context context, ICommonParams iCommonParams, d dVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ICommonParams iCommonParams2 = (ICommonParams) ZeusTransformUtils.wrapperContextForParams(iCommonParams, ICommonParams.class, "com.byted.broadcast.lite");
        this.f835a = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.f836b = iCommonParams2;
        this.f837c = dVar == null ? null : dVar.f836b;
    }

    public static String a(Map<String, Object> map, String str) {
        Object obj;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (map2 == null || (obj = map2.get(str)) == null) {
            return null;
        }
        return String.valueOf(obj);
    }

    public static boolean a(Map<String, Object> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        return map2 == null || map2.isEmpty() || !((map2.containsKey("app_version") || map2.containsKey("version_name")) && map2.containsKey("version_code") && map2.containsKey("update_version_code"));
    }

    public Map<String, Object> a() {
        Map<String, Object> b2 = b();
        if (a(b2, "aid") == null) {
            b2.put("aid", 4444);
        }
        return b2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00af A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.Map<java.lang.String, java.lang.Object> b() {
        /*
            r9 = this;
            java.lang.String r0 = "com.byted.broadcast.lite"
            java.lang.String r1 = "version_name"
            java.lang.String r2 = "update_version_code"
            java.lang.String r3 = "version_code"
            r4 = 0
            com.apm.insight.ICommonParams r5 = r9.f837c     // Catch: java.lang.Throwable -> L2a
            if (r5 == 0) goto L15
            java.util.Map r5 = r5.getCommonParams()     // Catch: java.lang.Throwable -> L2a
            goto L1a
        L15:
            java.util.HashMap r5 = new java.util.HashMap     // Catch: java.lang.Throwable -> L2a
            r5.<init>()     // Catch: java.lang.Throwable -> L2a
        L1a:
            com.apm.insight.ICommonParams r6 = r9.f836b     // Catch: java.lang.Throwable -> L25
            java.util.Map r6 = r6.getCommonParams()     // Catch: java.lang.Throwable -> L25
            r5.putAll(r6)     // Catch: java.lang.Throwable -> L25
            r6 = r4
            goto L2f
        L25:
            r6 = move-exception
            r8 = r6
            r6 = r5
            r5 = r8
            goto L2c
        L2a:
            r5 = move-exception
            r6 = r4
        L2c:
            r8 = r6
            r6 = r5
            r5 = r8
        L2f:
            if (r5 != 0) goto L44
            java.util.HashMap r5 = new java.util.HashMap
            r7 = 4
            r5.<init>(r7)
            if (r6 == 0) goto L44
            java.lang.String r7 = "err_info"
            java.lang.String r6 = com.apm.insight.l.v.a(r6)     // Catch: java.lang.Throwable -> L43
            r5.put(r7, r6)     // Catch: java.lang.Throwable -> L43
            goto L44
        L43:
        L44:
            boolean r6 = a(r5)
            r7 = 128(0x80, float:1.794E-43)
            if (r6 == 0) goto Laf
            android.content.Context r0 = r9.f835a     // Catch: java.lang.Throwable -> L8a
            android.content.pm.PackageManager r0 = r0.getPackageManager()     // Catch: java.lang.Throwable -> L8a
            android.content.Context r6 = r9.f835a     // Catch: java.lang.Throwable -> L8a
            java.lang.String r6 = r6.getPackageName()     // Catch: java.lang.Throwable -> L8a
            android.content.pm.PackageInfo r0 = r0.getPackageInfo(r6, r7)     // Catch: java.lang.Throwable -> L8a
            java.lang.String r6 = r0.versionName     // Catch: java.lang.Throwable -> L8a
            r5.put(r1, r6)     // Catch: java.lang.Throwable -> L8a
            int r6 = r0.versionCode     // Catch: java.lang.Throwable -> L8a
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Throwable -> L8a
            r5.put(r3, r6)     // Catch: java.lang.Throwable -> L8a
            java.lang.Object r6 = r5.get(r2)     // Catch: java.lang.Throwable -> L8a
            if (r6 != 0) goto Lfb
            android.content.pm.ApplicationInfo r6 = r0.applicationInfo     // Catch: java.lang.Throwable -> L8a
            android.os.Bundle r6 = r6.metaData     // Catch: java.lang.Throwable -> L8a
            if (r6 == 0) goto L80
            android.content.pm.ApplicationInfo r0 = r0.applicationInfo     // Catch: java.lang.Throwable -> L8a
            android.os.Bundle r0 = r0.metaData     // Catch: java.lang.Throwable -> L8a
            java.lang.String r4 = "UPDATE_VERSION_CODE"
            java.lang.Object r4 = r0.get(r4)     // Catch: java.lang.Throwable -> L8a
        L80:
            if (r4 != 0) goto L86
            java.lang.Object r4 = r5.get(r3)     // Catch: java.lang.Throwable -> L8a
        L86:
            r5.put(r2, r4)     // Catch: java.lang.Throwable -> L8a
            goto Lfb
        L8a:
            android.content.Context r0 = r9.f835a
            java.lang.String r0 = com.apm.insight.l.a.d(r0)
            r5.put(r1, r0)
            android.content.Context r0 = r9.f835a
            int r0 = com.apm.insight.l.a.e(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r5.put(r3, r0)
            java.lang.Object r0 = r5.get(r2)
            if (r0 != 0) goto Lfb
            java.lang.Object r0 = r5.get(r3)
            r5.put(r2, r0)
            goto Lfb
        Laf:
            android.content.Context r1 = r9.f835a     // Catch: java.lang.Throwable -> Lfb
            android.content.pm.PackageManager r1 = r1.getPackageManager()     // Catch: java.lang.Throwable -> Lfb
            android.content.Context r2 = r9.f835a     // Catch: java.lang.Throwable -> Lfb
            java.lang.String r2 = r2.getPackageName()     // Catch: java.lang.Throwable -> Lfb
            android.content.pm.PackageInfo r1 = r1.getPackageInfo(r2, r7)     // Catch: java.lang.Throwable -> Lfb
            java.lang.String r1 = r1.versionName     // Catch: java.lang.Throwable -> Lfb
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lfb
            r2.<init>()     // Catch: java.lang.Throwable -> Lfb
            android.content.Context r3 = r9.f835a     // Catch: java.lang.Throwable -> Lfb
            java.lang.String r3 = r3.getPackageName()     // Catch: java.lang.Throwable -> Lfb
            r2.append(r3)     // Catch: java.lang.Throwable -> Lfb
            java.lang.String r3 = ".BuildConfig"
            r2.append(r3)     // Catch: java.lang.Throwable -> Lfb
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> Lfb
            java.lang.Class r2 = com.volcengine.zeus.transform.ZeusTransformUtils.forName(r2, r0)     // Catch: java.lang.Throwable -> Lfb
            java.lang.String r3 = "VERSION_NAME"
            java.lang.reflect.Field r2 = r2.getDeclaredField(r3)     // Catch: java.lang.Throwable -> Lfb
            java.lang.Object r2 = r2.get(r4)     // Catch: java.lang.Throwable -> Lfb
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r3, r0)     // Catch: java.lang.Throwable -> Lfb
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> Lfb
            if (r1 == 0) goto Lfb
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> Lfb
            if (r0 != 0) goto Lfb
            java.lang.String r0 = "manifest_version"
            r5.put(r0, r1)     // Catch: java.lang.Throwable -> Lfb
        Lfb:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.runtime.d.b():java.util.Map");
    }

    public ICommonParams c() {
        return this.f836b;
    }

    public String d() {
        try {
            return this.f836b.getDeviceId();
        } catch (Throwable unused) {
            return "";
        }
    }

    public String e() {
        try {
            return String.valueOf(this.f836b.getCommonParams().get("aid"));
        } catch (Throwable unused) {
            return "4444";
        }
    }

    public long f() {
        try {
            return this.f836b.getUserId();
        } catch (Throwable unused) {
            return 0L;
        }
    }
}

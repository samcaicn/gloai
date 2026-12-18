package glide.d_.b.w;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import cn.sharesdk.onekeyshare.BuildConfig;
import com.apm.insight.ICommonParams;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class e {
    public Context a;
    public ICommonParams b;

    /* renamed from: c, reason: collision with root package name */
    public ICommonParams f996c;

    public e(@NonNull Context context, @NonNull ICommonParams iCommonParams) {
        this(context, iCommonParams, null);
    }

    public e(@NonNull Context context, @NonNull ICommonParams iCommonParams, e eVar) {
        this.a = context;
        this.b = iCommonParams;
        this.f996c = eVar == null ? null : eVar.b;
    }

    @Nullable
    public static String a(Map<String, Object> map, String str) {
        Object obj;
        if (map == null || (obj = map.get(str)) == null) {
            return null;
        }
        return String.valueOf(obj);
    }

    public static boolean c(Map<String, Object> map) {
        return map == null || map.isEmpty() || !((map.containsKey("app_version") || map.containsKey("version_name")) && map.containsKey("version_code") && map.containsKey("update_version_code"));
    }

    public Map<String, Object> b() {
        Map<String, Object> d2 = d();
        if (a(d2, "aid") == null) {
            d2.put("aid", 4444);
        }
        return d2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0047 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.Map<java.lang.String, java.lang.Object> d() {
        /*
            r9 = this;
            java.lang.String r0 = "version_name"
            java.lang.String r1 = "update_version_code"
            java.lang.String r2 = "version_code"
            r3 = 0
            com.apm.insight.ICommonParams r4 = r9.f996c     // Catch: java.lang.Throwable -> L25
            if (r4 == 0) goto L10
            java.util.Map r4 = r4.getCommonParams()     // Catch: java.lang.Throwable -> L25
            goto L15
        L10:
            java.util.HashMap r4 = new java.util.HashMap     // Catch: java.lang.Throwable -> L25
            r4.<init>()     // Catch: java.lang.Throwable -> L25
        L15:
            com.apm.insight.ICommonParams r5 = r9.b     // Catch: java.lang.Throwable -> L20
            java.util.Map r5 = r5.getCommonParams()     // Catch: java.lang.Throwable -> L20
            r4.putAll(r5)     // Catch: java.lang.Throwable -> L20
            r5 = r3
            goto L2a
        L20:
            r5 = move-exception
            r8 = r5
            r5 = r4
            r4 = r8
            goto L27
        L25:
            r4 = move-exception
            r5 = r3
        L27:
            r8 = r5
            r5 = r4
            r4 = r8
        L2a:
            if (r4 != 0) goto L3f
            java.util.HashMap r4 = new java.util.HashMap
            r6 = 4
            r4.<init>(r6)
            if (r5 == 0) goto L3f
            java.lang.String r6 = "err_info"
            java.lang.String r5 = glide.d_.b.u.u.b(r5)     // Catch: java.lang.Throwable -> L3e
            r4.put(r6, r5)     // Catch: java.lang.Throwable -> L3e
            goto L3f
        L3e:
        L3f:
            boolean r5 = c(r4)
            r6 = 128(0x80, float:1.794E-43)
            if (r5 == 0) goto La6
            android.content.Context r5 = r9.a     // Catch: java.lang.Throwable -> L81
            android.content.pm.PackageManager r5 = r5.getPackageManager()     // Catch: java.lang.Throwable -> L81
            android.content.Context r7 = r9.a     // Catch: java.lang.Throwable -> L81
            java.lang.String r7 = r7.getPackageName()     // Catch: java.lang.Throwable -> L81
            android.content.pm.PackageInfo r5 = r5.getPackageInfo(r7, r6)     // Catch: java.lang.Throwable -> L81
            java.lang.String r6 = r5.versionName     // Catch: java.lang.Throwable -> L81
            r4.put(r0, r6)     // Catch: java.lang.Throwable -> L81
            int r6 = r5.versionCode     // Catch: java.lang.Throwable -> L81
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Throwable -> L81
            r4.put(r2, r6)     // Catch: java.lang.Throwable -> L81
            java.lang.Object r6 = r4.get(r1)     // Catch: java.lang.Throwable -> L81
            if (r6 != 0) goto Lec
            android.content.pm.ApplicationInfo r5 = r5.applicationInfo     // Catch: java.lang.Throwable -> L81
            android.os.Bundle r5 = r5.metaData     // Catch: java.lang.Throwable -> L81
            if (r5 == 0) goto L77
            java.lang.String r3 = "UPDATE_VERSION_CODE"
            java.lang.Object r3 = r5.get(r3)     // Catch: java.lang.Throwable -> L81
        L77:
            if (r3 != 0) goto L7d
            java.lang.Object r3 = r4.get(r2)     // Catch: java.lang.Throwable -> L81
        L7d:
            r4.put(r1, r3)     // Catch: java.lang.Throwable -> L81
            goto Lec
        L81:
            android.content.Context r3 = r9.a
            java.lang.String r3 = glide.d_.b.u.a.k(r3)
            r4.put(r0, r3)
            android.content.Context r0 = r9.a
            int r0 = glide.d_.b.u.a.l(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.put(r2, r0)
            java.lang.Object r0 = r4.get(r1)
            if (r0 != 0) goto Lec
            java.lang.Object r0 = r4.get(r2)
            r4.put(r1, r0)
            goto Lec
        La6:
            android.content.Context r0 = r9.a     // Catch: java.lang.Throwable -> Lec
            android.content.pm.PackageManager r0 = r0.getPackageManager()     // Catch: java.lang.Throwable -> Lec
            android.content.Context r1 = r9.a     // Catch: java.lang.Throwable -> Lec
            java.lang.String r1 = r1.getPackageName()     // Catch: java.lang.Throwable -> Lec
            android.content.pm.PackageInfo r0 = r0.getPackageInfo(r1, r6)     // Catch: java.lang.Throwable -> Lec
            java.lang.String r0 = r0.versionName     // Catch: java.lang.Throwable -> Lec
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lec
            r1.<init>()     // Catch: java.lang.Throwable -> Lec
            android.content.Context r2 = r9.a     // Catch: java.lang.Throwable -> Lec
            java.lang.String r2 = r2.getPackageName()     // Catch: java.lang.Throwable -> Lec
            r1.append(r2)     // Catch: java.lang.Throwable -> Lec
            java.lang.String r2 = ".BuildConfig"
            r1.append(r2)     // Catch: java.lang.Throwable -> Lec
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> Lec
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.Throwable -> Lec
            java.lang.String r2 = "VERSION_NAME"
            java.lang.reflect.Field r1 = r1.getDeclaredField(r2)     // Catch: java.lang.Throwable -> Lec
            java.lang.Object r1 = r1.get(r3)     // Catch: java.lang.Throwable -> Lec
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> Lec
            if (r0 == 0) goto Lec
            boolean r1 = r0.equals(r1)     // Catch: java.lang.Throwable -> Lec
            if (r1 != 0) goto Lec
            java.lang.String r1 = "manifest_version"
            r4.put(r1, r0)     // Catch: java.lang.Throwable -> Lec
        Lec:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.d_.b.w.e.d():java.util.Map");
    }

    @NonNull
    public ICommonParams e() {
        return this.b;
    }

    public String f() {
        try {
            return this.b.getDeviceId();
        } catch (Throwable unused) {
            return BuildConfig.FLAVOR;
        }
    }

    public String g() {
        try {
            return String.valueOf(this.b.getCommonParams().get("aid"));
        } catch (Throwable unused) {
            return "4444";
        }
    }

    public long h() {
        try {
            return this.b.getUserId();
        } catch (Throwable unused) {
            return 0L;
        }
    }
}

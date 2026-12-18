package e.b.a.m;

import android.accounts.Account;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import cn.sharesdk.onekeyshare.BuildConfig;
import java.util.UUID;

/* compiled from: DeviceParamsProvider.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class f implements k {

    /* renamed from: f, reason: collision with root package name */
    public static String f337f;
    public static String g;
    public static volatile String h;
    public final Context a;
    public e.b.a.l.c b;

    /* renamed from: c, reason: collision with root package name */
    public final e.b.a.l.a f338c;

    /* renamed from: d, reason: collision with root package name */
    public final String f339d;

    /* renamed from: e, reason: collision with root package name */
    public final e.b.a.i.g f340e;

    public f(Context context, e.b.a.i.g gVar, e.b.a.l.a aVar) {
        this.f340e = gVar;
        this.f339d = gVar.b.o() ? "_local" : BuildConfig.FLAVOR;
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        e eVar = new e();
        this.f338c = aVar;
        e.b.a.l.l lVar = new e.b.a.l.l(applicationContext, gVar.b.x());
        this.b = lVar;
        lVar.a = aVar;
        if (!gVar.b.e()) {
            new Thread(new d(eVar)).start();
        }
        c(gVar.b.c());
    }

    public String a() {
        if (!TextUtils.isEmpty(g)) {
            return g;
        }
        try {
            SharedPreferences sharedPreferences = this.a.getSharedPreferences("snssdk_openudid", 0);
            String string = sharedPreferences.getString("clientudid", null);
            if (!t.h(string)) {
                string = UUID.randomUUID().toString();
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putString("clientudid", string);
                edit.commit();
            } else {
                this.f338c.f(string, null);
            }
            if (!TextUtils.isEmpty(string)) {
                string = string + this.f339d;
            }
            g = string;
            return string;
        } catch (Exception e2) {
            r.c(BuildConfig.FLAVOR, e2);
            return BuildConfig.FLAVOR;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String b(boolean r8) {
        /*
            r7 = this;
            java.lang.String r8 = "openudid"
            java.lang.String r0 = "Secure.getString_android_id"
            java.lang.String r1 = e.b.a.m.f.f337f
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto Lf
            java.lang.String r8 = e.b.a.m.f.f337f
            return r8
        Lf:
            boolean r1 = glide.d_.a.a.q()
            java.lang.String r2 = ""
            r3 = 0
            if (r1 == 0) goto L4b
            android.content.Context r1 = r7.a
            android.content.SharedPreferences r4 = e.b.a.l.l.i(r1)     // Catch: java.lang.Exception -> L45
            java.lang.String r5 = r4.getString(r0, r3)     // Catch: java.lang.Exception -> L45
            boolean r6 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Exception -> L45
            if (r6 != 0) goto L29
            goto L4c
        L29:
            android.content.ContentResolver r1 = r1.getContentResolver()     // Catch: java.lang.Exception -> L45
            java.lang.String r5 = "android_id"
            java.lang.String r5 = android.provider.Settings.Secure.getString(r1, r5)     // Catch: java.lang.Exception -> L45
            boolean r1 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Exception -> L45
            if (r1 != 0) goto L4c
            android.content.SharedPreferences$Editor r1 = r4.edit()     // Catch: java.lang.Exception -> L45
            android.content.SharedPreferences$Editor r0 = r1.putString(r0, r5)     // Catch: java.lang.Exception -> L45
            r0.commit()     // Catch: java.lang.Exception -> L45
            goto L4c
        L45:
            r0 = move-exception
            r0.printStackTrace()
            r5 = r3
            goto L4c
        L4b:
            r5 = r2
        L4c:
            boolean r0 = e.b.a.m.t.h(r5)     // Catch: java.lang.Exception -> Lc4
            if (r0 == 0) goto L62
            java.lang.String r0 = "9774d56d682e549c"
            boolean r0 = r0.equals(r5)     // Catch: java.lang.Exception -> Lc4
            if (r0 == 0) goto L5b
            goto L62
        L5b:
            e.b.a.l.c r8 = r7.b     // Catch: java.lang.Exception -> Lc4
            java.lang.String r5 = r8.h(r3, r5)     // Catch: java.lang.Exception -> Lc4
            goto Lc8
        L62:
            android.content.Context r0 = r7.a     // Catch: java.lang.Exception -> Lc4
            java.lang.String r1 = "snssdk_openudid"
            r4 = 0
            android.content.SharedPreferences r0 = r0.getSharedPreferences(r1, r4)     // Catch: java.lang.Exception -> Lc4
            java.lang.String r1 = r0.getString(r8, r3)     // Catch: java.lang.Exception -> Lc4
            boolean r6 = e.b.a.m.t.h(r1)     // Catch: java.lang.Exception -> Lc4
            if (r6 != 0) goto Lbd
            java.security.SecureRandom r1 = new java.security.SecureRandom     // Catch: java.lang.Exception -> Lc4
            r1.<init>()     // Catch: java.lang.Exception -> Lc4
            java.math.BigInteger r3 = new java.math.BigInteger     // Catch: java.lang.Exception -> Lc4
            r6 = 80
            r3.<init>(r6, r1)     // Catch: java.lang.Exception -> Lc4
            r1 = 16
            java.lang.String r1 = r3.toString(r1)     // Catch: java.lang.Exception -> Lc4
            char r3 = r1.charAt(r4)     // Catch: java.lang.Exception -> Lc4
            r4 = 45
            if (r3 != r4) goto L94
            r3 = 1
            java.lang.String r1 = r1.substring(r3)     // Catch: java.lang.Exception -> Lc4
        L94:
            int r3 = r1.length()     // Catch: java.lang.Exception -> Lc4
            int r3 = 13 - r3
            if (r3 <= 0) goto Lb2
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lc4
            r4.<init>()     // Catch: java.lang.Exception -> Lc4
        La1:
            if (r3 <= 0) goto Lab
            r6 = 70
            r4.append(r6)     // Catch: java.lang.Exception -> Lc4
            int r3 = r3 + (-1)
            goto La1
        Lab:
            r4.append(r1)     // Catch: java.lang.Exception -> Lc4
            java.lang.String r1 = r4.toString()     // Catch: java.lang.Exception -> Lc4
        Lb2:
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch: java.lang.Exception -> Lc4
            r0.putString(r8, r1)     // Catch: java.lang.Exception -> Lc4
            r0.commit()     // Catch: java.lang.Exception -> Lc4
            goto Lc2
        Lbd:
            e.b.a.l.a r8 = r7.f338c     // Catch: java.lang.Exception -> Lc4
            r8.h(r1, r3)     // Catch: java.lang.Exception -> Lc4
        Lc2:
            r5 = r1
            goto Lc8
        Lc4:
            r8 = move-exception
            e.b.a.m.r.c(r2, r8)
        Lc8:
            boolean r8 = android.text.TextUtils.isEmpty(r5)
            if (r8 != 0) goto Ldb
            java.lang.StringBuilder r8 = e.a.a.a.a_.b(r5)
            java.lang.String r0 = r7.f339d
            r8.append(r0)
            java.lang.String r5 = r8.toString()
        Ldb:
            boolean r8 = android.text.TextUtils.isEmpty(r5)
            if (r8 != 0) goto Le3
            e.b.a.m.f.f337f = r5
        Le3:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: e.b.a.m.f.b(boolean):java.lang.String");
    }

    public void c(Account account) {
        e.b.a.l.a aVar = this.f338c;
        if (aVar != null) {
            aVar.i(account);
        }
    }

    public void d(Context context, String str) {
        r.b("DeviceParamsProvider#clearDidAndIid clearKey=" + str + " sDeviceId=" + h + " mCacheHandler.loadDeviceId()=" + this.b.g(BuildConfig.FLAVOR, BuildConfig.FLAVOR));
        if (TextUtils.isEmpty(str)) {
            return;
        }
        h = null;
        String str2 = "clear_key_prefix" + str;
        SharedPreferences sharedPreferences = context.getSharedPreferences(this.f340e.b.x(), 0);
        if (!sharedPreferences.getBoolean(str2, false)) {
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putBoolean(str2, true);
            if (sharedPreferences.contains("device_id")) {
                edit.remove("device_id");
            }
            if (sharedPreferences.contains("install_id")) {
                edit.remove("install_id");
            }
            edit.apply();
            this.b.c("device_id");
            if (r.b) {
                r.b("clearKey : " + str + " :clear installId and deviceId finish");
                return;
            }
            return;
        }
        if (r.b) {
            r.b("clearKey : " + str + " : is already cleared");
        }
    }

    public void e(String str) {
        if (!t.f(str) || t.g(str, h)) {
            return;
        }
        h = this.b.g(str, h);
    }

    public String f() {
        if (!TextUtils.isEmpty(h)) {
            return h;
        }
        h = this.b.g(BuildConfig.FLAVOR, BuildConfig.FLAVOR);
        return h;
    }
}

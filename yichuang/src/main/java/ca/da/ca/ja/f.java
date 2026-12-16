package ca.da.ca.ja;

import android.accounts.Account;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.UUID;

/* compiled from: DeviceParamsProvider.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class f implements k {
    public static String f;
    public static String g;
    public static volatile String h;

    /* renamed from: a, reason: collision with root package name */
    public final Context f378a;

    /* renamed from: b, reason: collision with root package name */
    public ca.da.ca.ia.c f379b;

    /* renamed from: c, reason: collision with root package name */
    public final ca.da.ca.ia.a f380c;
    public final String d;
    public final ca.da.ca.fa.g e;

    public f(Context context, ca.da.ca.fa.g gVar, ca.da.ca.ia.a aVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.e = gVar;
        this.d = gVar.f336b.r() ? "_local" : "";
        Context wrapperContext = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.f378a = wrapperContext;
        e eVar = new e();
        this.f380c = aVar;
        ca.da.ca.ia.l lVar = new ca.da.ca.ia.l(wrapperContext, gVar.f336b.J());
        this.f379b = lVar;
        lVar.f361a = aVar;
        if (!gVar.f336b.q()) {
            new Thread(new d(eVar)).start();
        }
        a(gVar.f336b.s());
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String a(boolean r8) {
        /*
            r7 = this;
            java.lang.String r8 = "openudid"
            java.lang.String r0 = "Secure.getString_android_id"
            java.lang.String r1 = ca.da.ca.ja.f.f
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto Lf
            java.lang.String r8 = ca.da.ca.ja.f.f
            return r8
        Lf:
            boolean r1 = com.apm.applog.a.e()
            java.lang.String r2 = ""
            r3 = 0
            if (r1 == 0) goto L4d
            android.content.Context r1 = r7.f378a
            android.content.SharedPreferences r4 = ca.da.ca.ia.l.a(r1)     // Catch: java.lang.Exception -> L47
            java.lang.String r5 = r4.getString(r0, r3)     // Catch: java.lang.Exception -> L47
            boolean r6 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Exception -> L47
            if (r6 != 0) goto L29
            goto L4e
        L29:
            android.content.ContentResolver r1 = r1.getContentResolver()     // Catch: java.lang.Exception -> L47
            java.lang.String r5 = "android_id"
            java.lang.String r6 = "com.byted.broadcast.lite"
            java.lang.String r5 = com.bytedance.android.openbroadcast.plugin.SystemHookUtils.getSettingsSecureString(r1, r5, r6)     // Catch: java.lang.Exception -> L47
            boolean r1 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Exception -> L47
            if (r1 != 0) goto L4e
            android.content.SharedPreferences$Editor r1 = r4.edit()     // Catch: java.lang.Exception -> L47
            android.content.SharedPreferences$Editor r0 = r1.putString(r0, r5)     // Catch: java.lang.Exception -> L47
            r0.commit()     // Catch: java.lang.Exception -> L47
            goto L4e
        L47:
            r0 = move-exception
            r0.printStackTrace()
            r5 = r3
            goto L4e
        L4d:
            r5 = r2
        L4e:
            boolean r0 = ca.da.ca.ja.t.b(r5)     // Catch: java.lang.Exception -> Lc7
            if (r0 == 0) goto L64
            java.lang.String r0 = "9774d56d682e549c"
            boolean r0 = r0.equals(r5)     // Catch: java.lang.Exception -> Lc7
            if (r0 == 0) goto L5d
            goto L64
        L5d:
            ca.da.ca.ia.c r8 = r7.f379b     // Catch: java.lang.Exception -> Lc7
            java.lang.String r5 = r8.d(r3, r5)     // Catch: java.lang.Exception -> Lc7
            goto Lcb
        L64:
            android.content.Context r0 = r7.f378a     // Catch: java.lang.Exception -> Lc7
            java.lang.String r1 = "snssdk_openudid"
            r4 = 0
            android.content.SharedPreferences r0 = r0.getSharedPreferences(r1, r4)     // Catch: java.lang.Exception -> Lc7
            java.lang.String r1 = r0.getString(r8, r3)     // Catch: java.lang.Exception -> Lc7
            boolean r6 = ca.da.ca.ja.t.b(r1)     // Catch: java.lang.Exception -> Lc7
            if (r6 != 0) goto Lc0
            java.security.SecureRandom r1 = new java.security.SecureRandom     // Catch: java.lang.Exception -> Lc7
            r1.<init>()     // Catch: java.lang.Exception -> Lc7
            java.math.BigInteger r3 = new java.math.BigInteger     // Catch: java.lang.Exception -> Lc7
            r6 = 80
            r3.<init>(r6, r1)     // Catch: java.lang.Exception -> Lc7
            r1 = 16
            java.lang.String r1 = r3.toString(r1)     // Catch: java.lang.Exception -> Lc7
            char r3 = r1.charAt(r4)     // Catch: java.lang.Exception -> Lc7
            r4 = 45
            if (r3 != r4) goto L97
            r3 = 1
            java.lang.String r1 = r1.substring(r3)     // Catch: java.lang.Exception -> Lc7
        L97:
            int r3 = r1.length()     // Catch: java.lang.Exception -> Lc7
            int r3 = 13 - r3
            if (r3 <= 0) goto Lb5
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lc7
            r4.<init>()     // Catch: java.lang.Exception -> Lc7
        La4:
            if (r3 <= 0) goto Lae
            r6 = 70
            r4.append(r6)     // Catch: java.lang.Exception -> Lc7
            int r3 = r3 + (-1)
            goto La4
        Lae:
            r4.append(r1)     // Catch: java.lang.Exception -> Lc7
            java.lang.String r1 = r4.toString()     // Catch: java.lang.Exception -> Lc7
        Lb5:
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch: java.lang.Exception -> Lc7
            r0.putString(r8, r1)     // Catch: java.lang.Exception -> Lc7
            r0.commit()     // Catch: java.lang.Exception -> Lc7
            goto Lc5
        Lc0:
            ca.da.ca.ia.a r8 = r7.f380c     // Catch: java.lang.Exception -> Lc7
            r8.d(r1, r3)     // Catch: java.lang.Exception -> Lc7
        Lc5:
            r5 = r1
            goto Lcb
        Lc7:
            r8 = move-exception
            ca.da.ca.ja.r.a(r2, r8)
        Lcb:
            boolean r8 = android.text.TextUtils.isEmpty(r5)
            if (r8 != 0) goto Lde
            java.lang.StringBuilder r8 = ca.ca.ca.ca.a.a(r5)
            java.lang.String r0 = r7.d
            r8.append(r0)
            java.lang.String r5 = r8.toString()
        Lde:
            boolean r8 = android.text.TextUtils.isEmpty(r5)
            if (r8 != 0) goto Le6
            ca.da.ca.ja.f.f = r5
        Le6:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ca.da.ca.ja.f.a(boolean):java.lang.String");
    }

    public String b() {
        if (!TextUtils.isEmpty(h)) {
            return h;
        }
        h = this.f379b.c("", "");
        return h;
    }

    public String a() {
        if (!TextUtils.isEmpty(g)) {
            return g;
        }
        try {
            SharedPreferences sharedPreferences = this.f378a.getSharedPreferences("snssdk_openudid", 0);
            String string = sharedPreferences.getString("clientudid", null);
            if (!t.b(string)) {
                string = UUID.randomUUID().toString();
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putString("clientudid", string);
                edit.commit();
            } else {
                this.f380c.b(string, null);
            }
            if (!TextUtils.isEmpty(string)) {
                string = string + this.d;
            }
            g = string;
            return string;
        } catch (Exception e) {
            r.a("", e);
            return "";
        }
    }

    public void a(String str) {
        if (!t.a(str) || t.a(str, h)) {
            return;
        }
        h = this.f379b.c(str, h);
    }

    public void a(Account account) {
        ca.da.ca.ia.a aVar = this.f380c;
        if (aVar != null) {
            aVar.a(account);
        }
    }

    public void a(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        r.a("DeviceParamsProvider#clearDidAndIid clearKey=" + str + " sDeviceId=" + h + " mCacheHandler.loadDeviceId()=" + this.f379b.c("", ""));
        if (TextUtils.isEmpty(str)) {
            return;
        }
        h = null;
        String str2 = "clear_key_prefix" + str;
        SharedPreferences sharedPreferences = context2.getSharedPreferences(this.e.f336b.J(), 0);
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
            this.f379b.a("device_id");
            if (r.f395b) {
                r.a("clearKey : " + str + " :clear installId and deviceId finish");
                return;
            }
            return;
        }
        if (r.f395b) {
            r.a("clearKey : " + str + " : is already cleared");
        }
    }
}

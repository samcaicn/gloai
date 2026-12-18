package glide.c_.b.i;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import cn.sharesdk.onekeyshare.BuildConfig;
import cn.sharesdk.onekeyshare.themes.classic.PlatformPageAdapter;
import glide.c_.b.j.d;
import java.util.Random;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class b {
    public static Context g;
    public static b h;
    public String a;
    public String b;

    /* renamed from: c, reason: collision with root package name */
    public long f806c;

    /* renamed from: d, reason: collision with root package name */
    public String f807d;

    /* renamed from: e, reason: collision with root package name */
    public String f808e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f809f = false;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class a {
        public static String a() {
            return "!@#23457";
        }

        public static String b(String str, String str2, boolean z) {
            String str3;
            if (b.g == null) {
                return null;
            }
            String string = b.g.getSharedPreferences(str, 0).getString(str2, null);
            if (TextUtils.isEmpty(string) || !z) {
                str3 = string;
            } else {
                String d2 = d();
                str3 = glide.c_.b.d.b.c(string, d2);
                if (TextUtils.isEmpty(str3)) {
                    str3 = glide.c_.b.d.b.c(string, a());
                    if (!TextUtils.isEmpty(str3)) {
                        c(str, str2, str3, true);
                    }
                }
                if (TextUtils.isEmpty(str3)) {
                    String.format("LocalPreference::getLocalPreferences failed %s，%s", string, d2);
                    d.c("TidStorage", "TidStorage.save LocalPreference::getLocalPreferences failed");
                }
            }
            d.c("TidStorage", "TidStorage.save LocalPreference::getLocalPreferences value " + string);
            return str3;
        }

        public static void c(String str, String str2, String str3, boolean z) {
            if (b.g == null) {
                return;
            }
            SharedPreferences sharedPreferences = b.g.getSharedPreferences(str, 0);
            if (z) {
                String d2 = d();
                String b = glide.c_.b.d.b.b(str3, d2);
                if (TextUtils.isEmpty(b)) {
                    String.format("LocalPreference::putLocalPreferences failed %s，%s", str3, d2);
                }
                str3 = b;
            }
            sharedPreferences.edit().putString(str2, str3).apply();
        }

        public static String d() {
            String str;
            try {
                str = b.g.getApplicationContext().getPackageName();
            } catch (Throwable th) {
                d.b(th);
                str = BuildConfig.FLAVOR;
            }
            if (TextUtils.isEmpty(str)) {
                str = "unknow";
            }
            return (str + "00000000").substring(0, 8);
        }

        public static void e(String str, String str2) {
            if (b.g == null) {
                return;
            }
            b.g.getSharedPreferences(str, 0).edit().remove(str2).apply();
        }

        public static boolean f(String str, String str2) {
            if (b.g == null) {
                return false;
            }
            return b.g.getSharedPreferences(str, 0).contains(str2);
        }
    }

    public static synchronized b a(Context context) {
        b bVar;
        synchronized (b.class) {
            if (h == null) {
                d.c("TidStorage", "getInstance");
                h = new b();
            }
            if (g == null) {
                h.f(context);
            }
            bVar = h;
        }
        return bVar;
    }

    public String b() {
        d.c("TidStorage", "TidStorage.getTid " + this.a);
        return this.a;
    }

    public void c(String str, String str2) {
        d.c("TidStorage", "TidStorage.save " + ("tid=" + str + ",clientKey=" + str2));
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        this.a = str;
        this.b = str2;
        this.f806c = System.currentTimeMillis();
        n();
        m();
    }

    public final boolean d(String str, String str2, String str3, String str4) {
        return TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4);
    }

    public String e() {
        d.c("TidStorage", "TidStorage.getClientKey " + this.b);
        return this.b;
    }

    public final void f(Context context) {
        if (context != null) {
            d.c("TidStorage", "TidStorage.initialize context != null");
            g = context.getApplicationContext();
        }
        if (this.f809f) {
            return;
        }
        this.f809f = true;
        i();
        j();
    }

    public String g() {
        String hexString = Long.toHexString(System.currentTimeMillis());
        return hexString.length() > 10 ? hexString.substring(hexString.length() - 10) : hexString;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0072, code lost:
    
        if (r5 == null) goto L49;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i() {
        /*
            r10 = this;
            android.content.Context r0 = glide.c_.b.i.b.g
            if (r0 != 0) goto L5
            return
        L5:
            java.lang.String r1 = "alipay_tid_storage"
            java.lang.String r2 = "upgraded_from_db"
            boolean r3 = glide.c_.b.i.b.a.f(r1, r2)
            java.lang.String r4 = "TidStorage"
            if (r3 == 0) goto L17
            java.lang.String r0 = "transferTidFromOldDb: already migrated. returning"
            glide.c_.b.j.d.c(r4, r0)
            return
        L17:
            r3 = 0
            java.lang.String r5 = "transferTidFromOldDb: tid from db: "
            glide.c_.b.j.d.c(r4, r5)     // Catch: java.lang.Throwable -> L6b
            glide.c_.b.i.a r5 = new glide.c_.b.i.a     // Catch: java.lang.Throwable -> L6b
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L6b
            glide.c_.b.j.b r3 = glide.c_.b.j.b.a(r0)     // Catch: java.lang.Throwable -> L69
            java.lang.String r3 = r3.e()     // Catch: java.lang.Throwable -> L69
            glide.c_.b.j.b r6 = glide.c_.b.j.b.a(r0)     // Catch: java.lang.Throwable -> L69
            java.lang.String r6 = r6.b()     // Catch: java.lang.Throwable -> L69
            java.lang.String r7 = r5.a(r3, r6)     // Catch: java.lang.Throwable -> L69
            java.lang.String r3 = r5.d(r3, r6)     // Catch: java.lang.Throwable -> L69
            boolean r6 = android.text.TextUtils.isEmpty(r7)     // Catch: java.lang.Throwable -> L69
            if (r6 != 0) goto L65
            boolean r6 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L69
            if (r6 != 0) goto L65
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L69
            r6.<init>()     // Catch: java.lang.Throwable -> L69
            java.lang.String r8 = "transferTidFromOldDb: tid from db is "
            r6.append(r8)     // Catch: java.lang.Throwable -> L69
            r6.append(r7)     // Catch: java.lang.Throwable -> L69
            java.lang.String r8 = ", "
            r6.append(r8)     // Catch: java.lang.Throwable -> L69
            r6.append(r3)     // Catch: java.lang.Throwable -> L69
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L69
            glide.c_.b.j.d.c(r4, r6)     // Catch: java.lang.Throwable -> L69
            r10.c(r7, r3)     // Catch: java.lang.Throwable -> L69
        L65:
            r5.close()
            goto L75
        L69:
            r3 = move-exception
            goto L6f
        L6b:
            r5 = move-exception
            r9 = r5
            r5 = r3
            r3 = r9
        L6f:
            glide.c_.b.j.d.b(r3)     // Catch: java.lang.Throwable -> La0
            if (r5 == 0) goto L75
            goto L65
        L75:
            java.lang.String r3 = "transferTidFromOldDb: removing database table"
            glide.c_.b.j.d.c(r4, r3)     // Catch: java.lang.Throwable -> L89
            glide.c_.b.i.a r3 = new glide.c_.b.i.a     // Catch: java.lang.Throwable -> L89
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L89
            r3.c()     // Catch: java.lang.Throwable -> L86
            r3.close()
            goto L92
        L86:
            r0 = move-exception
            r5 = r3
            goto L8a
        L89:
            r0 = move-exception
        L8a:
            glide.c_.b.j.d.b(r0)     // Catch: java.lang.Throwable -> L99
            if (r5 == 0) goto L92
            r5.close()
        L92:
            r0 = 0
            java.lang.String r3 = "updated"
            glide.c_.b.i.b.a.c(r1, r2, r3, r0)
            return
        L99:
            r0 = move-exception
            if (r5 == 0) goto L9f
            r5.close()
        L9f:
            throw r0
        La0:
            r0 = move-exception
            if (r5 == 0) goto La6
            r5.close()
        La6:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.c_.b.i.b.i():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j() {
        /*
            r9 = this;
            java.lang.String r0 = ""
            long r1 = java.lang.System.currentTimeMillis()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r2 = 0
            java.lang.String r3 = "alipay_tid_storage"
            java.lang.String r4 = "tidinfo"
            r5 = 1
            java.lang.String r3 = glide.c_.b.i.b.a.b(r3, r4, r5)     // Catch: java.lang.Exception -> L52
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Exception -> L52
            if (r4 != 0) goto L4e
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Exception -> L52
            r4.<init>(r3)     // Catch: java.lang.Exception -> L52
            java.lang.String r3 = "tid"
            java.lang.String r3 = r4.optString(r3, r0)     // Catch: java.lang.Exception -> L52
            java.lang.String r5 = "client_key"
            java.lang.String r5 = r4.optString(r5, r0)     // Catch: java.lang.Exception -> L4b
            java.lang.String r6 = "timestamp"
            long r7 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L48
            long r6 = r4.optLong(r6, r7)     // Catch: java.lang.Exception -> L48
            java.lang.Long r1 = java.lang.Long.valueOf(r6)     // Catch: java.lang.Exception -> L48
            java.lang.String r6 = "vimei"
            java.lang.String r6 = r4.optString(r6, r0)     // Catch: java.lang.Exception -> L48
            java.lang.String r7 = "vimsi"
            java.lang.String r0 = r4.optString(r7, r0)     // Catch: java.lang.Exception -> L46
            goto L5a
        L46:
            r0 = move-exception
            goto L56
        L48:
            r0 = move-exception
            r6 = r2
            goto L56
        L4b:
            r0 = move-exception
            r5 = r2
            goto L55
        L4e:
            r0 = r2
            r5 = r0
            r6 = r5
            goto L5b
        L52:
            r0 = move-exception
            r3 = r2
            r5 = r3
        L55:
            r6 = r5
        L56:
            glide.c_.b.j.d.b(r0)
            r0 = r2
        L5a:
            r2 = r3
        L5b:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "TidStorage.load "
            r3.append(r4)
            r3.append(r2)
            java.lang.String r4 = " "
            r3.append(r4)
            r3.append(r5)
            r3.append(r4)
            r3.append(r1)
            r3.append(r4)
            r3.append(r6)
            r3.append(r4)
            r3.append(r0)
            java.lang.String r3 = r3.toString()
            java.lang.String r4 = "TidStorage"
            glide.c_.b.j.d.c(r4, r3)
            boolean r3 = r9.d(r2, r5, r6, r0)
            if (r3 == 0) goto L95
            r9.k()
            goto La3
        L95:
            r9.a = r2
            r9.b = r5
            long r1 = r1.longValue()
            r9.f806c = r1
            r9.f807d = r6
            r9.f808e = r0
        La3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.c_.b.i.b.j():void");
    }

    public final void k() {
        this.a = BuildConfig.FLAVOR;
        this.b = g();
        this.f806c = System.currentTimeMillis();
        this.f807d = l();
        this.f808e = l();
        a.e("alipay_tid_storage", "tidinfo");
    }

    public final String l() {
        return Long.toHexString(System.currentTimeMillis()) + (new Random().nextInt(9000) + PlatformPageAdapter.MIN_CLICK_INTERVAL);
    }

    public final void m() {
    }

    public final void n() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tid", this.a);
            jSONObject.put("client_key", this.b);
            jSONObject.put("timestamp", this.f806c);
            jSONObject.put("vimei", this.f807d);
            jSONObject.put("vimsi", this.f808e);
            a.c("alipay_tid_storage", "tidinfo", jSONObject.toString(), true);
        } catch (Exception e2) {
            d.b(e2);
        }
    }
}

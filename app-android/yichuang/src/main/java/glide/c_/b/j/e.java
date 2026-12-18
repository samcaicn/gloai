package glide.c_.b.j;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Binder;
import android.text.TextUtils;
import android.util.Base64;
import cn.sharesdk.onekeyshare.BuildConfig;
import com.alipay.android.app.IAlixPay;
import com.alipay.android.app.IRemoteServiceCallback;
import com.alipay.sdk.app.AlipayResultActivity;
import glide.c_.b.j.n;
import java.util.concurrent.CountDownLatch;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class e {
    public Activity a;
    public IAlixPay b;

    /* renamed from: d, reason: collision with root package name */
    public boolean f813d;

    /* renamed from: e, reason: collision with root package name */
    public a f814e;

    /* renamed from: c, reason: collision with root package name */
    public final Object f812c = IAlixPay.class;

    /* renamed from: f, reason: collision with root package name */
    public ServiceConnection f815f = new f(this);
    public String g = null;
    public IRemoteServiceCallback h = new h(this);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public interface a {
        void a();

        void b();
    }

    public e(Activity activity, a aVar) {
        this.a = activity;
        this.f814e = aVar;
    }

    public static boolean i(String str, Context context) {
        try {
            Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
            intent.setClassName(str, "com.alipay.android.msp.ui.views.MspContainerActivity");
            if (intent.resolveActivityInfo(context.getPackageManager(), 0) != null) {
                return true;
            }
            glide.c_.b.a.k.a.c("biz", "BSPDetectFail", BuildConfig.FLAVOR);
            return false;
        } catch (Throwable th) {
            glide.c_.b.a.k.a.d("biz", "BSPDetectFail", th);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0053 A[Catch: all -> 0x005a, TryCatch #0 {all -> 0x005a, blocks: (B:3:0x0003, B:6:0x0017, B:9:0x0021, B:11:0x0027, B:14:0x002e, B:18:0x0037, B:20:0x003b, B:23:0x0046, B:24:0x004f, B:26:0x0053, B:27:0x0055, B:31:0x004b, B:33:0x0015), top: B:2:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String d(java.lang.String r6) {
        /*
            r5 = this;
            java.lang.String r0 = ""
            r1 = 0
            glide.c_.b.c.a r2 = glide.c_.b.c.a.l()     // Catch: java.lang.Throwable -> L5a
            java.util.List r2 = r2.k()     // Catch: java.lang.Throwable -> L5a
            glide.c_.b.c.a r3 = glide.c_.b.c.a.l()     // Catch: java.lang.Throwable -> L5a
            boolean r3 = r3.f799f     // Catch: java.lang.Throwable -> L5a
            if (r3 == 0) goto L15
            if (r2 != 0) goto L17
        L15:
            java.util.List<glide.c_.b.c.a$a> r2 = glide.c_.b.a.i.f790d     // Catch: java.lang.Throwable -> L5a
        L17:
            android.app.Activity r3 = r5.a     // Catch: java.lang.Throwable -> L5a
            glide.c_.b.j.n$a r2 = glide.c_.b.j.n.b(r3, r2)     // Catch: java.lang.Throwable -> L5a
            java.lang.String r3 = "failed"
            if (r2 == 0) goto L59
            boolean r4 = r2.a()     // Catch: java.lang.Throwable -> L5a
            if (r4 != 0) goto L59
            boolean r4 = r2.b()     // Catch: java.lang.Throwable -> L5a
            if (r4 == 0) goto L2e
            goto L59
        L2e:
            android.content.pm.PackageInfo r4 = r2.a     // Catch: java.lang.Throwable -> L5a
            boolean r4 = glide.c_.b.j.n.k(r4)     // Catch: java.lang.Throwable -> L5a
            if (r4 == 0) goto L37
            return r3
        L37:
            android.content.pm.PackageInfo r3 = r2.a     // Catch: java.lang.Throwable -> L5a
            if (r3 == 0) goto L4b
            java.lang.String r4 = "com.eg.android.AlipayGphone"
            java.lang.String r3 = r3.packageName     // Catch: java.lang.Throwable -> L5a
            boolean r3 = r4.equals(r3)     // Catch: java.lang.Throwable -> L5a
            if (r3 == 0) goto L46
            goto L4b
        L46:
            android.content.pm.PackageInfo r3 = r2.a     // Catch: java.lang.Throwable -> L5a
            java.lang.String r0 = r3.packageName     // Catch: java.lang.Throwable -> L5a
            goto L4f
        L4b:
            java.lang.String r0 = glide.c_.b.j.n.d()     // Catch: java.lang.Throwable -> L5a
        L4f:
            android.content.pm.PackageInfo r3 = r2.a     // Catch: java.lang.Throwable -> L5a
            if (r3 == 0) goto L55
            int r1 = r3.versionCode     // Catch: java.lang.Throwable -> L5a
        L55:
            r5.h(r2)     // Catch: java.lang.Throwable -> L5a
            goto L62
        L59:
            return r3
        L5a:
            r2 = move-exception
            java.lang.String r3 = "biz"
            java.lang.String r4 = "CheckClientSignEx"
            glide.c_.b.a.k.a.d(r3, r4, r2)
        L62:
            java.lang.String r6 = r5.f(r6, r0, r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.c_.b.j.e.d(java.lang.String):java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00eb, code lost:
    
        if (r9 != null) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ed, code lost:
    
        r9.setRequestedOrientation(0);
        r7.f813d = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0129, code lost:
    
        if (r9 != null) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String e(java.lang.String r8, java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.c_.b.j.e.e(java.lang.String, java.lang.String):java.lang.String");
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final String f(String str, String str2, int i) {
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        JSONObject jSONObject;
        String e2 = e(str, str2);
        boolean g = glide.c_.b.c.a.l().g();
        if ("failed".equals(e2) && "com.eg.android.AlipayGphone".equals(str2) && i > 125 && !g) {
            glide.c_.b.a.k.a.c("biz", "BSPNotStartByConfig", BuildConfig.FLAVOR);
        }
        if (!"failed".equals(e2) || !"com.eg.android.AlipayGphone".equals(str2) || i <= 125 || !g) {
            return e2;
        }
        Activity activity = this.a;
        if (activity == null || !i(str2, activity)) {
            return "scheme_failed";
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        String e3 = n.e(32);
        glide.c_.b.a.k.a.c("biz", "BSPStart", e3);
        AlipayResultActivity.a.put(e3, new g(this, countDownLatch));
        try {
            try {
                String[] split = str.split("&", -1);
                int length = split.length;
                int i2 = 0;
                while (true) {
                    str5 = null;
                    if (i2 >= length) {
                        str6 = BuildConfig.FLAVOR;
                        str7 = str6;
                        jSONObject = null;
                        break;
                    }
                    str5 = split[i2];
                    if (str5.startsWith("bizcontext=")) {
                        String substring = str5.substring(str5.indexOf("{"), str5.lastIndexOf("}") + 1);
                        int indexOf = str5.indexOf(substring);
                        str7 = str5.substring(0, indexOf);
                        str6 = str5.substring(indexOf + substring.length());
                        jSONObject = new JSONObject(substring);
                        if (jSONObject.optString("sc").equals("h5tonative")) {
                            jSONObject.put("sc", "h5tonative_scheme");
                        } else {
                            jSONObject.put("sc", "h5tonative_sdkscheme");
                        }
                    } else {
                        i2++;
                    }
                }
            } catch (Throwable th) {
                glide.c_.b.a.k.a.d("biz", "BSPEx", th);
                return "scheme_failed";
            }
        } catch (Exception e4) {
            try {
                glide.c_.b.a.k.a.e("biz", "BSPSCReplaceEx", e4, Base64.encodeToString(str.getBytes(), 2));
                str3 = str;
            } catch (InterruptedException e5) {
                glide.c_.b.a.k.a.d("biz", "BSPWaiting", e5);
                com.alipay.sdk.app.k kVar = com.alipay.sdk.app.k.g;
                return glide.c_.b.a.j.b(kVar.a(), kVar.b(), BuildConfig.FLAVOR);
            }
        }
        if (!TextUtils.isEmpty(str5)) {
            if (str.indexOf(str5) == str.lastIndexOf(str5)) {
                str3 = str.replace(str5, str7 + jSONObject.toString() + str6);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("sourcePid", Binder.getCallingPid());
                jSONObject2.put("external_info", str3);
                jSONObject2.put("pkgName", this.a.getPackageName());
                jSONObject2.put("session", e3);
                String str8 = "alipays://platformapi/startapp?appId=20000125&mqpSchemePay=" + Uri.encode(Base64.encodeToString(jSONObject2.toString().getBytes("UTF-8"), 2));
                Intent intent = new Intent();
                intent.setPackage(str2);
                intent.addFlags(268435456);
                intent.setData(Uri.parse(str8));
                this.a.startActivity(intent);
                glide.c_.b.c.a.l().b(this.a.getApplicationContext());
                countDownLatch.await();
                String str9 = this.g;
                try {
                    str4 = l.c(str9).get("resultStatus");
                    if (str4 == null) {
                        str4 = "null";
                    }
                } catch (Throwable th2) {
                    glide.c_.b.a.k.a.d("biz", "BSPStatEx", th2);
                    str4 = "unknown";
                }
                glide.c_.b.a.k.a.c("biz", "BSPDone-" + str4, BuildConfig.FLAVOR);
                if (!TextUtils.isEmpty(str9)) {
                    return str9;
                }
                glide.c_.b.a.k.a.c("biz", "BSPEmpty", BuildConfig.FLAVOR);
                return "scheme_failed";
            }
            throw new RuntimeException("multi ctx_args");
        }
        throw new RuntimeException("empty ctx_args");
    }

    public void g() {
        this.a = null;
    }

    public final void h(n.a aVar) {
        PackageInfo packageInfo;
        if (aVar == null || (packageInfo = aVar.a) == null) {
            return;
        }
        String str = packageInfo.packageName;
        Intent intent = new Intent();
        intent.setClassName(str, "com.alipay.android.app.TransProcessPayActivity");
        try {
            this.a.startActivity(intent);
        } catch (Throwable th) {
            glide.c_.b.a.k.a.d("biz", "StartLaunchAppTransEx", th);
        }
        Thread.sleep(200L);
    }
}

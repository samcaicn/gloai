package glide.c_.b.c;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.widget.TextView;
import cn.sharesdk.onekeyshare.BuildConfig;
import cn.sharesdk.onekeyshare.themes.classic.PlatformPageAdapter;
import com.alipay.mobilesecuritysdk.face.SecurityClientMobile;
import glide.c_.b.a.i;
import glide.c_.b.j.n;
import java.util.HashMap;
import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class c {

    /* renamed from: d, reason: collision with root package name */
    public static c f801d;
    public String a;
    public String b = "sdk-and-lite";

    /* renamed from: c, reason: collision with root package name */
    public String f802c;

    public c() {
        String a = i.a();
        if (i.c()) {
            return;
        }
        this.b += '_' + a;
    }

    public static synchronized c f() {
        c cVar;
        synchronized (c.class) {
            if (f801d == null) {
                f801d = new c();
            }
            cVar = f801d;
        }
        return cVar;
    }

    public String a(Context context) {
        if (context == null) {
            return BuildConfig.FLAVOR;
        }
        try {
            StringBuilder sb = new StringBuilder();
            String packageName = context.getPackageName();
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            sb.append("(");
            sb.append(packageName);
            sb.append(";");
            sb.append(packageInfo.versionCode);
            sb.append(")");
            return sb.toString();
        } catch (Exception unused) {
            return BuildConfig.FLAVOR;
        }
    }

    public final String b(Context context, HashMap<String, String> hashMap) {
        String str;
        try {
            str = SecurityClientMobile.GetApdid(context, hashMap);
        } catch (Throwable th) {
            glide.c_.b.j.d.b(th);
            glide.c_.b.a.k.a.d("third", "GetApdidEx", th);
            str = BuildConfig.FLAVOR;
        }
        if (TextUtils.isEmpty(str)) {
            glide.c_.b.a.k.a.c("third", "GetApdidNull", "apdid == null");
        }
        glide.c_.b.j.d.e("msp", "apdid:" + str);
        return str;
    }

    public String d(glide.c_.b.i.b bVar) {
        Context c2 = glide.c_.b.h.b.a().c();
        glide.c_.b.j.b a = glide.c_.b.j.b.a(c2);
        if (TextUtils.isEmpty(this.a)) {
            this.a = "Msp/15.6.5 (" + n.n() + ";" + n.t() + ";" + n.y(c2) + ";" + n.C(c2) + ";" + n.A(c2) + ";" + g(c2);
        }
        String b = glide.c_.b.j.b.d(c2).b();
        String E = n.E(c2);
        String m = m();
        String b2 = a.b();
        String e2 = a.e();
        String k = k();
        String i = i();
        if (bVar != null) {
            this.f802c = bVar.e();
        }
        String replace = Build.MANUFACTURER.replace(";", " ");
        String replace2 = Build.MODEL.replace(";", " ");
        boolean e3 = glide.c_.b.h.b.e();
        String i2 = a.i();
        String j = j(c2);
        String l = l(c2);
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append(";");
        sb.append(b);
        sb.append(";");
        sb.append(E);
        sb.append(";");
        sb.append(m);
        sb.append(";");
        sb.append(b2);
        sb.append(";");
        sb.append(e2);
        sb.append(";");
        sb.append(this.f802c);
        sb.append(";");
        sb.append(replace);
        sb.append(";");
        sb.append(replace2);
        sb.append(";");
        sb.append(e3);
        sb.append(";");
        sb.append(i2);
        sb.append(";");
        sb.append(n());
        sb.append(";");
        sb.append(this.b);
        sb.append(";");
        sb.append(k);
        sb.append(";");
        sb.append(i);
        sb.append(";");
        sb.append(j);
        sb.append(";");
        sb.append(l);
        if (bVar != null) {
            HashMap<String, String> hashMap = new HashMap<>();
            hashMap.put("tid", glide.c_.b.i.b.a(c2).b());
            hashMap.put("utdid", glide.c_.b.h.b.a().f());
            String h = h(c2, hashMap);
            if (!TextUtils.isEmpty(h)) {
                sb.append(";");
                sb.append(h);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public synchronized void e(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        PreferenceManager.getDefaultSharedPreferences(glide.c_.b.h.b.a().c()).edit().putString("trideskey", str).commit();
        glide.c_.b.b.a_.b = str;
    }

    public final String g(Context context) {
        return Float.toString(new TextView(context).getTextSize());
    }

    public final String h(Context context, HashMap<String, String> hashMap) {
        try {
            return (String) Executors.newFixedThreadPool(2).submit(new d(this, context, hashMap)).get(3000L, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            glide.c_.b.a.k.a.d("third", "GetApdidTimeout", th);
            return BuildConfig.FLAVOR;
        }
    }

    public String i() {
        String e2;
        Context c2 = glide.c_.b.h.b.a().c();
        SharedPreferences sharedPreferences = c2.getSharedPreferences("virtualImeiAndImsi", 0);
        String string = sharedPreferences.getString("virtual_imei", null);
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        if (TextUtils.isEmpty(glide.c_.b.i.b.a(c2).b())) {
            e2 = o();
        } else {
            e2 = glide.c_.b.j.b.a(c2).e();
        }
        String str = e2;
        sharedPreferences.edit().putString("virtual_imei", str).commit();
        return str;
    }

    public final String j(Context context) {
        WifiInfo connectionInfo = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConnectionInfo();
        return connectionInfo != null ? connectionInfo.getSSID() : "-1";
    }

    public String k() {
        String b;
        Context c2 = glide.c_.b.h.b.a().c();
        SharedPreferences sharedPreferences = c2.getSharedPreferences("virtualImeiAndImsi", 0);
        String string = sharedPreferences.getString("virtual_imsi", null);
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        if (TextUtils.isEmpty(glide.c_.b.i.b.a(c2).b())) {
            String f2 = glide.c_.b.h.b.a().f();
            if (TextUtils.isEmpty(f2)) {
                b = o();
            } else {
                b = f2.substring(3, 18);
            }
        } else {
            b = glide.c_.b.j.b.a(c2).b();
        }
        String str = b;
        sharedPreferences.edit().putString("virtual_imsi", str).commit();
        return str;
    }

    public final String l(Context context) {
        WifiInfo connectionInfo = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConnectionInfo();
        return connectionInfo != null ? connectionInfo.getBSSID() : "00";
    }

    public final String m() {
        return "1";
    }

    public final String n() {
        return "-1;-1";
    }

    public final String o() {
        return Long.toHexString(System.currentTimeMillis()) + (new Random().nextInt(9000) + PlatformPageAdapter.MIN_CLICK_INTERVAL);
    }
}

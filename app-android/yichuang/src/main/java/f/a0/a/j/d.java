package f.a0.a.j;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.volcengine.zeus.GlobalParam;
import com.volcengine.zeus.Zeus;
import com.volcengine.zeus.log.ZeusLogger;
import f.a0.a.g;
import f.a0.a.z.i;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import o.c0;
import o.e0;
import o.g0;
import o.h0;
import o.i0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class d {
    public static volatile d b;
    public final e0 a;

    public d() {
        e0.b bVar = new e0.b();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        bVar.e(5L, timeUnit);
        bVar.l(5L, timeUnit);
        bVar.n(5L, timeUnit);
        this.a = bVar.c();
    }

    public static d a() {
        if (b == null) {
            synchronized (d.class) {
                if (b == null) {
                    b = new d();
                }
            }
        }
        return b;
    }

    public static void c(int i2, String str, int i3) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.putOpt("status_code", f.a0.a.s.b.a(Integer.valueOf(i2)));
            jSONObject2.putOpt("logid", f.a0.a.s.b.a(str));
            jSONObject.putOpt("error_code", f.a0.a.s.b.a(Integer.valueOf(i3)));
        } catch (JSONException e) {
            e.printStackTrace();
        }
        g.c.a().b(g.c.c, jSONObject, null, jSONObject2);
    }

    public static boolean d(@NonNull Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                if (activeNetworkInfo.isConnected()) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public final f.a0.a.z.h<JSONObject, String> b(String str, String str2, String str3, String str4) {
        String str5;
        String concat;
        int i2;
        int hashCode;
        i0 execute;
        JSONObject jSONObject;
        h0 d = h0.d(c0.d(str3), str2);
        g0.a aVar = new g0.a();
        aVar.k(str);
        String str6 = Zeus.getPlugin(str4).mAppKey;
        String str7 = Zeus.getPlugin(str4).mAppSecretKey;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd'T'HHmmss'Z'", Locale.CHINA);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        String format = simpleDateFormat.format(new Date());
        String b2 = f.a0.a.z.d.b(format, str7);
        aVar.a("Authorization", "HMAC-SHA256 Credential=" + str6 + ",SignedHeaders=" + ("X-Mars-Date".toLowerCase() + ";") + ",Signature=" + f.a0.a.z.d.b(("X-Mars-Date".toLowerCase() + ":" + format.replaceAll("\\s", "") + "\n") + i.b(str2).toLowerCase(), b2));
        aVar.a("X-mars-date", format);
        String a = f.a0.a.z.g.a();
        aVar.a("Content-Type", str3);
        aVar.a("x-device-id", a);
        aVar.a("get-svc", "1");
        aVar.a("x-sdk-version", "0.0.1-beta.4200.108-rmdexso.16");
        Map<String, String> requestHeader = GlobalParam.getInstance().getRequestHeader();
        for (String str8 : requestHeader.keySet()) {
            String str9 = requestHeader.get(str8);
            if (str9 != null) {
                aVar.a(str8, str9);
            }
        }
        ZeusLogger.i(ZeusLogger.TAG_DOWNLOAD, "executePost, url: " + str + "\ndid: " + a + " sdkVersion: 0.0.1-beta.4200.108-rmdexso.16\nbody: " + str2);
        aVar.h(d);
        try {
            execute = this.a.b(aVar.b()).execute();
            str5 = execute.L("X-Tt-Logid");
            try {
            } catch (Throwable th) {
                th = th;
                concat = "Request plugin failed! ".concat(String.valueOf(th));
                i2 = g.c.a.f25f;
                hashCode = th.getClass().getName().hashCode();
                ZeusLogger.w(ZeusLogger.TAG_DOWNLOAD, concat);
                c(i2, str5, hashCode);
                return new f.a0.a.z.h<>(null, "");
            }
        } catch (Throwable th2) {
            th = th2;
            str5 = "";
        }
        if (execute.O() && execute.a() != null) {
            String R = execute.a().R();
            if (TextUtils.isEmpty(R)) {
                c(g.c.a.f26g, str5, -1);
                jSONObject = null;
            } else {
                jSONObject = new JSONObject(R);
                int optInt = jSONObject.optInt("error_no", -1);
                if (optInt != 0) {
                    c(g.c.a.f27h, str5, optInt);
                }
            }
            return new f.a0.a.z.h<>(jSONObject, str5);
        }
        concat = String.format("Request plugin failed! code = %s, message = %s, logid = %s", Integer.valueOf(execute.d()), execute.P(), str5);
        hashCode = execute.d();
        i2 = g.c.a.e;
        ZeusLogger.w(ZeusLogger.TAG_DOWNLOAD, concat);
        c(i2, str5, hashCode);
        return new f.a0.a.z.h<>(null, "");
    }
}

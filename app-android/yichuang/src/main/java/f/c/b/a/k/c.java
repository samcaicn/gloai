package f.c.b.a.k;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import cn.sharesdk.onekeyshare.BuildConfig;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class c {
    public String a;
    public String b;

    /* renamed from: c, reason: collision with root package name */
    public String f791c;

    /* renamed from: d, reason: collision with root package name */
    public String f792d;

    /* renamed from: e, reason: collision with root package name */
    public String f793e;

    /* renamed from: f, reason: collision with root package name */
    public String f794f;
    public String g;
    public String h;
    public String i = BuildConfig.FLAVOR;
    public String j;

    public c(Context context) {
        context = context != null ? context.getApplicationContext() : context;
        this.a = i();
        this.f791c = a(context);
        this.f792d = l();
        this.f793e = n();
        this.f794f = j(context);
        this.g = "-";
        this.h = "-";
        this.j = "-";
    }

    public final String a(Context context) {
        String str;
        String str2;
        String str3 = "-";
        if (context != null) {
            try {
                Context applicationContext = context.getApplicationContext();
                str = applicationContext.getPackageName();
                try {
                    str3 = applicationContext.getPackageManager().getPackageInfo(str, 0).versionName;
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                str = "-";
            }
            str2 = str3;
            str3 = str;
        } else {
            str2 = "-";
        }
        return String.format("%s,%s,-,-,-", str3, str2);
    }

    public String b(String str) {
        if (h()) {
            return BuildConfig.FLAVOR;
        }
        String m = m(str);
        this.b = m;
        return String.format("[(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s)]", this.a, m, this.f791c, this.f792d, this.f793e, this.f794f, this.g, this.h, this.i, this.j);
    }

    public final String c(Throwable th) {
        if (th == null) {
            return BuildConfig.FLAVOR;
        }
        StringBuffer stringBuffer = new StringBuffer();
        try {
            stringBuffer.append(th.getClass().getName());
            stringBuffer.append(":");
            stringBuffer.append(th.getMessage());
            stringBuffer.append(" 》 ");
            StackTraceElement[] stackTrace = th.getStackTrace();
            if (stackTrace != null) {
                for (StackTraceElement stackTraceElement : stackTrace) {
                    stringBuffer.append(stackTraceElement.toString() + " 》 ");
                }
            }
        } catch (Throwable unused) {
        }
        return stringBuffer.toString();
    }

    public void d(String str, String str2, String str3) {
        e(str, str2, str3, "-");
    }

    public void e(String str, String str2, String str3, String str4) {
        boolean isEmpty = TextUtils.isEmpty(this.i);
        String str5 = BuildConfig.FLAVOR;
        if (!isEmpty) {
            str5 = BuildConfig.FLAVOR + "^";
        }
        this.i += (str5 + String.format("%s,%s,%s,%s", str, str2, k(str3), str4));
    }

    public void f(String str, String str2, Throwable th) {
        d(str, str2, c(th));
    }

    public void g(String str, String str2, Throwable th, String str3) {
        e(str, str2, c(th), str3);
    }

    public boolean h() {
        return TextUtils.isEmpty(this.i);
    }

    @SuppressLint({"SimpleDateFormat"})
    public final String i() {
        return String.format("123456789,%s", new SimpleDateFormat("yyyy-MM-dd-HH:mm:ss").format(new Date()));
    }

    public final String j(Context context) {
        return String.format("%s,%s,%s,%s,%s,%s,%s,%s,%s,-", k(f.c.b.j.b.j(context)), "android", k(Build.VERSION.RELEASE), k(Build.MODEL), "-", k(f.c.b.j.b.a(context).b()), k(f.c.b.j.b.d(context).b()), "gw", k(f.c.b.j.b.a(context).e()));
    }

    public final String k(String str) {
        return TextUtils.isEmpty(str) ? BuildConfig.FLAVOR : str.replace("[", "【").replace("]", "】").replace("(", "（").replace(")", "）").replace(",", "，").replace("-", "=").replace("^", "~");
    }

    public final String l() {
        return String.format("android,3,%s,%s,com.alipay.mcpay,5.0,-,-,-", k("15.6.5"), k("h.a.3.6.5"));
    }

    public final String m(String str) {
        String str2;
        String[] split = str.split("&");
        String str3 = null;
        if (split != null) {
            String str4 = null;
            for (String str5 : split) {
                String[] split2 = str5.split("=");
                if (split2 != null && split2.length == 2) {
                    if (split2[0].equalsIgnoreCase("partner")) {
                        split2[1].replace("\"", BuildConfig.FLAVOR);
                    } else if (split2[0].equalsIgnoreCase("out_trade_no")) {
                        str3 = split2[1].replace("\"", BuildConfig.FLAVOR);
                    } else if (split2[0].equalsIgnoreCase("trade_no")) {
                        str4 = split2[1].replace("\"", BuildConfig.FLAVOR);
                    }
                }
            }
            str2 = str3;
            str3 = str4;
        } else {
            str2 = null;
        }
        String k = k(str3);
        String k2 = k(str2);
        return String.format("%s,%s,-,%s,-,-,-", k, k2, k(k2));
    }

    public final String n() {
        return String.format("%s,%s,-,-,-", k(f.c.b.i.b.a(f.c.b.h.b.a().c()).b()), k(f.c.b.h.b.a().f()));
    }
}

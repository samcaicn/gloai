package glide.c_.b.j;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import android.webkit.WebView;
import cn.sharesdk.framework.InnerShareParams;
import cn.sharesdk.onekeyshare.BuildConfig;
import com.alipay.sdk.app.EnvUtils;
import glide.c_.b.c.a;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.net.URLDecoder;
import java.security.PublicKey;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.interfaces.RSAPublicKey;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class n {
    public static final String[] a = {"10.1.5.1013151", "10.1.5.1013148"};

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static final class a {
        public final PackageInfo a;
        public final int b;

        /* renamed from: c, reason: collision with root package name */
        public final String f816c;

        public a(PackageInfo packageInfo, int i, String str) {
            this.a = packageInfo;
            this.b = i;
            this.f816c = str;
        }

        public boolean a() {
            Signature[] signatureArr = this.a.signatures;
            if (signatureArr == null || signatureArr.length == 0) {
                return false;
            }
            for (Signature signature : signatureArr) {
                String o = n.o(signature.toByteArray());
                if (o != null && !TextUtils.equals(o, this.f816c)) {
                    glide.c_.b.a.k.a.c("biz", "PublicKeyUnmatch", String.format("Got %s, expected %s", o, this.f816c));
                    return true;
                }
            }
            return false;
        }

        public boolean b() {
            return this.a.versionCode < this.b;
        }
    }

    public static String A(Context context) {
        DisplayMetrics G = G(context);
        return G.widthPixels + "*" + G.heightPixels;
    }

    public static String B(String str) {
        try {
            return URLDecoder.decode(str, "utf-8");
        } catch (UnsupportedEncodingException e2) {
            glide.c_.b.a.k.a.d("biz", "H5PayDataAnalysisError", e2);
            return BuildConfig.FLAVOR;
        }
    }

    public static String C(Context context) {
        String a2 = m.a(context);
        return a2.substring(0, a2.indexOf("://"));
    }

    public static boolean D(String str) {
        return Pattern.compile("^http(s)?://([a-z0-9_\\-]+\\.)*(alipaydev|alipay|taobao)\\com|net(:\\d+)?(/.*)?$").matcher(str).matches();
    }

    public static String E(Context context) {
        return "-1;-1";
    }

    public static String F(Context context) {
        return v(context, context.getPackageName());
    }

    public static DisplayMetrics G(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getApplicationContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics;
    }

    public static a a(Context context, String str, int i, String str2) {
        PackageInfo packageInfo;
        if (EnvUtils.a() && "com.eg.android.AlipayGphone".equals(str)) {
            str = "com.eg.android.AlipayGphoneRC";
        }
        try {
            packageInfo = m(context, str);
        } catch (Throwable th) {
            glide.c_.b.a.k.a.d("auth", "GetPackageInfoEx", th);
            packageInfo = null;
        }
        if (s(packageInfo)) {
            return c(packageInfo, i, str2);
        }
        return null;
    }

    public static a b(Context context, List<a.C0025a> list) {
        a a2;
        if (list == null) {
            return null;
        }
        for (a.C0025a c0025a : list) {
            if (c0025a != null && (a2 = a(context, c0025a.a, c0025a.b, c0025a.f800c)) != null && !a2.a() && !a2.b()) {
                return a2;
            }
        }
        return null;
    }

    public static a c(PackageInfo packageInfo, int i, String str) {
        if (packageInfo == null) {
            return null;
        }
        return new a(packageInfo, i, str);
    }

    public static String d() {
        if (EnvUtils.a()) {
            return "com.eg.android.AlipayGphoneRC";
        }
        try {
            return glide.c_.b.a.i.f790d.get(0).a;
        } catch (Throwable unused) {
            return "com.eg.android.AlipayGphone";
        }
    }

    public static String e(int i) {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            int nextInt = random.nextInt(3);
            if (nextInt == 0) {
                sb.append(String.valueOf((char) Math.round((Math.random() * 25.0d) + 65.0d)));
            } else if (nextInt == 1) {
                sb.append(String.valueOf((char) Math.round((Math.random() * 25.0d) + 97.0d)));
            } else if (nextInt == 2) {
                sb.append(String.valueOf(new Random().nextInt(10)));
            }
        }
        return sb.toString();
    }

    public static String f(Context context, String str) {
        String str2 = BuildConfig.FLAVOR;
        try {
            String str3 = BuildConfig.FLAVOR;
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getApplicationContext().getSystemService(InnerShareParams.ACTIVITY)).getRunningAppProcesses()) {
                if (runningAppProcessInfo.processName.equals(str)) {
                    str3 = str3 + "#M";
                } else {
                    if (runningAppProcessInfo.processName.startsWith(str + ":")) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(str3);
                        sb.append("#");
                        sb.append(runningAppProcessInfo.processName.replace(str + ":", BuildConfig.FLAVOR));
                        str3 = sb.toString();
                    }
                }
            }
            str2 = str3;
        } catch (Throwable unused) {
        }
        if (str2.length() > 0) {
            str2 = str2.substring(1);
        }
        return str2.length() == 0 ? "N" : str2;
    }

    public static String g(String str) {
        return (EnvUtils.a() && TextUtils.equals(str, "com.eg.android.AlipayGphoneRC")) ? "com.eg.android.AlipayGphoneRC.IAlixPay" : "com.eg.android.AlipayGphone.IAlixPay";
    }

    public static String h(String str, String str2, String str3) {
        try {
            int indexOf = str3.indexOf(str) + str.length();
            if (indexOf <= str.length()) {
                return BuildConfig.FLAVOR;
            }
            int indexOf2 = TextUtils.isEmpty(str2) ? 0 : str3.indexOf(str2, indexOf);
            if (indexOf2 < 1) {
                return str3.substring(indexOf);
            }
            return str3.substring(indexOf, indexOf2);
        } catch (Throwable unused) {
            return BuildConfig.FLAVOR;
        }
    }

    public static boolean j(Context context) {
        try {
            return context.getPackageManager().getPackageInfo("com.alipay.android.app", 128) != null;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public static boolean k(PackageInfo packageInfo) {
        if (packageInfo == null) {
            return false;
        }
        try {
            String str = packageInfo.versionName;
            String[] strArr = a;
            if (!TextUtils.equals(str, strArr[0])) {
                if (!TextUtils.equals(str, strArr[1])) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean l(WebView webView, String str, Activity activity) {
        int parseInt;
        String substring;
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (activity == null) {
            return false;
        }
        if (!str.toLowerCase().startsWith("alipays://platformapi/startApp?".toLowerCase()) && !str.toLowerCase().startsWith("intent://platformapi/startapp?".toLowerCase())) {
            if (!TextUtils.equals(str, "sdklite://h5quit") && !TextUtils.equals(str, "http://m.alipay.com/?action=h5quit")) {
                if (!str.startsWith("sdklite://h5quit?result=")) {
                    return false;
                }
                try {
                    String substring2 = str.substring(str.indexOf("sdklite://h5quit?result=") + 24);
                    parseInt = Integer.parseInt(substring2.substring(substring2.lastIndexOf("&end_code=") + 10));
                } catch (Exception unused) {
                    glide.c_.b.a.j.c(glide.c_.b.a.j.h());
                }
                if (parseInt != com.alipay.sdk.app.k.a.a() && parseInt != com.alipay.sdk.app.k.g.a()) {
                    com.alipay.sdk.app.k b = com.alipay.sdk.app.k.b(com.alipay.sdk.app.k.b.a());
                    glide.c_.b.a.j.c(glide.c_.b.a.j.b(b.a(), b.b(), BuildConfig.FLAVOR));
                    activity.runOnUiThread(new o(activity));
                    return true;
                }
                if (glide.c_.b.b.a_.f795c) {
                    StringBuilder sb = new StringBuilder();
                    String decode = URLDecoder.decode(str);
                    String decode2 = URLDecoder.decode(decode);
                    String str2 = decode2.substring(decode2.indexOf("sdklite://h5quit?result=") + 24, decode2.lastIndexOf("&end_code=")).split("&return_url=")[0];
                    int indexOf = decode.indexOf("&return_url=") + 12;
                    sb.append(str2);
                    sb.append("&return_url=");
                    sb.append(decode.substring(indexOf, decode.indexOf("&", indexOf)));
                    sb.append(decode.substring(decode.indexOf("&", indexOf)));
                    substring = sb.toString();
                } else {
                    String decode3 = URLDecoder.decode(str);
                    substring = decode3.substring(decode3.indexOf("sdklite://h5quit?result=") + 24, decode3.lastIndexOf("&end_code="));
                }
                com.alipay.sdk.app.k b2 = com.alipay.sdk.app.k.b(parseInt);
                glide.c_.b.a.j.c(glide.c_.b.a.j.b(b2.a(), b2.b(), substring));
                activity.runOnUiThread(new o(activity));
                return true;
            }
            glide.c_.b.a.j.c(glide.c_.b.a.j.f());
            activity.finish();
            return true;
        }
        try {
            a b3 = b(activity, glide.c_.b.a.i.f790d);
            if (b3 != null && !b3.b() && !b3.a()) {
                if (str.startsWith("intent://platformapi/startapp")) {
                    str = str.replaceFirst("intent://platformapi/startapp\\?", "alipays://platformapi/startApp?");
                }
                activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            }
        } catch (Throwable unused2) {
        }
        return true;
    }

    public static PackageInfo m(Context context, String str) {
        return context.getPackageManager().getPackageInfo(str, 192);
    }

    public static String n() {
        return "Android " + Build.VERSION.RELEASE;
    }

    public static String o(byte[] bArr) {
        BigInteger modulus;
        try {
            PublicKey publicKey = ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(bArr))).getPublicKey();
            if (!(publicKey instanceof RSAPublicKey) || (modulus = ((RSAPublicKey) publicKey).getModulus()) == null) {
                return null;
            }
            return modulus.toString(16);
        } catch (Exception e2) {
            glide.c_.b.a.k.a.d("auth", "GetPublicKeyFromSignEx", e2);
            return null;
        }
    }

    public static Map<String, String> p(String str) {
        HashMap hashMap = new HashMap();
        for (String str2 : str.split("&")) {
            int indexOf = str2.indexOf("=", 1);
            if (-1 != indexOf) {
                hashMap.put(str2.substring(0, indexOf), URLDecoder.decode(str2.substring(indexOf + 1)));
            }
        }
        return hashMap;
    }

    public static boolean q(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(d(), 128);
            if (packageInfo == null) {
                return false;
            }
            return packageInfo.versionCode < 99;
        } catch (Throwable th) {
            d.b(th);
            return false;
        }
    }

    public static boolean r(Context context, List<a.C0025a> list) {
        try {
            for (a.C0025a c0025a : list) {
                if (c0025a != null) {
                    String str = c0025a.a;
                    if (EnvUtils.a() && "com.eg.android.AlipayGphone".equals(str)) {
                        str = "com.eg.android.AlipayGphoneRC";
                    }
                    try {
                        if (context.getPackageManager().getPackageInfo(str, 128) != null) {
                            return true;
                        }
                    } catch (PackageManager.NameNotFoundException unused) {
                        continue;
                    }
                }
            }
            return false;
        } catch (Throwable th) {
            glide.c_.b.a.k.a.d("biz", "CheckLaunchAppExistEx", th);
            return false;
        }
    }

    public static boolean s(PackageInfo packageInfo) {
        String str = BuildConfig.FLAVOR;
        boolean z = false;
        if (packageInfo == null) {
            str = BuildConfig.FLAVOR + "info == null";
        } else {
            Signature[] signatureArr = packageInfo.signatures;
            if (signatureArr == null) {
                str = BuildConfig.FLAVOR + "info.signatures == null";
            } else if (signatureArr.length <= 0) {
                str = BuildConfig.FLAVOR + "info.signatures.length <= 0";
            } else {
                z = true;
            }
        }
        if (!z) {
            glide.c_.b.a.k.a.c("auth", "NotIncludeSignatures", str);
        }
        return z;
    }

    public static String t() {
        String x = x();
        int indexOf = x.indexOf("-");
        if (indexOf != -1) {
            x = x.substring(0, indexOf);
        }
        int indexOf2 = x.indexOf("\n");
        if (indexOf2 != -1) {
            x = x.substring(0, indexOf2);
        }
        return "Linux " + x;
    }

    public static String u(Context context) {
        return " (" + n() + ";" + t() + ";" + y(context) + ";;" + A(context) + ")(sdk android)";
    }

    public static String v(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 128).versionName;
        } catch (Throwable th) {
            glide.c_.b.a.k.a.d("biz", "GetPackageInfoEx", th);
            return BuildConfig.FLAVOR;
        }
    }

    public static Map<String, String> w(String str) {
        HashMap hashMap = new HashMap(4);
        int indexOf = str.indexOf(63);
        if (indexOf != -1 && indexOf < str.length() - 1) {
            for (String str2 : str.substring(indexOf + 1).split("&")) {
                int indexOf2 = str2.indexOf(61, 1);
                if (indexOf2 != -1 && indexOf2 < str2.length() - 1) {
                    hashMap.put(str2.substring(0, indexOf2), B(str2.substring(indexOf2 + 1)));
                }
            }
        }
        return hashMap;
    }

    public static String x() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/version"), 256);
            try {
                String readLine = bufferedReader.readLine();
                bufferedReader.close();
                Matcher matcher = Pattern.compile("\\w+\\s+\\w+\\s+([^\\s]+)\\s+\\(([^\\s@]+(?:@[^\\s.]+)?)[^)]*\\)\\s+\\((?:[^(]*\\([^)]*\\))?[^)]*\\)\\s+([^\\s]+)\\s+(?:PREEMPT\\s+)?(.+)").matcher(readLine);
                if (!matcher.matches() || matcher.groupCount() < 4) {
                    return "Unavailable";
                }
                return matcher.group(1) + "\n" + matcher.group(2) + " " + matcher.group(3) + "\n" + matcher.group(4);
            } catch (Throwable th) {
                bufferedReader.close();
                throw th;
            }
        } catch (IOException unused) {
            return "Unavailable";
        }
    }

    public static String y(Context context) {
        return context.getResources().getConfiguration().locale.toString();
    }

    public static JSONObject z(String str) {
        try {
            return new JSONObject(str);
        } catch (Throwable unused) {
            return new JSONObject();
        }
    }
}

package glide.c_.b.j;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import cn.sharesdk.onekeyshare.BuildConfig;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class b {

    /* renamed from: d, reason: collision with root package name */
    public static b f810d;
    public String a;
    public String b;

    /* renamed from: c, reason: collision with root package name */
    public String f811c;

    public b(Context context) {
        try {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) context.getApplicationContext().getSystemService("phone");
                f(telephonyManager.getDeviceId());
                c(telephonyManager.getSubscriberId());
                String macAddress = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConnectionInfo().getMacAddress();
                this.f811c = macAddress;
                if (!TextUtils.isEmpty(macAddress)) {
                    return;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                if (!TextUtils.isEmpty(this.f811c)) {
                    return;
                }
            }
            this.f811c = "00:00:00:00:00:00";
        } catch (Throwable th) {
            if (TextUtils.isEmpty(this.f811c)) {
                this.f811c = "00:00:00:00:00:00";
            }
            throw th;
        }
    }

    public static b a(Context context) {
        if (f810d == null) {
            f810d = new b(context);
        }
        return f810d;
    }

    public static com.alipay.sdk.util.d d(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.getType() == 0) {
                return com.alipay.sdk.util.d.a(activeNetworkInfo.getSubtype());
            }
            if (activeNetworkInfo != null && activeNetworkInfo.getType() == 1) {
                return com.alipay.sdk.util.d.a_;
            }
            return com.alipay.sdk.util.d.o;
        } catch (Exception unused) {
            return com.alipay.sdk.util.d.o;
        }
    }

    public static String h(Context context) {
        return a(context).g().substring(0, 8);
    }

    public static String j(Context context) {
        if (context == null) {
            return BuildConfig.FLAVOR;
        }
        try {
            return context.getResources().getConfiguration().locale.toString();
        } catch (Throwable unused) {
            return BuildConfig.FLAVOR;
        }
    }

    public String b() {
        if (TextUtils.isEmpty(this.a)) {
            this.a = "000000000000000";
        }
        return this.a;
    }

    public void c(String str) {
        if (str != null) {
            str = (str + "000000000000000").substring(0, 15);
        }
        this.a = str;
    }

    public String e() {
        if (TextUtils.isEmpty(this.b)) {
            this.b = "000000000000000";
        }
        return this.b;
    }

    public void f(String str) {
        if (str != null) {
            byte[] bytes = str.getBytes();
            for (int i = 0; i < bytes.length; i++) {
                if (bytes[i] < 48 || bytes[i] > 57) {
                    bytes[i] = 48;
                }
            }
            str = (new String(bytes) + "000000000000000").substring(0, 15);
        }
        this.b = str;
    }

    public String g() {
        String str = e() + "|";
        String b = b();
        if (TextUtils.isEmpty(b)) {
            return str + "000000000000000";
        }
        return str + b;
    }

    public String i() {
        return this.f811c;
    }
}

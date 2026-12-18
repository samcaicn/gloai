package glide.w_.a.m;

import android.Manifest;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.content.ContextCompat;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.applog.util.SensitiveUtils;
import com.six.common.app.CommonApp;
import com.tencent.trtc.TRTCCloudDef;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;

/* compiled from: AppTools.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public static Context f81534a;

    /* renamed from: b, reason: collision with root package name */
    public static int f81535b;

    /* renamed from: c, reason: collision with root package name */
    public static long f81536c;

    /* compiled from: AppTools.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class a implements View.OnSystemUiVisibilityChangeListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Window f81537a;

        public a(Window window) {
            this.f81537a = window;
        }

        @Override // android.view.View.OnSystemUiVisibilityChangeListener
        public void onSystemUiVisibilityChange(int i2) {
            this.f81537a.getDecorView().setSystemUiVisibility(5894);
        }
    }

    public static int A() {
        try {
            return f81534a.getPackageManager().getPackageInfo(f81534a.getPackageName(), 16384).versionCode;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static String B() {
        try {
            return f81534a.getPackageManager().getPackageInfo(f81534a.getPackageName(), 16384).versionName;
        } catch (Exception e2) {
            e2.printStackTrace();
            return "出现异常";
        }
    }

    public static void C(Window window) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            window.setAttributes(attributes);
        }
        if (i2 >= 21) {
            window.getDecorView().setOnSystemUiVisibilityChangeListener(null);
            window.getDecorView().setSystemUiVisibility(5894);
            window.setStatusBarColor(0);
            window.setNavigationBarColor(0);
            window.getDecorView().setOnSystemUiVisibilityChangeListener(new a(window));
        }
    }

    public static void D(Context context) {
        f81534a = context;
    }

    public static String E(int i2) {
        return (i2 & 255) + "." + ((i2 >> 8) & 255) + "." + ((i2 >> 16) & 255) + "." + ((i2 >> 24) & 255);
    }

    public static Boolean F() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - f81536c <= 500) {
            return Boolean.TRUE;
        }
        f81536c = currentTimeMillis;
        return Boolean.FALSE;
    }

    public static boolean G(String str) {
        if (TextUtils.isEmpty(str)) {
            b.f("请输入需要定制的普通会员激活码");
            return false;
        }
        if (str.contains(" ")) {
            b.f("请去掉普通会员激活码中的空格");
            return false;
        }
        if (str.length() != 6) {
            b.f("普通会员激活码需要6位");
            return false;
        }
        if (str.matches(".*[A-Za-z].*[0-9]|.*[0-9].*[A-Za-z]")) {
            return true;
        }
        b.f("普通会员激活码需要包含数字跟字母");
        return false;
    }

    public static boolean H(String str) {
        if (TextUtils.isEmpty(str)) {
            b.f("请输入密码");
            return false;
        }
        if (str.contains(" ")) {
            b.f("请去掉密码中的空格");
            return false;
        }
        if (str.matches("^[0-9A-Za-z]{6,14}$")) {
            return I(str);
        }
        int length = str.length();
        if (length < 6) {
            b.f("密码最少需要6位");
            return false;
        }
        if (length > 14) {
            b.f("密码最长不超过14位");
            return false;
        }
        b.f("密码只能使用数字跟字母");
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0046, code lost:
    
        glide.w_.a.m.b.f("密码不能连续6位正序的字母或者数字");
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004b, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean I(java.lang.String r10) {
        /*
            char[] r10 = r10.toCharArray()
            r0 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
        L9:
            int r5 = r10.length
            r6 = 1
            int r5 = r5 - r6
            r7 = 4
            if (r1 >= r5) goto L44
            char r5 = r10[r1]
            int r8 = r1 + 1
            char r9 = r10[r8]
            boolean r5 = J(r5, r9)
            if (r5 == 0) goto L1e
            int r2 = r2 + 1
            goto L1f
        L1e:
            r2 = 0
        L1f:
            char r5 = r10[r1]
            char r9 = r10[r8]
            boolean r5 = K(r5, r9)
            if (r5 == 0) goto L2c
            int r3 = r3 + 1
            goto L2d
        L2c:
            r3 = 0
        L2d:
            char r1 = r10[r1]
            char r5 = r10[r8]
            boolean r1 = j(r1, r5)
            if (r1 == 0) goto L3a
            int r4 = r4 + 1
            goto L3b
        L3a:
            r4 = 0
        L3b:
            if (r2 > r7) goto L44
            if (r3 > r7) goto L44
            if (r4 <= r7) goto L42
            goto L44
        L42:
            r1 = r8
            goto L9
        L44:
            if (r2 <= r7) goto L4c
            java.lang.String r10 = "密码不能连续6位正序的字母或者数字"
            glide.w_.a.m.b.f(r10)
            return r0
        L4c:
            if (r3 <= r7) goto L54
            java.lang.String r10 = "密码不能连续6位倒序的字母或者数字"
            glide.w_.a.m.b.f(r10)
            return r0
        L54:
            if (r4 <= r7) goto L5c
            java.lang.String r10 = "密码不能连续6位相同的字母或者数字"
            glide.w_.a.m.b.f(r10)
            return r0
        L5c:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.w_.a.m.c.I(java.lang.String):boolean");
    }

    public static boolean J(char c2, char c3) {
        return c3 - c2 == 1;
    }

    public static boolean K(char c2, char c3) {
        return c3 - c2 == -1;
    }

    public static boolean L(Context context) {
        return ((ConnectivityManager) context.getSystemService("connectivity")).getNetworkInfo(1).isConnected();
    }

    public static boolean M(Bitmap bitmap, String str) {
        if (bitmap == null) {
            return false;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(e(str));
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public static boolean N(Bitmap bitmap, String str, String str2) {
        if (bitmap == null) {
            return false;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(e(str));
            if (str2.toLowerCase().contains("png")) {
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            } else {
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            }
            fileOutputStream.flush();
            fileOutputStream.close();
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public static boolean O(Bitmap bitmap, String str) {
        if (bitmap == null) {
            return false;
        }
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(e(str)));
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, bufferedOutputStream);
            bufferedOutputStream.flush();
            bufferedOutputStream.close();
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public static boolean P(Bitmap bitmap, String str) {
        if (bitmap == null) {
            return false;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(e(str));
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public static boolean Q(Bitmap bitmap, String str) {
        if (bitmap == null) {
            return false;
        }
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(e(str)));
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, bufferedOutputStream);
            bufferedOutputStream.flush();
            bufferedOutputStream.close();
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public static File a(String str, String str2, File file) {
        try {
            String[] list = CommonApp.e().getAssets().list(str);
            if (list != null && list.length > 0) {
                for (String str3 : list) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    String str4 = File.separator;
                    sb.append(str4);
                    sb.append(str3);
                    a(sb.toString(), str4 + str3, file);
                }
                return null;
            }
            File file2 = new File(((Object) file.getAbsoluteFile()) + str2);
            InputStream open = CommonApp.e().getAssets().open(str);
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            byte[] bArr = new byte[4096];
            while (true) {
                int read = open.read(bArr);
                if (read == -1) {
                    fileOutputStream.flush();
                    open.close();
                    fileOutputStream.close();
                    return file2;
                }
                fileOutputStream.write(bArr, 0, read);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static void b(String str) {
        c(str, "复制成功");
    }

    public static void c(String str, String str2) {
        ((ClipboardManager) f81534a.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Label", str));
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        b.f(str2);
    }

    public static void d(String str) {
        ((ClipboardManager) f81534a.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Label", str));
    }

    public static File e(String str) {
        try {
            File file = new File(str);
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            if (!file.exists()) {
                file.createNewFile();
            }
            return file;
        } catch (IOException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static File f(String str) {
        try {
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
            return file;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static boolean g(String str) {
        File file = new File(str);
        if (!file.exists()) {
            return false;
        }
        if (file.isFile()) {
            file.delete();
            return true;
        }
        String[] list = file.list();
        boolean z = false;
        for (int i2 = 0; i2 < list.length; i2++) {
            String str2 = File.separator;
            File file2 = str.endsWith(str2) ? new File(str + list[i2]) : new File(str + str2 + list[i2]);
            if (file2.isFile()) {
                file2.delete();
            }
            if (file2.isDirectory()) {
                g(str + "/" + list[i2]);
                h(str + "/" + list[i2]);
                z = true;
            }
        }
        return z;
    }

    public static void h(String str) {
        try {
            g(str);
            new File(str.toString()).delete();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static int i(float f2) {
        return (int) ((f2 * f81534a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static boolean j(char c2, char c3) {
        return c3 - c2 == 0;
    }

    public static String k(double d2) {
        return new BigDecimal(Double.toString(d2)).stripTrailingZeros().toPlainString();
    }

    public static synchronized String l() {
        String string;
        synchronized (c.class) {
            try {
                string = f81534a.getResources().getString(f81534a.getPackageManager().getPackageInfo(f81534a.getPackageName(), 0).applicationInfo.labelRes);
            } catch (Exception e2) {
                e2.printStackTrace();
                return null;
            }
        }
        return string;
    }

    public static synchronized String m() {
        synchronized (c.class) {
        }
        return "易创相机";
    }

    public static String n() {
        String v = v(f81534a, SensitiveUtils.CHANNEL_KEY);
        if ("0".equals(v)) {
            v = "0000";
        }
        if (v.startsWith("C")) {
            return v;
        }
        return "C" + v;
    }

    public static String o(Context context) {
        ClipData primaryClip = ((ClipboardManager) context.getSystemService("clipboard")).getPrimaryClip();
        if (primaryClip == null) {
            return "";
        }
        ClipData.Item itemAt = primaryClip.getItemAt(0);
        return itemAt.getText() == null ? "" : itemAt.getText().toString();
    }

    public static int p(int i2) {
        return f81534a.getResources().getColor(i2);
    }

    public static String q(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return str.split("/")[r1.length - 1];
    }

    public static String r() {
        String str = null;
        try {
            TelephonyManager telephonyManager = (TelephonyManager) CommonApp.e().getSystemService("phone");
            if (Build.VERSION.SDK_INT >= 29) {
                str = Settings.System.getString(CommonApp.e().getContentResolver(), "android_id");
            } else {
                if (ContextCompat.checkSelfPermission(CommonApp.e(), Manifest.permission.READ_PHONE_STATE) != 0) {
                    return null;
                }
                str = telephonyManager.getDeviceId();
            }
            if (str == null || "".equals(str)) {
                return glide.w_.a.f.k_.d.f(CommonApp.e());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            if (str == null || "".equals(str)) {
                return glide.w_.a.f.k_.d.f(CommonApp.e());
            }
        }
        return str;
    }

    public static String s() {
        String str;
        try {
        } catch (Exception e2) {
            e2.printStackTrace();
            str = "";
        }
        if (ContextCompat.checkSelfPermission(CommonApp.e(), Manifest.permission.READ_PHONE_STATE) != 0) {
            return null;
        }
        str = ((TelephonyManager) CommonApp.e().getSystemService("phone")).getSubscriberId();
        if (TextUtils.isEmpty(str)) {
            str = glide.w_.a.f.k_.d.k(0);
        }
        return TextUtils.isEmpty(str) ? glide.w_.a.f.k_.d.k(1) : str;
    }

    public static String t(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return null;
        }
        if (activeNetworkInfo.getType() != 0) {
            if (activeNetworkInfo.getType() == 1) {
                return E(((WifiManager) context.getSystemService("wifi")).getConnectionInfo().getIpAddress());
            }
            if (activeNetworkInfo.getType() == 9) {
                return u();
            }
            return null;
        }
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress nextElement = inetAddresses.nextElement();
                    if (!nextElement.isLoopbackAddress() && (nextElement instanceof Inet4Address)) {
                        return nextElement.getHostAddress();
                    }
                }
            }
            return null;
        } catch (SocketException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static String u() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress nextElement = inetAddresses.nextElement();
                    if (!nextElement.isLoopbackAddress() && (nextElement instanceof Inet4Address)) {
                        return nextElement.getHostAddress();
                    }
                }
            }
            return TRTCCloudDef.TRTC_SDK_VERSION;
        } catch (SocketException e2) {
            e2.printStackTrace();
            return TRTCCloudDef.TRTC_SDK_VERSION;
        }
    }

    public static String v(Context context, String str) {
        String str2 = null;
        if (str == null || TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            Log.d("channel1", "::packageManager:" + ((Object) packageManager));
            if (packageManager == null) {
                return null;
            }
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128);
            Log.d("channel1", "::applicationInfo:" + ((Object) applicationInfo));
            if (applicationInfo == null) {
                return null;
            }
            Log.d("channel1", "::applicationInfo.metaData:" + ((Object) applicationInfo.metaData));
            Bundle bundle = applicationInfo.metaData;
            if (bundle == null) {
                return null;
            }
            str2 = bundle.getString(str);
            Log.d("channel1", "::resultData:" + str2);
            return str2;
        } catch (Exception e2) {
            e2.printStackTrace();
            return str2;
        }
    }

    public static int w() {
        Resources resources = f81534a.getResources();
        int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
        int dimensionPixelSize = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
        glide.w_.a.m.a.b("aaat", "navigationBarHeight:" + dimensionPixelSize);
        return dimensionPixelSize;
    }

    public static int x() {
        WindowManager windowManager = (WindowManager) f81534a.getSystemService(Context.WINDOW_SERVICE);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    public static int y() {
        WindowManager windowManager = (WindowManager) f81534a.getSystemService(Context.WINDOW_SERVICE);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    public static int z() {
        int identifier;
        if (f81535b == 0 && (identifier = f81534a.getResources().getIdentifier(AppConstants.BUNDLE_STATUS_BAR_HEIGHT, "dimen", "android")) > 0) {
            f81535b = f81534a.getResources().getDimensionPixelSize(identifier);
        }
        return f81535b;
    }
}

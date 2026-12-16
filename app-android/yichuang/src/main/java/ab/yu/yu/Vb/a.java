package ab.yu.yu.Vb;

import ab.yu.yu.yu.g;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Process;
import android.text.TextUtils;
import java.io.FileInputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public final class a {
    private static String a;
    private static int b;
    private static String c;
    private static boolean d;
    private static boolean e;
    private static boolean f;
    private static boolean g;
    private static boolean h;
    private static String i;
    private static volatile boolean j;

    public static void a(Context context) {
        if (context == null || j) {
            return;
        }
        j = true;
        a = a();
        b = Process.myPid();
        c = context.getApplicationInfo().packageName;
        d = a.equals(c);
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        if (applicationInfo != null && a.equals(applicationInfo.processName)) {
            d = true;
        }
        if (!TextUtils.isEmpty(i)) {
            d = a.contains(i);
        }
        e = a.contains(":remote");
        f = a.contains(":daemon");
        g = a.contains(":net");
        h = a.contains(":otasdk");
    }

    public static boolean b() {
        return d;
    }

    public static String a() {
        FileInputStream fileInputStream;
        Throwable th;
        if (!TextUtils.isEmpty(a)) {
            return a;
        }
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream("/proc/self/cmdline");
            try {
                byte[] bArr = new byte[256];
                int i2 = 0;
                while (true) {
                    int read = fileInputStream.read();
                    if (read <= 0 || i2 >= bArr.length) {
                        break;
                    }
                    bArr[i2] = (byte) read;
                    i2++;
                }
                if (i2 <= 0) {
                    g.a(fileInputStream);
                    return "";
                }
                String str = new String(bArr, 0, i2, "UTF-8");
                a = str;
                g.a(fileInputStream);
                return str;
            } catch (Exception e2) {
                e = e2;
                fileInputStream2 = fileInputStream;
                try {
                    ab.yu.yu.ab.a.b("ProcessUtil", e.toString());
                    g.a(fileInputStream2);
                    return "";
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = fileInputStream2;
                    th = th;
                    g.a(fileInputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                g.a(fileInputStream);
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
        } catch (Throwable th4) {
            th = th4;
            fileInputStream = fileInputStream2;
            th = th;
            g.a(fileInputStream);
            throw th;
        }
    }
}

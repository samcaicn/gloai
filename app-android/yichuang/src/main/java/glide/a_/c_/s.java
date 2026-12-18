package glide.a_.c_;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.LanSongSDK.box.decoder.LSONativeShaderLib;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class s {

    /* renamed from: a, reason: collision with root package name */
    public static z1 f75651a;

    /* renamed from: b, reason: collision with root package name */
    public static p0 f75652b;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f75653c;

    public static void b(int i2, String str) {
        z1 z1Var = f75651a;
        if (z1Var != null) {
            Message obtainMessage = z1Var.obtainMessage(604);
            f75651a.sendMessage(obtainMessage);
            obtainMessage.arg1 = i2;
            obtainMessage.obj = str;
        }
    }

    public static void c(String str) {
        if (f75653c) {
            LSONativeShaderLib.setSaveLogString(400, str);
            if (f75651a != null) {
                b(3, str);
            }
        }
    }

    public static void d(String str) {
        LSONativeShaderLib.setSaveLogString(100, str);
        if (f75651a != null) {
            b(6, str);
        }
    }

    public static void e(String str, Throwable th) {
        String str2 = str + '\n' + Log.getStackTraceString(th);
        LSONativeShaderLib.setSaveLogString(100, str2);
        if (f75651a != null) {
            b(6, str2);
        }
    }

    public static void f(String str) {
        LSONativeShaderLib.setSaveLogString(300, str);
        if (f75651a != null) {
            b(4, str);
        }
    }

    public static void g() {
        Looper myLooper = Looper.myLooper();
        if (myLooper != null) {
            f75651a = new z1(myLooper);
            return;
        }
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            f75651a = new z1(mainLooper);
        } else {
            d("Unable to obtain the thread Looper, may not be able to send listener;");
            f75651a = null;
        }
    }

    public static boolean h() {
        return f75653c;
    }

    public static void i(boolean z) {
        f75653c = z;
    }

    public static void j(p0 p0Var) {
        f75652b = p0Var;
    }

    public static void k(String str) {
        LSONativeShaderLib.setSaveLogString(200, str);
        if (f75651a != null) {
            b(5, str);
        }
    }
}

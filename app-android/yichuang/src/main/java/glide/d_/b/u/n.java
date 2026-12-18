package glide.d_.b.u;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class n {
    public static String a;
    public static File b;

    /* renamed from: c, reason: collision with root package name */
    public static File f969c;

    public static File A(File file) {
        return new File(file, "javastack.txt");
    }

    public static File B(String str) {
        return new File(c(glide.d_.b.n.x(), str), "leakd_threads.txt");
    }

    public static File C(Context context) {
        return new File(H(context) + "/apminsight/issueCrashTimes/current.times");
    }

    public static File D(File file) {
        return new File(c(glide.d_.b.n.x(), file.getName()), "logcat.txt");
    }

    public static File E(@NonNull Context context) {
        return new File(H(context), "apminsight/alogCrash");
    }

    public static File F(File file) {
        return new File(c(glide.d_.b.n.x(), file.getName()), "fds.txt");
    }

    public static File G(File file) {
        return new File(c(glide.d_.b.n.x(), file.getName()), "threads.txt");
    }

    public static String H(@NonNull Context context) {
        if (TextUtils.isEmpty(a)) {
            try {
                a = context.getFilesDir().getAbsolutePath();
            } catch (Exception e2) {
                a = "/sdcard/";
                e2.printStackTrace();
            }
        }
        return a;
    }

    public static File I(@NonNull Context context) {
        return new File(H(context) + "/apminsight/CustomFile/" + glide.d_.b.n.w());
    }

    public static File J(File file) {
        return new File(c(glide.d_.b.n.x(), file.getName()), "meminfo.txt");
    }

    public static File K(Context context) {
        return new File(H(context), "apminsight/CustomFile");
    }

    public static File L(File file) {
        return new File(c(glide.d_.b.n.x(), file.getName()), "pthreads.txt");
    }

    public static File M(File file) {
        return new File(c(glide.d_.b.n.x(), file.getName()), "rountines.txt");
    }

    public static File N(File file) {
        return new File(c(glide.d_.b.n.x(), file.getName()), "leakd_threads.txt");
    }

    public static File O(File file) {
        return new File(file, "abortmsg.txt");
    }

    public static File a() {
        File file = b;
        return file == null ? p(glide.d_.b.n.x()) : file;
    }

    public static File b(@NonNull Context context) {
        return new File(H(context), "apminsight/CrashLogJava");
    }

    public static File c(@NonNull Context context, String str) {
        return new File(H(context) + "/apminsight/CrashCommonLog/" + str);
    }

    public static File d(File file) {
        return new File(file, "flog.txt");
    }

    public static File e(File file, String str) {
        return new File(file, file.getName() + str);
    }

    public static String f(String str) {
        return "dart_" + str;
    }

    public static File g(@NonNull Context context) {
        return new File(H(context), "apminsight/CrashLogSimple");
    }

    public static File h(@NonNull Context context, String str) {
        return new File(H(context) + "/apminsight/CustomFile/" + str);
    }

    public static File i(File file) {
        return new File(file, "tombstone.txt");
    }

    public static File j(String str) {
        return new File(c(glide.d_.b.n.x(), str), "fds.txt");
    }

    public static String k() {
        return "anr_" + glide.d_.b.n.u();
    }

    public static File l(@NonNull Context context) {
        return new File(H(context), "apminsight/RuntimeContext");
    }

    public static File m(File file) {
        return new File(file, "header.bin");
    }

    public static File n(String str) {
        return new File(c(glide.d_.b.n.x(), str), "threads.txt");
    }

    public static String o() {
        return String.format("alog_%s.npth", glide.d_.b.n.u());
    }

    public static File p(@NonNull Context context) {
        if (b == null) {
            if (context == null) {
                context = glide.d_.b.n.x();
            }
            b = new File(H(context), "apminsight/CrashLogNative");
        }
        return b;
    }

    public static File q(File file) {
        return new File(c(glide.d_.b.n.x(), file.getName()), "maps.txt");
    }

    public static File r(String str) {
        return new File(c(glide.d_.b.n.x(), str), "meminfo.txt");
    }

    public static String s() {
        return String.format("ensure_%s", glide.d_.b.n.u());
    }

    public static File t(@NonNull Context context) {
        if (f969c == null) {
            f969c = new File(H(context) + "/apminsight/CrashCommonLog/" + glide.d_.b.n.w());
        }
        return f969c;
    }

    public static File u(File file) {
        return new File(file, "callback.json");
    }

    public static File v(String str) {
        return new File(c(glide.d_.b.n.x(), str), "pthreads.txt");
    }

    public static File w(Context context) {
        return new File(H(context), "apminsight/CrashCommonLog");
    }

    public static File x(File file) {
        return new File(file, "upload.json");
    }

    public static File y(String str) {
        return new File(c(glide.d_.b.n.x(), str), "rountines.txt");
    }

    public static File z(Context context) {
        return new File(H(context), "apminsight/issueCrashTimes");
    }
}

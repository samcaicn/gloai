package f.d.b.u;

import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class d {
    public static boolean a = false;
    public static int b = -1;

    /* renamed from: c, reason: collision with root package name */
    public static final Pattern f967c = Pattern.compile("^0-([\\d]+)$");

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class a implements FilenameFilter {
        public final Pattern a = Pattern.compile("^cpu[\\d]+$");

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return this.a.matcher(str).matches();
        }
    }

    public static String a() {
        return c("ro.build.version.emui");
    }

    public static boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            str = a();
        }
        if (TextUtils.isEmpty(str) || !str.toLowerCase(Locale.getDefault()).startsWith("emotionui")) {
            return d();
        }
        return true;
    }

    public static String c(String str) {
        BufferedReader bufferedReader;
        String str2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + str).getInputStream()), 1024);
        } catch (Throwable unused) {
            bufferedReader = null;
        }
        try {
            str2 = bufferedReader.readLine();
            bufferedReader.close();
            k.a(bufferedReader);
            return str2;
        } catch (Throwable unused2) {
            k.a(bufferedReader);
            return str2;
        }
    }

    public static boolean d() {
        try {
            String str = Build.BRAND;
            if (TextUtils.isEmpty(str) || !str.toLowerCase(Locale.getDefault()).startsWith("huawei")) {
                String str2 = Build.MANUFACTURER;
                if (TextUtils.isEmpty(str2)) {
                    return false;
                }
                if (!str2.toLowerCase(Locale.getDefault()).startsWith("huawei")) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static int e(String str) {
        BufferedReader bufferedReader;
        String readLine;
        BufferedReader bufferedReader2 = null;
        try {
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(str)));
                try {
                    readLine = bufferedReader.readLine();
                } catch (Throwable unused) {
                    bufferedReader2 = bufferedReader;
                    if (bufferedReader2 == null) {
                        return -1;
                    }
                    bufferedReader2.close();
                    return -1;
                }
            } catch (IOException unused2) {
                return -1;
            }
        } catch (Throwable unused3) {
        }
        if (readLine == null) {
            bufferedReader.close();
            return -1;
        }
        int g = g(readLine);
        try {
            bufferedReader.close();
        } catch (IOException unused4) {
        }
        return g;
    }

    public static boolean f() {
        if (!a) {
            try {
                if (Class.forName("miui.os.Build") != null) {
                    com.apm.insight.k.f.a = true;
                    a = true;
                    return true;
                }
            } catch (Exception unused) {
            }
            a = true;
        }
        return com.apm.insight.k.f.a;
    }

    public static int g(String str) {
        Matcher matcher = f967c.matcher(str);
        if (matcher.matches()) {
            try {
                return Integer.parseInt(matcher.group(1)) + 1;
            } catch (NumberFormatException unused) {
            }
        }
        return -1;
    }

    public static boolean h() {
        return Build.DISPLAY.contains("Flyme") || Build.USER.equals("flyme");
    }

    public static int i() {
        int i = b;
        if (i > 0) {
            return i;
        }
        int e2 = e("/sys/devices/system/cpu/possible");
        if (e2 <= 0) {
            e2 = e("/sys/devices/system/cpu/present");
        }
        if (e2 <= 0) {
            e2 = j("/sys/devices/system/cpu/");
        }
        if (e2 <= 0) {
            e2 = Runtime.getRuntime().availableProcessors();
        }
        if (e2 <= 0) {
            e2 = 1;
        }
        b = e2;
        return e2;
    }

    public static int j(String str) {
        try {
            File[] listFiles = new File(str).listFiles(new a());
            if (listFiles == null || listFiles.length <= 0) {
                return -1;
            }
            return listFiles.length;
        } catch (Throwable unused) {
            return -1;
        }
    }
}

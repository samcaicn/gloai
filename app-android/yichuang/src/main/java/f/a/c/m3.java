package f.a.c;

import java.io.File;
import java.util.Calendar;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class m3 {
    public static final Object a = new Object();
    public static String b = null;

    /* renamed from: c, reason: collision with root package name */
    public static String f497c = "";

    /* renamed from: d, reason: collision with root package name */
    public static String f498d = "";

    /* renamed from: e, reason: collision with root package name */
    public static String f499e;

    public static String a() {
        String str = b;
        if (str == null || str.isEmpty()) {
            b = f499e;
        }
        if (!b.endsWith("/")) {
            b += "/";
        }
        File file = new File(b);
        if (!file.exists()) {
            file.mkdirs();
        }
        return b;
    }

    public static String b(String str, String str2) {
        String str3;
        synchronized (a) {
            Calendar calendar = Calendar.getInstance();
            int i = calendar.get(11);
            int i2 = calendar.get(12);
            int i3 = calendar.get(1);
            int i4 = calendar.get(2) + 1;
            int i5 = calendar.get(5);
            int i6 = calendar.get(13);
            int i7 = calendar.get(14);
            int i8 = i3 - 2000;
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
            if (!str.endsWith("/")) {
                str = str + "/";
            }
            String str4 = (((((((f498d + String.valueOf(i8)) + String.valueOf(i4)) + String.valueOf(i5)) + String.valueOf(i)) + String.valueOf(i2)) + String.valueOf(i6)) + String.valueOf(i7)) + f497c;
            if (!str2.startsWith(".")) {
                str4 = str4 + ".";
            }
            String str5 = str4 + str2;
            try {
                Thread.sleep(1L);
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
            str3 = str + str5;
        }
        return str3;
    }

    public static void c(String str) {
        b = str;
    }

    public static boolean d(File file) {
        String[] list;
        if (file.isDirectory() && (list = file.list()) != null) {
            for (String str : list) {
                if (!d(new File(file, str))) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    public static String e() {
        return b(f499e, "mp4");
    }

    public static void f() {
        String[] list;
        File file = new File(a());
        if (!file.isDirectory() || (list = file.list()) == null) {
            return;
        }
        for (int i = 0; i < list.length && d(new File(file, list[i])); i++) {
        }
    }
}

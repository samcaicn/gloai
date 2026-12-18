package glide.q_.b.j;

import android.os.Build;
import android.os.Environment;
import android.util.Log;
import java.io.File;
import java.util.regex.Pattern;

/* compiled from: TestFileUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class d {
    public static final String a;
    public static final String b;

    static {
        String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getPath();
        a = path;
        String str = Build.FINGERPRINT;
        if (!str.contains("Flyme")) {
            Pattern compile = Pattern.compile("Flyme", 2);
            String str2 = Build.DISPLAY;
            if (!compile.matcher(str2).find()) {
                String str3 = Build.MANUFACTURER;
                if (!str3.contains("Meizu") && !str3.contains("MeiZu")) {
                    if (str.contains("vivo") || Pattern.compile("vivo", 2).matcher(str2).find() || str3.contains("vivo") || str3.contains("Vivo")) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(Environment.getExternalStoragePublicDirectory(""));
                        String str4 = File.separator;
                        sb.append(str4);
                        sb.append("相机");
                        sb.append(str4);
                        b = sb.toString();
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(path);
                        String str5 = File.separator;
                        sb2.append(str5);
                        sb2.append("Camera");
                        sb2.append(str5);
                        b = sb2.toString();
                    }
                    String str6 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES) + "/lansong";
                }
            }
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(path);
        String str7 = File.separator;
        sb3.append(str7);
        sb3.append("Camera");
        sb3.append(str7);
        sb3.toString();
        b = path + str7 + "Video" + str7;
        String str62 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES) + "/lansong";
    }

    public static File a(String str) {
        try {
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
            return file;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void b(String str, boolean z) {
        if ("".equalsIgnoreCase(str)) {
            return;
        }
        File file = new File(str);
        if (file.exists()) {
            for (File file2 : file.listFiles()) {
                if (file2.isDirectory()) {
                    b(file2.getAbsolutePath(), true);
                } else if (!file2.delete()) {
                    Log.e("LansongSDK Error ", "Delete File Error : delete  file  failed  (path : " + file2.getPath() + ")");
                }
            }
            if (z) {
                file.delete();
            }
        }
    }

    public static void c(String str) {
        if ("".equalsIgnoreCase(str)) {
            return;
        }
        File file = new File(str);
        if (!file.exists() || file.delete()) {
            return;
        }
        Log.e("LansongSDK Error ", "Delete File Error : delete  file  failed  (path : " + str + ")");
    }

    public static boolean d(String str) {
        return str != null && new File(str).exists();
    }
}

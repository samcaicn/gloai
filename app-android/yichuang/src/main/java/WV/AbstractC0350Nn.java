package WV;

import android.util.Log;
import java.io.File;
import java.util.Locale;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Nn, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0350Nn {
    public static long a(File file) {
        long j = 0;
        if (file == null) {
            return 0L;
        }
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                return 0L;
            }
            for (File file2 : listFiles) {
                j += a(file2);
            }
            return j;
        }
        return file.length();
    }

    public static boolean b(File file) {
        File[] listFiles;
        if (!file.exists()) {
            file.delete();
            return true;
        }
        if (file.isDirectory() && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                b(file2);
            }
        }
        boolean delete = file.delete();
        if (!delete) {
            Log.e("cr_FileUtils", String.format(Locale.US, "Failed to delete: %s", file));
        }
        return delete;
    }
}

package dalvik.system;

import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public class TemporaryDirectory {
    public static void setUpDirectory(String baseDir) {
    }

    public static synchronized void setUpDirectory(File baseDir) {
        synchronized (TemporaryDirectory.class) {
        }
    }
}

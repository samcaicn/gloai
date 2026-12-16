package ab.yu.ab.z;

import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public final class a {
    public static boolean a(int i, String str) {
        ab.yu.ab.yu.b.b("call checkSpace");
        if (i <= 0) {
            return true;
        }
        File file = new File(str);
        while (!file.isDirectory()) {
            file = file.getParentFile();
        }
        double freeSpace = (file.getFreeSpace() / 1024.0d) / 1024.0d;
        double d = (i / 1024.0d) / 1024.0d;
        boolean z = Double.compare(d, freeSpace) < 0;
        if (z) {
            ab.yu.ab.yu.b.c("enough space:need=%f MB,space=%f MB", Double.valueOf(d), Double.valueOf(freeSpace));
        } else {
            ab.yu.ab.yu.b.d("no enough space:need=%f MB,space=%f MB", Double.valueOf(d), Double.valueOf(freeSpace));
        }
        return z;
    }
}

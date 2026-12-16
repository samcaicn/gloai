package WV;

import android.net.Uri;
import java.io.File;
import java.io.IOException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.In, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0221In {
    /* JADX WARN: Type inference failed for: r0v0, types: [WV.jK, java.lang.Object] */
    public static IOException a(C0772bT c0772bT, Uri uri, IOException iOException, String str) {
        try {
            ?? obj = new Object();
            obj.a = true;
            File file = (File) obj.a(c0772bT.a(uri));
            if (file.exists()) {
                if (file.isFile()) {
                    if (file.canRead()) {
                        if (file.canWrite()) {
                            return c(file, iOException, str);
                        }
                        return c(file, iOException, str);
                    }
                    if (file.canWrite()) {
                        return c(file, iOException, str);
                    }
                    return c(file, iOException, str);
                }
                if (file.canRead()) {
                    if (file.canWrite()) {
                        return c(file, iOException, str);
                    }
                    return c(file, iOException, str);
                }
                if (file.canWrite()) {
                    return c(file, iOException, str);
                }
                return c(file, iOException, str);
            }
            return c(file, iOException, str);
        } catch (IOException unused) {
            return new IOException(iOException);
        }
    }

    public static IOException b(File file, IOException iOException, String str) {
        String str2;
        try {
            str2 = "Inoperable file:".concat(" canonical[" + file.getCanonicalPath() + "] freeSpace[" + file.getFreeSpace() + "] protoName[" + str + "]");
            try {
                str2 = str2 + (" mode[" + android.system.Os.stat(file.getCanonicalPath()).st_mode + "]");
            } catch (Exception unused) {
            }
        } catch (IOException unused2) {
            str2 = "Inoperable file: failed";
        }
        return new IOException(str2, iOException);
    }

    public static IOException c(File file, IOException iOException, String str) {
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            return b(file, iOException, str);
        }
        if (parentFile.exists()) {
            if (parentFile.isDirectory()) {
                if (parentFile.canRead()) {
                    if (parentFile.canWrite()) {
                        return b(file, iOException, str);
                    }
                    return b(file, iOException, str);
                }
                if (parentFile.canWrite()) {
                    return b(file, iOException, str);
                }
                return b(file, iOException, str);
            }
            if (parentFile.canRead()) {
                if (parentFile.canWrite()) {
                    return b(file, iOException, str);
                }
                return b(file, iOException, str);
            }
            if (parentFile.canWrite()) {
                return b(file, iOException, str);
            }
            return b(file, iOException, str);
        }
        return b(file, iOException, str);
    }
}

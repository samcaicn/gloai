package sun.security.util;

import java.io.File;
import jdk.internal.util.StaticProperty;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class FilePaths {
    public static String cacerts() {
        return StaticProperty.javaHome() + File.separator + "lib" + File.separator + "security" + File.separator + "cacerts";
    }
}

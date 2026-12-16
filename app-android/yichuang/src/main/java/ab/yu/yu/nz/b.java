package ab.yu.yu.nz;

import android.content.Context;
import android.content.pm.PackageInfo;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public final class b {
    private static Map<String, String> a = new HashMap();

    public static String a(Context context, File file) {
        PackageInfo packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), 128);
        if (packageArchiveInfo == null) {
            ab.yu.yu.ab.a.d("PackageManagerUtils", "getPackageArchiveInfo failed");
            return "";
        }
        return packageArchiveInfo.packageName;
    }
}

package org.chromium.components.crash.browser;

import WV.AbstractC0468Sb;
import WV.AbstractC1468mH;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import org.chromium.base.BuildInfo;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class PackagePaths {
    public static String[] makePackagePaths(String str) {
        char[] cArr = AbstractC1468mH.a;
        BuildInfo buildInfo = AbstractC0468Sb.a;
        if (!buildInfo.e.equals(buildInfo.b)) {
            AbstractC1468mH.d();
        }
        PackageInfo b = AbstractC1468mH.b(9216, buildInfo.e);
        ArrayList arrayList = new ArrayList(10);
        arrayList.add(b.applicationInfo.sourceDir);
        String[] strArr = b.applicationInfo.splitSourceDirs;
        if (strArr != null) {
            Collections.addAll(arrayList, strArr);
        }
        String[] strArr2 = b.applicationInfo.sharedLibraryFiles;
        if (strArr2 != null) {
            Collections.addAll(arrayList, strArr2);
        }
        ArrayList arrayList2 = new ArrayList(10);
        File parentFile = new File(b.applicationInfo.nativeLibraryDir).getParentFile();
        if (parentFile != null) {
            arrayList2.add(new File(parentFile, str).getPath());
            if (str.startsWith("arm64")) {
                arrayList2.add(new File(parentFile, "arm64").getPath());
            } else if (str.startsWith("arm")) {
                arrayList2.add(new File(parentFile, "arm").getPath());
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str2 = (String) obj;
            if (str2.endsWith(".apk")) {
                arrayList2.add(str2 + "!/lib/" + str);
            }
        }
        arrayList2.add(System.getProperty("java.library.path"));
        arrayList2.add(b.applicationInfo.nativeLibraryDir);
        String str3 = File.pathSeparator;
        return new String[]{TextUtils.join(str3, arrayList), TextUtils.join(str3, arrayList2)};
    }
}

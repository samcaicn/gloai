package org.chromium.android_webview;

import WV.AbstractC0468Sb;
import WV.AbstractC0721ah;
import WV.AbstractC1352kT;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.UserManager;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class SystemStateUtil {
    public static int getMultipleUserProfilesState() {
        try {
            if (((UserManager) AbstractC0721ah.a.getSystemService("user")).getUserProfiles().size() <= 1) {
                return 1;
            }
            return 2;
        } catch (SecurityException unused) {
            return 0;
        }
    }

    public static int getPrimaryCpuAbiBitness() {
        try {
            String str = (String) ApplicationInfo.class.getDeclaredField("primaryCpuAbi").get(AbstractC0721ah.a.getPackageManager().getPackageInfo(AbstractC0468Sb.a.e, 0).applicationInfo);
            if (str != null) {
                if (AbstractC1352kT.a(Build.SUPPORTED_32_BIT_ABIS).contains(str)) {
                    return 1;
                }
                if (AbstractC1352kT.a(Build.SUPPORTED_64_BIT_ABIS).contains(str)) {
                    return 2;
                }
            }
        } catch (PackageManager.NameNotFoundException | IllegalAccessException | NoSuchFieldException unused) {
        }
        return 0;
    }
}

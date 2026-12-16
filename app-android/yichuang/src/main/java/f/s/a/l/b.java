package f.s.a.l;

import com.meicam.effect.sdk.NvsEffectSdkContext;
import com.meicam.sdk.NvsAssetPackageManager;

/* compiled from: NveAssetPackageManagerUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class b {
    public static String a(String str, String str2, int i) {
        StringBuilder sb = new StringBuilder();
        if (i >= 0) {
            NvsAssetPackageManager assetPackageManager = NvsEffectSdkContext.getInstance().getAssetPackageManager();
            int installAssetPackage = assetPackageManager.installAssetPackage(str, str2, i, true, sb);
            if (installAssetPackage == 2) {
                if (assetPackageManager.getAssetPackageVersionFromAssetPackageFilePath(str) > assetPackageManager.getAssetPackageVersion(sb.toString(), i)) {
                    installAssetPackage = assetPackageManager.upgradeAssetPackage(str, null, i, true, sb);
                }
            }
            d.b("NvAssetPackageManagerUt", "install Package code=" + installAssetPackage + ",packageId=" + ((Object) sb));
        } else {
            d.c("NvAssetPackageManagerUt", "install Package error , not find package type!");
        }
        return sb.toString();
    }
}

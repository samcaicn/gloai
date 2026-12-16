package android.content.pm;

import android.graphics.drawable.Drawable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IResolveInfoExt {
    default Drawable getDrawableByResolvePackageNameInLoadIcon(PackageManager manager, ResolveInfo resolveInfo, String resolvePackageName, int iconResourceId) {
        return null;
    }

    default Drawable getDrawableByComponentInfoInLoadIcon(PackageManager manager, ResolveInfo resolveInfo, String packageName, int iconResourceId, ApplicationInfo ai) {
        return null;
    }
}

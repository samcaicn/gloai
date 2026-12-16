package android.content.pm;

import android.graphics.drawable.Drawable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IPackageItemInfoExt {
    default Drawable loadIcon(PackageItemInfo pkgItemInfo, PackageManager pm, ApplicationInfo appInfo) {
        return null;
    }
}

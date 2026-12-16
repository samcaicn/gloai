package android.content.pm;

import android.content.pm.PackageParser;
import android.content.pm.pkg.FrameworkPackageUserState;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IPackageParserExt {
    default void hookSetMaxAspectRatio(PackageParser.Package owner, float maxAspectRatio) {
    }

    default void hookParseActivityAlias(PackageParser.Activity a, Resources res, XmlResourceParser parser, PackageParser.Activity target) {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public interface IStaticExt {
        default boolean skipValidateName(String pkgName) {
            return false;
        }

        default void adjustPermissionInParseBaseApkCommon(PackageParser.Package pkg) {
        }

        default void hookUpdateApplicationInfo(IApplicationInfoExt applicationInfoExt, FrameworkPackageUserState state) {
        }
    }
}

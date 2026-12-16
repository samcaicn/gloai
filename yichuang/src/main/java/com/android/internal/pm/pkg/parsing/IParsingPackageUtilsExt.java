package com.android.internal.pm.pkg.parsing;

import android.content.pm.ApplicationInfo;
import android.content.pm.IApplicationInfoExt;
import android.content.res.XmlResourceParser;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IParsingPackageUtilsExt {
    default void adjustPermissionInParseBaseApkTags(ParsingPackage pkg) {
    }

    default void adjustResultInGenerateApplicationInfoUnchecked(ApplicationInfo ai, int state, IApplicationInfoExt applicationInfoExt) {
    }

    default void adjustXmlValidator(String packageName, XmlResourceParser parser) {
    }
}

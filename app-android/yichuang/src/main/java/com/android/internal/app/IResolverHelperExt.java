package com.android.internal.app;

import android.app.usage.UsageStats;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface IResolverHelperExt {
    Drawable getAppInfoDrawable(Context context, Intent intent, ResolveInfo resolveInfo, PackageManager packageManager);

    int getIconScalePx(Context context);

    String getMultiAppAlias(String str);

    boolean hasDevicepolicy(String str);

    boolean hasOplusFeature(String str);

    void sortResolverInfo(Context context, List<ResolveInfo> list, Intent intent, int i);

    default float getChooserPackageScore(Context context, UsageStats pkgStatus, Intent mIntent) {
        return pkgStatus.mLaunchCount;
    }

    default int getChooserPackageScore(Context context, String packageName, Intent mIntent) {
        return 0;
    }
}

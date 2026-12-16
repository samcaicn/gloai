package com.tencent.liteav.base.system;

import android.content.Context;
import android.content.pm.PackageInfo;
import com.tencent.liteav.base.ContextUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class a {
    private static final com.tencent.liteav.base.util.p<PackageInfo> a = new com.tencent.liteav.base.util.p<>(b.a());

    public static String a() {
        PackageInfo a2 = a.a();
        return a2 == null ? "" : a2.packageName;
    }

    public static String b() {
        PackageInfo a2;
        Context applicationContext = ContextUtils.getApplicationContext();
        return (applicationContext == null || (a2 = a.a()) == null) ? "" : applicationContext.getPackageManager().getApplicationLabel(a2.applicationInfo).toString();
    }

    public static String c() {
        PackageInfo a2 = a.a();
        return a2 == null ? "" : a2.versionName;
    }

    public static /* synthetic */ PackageInfo d() {
        Context applicationContext = ContextUtils.getApplicationContext();
        if (applicationContext == null) {
            return null;
        }
        return applicationContext.getPackageManager().getPackageInfo(applicationContext.getPackageName(), 0);
    }
}

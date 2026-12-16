package com.oplus.resolver;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.SystemProperties;
import android.os.oplusdevicepolicy.OplusDevicepolicyManager;
import android.util.Log;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusOShareUtil {
    private static final int BUILD_SDK_VERSION_U = 34;
    private static final int BUILD_SDK_VERSION_V = 35;
    public static final String COLOROS_OSHARE_PKG = "com.coloros.oshare";
    private static final int FIRST_SDK_VERSION_U = 34;
    private static final String FROM_PACKAGE = "from_package";
    public static final String IOS_SHARE_PAGE_NAME = "com.oplus.oshare.ui.IOSShareActivity";
    private static final String ONE_PLUS_DEVICE_BRAND = "OnePlus";
    public static final String ONE_PLUS_OSHARE_PKG = "com.oneplus.oshare";
    private static final String TAG = "OplusOShareUtil";
    private static int sFirstVersion = 0;

    public static boolean isOsharePackage(Context context, String packageName) {
        if (context == null) {
            return false;
        }
        return context.getString(201588967).equals(packageName) || ONE_PLUS_OSHARE_PKG.equals(packageName);
    }

    public static boolean isNoOshareApplication(Context context, Intent intent) {
        if (!isOshareExist(context)) {
            Log.e(TAG, "isOshareDisabled component is not found");
            return true;
        }
        if (isOshareDisabledByCustomize()) {
            Log.e(TAG, "isOshareDisabled is disabled by customize.");
            return true;
        }
        if (getOshareComponent(context, intent) == null) {
            Log.e(TAG, "isOshareDisabled has not oshareComponent");
            return true;
        }
        return false;
    }

    public static ResolveInfo getOshareComponent(Context context, Intent intent) {
        Intent resolveIntent = getResolveIntent(context, intent);
        ResolveInfo ri = context.getPackageManager().resolveActivity(resolveIntent, 512);
        if (ri != null && ri.activityInfo != null) {
            return ri;
        }
        return null;
    }

    public static Intent getResolveIntent(Context context, Intent intent) {
        Intent resolveIntent = new Intent(intent);
        ComponentName cn2 = new ComponentName(context.getString(201588967), context.getString(201589211));
        resolveIntent.setComponent(cn2);
        return resolveIntent;
    }

    public static void startOshareActivity(Context context, Intent originIntent) {
        Intent grantIntent = new Intent(originIntent);
        grantIntent.setComponent(new ComponentName(context.getString(201588967), context.getString(201588968)));
        grantIntent.addFlags(65536);
        try {
            ((Activity) context).startActivityAsCaller(grantIntent, null, false, -10000);
            Intent intent = getResolveIntent(context, originIntent);
            intent.putExtra(FROM_PACKAGE, context.getPackageName());
            ((Activity) context).startActivityAsCaller(intent, null, false, -10000);
        } catch (Exception e) {
            Log.e(TAG, "oShareClick:" + e.getMessage());
        }
    }

    private static boolean isOshareExist(Context context) {
        try {
            context.getPackageManager().getPackageInfo(context.getString(201588967), 512);
            return true;
        } catch (PackageManager.NameNotFoundException ignore) {
            Log.e(TAG, "isOshareExist has not exist:" + ignore.getMessage());
            return false;
        }
    }

    private static boolean isOshareDisabledByCustomize() {
        return OplusDevicepolicyManager.getInstance().getBoolean("customize_set_oshare_disabled", 1, false);
    }

    public static boolean checkFristVersionAboveU() {
        if (sFirstVersion == 0) {
            sFirstVersion = SystemProperties.getInt("ro.product.first_api_level", 0);
        }
        return sFirstVersion >= 34;
    }

    public static boolean checkVersionAboveV() {
        return true;
    }

    public static boolean isOnePlusDevice() {
        try {
            boolean isOnePlusDevice = ONE_PLUS_DEVICE_BRAND.equalsIgnoreCase(Build.BRAND);
            return isOnePlusDevice;
        } catch (Exception e) {
            Log.e(TAG, "isBrandPlus e:" + e.getMessage());
            return false;
        }
    }

    public static boolean isShowIOSEntry() {
        return checkVersionAboveV() && (isOnePlusDevice() || checkFristVersionAboveU());
    }
}

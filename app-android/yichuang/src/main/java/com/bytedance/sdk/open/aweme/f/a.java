package com.bytedance.sdk.open.aweme.f;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.livesdkapi.roomplayer.RoomErrorKt;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    public static int a(Context context, String str, String str2) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 == null) {
            d.c("AppUtil", "getPlatformSDKVersion: context is null");
            return -1;
        }
        if (TextUtils.isEmpty(str)) {
            d.c("AppUtil", "getPlatformSDKVersion: platformPackageName is " + str);
            return -1;
        }
        if (!a(context2, str)) {
            d.c("AppUtil", "getPlatformSDKVersion: app has not installed " + str);
            return -1;
        }
        try {
            ActivityInfo activityInfo = context2.getPackageManager().getActivityInfo(new ComponentName(str, str2), RoomErrorKt.ERROR_CODE_TEEN_MODE);
            if (activityInfo == null) {
                d.c("AppUtil", "getPlatformSDKVersion: appInfo is null");
            } else {
                Bundle bundle = activityInfo.metaData;
                if (bundle != null) {
                    return bundle.getInt("BD_PLATFORM_SDK_VERSION", -1);
                }
                d.c("AppUtil", "getPlatformSDKVersion: appInfo.metaData is null");
            }
        } catch (PackageManager.NameNotFoundException e) {
            d.c("AppUtil", "getPlatformSDKVersion: fail to getActivityInfo", e);
        }
        return -1;
    }

    public static String a(String str, String str2) {
        return str + "." + str2;
    }

    public static boolean a(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 == null) {
            d.c("AppUtil", "isAppInstalled: context is null");
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            d.c("AppUtil", "isAppInstalled: platformPackageName is " + str);
            return false;
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                if (context2.getPackageManager().getPackageInfo(str, 0) != null) {
                    return true;
                }
                d.c("AppUtil", "isAppInstalled: packageInfo is null");
            } catch (Exception e) {
                d.c("AppUtil", "isAppInstalled: fail to getPackageInfo", e.getMessage());
            }
        }
        return false;
    }

    public static boolean a(Context context, String str, String str2, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || !a(context2, str)) {
            return false;
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(str, str2));
        ActivityInfo resolveActivityInfo = intent.resolveActivityInfo(context2.getPackageManager(), 65536);
        int a = a(context2, str, str2);
        d.a("AppUtil", "isAppSupportAPI:  platformPackageName = " + str + " componentClassName = " + str2 + " platformSdkVersion = " + a + " requiredApi = " + i);
        return resolveActivityInfo != null && resolveActivityInfo.exported && a >= i;
    }
}

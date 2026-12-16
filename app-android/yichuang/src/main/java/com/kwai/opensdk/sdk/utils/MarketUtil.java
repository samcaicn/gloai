package com.kwai.opensdk.sdk.utils;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.ss.android.socialbase.downloader.utils.DownloadExpSwitchCode;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class MarketUtil {
    public static Map<String, String> MARKET_DEFAULT = null;
    private static final String PACKAGE_360_MARKET = "com.qihoo.appstore";
    private static final String PACKAGE_ALI_MARKET = "com.pp.assistant";
    private static final String PACKAGE_COOL_MARKET = "com.coolapk.market";
    private static final String PACKAGE_HUAWEI_MARKET = "com.huawei.appmarket";
    private static final String PACKAGE_MEIZU_MARKET = "com.meizu.mstore";
    private static final String PACKAGE_MI_MARKET = "com.xiaomi.market";
    private static final String PACKAGE_OPPO_MARKET = "com.oppo.market";
    private static final String PACKAGE_TENCENT_MARKET = "com.tencent.android.qqdownloader";
    private static final String PACKAGE_UCWEB_MARKET = "com.UCMobile";
    private static final String PACKAGE_VIVO_MARKET = "com.bbk.appstore";
    private static final String PACKAGE_WANDOUJIA_MARKET = "com.wandoujia.phoenix2";
    private static final String PACKAGE_ZTE_MARKET = "zte.com.market";

    static {
        HashMap hashMap = new HashMap();
        MARKET_DEFAULT = hashMap;
        hashMap.put("xiaomi", PACKAGE_MI_MARKET);
        MARKET_DEFAULT.put("meizu", PACKAGE_MEIZU_MARKET);
        MARKET_DEFAULT.put("vivo", PACKAGE_VIVO_MARKET);
        MARKET_DEFAULT.put("oppo", PACKAGE_OPPO_MARKET);
        MARKET_DEFAULT.put("huawei", PACKAGE_HUAWEI_MARKET);
        MARKET_DEFAULT.put("360", PACKAGE_360_MARKET);
        MARKET_DEFAULT.put("ysdk", PACKAGE_TENCENT_MARKET);
        MARKET_DEFAULT.put("uc", PACKAGE_UCWEB_MARKET);
        MARKET_DEFAULT.put("zte", PACKAGE_ZTE_MARKET);
        MARKET_DEFAULT.put("pp", PACKAGE_ALI_MARKET);
        MARKET_DEFAULT.put("wdj", PACKAGE_WANDOUJIA_MARKET);
        MARKET_DEFAULT.put("cool", PACKAGE_COOL_MARKET);
    }

    private static String choseMarket(Context context) {
        for (Map.Entry<String, String> entry : MARKET_DEFAULT.entrySet()) {
            if (isPackageExist(context, entry.getValue())) {
                return entry.getValue();
            }
        }
        return null;
    }

    private static Intent getLaunchIntent(Context context, String str) {
        ResolveInfo next;
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
        if (launchIntentForPackage != null) {
            return launchIntentForPackage;
        }
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setPackage(str);
        List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        if (queryIntentActivities != null && queryIntentActivities.size() > 0 && (next = queryIntentActivities.iterator().next()) != null) {
            intent.setComponent(new ComponentName(str, next.activityInfo.name));
        }
        return intent;
    }

    public static boolean gotoMarket(Context context, String str) {
        Intent launchIntent;
        String choseMarket = choseMarket(context);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse("market://details?id=" + str));
        if (choseMarket != null) {
            intent.setPackage(choseMarket);
        }
        intent.addFlags(DownloadExpSwitchCode.BUGFIX_GETPACKAGEINFO_BY_UNZIP);
        if (isIntentAvailable(context, intent)) {
            try {
                context.startActivity(intent);
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }
        if (choseMarket != null && isPackageExist(context, choseMarket) && (launchIntent = getLaunchIntent(context, choseMarket)) != null) {
            launchIntent.addFlags(DownloadExpSwitchCode.BUGFIX_GETPACKAGEINFO_BY_UNZIP);
            try {
                context.startActivity(launchIntent);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @SuppressLint({"WrongConstant"})
    private static boolean isIntentAvailable(Context context, Intent intent) {
        return context.getPackageManager().queryIntentActivities(intent, 1).size() > 0;
    }

    private static boolean isPackageExist(Context context, String str) {
        List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent().setPackage(str), 32);
        return queryIntentActivities != null && queryIntentActivities.size() >= 1;
    }
}

package com.yunke.whats4b.util;
public class SdkUtil {
    private static final String TAG = "SdkUtil";

    static SdkUtil()
    {
        return;
    }

    public SdkUtil()
    {
        return;
    }

    public static boolean checkXiaomiRecord(android.content.Context p2)
    {
        int v0 = 0;
        try {
            if (android.provider.Settings$System.getInt(p2.getContentResolver(), "button_auto_record_call") != 0) {
                v0 = 1;
            }
        } catch (Exception v2_3) {
            v2_3.printStackTrace();
            return 0;
        }
        return v0;
    }

    public static boolean isACER()
    {
        return android.os.Build.MANUFACTURER.equalsIgnoreCase("YunKe");
    }

    public static boolean isHONOR()
    {
        return android.os.Build.MANUFACTURER.equalsIgnoreCase("HONOR");
    }

    public static boolean isHUAWEI()
    {
        return android.os.Build.MANUFACTURER.equalsIgnoreCase("HUAWEI");
    }

    public static boolean isOV()
    {
        if ((!android.os.Build.MANUFACTURER.equalsIgnoreCase("vivo")) && ((!android.os.Build.MANUFACTURER.equalsIgnoreCase("oppo")) && (!android.os.Build.MANUFACTURER.equalsIgnoreCase("realme")))) {
            int v0_3 = 0;
        } else {
            v0_3 = 1;
        }
        return v0_3;
    }

    public static boolean isOppo()
    {
        return android.os.Build.MANUFACTURER.equalsIgnoreCase("oppo");
    }

    public static boolean isOppoNewModel()
    {
        if ((!com.yunke.whats4b.util.SdkUtil.isOppo()) || (!"PJY110".equals(android.os.Build.PRODUCT))) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean isRealMe()
    {
        return android.os.Build.MANUFACTURER.equalsIgnoreCase("realme");
    }

    public static boolean isRoot()
    {
        if (!new java.io.File(new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/.yunke_log/imei.json").toString()).exists()) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean isVivo()
    {
        return android.os.Build.MANUFACTURER.equalsIgnoreCase("vivo");
    }

    public static boolean isXiaomi()
    {
        return android.os.Build.MANUFACTURER.equalsIgnoreCase("xiaomi");
    }

    public static boolean vivoOldModel()
    {
        int v1 = 0;
        if ((com.yunke.whats4b.util.SdkUtil.isVivo()) && ((android.os.Build.MODEL.equals("V2230A")) || ((android.os.Build.MODEL.equals("V2279A")) || (android.os.Build.MODEL.equals("V2271A"))))) {
            v1 = 1;
        }
        return v1;
    }
}

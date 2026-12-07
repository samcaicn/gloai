package com.yunke.versioncontrol.periodic;
public class ConfigSettingMission extends com.yunke.versioncontrol.periodic.Mission {
    private static final String PREF_CACHE_NAME = "versioncontrol_pref";
    private static final String PREF_KEY_ENABLE_UI = "cache_ENABLE_VERSION_CONTROL_UI";
    private static final String TAG = "ConfigSettingMission";
    private android.content.Context mContext;

    private ConfigSettingMission(android.content.Context p2)
    {
        super(p2, 3);
        super.mContext = p2;
        return;
    }

    public static com.yunke.versioncontrol.periodic.Mission build(android.content.Context p1)
    {
        return new com.yunke.versioncontrol.periodic.ConfigSettingMission(p1);
    }

    public static void hideVersionControlUI(android.content.Context p14, boolean p15)
    {
        android.net.Uri v0_0 = p14.getPackageManager();
        android.content.ComponentName v1_1 = new android.content.ComponentName(p14, "com.yunke.versioncontrol.AliasMainActivity");
        int v2_1 = v0_0.getComponentEnabledSetting(v1_1);
        String v3_3 = new StringBuilder("hideVersionControlUI: hideIcon=");
        v3_3.append(p15);
        v3_3.append(",res=");
        v3_3.append(v2_1);
        com.elvishew.xlog.XLog$Log.v("ConfigSettingMission", v3_3.toString());
        if (p15 == null) {
            if ((!com.yunke.versioncontrol.utils.PhoneUtil.isOppo()) && ((!com.yunke.versioncontrol.utils.PhoneUtil.isHUAWEI()) && (!com.yunke.versioncontrol.utils.PhoneUtil.isHONOR()))) {
                if (v2_1 != 1) {
                    v0_0.setComponentEnabledSetting(v1_1, 1, 1);
                    return;
                }
            } else {
                if (v2_1 != 1) {
                    v0_0.setComponentEnabledSetting(v1_1, 1, 1);
                }
                StringBuilder v15_8 = new android.os.Bundle();
                v15_8.putString("packageName", p14.getPackageName());
                v15_8.putBoolean("hide", 0);
                String v14_6 = com.yunke.versioncontrol.utils.UIUtils.getContext().getContentResolver().call(com.yunke.versioncontrol.utils.Const.URI, "hideOrShowApp", 0, v15_8);
                if (v14_6 != null) {
                    String v14_8 = v14_6.getBoolean("result", 0);
                    StringBuilder v15_12 = new StringBuilder("hideVersionControlUI hideOrShowApp result > ");
                    v15_12.append(v14_8);
                    com.elvishew.xlog.XLog$Log.e("ConfigSettingMission", v15_12.toString());
                    return;
                }
            }
        } else {
            if ((!com.yunke.versioncontrol.utils.PhoneUtil.isOppo()) && ((!com.yunke.versioncontrol.utils.PhoneUtil.isHUAWEI()) && (!com.yunke.versioncontrol.utils.PhoneUtil.isHONOR()))) {
                if (v2_1 == 1) {
                    v0_0.setComponentEnabledSetting(v1_1, 2, 1);
                    return;
                }
            } else {
                if (v2_1 == 1) {
                    v0_0.setComponentEnabledSetting(v1_1, 2, 1);
                }
                StringBuilder v15_17 = new android.os.Bundle();
                v15_17.putString("packageName", p14.getPackageName());
                v15_17.putBoolean("hide", 1);
                String v14_13 = com.yunke.versioncontrol.utils.UIUtils.getContext().getContentResolver().call(com.yunke.versioncontrol.utils.Const.URI, "hideOrShowApp", 0, v15_17);
                if (v14_13 != null) {
                    String v14_1 = v14_13.getBoolean("result", 0);
                    StringBuilder v15_3 = new StringBuilder("hideVersionControlUI hideOrShowApp result > ");
                    v15_3.append(v14_1);
                    com.elvishew.xlog.XLog$Log.e("ConfigSettingMission", v15_3.toString());
                    return;
                }
            }
        }
        return;
    }

    public static boolean hideVersionControlUI(android.content.Context p7)
    {
        int v0_1;
        int v0_5 = com.yunke.versioncontrol.utils.PhoneUtil.getConfigStringValue("ENABLE_VERSION_CONTROL_UI", p7, "");
        if (android.text.TextUtils.isEmpty(v0_5)) {
            v0_1 = 0;
        } else {
            try {
                v0_1 = Integer.valueOf(Integer.parseInt(v0_5));
            } catch (int v0_2) {
                int v1_2 = new StringBuilder("parse int error: ");
                v1_2.append(v0_2.getMessage());
                com.elvishew.xlog.XLog$Log.d("ConfigSettingMission", v1_2.toString());
            }
        }
        int v0_7;
        if (v0_1 != 0) {
            int v5 = v0_1.intValue();
            new com.yunke.versioncontrol.utils.SharedPrefUtil(p7, "versioncontrol_pref").putInt("cache_ENABLE_VERSION_CONTROL_UI", v0_1.intValue());
            v0_7 = v5;
        } else {
            v0_7 = new com.yunke.versioncontrol.utils.SharedPrefUtil(p7, "versioncontrol_pref").getInt("cache_ENABLE_VERSION_CONTROL_UI", 0);
            int v1_5 = new StringBuilder("hideVersionControlUI config unavailable, use cached:");
            v1_5.append(v0_7);
            com.elvishew.xlog.XLog$Log.v("ConfigSettingMission", v1_5.toString());
        }
        int v1_8 = new StringBuilder("hideVersionControlUI isEnableUI:");
        v1_8.append(v0_7);
        com.elvishew.xlog.XLog$Log.v("ConfigSettingMission", v1_8.toString());
        if (v0_7 != 0) {
            if (v0_7 == 1) {
                com.yunke.versioncontrol.periodic.ConfigSettingMission.hideVersionControlUI(p7, 0);
                return 0;
            }
        } else {
            com.yunke.versioncontrol.periodic.ConfigSettingMission.hideVersionControlUI(p7, 1);
        }
        return 1;
    }

    public static boolean stopWorkAndHideIcon(android.content.Context p2)
    {
        int v2_3 = com.yunke.versioncontrol.utils.PhoneUtil.getConfigStringValue("releaseControlCode", p2, "");
        String v0_2 = new StringBuilder("stopWorkAndHideIcon releaseControlCode:");
        v0_2.append(v2_3);
        com.elvishew.xlog.XLog$Log.v("ConfigSettingMission", v0_2.toString());
        return (android.text.TextUtils.isEmpty(v2_3) ^ 1);
    }

    public boolean doMission()
    {
        return com.yunke.versioncontrol.periodic.ConfigSettingMission.hideVersionControlUI(com.yunke.versioncontrol.VersionApp.getContext());
    }
}

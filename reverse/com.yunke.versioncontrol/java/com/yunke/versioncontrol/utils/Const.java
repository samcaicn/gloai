package com.yunke.versioncontrol.utils;
public class Const {
    public static final String BROADCAST_DEVICE_UNBIND = "com.yunke.enterprisep.unBind";
    public static final String BROADCAST_VERSION_CONTROL_WWAKE = "com.version.control.awake";
    public static final String DOMAIN_REQUEST_URL_YUNKE = "https://ykphone.yunkecn.com/yunkeCellPhone/initial/getRequestDomain";
    public static final String Enterprise_AUTHORITY = "content://com.yunke.enterprisep.service.provider.EnterpriseProvider/";
    public static final String Enterprise_Config_AUTHORITY = "content://com.yunke.enterprisep.miui.config/config";
    public static final String IMEI = "imei";
    public static final String PACKAGE_AIOUT = "com.yunke.aioutbound";
    public static final String PACKAGE_INPUT = "com.xiaoguan.keyboard";
    public static final String PACKAGE_NAME_DIALER = "com.yunke.dialer";
    public static final String PACKAGE_NAME_DIALER_XIAOMI = "com.android.dialer";
    public static final String PACKAGE_NAME_ENTERPRISE = "com.yunke.enterprisep.service";
    public static final String PACKAGE_NAME_ENTERPRISE_XIAOMI = "com.yunke.enterprisep.miui";
    public static final String PACKAGE_NAME_FEISHU = "com.android.feishu";
    public static final String PACKAGE_NAME_HELPER = "com.yunke.helper";
    public static final String PACKAGE_NAME_HELPER_SERVICE = "com.wxz.service";
    public static final String PACKAGE_NAME_HELPER_SERVICE_NEW_1 = "com.little.easy.helper";
    public static final String PACKAGE_NAME_HELPER_SERVICE_NEW_2 = "com.nirenr.talkman";
    public static final String PACKAGE_NAME_LINKUNION = "com.android.linkunion";
    public static final String PACKAGE_NAME_LOCALUNION = "com.yunke.douyin";
    public static final String PACKAGE_NAME_MYDB = "com.android.mydb";
    public static final String PACKAGE_NAME_QQ = "com.yunke.qq";
    public static final String PACKAGE_NAME_REDNOTE = "com.android.xhs";
    public static final String PACKAGE_NAME_VERSION_CONTROL = "com.yunke.versioncontrol";
    public static final String PACKAGE_NAME_WEWORK = "com.android.wework";
    public static final String PACKAGE_NAME_WHATSAPP = "com.yunke.whats.app";
    public static final String PACKAGE_NAME_WHBUSINESS = "com.yunke.whats4b";
    public static final String PACKAGE_NAME_WJC = "com.wxz.sw";
    public static final String PACKAGE_NAME_WJC_NEW = "com.little.easy.assistant";
    public static final String PACKAGE_NAME_YUNKE = "com.yunke.enterprisep";
    public static final String PACKAGE_NAME_YXZ = "com.wxz.yxz";
    public static final String PACKAGE_NAME_YXZ_NEW_1 = "com.ky.awt";
    public static final String PACKAGE_NAME_YXZ_NEW_2 = "com.yk.zxy";
    public static final String PACKAGE_NAME_YXZ_NEW_3 = "com.dianming.phoneapp";
    public static final String PACKAGE_NAME_YXZ_OLD_1 = "com.ai.estate.assistant";
    public static final String PACKAGE_NAME_YXZ_OLD_2 = "com.ett.ass.ky";
    public static final String PACKAGE_NAME_YXZ_OLD_3 = "com.voyah.helper";
    public static final String PACKAGE_NAME_YXZ_OLD_4 = "com.wxz.wgj";
    public static final String PACKAGE_NAME_YXZ_OLD_5 = "com.yipai.yxz";
    public static final String PACKAGE_SAFE_CAMERA = "com.yunke.safecamera";
    public static final String[] PKGS_UNINSTALL_IF_NOT_RETURNED = None;
    public static final String PKG_ChengZX = "com.yunke.czx";
    public static final String PKG_QQ_SERVICE_START_CLASS = "com.android.mydb.QQService";
    public static final String TAG = "VersionControl";
    public static android.net.Uri URI = None;
    public static final String VERSION = "version";
    public static final int VERSION_CONTROL_NOTIFY_DOT_ID = 210;
    public static final int VERSION_O = 26;
    public static final String WORK_UNIQUE = "app_version_wakeup";

    static Const()
    {
        String v2 = "com.android.wework";
        String v4 = "com.yunke.qq";
        String v6 = "com.yunke.douyin";
        com.yunke.versioncontrol.utils.Const.PKGS_UNINSTALL_IF_NOT_RETURNED = new String[] {"com.yunke.safecamera", "com.android.linkunion"});
        com.yunke.versioncontrol.utils.Const.URI = android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider/");
        return;
    }

    public Const()
    {
        return;
    }
}

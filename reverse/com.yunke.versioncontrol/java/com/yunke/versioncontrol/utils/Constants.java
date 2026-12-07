package com.yunke.versioncontrol.utils;
public class Constants {
    public static String BINGDING_DOMAIN_URL = "";
    public static final int DOWN_LIMIT_COUNT = 5;
    public static final String FEED_BACK = "https://ykphone.yunkecn.com/yunkeCellPhone/system/feedback";
    public static final String GET_ALL_APP_URL_MANAL = "";
    public static final String GET_ALL_APP_URL_SLIENT = "";
    public static final String GET_CENTER_APP_URL = "";
    public static String GET_INCREASE_APP_URL = "";
    public static final String GET_RELEASE_HISTORY = "";
    public static String GET_UPLOAD_APP_ALL_URL = "";
    public static final int POST_ERROR_LOG = 8300;
    public static final int POST_FOR_CENTER_APP = 300;
    public static final int POST_FOR_FEED_BACK = 500;
    public static final int POST_FOR_GET_ALL_APP = 100;
    public static final int POST_FOR_GET_ALL_APP_Slient = 200;
    public static final int POST_FOR_RELEASE_HISTORY = 400;
    public static final int POST_FOR_SEND_LOG = 600;
    public static final String SEND_LOG = "https://ykphone.yunkecn.com/yunkeCellPhone/capture_log/sendLog";
    private static final String TAG = "Constants";
    public static final String URL_ERROR;

    static Constants()
    {
        String v0_1 = new StringBuilder();
        v0_1.append(com.yunke.versioncontrol.utils.Constants.getAppUrlInterface());
        v0_1.append("?from=versioncontrol_Manual");
        com.yunke.versioncontrol.utils.Constants.GET_ALL_APP_URL_MANAL = v0_1.toString();
        String v0_3 = new StringBuilder();
        v0_3.append(com.yunke.versioncontrol.utils.Constants.getAppUrlInterface());
        v0_3.append("?from=versioncontrol_Slient");
        com.yunke.versioncontrol.utils.Constants.GET_ALL_APP_URL_SLIENT = v0_3.toString();
        com.yunke.versioncontrol.utils.Constants.GET_CENTER_APP_URL = com.yunke.versioncontrol.utils.Constants.getCenterAppUrlInterface();
        String v0_7 = new StringBuilder();
        v0_7.append(com.yunke.versioncontrol.utils.Constants.getAPI_URL());
        v0_7.append(com.yunke.versioncontrol.utils.Constants.getUploadAppUrlInterface());
        com.yunke.versioncontrol.utils.Constants.GET_UPLOAD_APP_ALL_URL = v0_7.toString();
        String v0_10 = new StringBuilder();
        v0_10.append(com.yunke.versioncontrol.utils.Constants.getAPI_URL());
        v0_10.append(com.yunke.versioncontrol.utils.Constants.getIncreaseAppUrlInterface());
        com.yunke.versioncontrol.utils.Constants.GET_INCREASE_APP_URL = v0_10.toString();
        com.yunke.versioncontrol.utils.Constants.GET_RELEASE_HISTORY = com.yunke.versioncontrol.utils.Constants.getGetReleaseHistory();
        String v0_14 = new StringBuilder();
        v0_14.append(com.yunke.versioncontrol.utils.Constants.getAPI_URL());
        v0_14.append("phone/control/setErrors");
        com.yunke.versioncontrol.utils.Constants.URL_ERROR = v0_14.toString();
        return;
    }

    public Constants()
    {
        return;
    }

    public static synthetic String access$000()
    {
        return com.yunke.versioncontrol.utils.Constants.TAG;
    }

    public static String getAPI_URL()
    {
        return com.yunke.versioncontrol.utils.Constants.BINGDING_DOMAIN_URL;
    }

    public static String getAppUrlInterface()
    {
        return "initial/getAllLastAppByPlatform";
    }

    public static String getCenterAppUrlInterface()
    {
        return "recommendApplication/getData";
    }

    public static String getGetReleaseHistory()
    {
        String v0_0 = com.yunke.versioncontrol.utils.Constants.getReleaseHistoryUrlInterface();
        String v2_3 = new StringBuilder("releaseHistory:");
        v2_3.append(com.yunke.versioncontrol.utils.Constants.getAPI_URL());
        v2_3.append(v0_0);
        com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.Constants.TAG, v2_3.toString());
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(com.yunke.versioncontrol.utils.Constants.getAPI_URL());
        v1_1.append(v0_0);
        return v1_1.toString();
    }

    public static String getIncreaseAppUrlInterface()
    {
        return "userApplication/incrementalUpload";
    }

    public static String getReleaseHistoryUrlInterface()
    {
        return "initial/getAllLastAppByPlatform";
    }

    public static String getUploadAppUrlInterface()
    {
        return "userApplication/scheduledUploadComplete";
    }

    public static declared_synchronized void requestDomainByIMEI(H1.e p6, com.yunke.versioncontrol.net.protocol.BaseProtocol p7)
    {
        String v4_3 = com.yunke.versioncontrol.utils.PhoneUtil.getDomainFromEnterprise(com.yunke.versioncontrol.utils.UIUtils.getContext());
        if (!android.text.TextUtils.isEmpty(v4_3)) {
            com.yunke.versioncontrol.utils.Constants.BINGDING_DOMAIN_URL = v4_3;
            if (p6 != null) {
                p7.getData(0, p6, 0);
            }
        } else {
            com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.utils.Constants.TAG, " requestDomainByIMEI ");
            String v4_1 = com.yunke.versioncontrol.utils.PhoneUtil.getIMEI();
            if (!android.text.TextUtils.isEmpty(v4_1)) {
                StringBuilder v5_3 = new StringBuilder("?imei=");
                v5_3.append(v4_1);
                v5_3.append("&platform=3&package=com.yunke.versioncontrol");
                int v1_2 = v5_3.toString();
                StringBuilder v2_2 = new StringBuilder("https://ykphone.yunkecn.com/yunkeCellPhone/initial/getRequestDomain");
                v2_2.append(v1_2);
                com.yunke.versioncontrol.net.OkHttpHelper.getByOkhttpUtils(v2_2.toString(), new com.yunke.versioncontrol.utils.Constants$1(p6, p7));
            } else {
                return;
            }
        }
        return;
    }
}

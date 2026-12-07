package com.yunke.auxiliary.util;
public class AccountUtil {
    public static final String Enterprise_AUTHORITY = "content://com.yunke.enterprisep.service.provider.EnterpriseProvider/";
    private static final String TAG = "YunkeWechat_AccountUtil";
    private static String company = "";
    private static String token = "";
    private static String userId = "";
    private static String userName = "";
    private static String userPhone = "";

    static AccountUtil()
    {
        return;
    }

    public AccountUtil()
    {
        return;
    }

    private static boolean companyIsEmpty()
    {
        int v0_0 = com.yunke.auxiliary.util.AccountUtil.company;
        if ((v0_0 != 0) && ((!"".equals(v0_0)) && (!"null".equals(com.yunke.auxiliary.util.AccountUtil.company)))) {
            return 0;
        } else {
            return 1;
        }
    }

    private static void ensureLoginInfo(android.content.Context p3)
    {
        if (p3) {
            try {
                if ((!android.text.TextUtils.isEmpty(com.yunke.auxiliary.util.AccountUtil.userId)) && (!android.text.TextUtils.isEmpty(com.yunke.auxiliary.util.AccountUtil.token))) {
                    if (!com.yunke.auxiliary.util.AccountUtil.companyIsEmpty()) {
                        return;
                    } else {
                    }
                }
            } catch (boolean v3_6) {
                com.yunke.auxiliary.util.LogUtil.e("YunkeWechat_AccountUtil", new StringBuilder("ensureLoginInfo caught: ").append(v3_6.getMessage()).toString());
            }
            com.yunke.auxiliary.util.AccountUtil.getLoginInfoFromProvider(p3);
            if ((android.text.TextUtils.isEmpty(com.yunke.auxiliary.util.AccountUtil.userId)) || ((android.text.TextUtils.isEmpty(com.yunke.auxiliary.util.AccountUtil.token)) || (com.yunke.auxiliary.util.AccountUtil.companyIsEmpty()))) {
                com.yunke.auxiliary.util.LogUtil.w("YunkeWechat_AccountUtil", new StringBuilder("ensureLoginInfo still empty. userIdEmpty=").append(android.text.TextUtils.isEmpty(com.yunke.auxiliary.util.AccountUtil.userId)).append(" tokenEmpty=").append(android.text.TextUtils.isEmpty(com.yunke.auxiliary.util.AccountUtil.token)).append(" companyEmpty=").append(com.yunke.auxiliary.util.AccountUtil.companyIsEmpty()).toString());
                return;
            }
        }
        return;
    }

    public static String getBaseDomain()
    {
        String v0 = com.yunke.auxiliary.util.AccountUtil.getDomainUrl();
        int v1_2 = v0.indexOf("://");
        if (v1_2 != -1) {
            int v1_3 = (v1_2 + 3);
            int v3_0 = v0.substring(v1_3).indexOf(47);
            if (v3_0 != -1) {
                v0 = v0.substring(0, (v1_3 + v3_0));
            }
        }
        return v0;
    }

    public static String getCompany()
    {
        try {
            com.yunke.auxiliary.util.AccountUtil.ensureLoginInfo(com.yunke.auxiliary.AuxiliaryUtil.getContext());
        } catch (String v0_5) {
            v0_5.printStackTrace();
            if (com.yunke.auxiliary.util.AccountUtil.companyIsEmpty()) {
                com.yunke.auxiliary.util.AccountUtil.company = "";
            }
            return com.yunke.auxiliary.util.AccountUtil.company;
        }
        if (!com.yunke.auxiliary.util.AccountUtil.companyIsEmpty()) {
        } else {
            com.yunke.auxiliary.util.AccountUtil.getLoginInfoFromProvider(com.yunke.auxiliary.AuxiliaryUtil.getContext());
        }
    }

    public static String getDomainUrl()
    {
        String v2 = "https://test.yunkecn.com/";
        try {
            StringBuilder v0_1;
            boolean v3_0 = com.yunke.auxiliary.AuxiliaryUtil.getContext().getContentResolver().call(android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider/"), "domain", 0, 0);
        } catch (StringBuilder v0_2) {
            com.yunke.auxiliary.util.LogUtil.e("YunkeWechat_AccountUtil", new StringBuilder("getDomainUrl call EnterpriseProvider caught: ").append(v0_2.getMessage()).toString());
            v0_1 = "https://test.yunkecn.com/";
            StringBuilder v0_6 = v0_1.trim();
            if ((!android.text.TextUtils.isEmpty(v0_6)) && (!"null".equalsIgnoreCase(v0_6))) {
                v2 = v0_6;
            }
            if (!v2.endsWith("/")) {
                v2 = new StringBuilder().append(v2).append("/").toString();
            }
            return v2;
        }
        if (!v3_0) {
        } else {
            v0_1 = v3_0.getString("domain");
            if ((android.text.TextUtils.isEmpty(v0_1)) || ("null".equalsIgnoreCase(v0_1))) {
            } else {
            }
        }
    }

    private static void getLoginInfoFromProvider(android.content.Context p6)
    {
        try {
            String v6_1 = p6.getContentResolver().call(android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider/"), "getLoginInfo", 0, 0);
        } catch (String v6_18) {
            com.yunke.auxiliary.util.LogUtil.e("YunkeWechat_AccountUtil", new StringBuilder("获取数据异常 ：").append(v6_18.getMessage()).toString());
            return;
        }
        if (v6_1 == null) {
            return;
        } else {
            String v6_2 = v6_1.getString("loginInfo");
            com.yunke.auxiliary.util.LogUtil.w("YunkeWechat_AccountUtil", new StringBuilder("企业服务IMEI 获取数据 ：").append(v6_2).toString());
            if (android.text.TextUtils.isEmpty(v6_2)) {
                return;
            } else {
                try {
                    StringBuilder v2_5 = new org.json.JSONObject(v6_2);
                    com.yunke.auxiliary.util.AccountUtil.company = v2_5.optString("company");
                    com.yunke.auxiliary.util.AccountUtil.token = v2_5.optString("token");
                    com.yunke.auxiliary.util.AccountUtil.userId = v2_5.optString("userId");
                    com.yunke.auxiliary.util.AccountUtil.userName = v2_5.optString("name");
                    com.yunke.auxiliary.util.AccountUtil.userPhone = v2_5.optString("phone");
                } catch (String v6_14) {
                    com.yunke.auxiliary.util.LogUtil.e("YunkeWechat_AccountUtil", new StringBuilder("免IMEI 转换JSON异常 ：").append(v6_14.getMessage()).toString());
                }
                return;
            }
        }
    }

    public static String getQuarkusDomain()
    {
        try {
            String v0_4;
            StringBuilder v4_0 = com.yunke.auxiliary.AuxiliaryUtil.getContext().getContentResolver().call(android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider/"), "domainConfig", 0, 0);
        } catch (String v0_9) {
            com.yunke.auxiliary.util.LogUtil.e("YunkeWechat_AccountUtil", new StringBuilder("getQuarkusDomain call EnterpriseProvider caught: ").append(v0_9.getMessage()).toString());
            v0_4 = "";
            String v0_13 = v0_4.trim();
            if ((!android.text.TextUtils.isEmpty(v0_13)) && (!"null".equalsIgnoreCase(v0_13))) {
                if (!v0_13.endsWith("/")) {
                    v0_13 = new StringBuilder().append(v0_13).append("/").toString();
                }
                com.yunke.auxiliary.util.LogUtil.w("YunkeWechat_AccountUtil", new StringBuilder("getQuarkusDomain=").append(v0_13).toString());
                return v0_13;
            } else {
                com.yunke.auxiliary.util.LogUtil.w("YunkeWechat_AccountUtil", "getQuarkusDomain empty, domainConfig 中没有 quarkusDomain");
                return "";
            }
        }
        if (v4_0 == null) {
            com.yunke.auxiliary.util.LogUtil.w("YunkeWechat_AccountUtil", "getQuarkusDomain bundle == null，EnterpriseProvider 未返回 domainConfig");
        } else {
            String v0_2 = v4_0.getString("domainConfig");
            if (android.text.TextUtils.isEmpty(v0_2)) {
            } else {
                try {
                    v0_4 = new org.json.JSONObject(v0_2).optString("quarkusDomain");
                } catch (String v0_5) {
                    com.yunke.auxiliary.util.LogUtil.e("YunkeWechat_AccountUtil", new StringBuilder("domainConfig 转换JSON异常 ：").append(v0_5.getMessage()).toString());
                }
            }
        }
    }

    public static String getToken()
    {
        if ("".equals(com.yunke.auxiliary.util.AccountUtil.token)) {
            com.yunke.auxiliary.util.AccountUtil.ensureLoginInfo(com.yunke.auxiliary.AuxiliaryUtil.getContext());
        }
        return com.yunke.auxiliary.util.AccountUtil.token;
    }

    public static String getUserId()
    {
        if ("".equals(com.yunke.auxiliary.util.AccountUtil.userId)) {
            com.yunke.auxiliary.util.AccountUtil.ensureLoginInfo(com.yunke.auxiliary.AuxiliaryUtil.getContext());
        }
        return com.yunke.auxiliary.util.AccountUtil.userId;
    }

    public static String getUserName()
    {
        if ("".equals(com.yunke.auxiliary.util.AccountUtil.userName)) {
            com.yunke.auxiliary.util.AccountUtil.ensureLoginInfo(com.yunke.auxiliary.AuxiliaryUtil.getContext());
        }
        return com.yunke.auxiliary.util.AccountUtil.userName;
    }

    public static String getUserPhone()
    {
        if ("".equals(com.yunke.auxiliary.util.AccountUtil.userPhone)) {
            com.yunke.auxiliary.util.AccountUtil.ensureLoginInfo(com.yunke.auxiliary.AuxiliaryUtil.getContext());
        }
        return com.yunke.auxiliary.util.AccountUtil.userPhone;
    }
}

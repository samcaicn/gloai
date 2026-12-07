package com.yunke.module_auxiliary.util;
public class AccountUtil {
    public static final String DOMAIN_URI = "content://com.android.dialer.domain/domain";
    public static final String Enterprise_AUTHORITY = "content://com.yunke.enterprisep.service.provider.EnterpriseProvider/";
    public static final android.net.Uri LOGIN_MODEL = None;
    public static final android.net.Uri LOGIN_MODEL_CZX = None;
    private static final String TAG = "YunkeWechat_AccountUtil";
    private static String company;
    private static String phone;
    private static String token;
    private static String userId;

    public static AccountUtil()
    {
        com.yunke.module_auxiliary.util.AccountUtil.LOGIN_MODEL = android.net.Uri.parse("content://com.yunke.enterprisep.contentprovider/LOGIN_MODEL");
        com.yunke.module_auxiliary.util.AccountUtil.LOGIN_MODEL_CZX = android.net.Uri.parse("content://com.yunke.czx.contentprovider/logindata");
        com.yunke.module_auxiliary.util.AccountUtil.userId = "";
        com.yunke.module_auxiliary.util.AccountUtil.token = "";
        com.yunke.module_auxiliary.util.AccountUtil.company = "";
        com.yunke.module_auxiliary.util.AccountUtil.phone = "";
        return;
    }

    public AccountUtil()
    {
        return;
    }

    private static boolean companyIsEmpty()
    {
        int v0_1;
        int v0_0 = com.yunke.module_auxiliary.util.AccountUtil.company;
        if ((v0_0 != 0) && ((!"".equals(v0_0)) && (!"null".equals(com.yunke.module_auxiliary.util.AccountUtil.company)))) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        return v0_1;
    }

    public static String getAccountAttr(android.content.Context p8, String p9)
    {
        String v8_1 = "";
        try {
            android.database.Cursor v7 = p8.getContentResolver().query(com.yunke.module_auxiliary.util.AccountUtil.LOGIN_MODEL, new String[] {"ID", "COMPANY", "TOKEN", "PHONE", "USER_CELLPHONE"}), 0, 0, 0);
        } catch (int v9_4) {
            v9_4.printStackTrace();
            if (v7 == null) {
                return v8_1;
            } else {
                v7.close();
                return v8_1;
            }
            if (v7 == null) {
                return v8_1;
            } else {
            }
        } catch (String v8_3) {
            if (v7 != null) {
                v7.close();
            }
            throw v8_3;
        }
        if (v7 == null) {
            StringBuilder v2_2 = new StringBuilder(" : queryFileld: ");
            v2_2.append(p9);
            v2_2.append(" = null");
            com.yunke.module_auxiliary.util.LogUtil.e("YunkeWechat_AccountUtil", v2_2.toString());
        } else {
            if (v7.moveToNext()) {
                v8_1 = v7.getString(v7.getColumnIndex(p9));
            }
            v7.close();
        }
    }

    public static String getCompany()
    {
        try {
            if (!com.yunke.module_auxiliary.util.AccountUtil.companyIsEmpty()) {
                if (com.yunke.module_auxiliary.util.AccountUtil.companyIsEmpty()) {
                    com.yunke.module_auxiliary.util.AccountUtil.getCompanyId(com.yunke.module_auxiliary.AuxiliaryUtil.getContext());
                }
            } else {
                com.yunke.module_auxiliary.util.AccountUtil.company = com.yunke.module_auxiliary.util.AccountUtil.getAccountAttr(com.yunke.module_auxiliary.AuxiliaryUtil.getContext(), "COMPANY");
            }
        } catch (String v0_2) {
            v0_2.printStackTrace();
        }
        if (com.yunke.module_auxiliary.util.AccountUtil.companyIsEmpty()) {
            com.yunke.module_auxiliary.util.AccountUtil.company = "";
        }
        return com.yunke.module_auxiliary.util.AccountUtil.company;
    }

    private static void getCompanyId(android.content.Context p5)
    {
        try {
            String v5_1 = p5.getContentResolver().call(android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider/"), "getLoginInfo", 0, 0);
        } catch (String v5_13) {
            StringBuilder v1_2 = new StringBuilder("新版企业服务 获取数据异常 ：");
            v1_2.append(v5_13.getMessage());
            com.yunke.module_auxiliary.util.LogUtil.e("YunkeWechat_AccountUtil", v1_2.toString());
            return;
        }
        if (v5_1 == null) {
            return;
        } else {
            String v5_2 = v5_1.getString("loginInfo");
            if (android.text.TextUtils.isEmpty(v5_2)) {
                return;
            } else {
                try {
                    StringBuilder v2_3 = new org.json.JSONObject(v5_2);
                    com.yunke.module_auxiliary.util.AccountUtil.company = v2_3.optString("company");
                    com.yunke.module_auxiliary.util.AccountUtil.token = v2_3.optString("token");
                    com.yunke.module_auxiliary.util.AccountUtil.userId = v2_3.optString("userId");
                } catch (String v5_10) {
                    StringBuilder v2_5 = new StringBuilder("免IMEI 转换JSON异常 ：");
                    v2_5.append(v5_10.getMessage());
                    com.yunke.module_auxiliary.util.LogUtil.e("YunkeWechat_AccountUtil", v2_5.toString());
                }
                return;
            }
        }
    }

    public static String getDomainUrl()
    {
        String v1_1;
        android.os.Bundle v0_1 = com.yunke.module_auxiliary.AuxiliaryUtil.getContext().getContentResolver().query(android.net.Uri.parse("content://com.android.dialer.domain/domain"), 0, 0, 0, 0);
        if ((v0_1 == null) || (!v0_1.moveToNext())) {
            v1_1 = "https://ykphone.yunkecn.com/";
        } else {
            v1_1 = v0_1.getString(v0_1.getColumnIndex("url"));
        }
        if (v0_1 != null) {
            v0_1.close();
        }
        if (android.text.TextUtils.isEmpty(v1_1)) {
            android.os.Bundle v0_5 = com.yunke.module_auxiliary.AuxiliaryUtil.getContext().getContentResolver().call(android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider/"), "domain", 0, 0);
            if (v0_5 != null) {
                v1_1 = v0_5.getString("domain");
            }
        }
        return v1_1;
    }

    public static String getPhone()
    {
        if ("".equals(com.yunke.module_auxiliary.util.AccountUtil.phone)) {
            com.yunke.module_auxiliary.util.AccountUtil.phone = com.yunke.module_auxiliary.util.AccountUtil.getAccountAttr(com.yunke.module_auxiliary.AuxiliaryUtil.getContext(), "PHONE");
        }
        return com.yunke.module_auxiliary.util.AccountUtil.phone;
    }

    public static String getToken()
    {
        if ("".equals(com.yunke.module_auxiliary.util.AccountUtil.token)) {
            com.yunke.module_auxiliary.util.AccountUtil.token = com.yunke.module_auxiliary.util.AccountUtil.getAccountAttr(com.yunke.module_auxiliary.AuxiliaryUtil.getContext(), "TOKEN");
        }
        return com.yunke.module_auxiliary.util.AccountUtil.token;
    }

    public static String getUserId()
    {
        if ("".equals(com.yunke.module_auxiliary.util.AccountUtil.userId)) {
            com.yunke.module_auxiliary.util.AccountUtil.userId = com.yunke.module_auxiliary.util.AccountUtil.getAccountAttr(com.yunke.module_auxiliary.AuxiliaryUtil.getContext(), "ID");
            com.yunke.module_auxiliary.util.AccountUtil.getAccountAttr(com.yunke.module_auxiliary.AuxiliaryUtil.getContext(), "PHONE");
            com.yunke.module_auxiliary.util.AccountUtil.getAccountAttr(com.yunke.module_auxiliary.AuxiliaryUtil.getContext(), "USER_CELLPHONE");
        }
        return com.yunke.module_auxiliary.util.AccountUtil.userId;
    }
}

package com.yunke.lib_http.account;
public final class AccountManage {
    private static final String DEFAULT_URL_PROD = "https://ykphone.yunkecn.com/";
    private static final String DEFAULT_URL_TEST = "https://test.yunkecn.com/";
    public static final com.yunke.lib_http.account.AccountManage INSTANCE = None;
    public static final String PERSONAL = "personal";
    private static final String TAG = "";
    public static final String TOKEN_TYPE = "aiphonecallapp";
    private static final Object accountStateLock;
    private static Integer cachedDeviceMode;
    private static Boolean isBluetooth;
    private static boolean isTestEnv;
    private static volatile com.yunke.lib_http.account.AccountBean mAccountBean;
    private static String mDomain;
    private static String mShanXinEnvDomain;
    private static volatile kotlin.jvm.functions.Function0 onLoggedIn;
    private static volatile kotlin.jvm.functions.Function0 onLoggedOut;
    private static String wxzDomainUrl;

    static AccountManage()
    {
        com.yunke.lib_http.account.AccountManage.INSTANCE = new com.yunke.lib_http.account.AccountManage();
        com.yunke.lib_http.account.AccountManage.TAG = "AccountManage";
        com.yunke.lib_http.account.AccountManage.wxzDomainUrl = "https://crm.yunkecn.com/wxz/";
        com.yunke.lib_http.account.AccountManage.accountStateLock = new Object();
        com.yunke.lib_http.account.AccountManage.mShanXinEnvDomain = "";
        return;
    }

    private AccountManage()
    {
        return;
    }

    private final int getDeviceMode()
    {
        if (com.yunke.lib_http.account.AccountManage.cachedDeviceMode == null) {
            com.yunke.lib_http.account.AccountManage.cachedDeviceMode = Integer.valueOf(com.yunke.lib_common.util.SharedManage.INSTANCE.getInt("key_ai_device_mode", com.yunke.lib_http.account.AccountManage$DeviceModeEnum.BLUETOOTH.getType()));
        }
        int v2_2 = com.yunke.lib_http.account.AccountManage.cachedDeviceMode;
        v2_2.getClass();
        return v2_2.intValue();
    }

    public final String getAvatarUrl()
    {
        int v0_0 = com.yunke.lib_http.account.AccountManage.mAccountBean;
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.getHeadUrl();
        }
    }

    public final String getCompany()
    {
        if (!this.isNormalAppMode()) {
            String v1_6 = x6.c();
            v1_6.getClass();
            return v1_6;
        } else {
            String v1_7 = com.yunke.lib_http.account.AccountManage.mAccountBean;
            if (v1_7 != null) {
                String v1_2 = v1_7.getCompany();
                if ((v1_2 != null) && (v1_2.length() == 0)) {
                    return "personal";
                }
            }
            String v1_4 = com.yunke.lib_http.account.AccountManage.mAccountBean;
            if (v1_4 != null) {
                String v1_5 = v1_4.getCompany();
                if (v1_5 != null) {
                    return v1_5;
                }
            }
            return "personal";
        }
    }

    public final String getCompanyName()
    {
        int v0_0 = com.yunke.lib_http.account.AccountManage.mAccountBean;
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.getCompanyName();
        }
    }

    public final kotlin.jvm.functions.Function0 getOnLoggedIn()
    {
        return com.yunke.lib_http.account.AccountManage.onLoggedIn;
    }

    public final kotlin.jvm.functions.Function0 getOnLoggedOut()
    {
        return com.yunke.lib_http.account.AccountManage.onLoggedOut;
    }

    public final String getPhone()
    {
        String v0_0 = com.yunke.lib_http.account.AccountManage.mAccountBean;
        if (v0_0 != null) {
            String v0_1 = v0_0.getPhone();
            if (v0_1 != null) {
                return v0_1;
            }
        }
        return "";
    }

    public final String getShanXinEnvDomain()
    {
        return com.yunke.lib_http.account.AccountManage.mShanXinEnvDomain;
    }

    public final String getToken()
    {
        String v0_0 = com.yunke.lib_http.account.AccountManage.mAccountBean;
        if (v0_0 != null) {
            String v0_1 = v0_0.getToken();
            if (v0_1 != null) {
                return v0_1;
            }
        }
        return "";
    }

    public final String getUrl()
    {
        if (!this.isNormalAppMode()) {
            String v2_4 = x6.e();
            v2_4.getClass();
            return v2_4;
        } else {
            String v2_2;
            if (!com.yunke.lib_http.account.AccountManage.isTestEnv) {
                v2_2 = "https://ykphone.yunkecn.com/";
            } else {
                v2_2 = "https://test.yunkecn.com/";
            }
            int v0_0 = com.yunke.lib_http.account.AccountManage.mDomain;
            if ((v0_0 == 0) || (v0_0.length() == 0)) {
                com.yunke.lib_http.account.AccountManage.mDomain = com.yunke.lib_common.util.SharedManage.INSTANCE.getString("company_config_domain", v2_2);
            }
            int v0_4 = com.yunke.lib_http.account.AccountManage.mDomain;
            if ((v0_4 == 0) || (v0_4.length() == 0)) {
                com.yunke.lib_http.account.AccountManage.mDomain = v2_2;
            }
            String v2_3 = com.yunke.lib_http.account.AccountManage.mDomain;
            v2_3.getClass();
            return v2_3;
        }
    }

    public final String getUserId()
    {
        String v0_0 = com.yunke.lib_http.account.AccountManage.mAccountBean;
        if (v0_0 != null) {
            String v0_1 = v0_0.getUserId();
            if (v0_1 != null) {
                return v0_1;
            }
        }
        return "";
    }

    public final String getUserName()
    {
        int v0_0 = com.yunke.lib_http.account.AccountManage.mAccountBean;
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.getName();
        }
    }

    public final String getWxzDomain()
    {
        return com.yunke.lib_http.account.AccountManage.wxzDomainUrl;
    }

    public final com.yunke.lib_http.account.AccountBean getYkAccount()
    {
        String v6_0 = x6.g();
        String v0_0 = com.yunke.lib_http.account.AccountManage.TAG;
        String v1_8 = new StringBuilder("getYkAccount   userId=");
        v1_8.append(v6_0);
        v1_8.append(" ");
        com.yunke.lib_common.util.LogUtil.w(v0_0, v1_8.toString());
        v6_0.getClass();
        if (v6_0.length() != 0) {
            if ("".equals(x6.c)) {
                x6.c = x6.b(ww4.a, "TOKEN");
            }
            String v1_6 = x6.c;
            String v2_2 = x6.c();
            String v3_0 = x6.f();
            String v4_0 = x6.e();
            v1_6.getClass();
            v2_2.getClass();
            v3_0.getClass();
            com.yunke.lib_http.account.AccountBean v5_1 = new com.yunke.lib_http.account.AccountBean(v6_0, v1_6, v2_2, v3_0);
            String v2_5;
            String v2_3 = com.yunke.lib_http.account.AccountManage.mAccountBean;
            if (v2_3 == null) {
                v2_5 = "";
            } else {
                v2_5 = v2_3.getUserId();
                if (v2_5 == null) {
                }
            }
            String v3_3;
            com.yunke.lib_http.account.AccountManage.mAccountBean = v5_1;
            v4_0.getClass();
            if (!kotlin.text.StringsKt.q(v4_0, "test")) {
                v3_3 = "https://crm.yunkecn.com/wxz/";
            } else {
                v3_3 = "https://test.yunkecn.com/wxz/";
            }
            com.yunke.lib_http.account.AccountManage.wxzDomainUrl = v3_3;
            String v6_2 = com.yunke.lib_http.account.AccountManageKt.shouldNotifyWorkbenchAccountChanged(v2_5, v6_0);
            qq0.s("用户登录信息 工作台账号 mAccountBean=", com.yunke.lib_common.util.GSonUtil.toJson(v5_1), "  wxzDomainUrl=", com.yunke.lib_http.account.AccountManage.wxzDomainUrl, v0_0);
            if (v6_2 != null) {
                String v6_4;
                String v6_3 = com.yunke.lib_http.account.AccountManage.onLoggedIn;
                if (v6_3 == null) {
                    v6_4 = 0;
                } else {
                    v6_3.invoke();
                    v6_4 = kotlin.Unit.INSTANCE;
                }
                String v6_7 = kotlin.Result.constructor-impl(v6_4);
                String v6_8 = kotlin.Result.exceptionOrNull-impl(v6_7);
                if (v6_8 != null) {
                    ec4.w("工作台账号变化回调异常: ", v6_8.getMessage(), com.yunke.lib_http.account.AccountManage.TAG);
                }
            }
            return v5_1;
        } else {
            return com.yunke.lib_http.account.AccountManage.mAccountBean;
        }
    }

    public final void init()
    {
        String v0 = com.yunke.lib_http.account.AccountManage.TAG;
        String v1_0 = this.isNormalAppMode();
        String v2_9 = new StringBuilder("init   isNormalAppMode=");
        v2_9.append(v1_0);
        v2_9.append(" ");
        com.yunke.lib_common.util.LogUtil.w(v0, v2_9.toString());
        if (!this.isNormalAppMode()) {
            this.getYkAccount();
            return;
        } else {
            String v4_2 = com.yunke.lib_common.util.SharedManage.INSTANCE.getString("key_account_info", "");
            if (v4_2.length() > 0) {
                com.yunke.lib_http.account.AccountManage.mAccountBean = ((com.yunke.lib_http.account.AccountBean) com.yunke.lib_common.util.GSonUtil.fromJson(v4_2, com.yunke.lib_http.account.AccountBean));
            }
            ec4.o("init   json=", v4_2, " ", v0);
            return;
        }
    }

    public final boolean isBleOutbotAudioMode()
    {
        if ((!this.isBluetoothMode()) && (!this.isOutbotBtMode())) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean isBluetoothMode()
    {
        int v1 = 1;
        if (com.yunke.lib_http.account.AccountManage.isBluetooth == null) {
            boolean v0_1;
            if (this.getDeviceMode() != com.yunke.lib_http.account.AccountManage$DeviceModeEnum.BLUETOOTH.getType()) {
                v0_1 = 0;
            } else {
                v0_1 = 1;
            }
            com.yunke.lib_http.account.AccountManage.isBluetooth = Boolean.valueOf(v0_1);
        }
        boolean v0_4;
        boolean v0_3 = com.yunke.lib_http.account.AccountManage.isBluetooth;
        if (!v0_3) {
            v0_4 = 0;
        } else {
            v0_4 = v0_3.booleanValue();
        }
        if ((!v0_4) && ((!this.isTutuMode()) && ((!this.isOutbotBtMode()) && (!this.isOutbotEarphoneMode())))) {
            v1 = 0;
        }
        a75.e = v1;
        boolean v4_2 = com.yunke.lib_http.account.AccountManage.isBluetooth;
        if (!v4_2) {
            return 0;
        } else {
            return v4_2.booleanValue();
        }
    }

    public final boolean isGrayCompany()
    {
        String v2 = "eym3mb";
        return kotlin.collections.CollectionsKt.listOf(new String[] {"fwg5xh", "k6aj50"})).contains(this.getCompany());
    }

    public final boolean isKangvapour()
    {
        return kotlin.text.StringsKt.q(this.getUrl(), "xyai.kangvapour.com");
    }

    public final boolean isLogin()
    {
        if (com.yunke.lib_http.account.AccountManage.mAccountBean == null) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean isNormalAppMode()
    {
        if ((!this.isBluetoothMode()) && ((!this.isTutuMode()) && ((!this.isOutbotBtMode()) && (!this.isOutbotEarphoneMode())))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean isOutbotBtMode()
    {
        if (this.getDeviceMode() != com.yunke.lib_http.account.AccountManage$DeviceModeEnum.OUTBOT_BT.getType()) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean isOutbotEarphoneMode()
    {
        if (this.getDeviceMode() != com.yunke.lib_http.account.AccountManage$DeviceModeEnum.OUTBOT_EARPHONE.getType()) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean isPersonal()
    {
        return kotlin.jvm.internal.Intrinsics.areEqual(this.getCompany(), "personal");
    }

    public final boolean isPhoneBridgeMode()
    {
        if (this.getDeviceMode() != com.yunke.lib_http.account.AccountManage$DeviceModeEnum.PHONE_BRIDGE.getType()) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean isPublicDomain()
    {
        return kotlin.text.StringsKt.q(this.getUrl(), "yunkecn.com");
    }

    public final boolean isTestEnv()
    {
        return com.yunke.lib_http.account.AccountManage.isTestEnv;
    }

    public final boolean isTutuMode()
    {
        if (this.getDeviceMode() != com.yunke.lib_http.account.AccountManage$DeviceModeEnum.TUTU.getType()) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean isYiPai()
    {
        return kotlin.text.StringsKt.q(this.getUrl(), "dfworkphone.com");
    }

    public final boolean isYongYou()
    {
        return kotlin.text.StringsKt.q(this.getUrl(), "yoncsp.cn");
    }

    public final void login(String p1, String p2, String p3, String p4, String p5)
    {
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        String v0_7 = new com.yunke.lib_http.account.AccountBean;
        v0_7(p1, p2, p4, p3);
        com.yunke.lib_http.account.AccountManage.mAccountBean = v0_7;
        String v0_10 = com.yunke.lib_http.account.AccountManage.mAccountBean;
        if (v0_10 != null) {
            if (p5 == null) {
                p5 = "";
            }
            v0_10.setName(p5);
        }
        String v1_1 = com.yunke.lib_http.account.AccountManage.mAccountBean;
        v1_1.getClass();
        ec4.w("用户登录信息 手机号码登录 mAccountBean=", com.yunke.lib_common.util.GSonUtil.toJson(v1_1), com.yunke.lib_http.account.AccountManage.TAG);
        String v1_3 = com.yunke.lib_http.account.AccountManage.mAccountBean;
        v1_3.getClass();
        com.yunke.lib_common.util.SharedManage.INSTANCE.putString("key_account_info", com.yunke.lib_common.util.GSonUtil.toJson(v1_3));
        try {
            String v0_3;
            String v0_2 = com.yunke.lib_http.account.AccountManage.onLoggedIn;
        } catch (String v0_4) {
            String v0_6 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_4));
            String v0_8 = kotlin.Result.exceptionOrNull-impl(v0_6);
            if (v0_8 != null) {
                ec4.w("onLoggedIn 回调异常: ", v0_8.getMessage(), com.yunke.lib_http.account.AccountManage.TAG);
            }
            return;
        }
        if (v0_2 == null) {
            v0_3 = 0;
        } else {
            v0_2.invoke();
            v0_3 = kotlin.Unit.INSTANCE;
        }
        v0_6 = kotlin.Result.constructor-impl(v0_3);
    }

    public final void logout()
    {
        com.yunke.lib_common.util.LogUtil.w(com.yunke.lib_http.account.AccountManage.TAG, "logout");
        String v0_1 = 0;
        com.yunke.lib_http.account.AccountManage.mAccountBean = 0;
        this.setBluetoothMode(com.yunke.lib_http.account.AccountManage$DeviceModeEnum.BLUETOOTH);
        com.yunke.lib_common.util.SharedManage.INSTANCE.putString("key_account_info", "");
        this.saveDomain(0);
        a75.g = 0;
        com.yunke.lib_common.livedata.KLiveData.INSTANCE.removeAllLiveData();
        try {
            String v4_2 = com.yunke.lib_http.account.AccountManage.onLoggedOut;
        } catch (String v4_3) {
            String v4_5 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v4_3));
            String v4_6 = kotlin.Result.exceptionOrNull-impl(v4_5);
            if (v4_6 != null) {
                ec4.w("onLoggedOut 回调异常: ", v4_6.getMessage(), com.yunke.lib_http.account.AccountManage.TAG);
            }
            return;
        }
        if (v4_2 != null) {
            v4_2.invoke();
            v0_1 = kotlin.Unit.INSTANCE;
        }
        v4_5 = kotlin.Result.constructor-impl(v0_1);
    }

    public final void saveDomain(String p2)
    {
        com.yunke.lib_http.account.AccountManage.mDomain = p2;
        com.yunke.lib_common.util.SharedManage.INSTANCE.putString("company_config_domain", p2);
        return;
    }

    public final void setAccountInfo(String p2, String p3, String p4, String p5)
    {
        com.yunke.lib_http.account.AccountBean v1_0 = com.yunke.lib_http.account.AccountManage.mAccountBean;
        if (v1_0 != null) {
            if (p2 == null) {
                p2 = "";
            }
            v1_0.setName(p2);
        }
        com.yunke.lib_http.account.AccountBean v1_3 = com.yunke.lib_http.account.AccountManage.mAccountBean;
        if (v1_3 != null) {
            if (p3 == null) {
                p3 = "";
            }
            v1_3.setCompany(p3);
        }
        com.yunke.lib_http.account.AccountBean v1_1 = com.yunke.lib_http.account.AccountManage.mAccountBean;
        if (v1_1 != null) {
            if (p4 == null) {
                p4 = "";
            }
            v1_1.setCompanyName(p4);
        }
        com.yunke.lib_http.account.AccountBean v1_2 = com.yunke.lib_http.account.AccountManage.mAccountBean;
        if (v1_2 != null) {
            if (p5 == null) {
                p5 = "";
            }
            v1_2.setHeadUrl(p5);
        }
        return;
    }

    public final void setAvatarUrl(String p1)
    {
        this = com.yunke.lib_http.account.AccountManage.mAccountBean;
        if (this != null) {
            if (p1 == null) {
                p1 = "";
            }
            this.setHeadUrl(p1);
        }
        return;
    }

    public final void setBluetoothMode(com.yunke.lib_http.account.AccountManage$DeviceModeEnum p3)
    {
        p3.getClass();
        com.yunke.lib_http.account.AccountManage.isBluetooth = 0;
        com.yunke.lib_http.account.AccountManage.cachedDeviceMode = 0;
        String v0_3 = new StringBuilder("setBluetoothMode: ");
        v0_3.append(p3);
        com.yunke.lib_common.util.LogUtil.w(com.yunke.lib_http.account.AccountManage.TAG, v0_3.toString());
        com.yunke.lib_common.util.SharedManage.INSTANCE.putInt("key_ai_device_mode", p3.getType());
        return;
    }

    public final void setOnLoggedIn(kotlin.jvm.functions.Function0 p1)
    {
        com.yunke.lib_http.account.AccountManage.onLoggedIn = p1;
        return;
    }

    public final void setOnLoggedOut(kotlin.jvm.functions.Function0 p1)
    {
        com.yunke.lib_http.account.AccountManage.onLoggedOut = p1;
        return;
    }

    public final void setShanXinEnvDomain(String p2)
    {
        ec4.w("设置闪信域名 envDomain=", p2, com.yunke.lib_http.account.AccountManage.TAG);
        com.yunke.lib_http.account.AccountManage.mShanXinEnvDomain = p2;
        return;
    }

    public final void setTestEnv(boolean p4)
    {
        String v0;
        com.yunke.lib_http.account.AccountManage.isTestEnv = p4;
        if (!p4) {
            v0 = "https://ykphone.yunkecn.com/";
        } else {
            v0 = "https://test.yunkecn.com/";
        }
        s12.w("setTestEnv isTest=", ", URL=", v0, com.yunke.lib_http.account.AccountManage.TAG, p4);
        return;
    }

    public final void setWxzDomain(String p1)
    {
        p1.getClass();
        com.yunke.lib_http.account.AccountManage.wxzDomainUrl = p1;
        return;
    }
}

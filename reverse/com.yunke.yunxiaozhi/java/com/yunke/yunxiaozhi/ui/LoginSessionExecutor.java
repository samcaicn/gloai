package com.yunke.yunxiaozhi.ui;
public final class LoginSessionExecutor {
    private static final String TAG = "登录";

    private LoginSessionExecutor()
    {
        return;
    }

    static synthetic void access$000(android.app.Activity p0, String p1, String p2, String p3, String p4, org.json.JSONObject p5, org.json.JSONObject p6, String p7, org.json.JSONArray p8, String p9, Runnable p10, Runnable p11)
    {
        com.yunke.yunxiaozhi.ui.LoginSessionExecutor.performSwitchSubject(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
        return;
    }

    static synthetic void access$100(android.app.Activity p0, String p1, org.json.JSONObject p2, org.json.JSONObject p3, String p4, String p5, org.json.JSONArray p6, String p7, Runnable p8)
    {
        com.yunke.yunxiaozhi.ui.LoginSessionExecutor.saveAndEnter(p0, p1, p2, p3, p4, p5, p6, p7, p8);
        return;
    }

    public static void execute(android.app.Activity p7, org.json.JSONObject p8, String p9, String p10, boolean p11, Runnable p12)
    {
        com.yunke.yunxiaozhi.ui.LoginSessionExecutor.execute(p7, p8, p9, p10, p11, 0, p12);
        return;
    }

    public static void execute(android.app.Activity p10, org.json.JSONObject p11, String p12, String p13, boolean p14, org.json.JSONArray p15, Runnable p16)
    {
        if ((p10 != null) && (p11 != null)) {
            android.app.Activity v1_0;
            String v7 = com.yunke.yunxiaozhi.data.AppEnvironment.resolveLoginTargetBaseUrl(com.yunke.yunxiaozhi.sso.WorkbenchSso.isWorkbenchInstalled(p10), com.yunke.yunxiaozhi.data.AuthStore.getHttpUrl(p10), com.yunke.yunxiaozhi.ui.LoginUiHelper.identityDomain(p11), 0);
            if (!p14) {
                v1_0 = p13;
            } else {
                v1_0 = com.yunke.yunxiaozhi.common.DesUtil.encrypt(p13);
            }
            java.util.Map v8 = com.yunke.yunxiaozhi.data.LoginRequestFactory.appLogin(p12, v1_0, p14, p11.optString("companyCode"), "1.0.7");
            com.yunke.yunxiaozhi.ui.LoginSessionExecutor$1 v9 = new com.yunke.yunxiaozhi.ui.LoginSessionExecutor$1;
            v9(p10, v7, p11, p12, p15, p16);
            com.yunke.yunxiaozhi.data.ApiClient.post(v7, "/usercenter/login/appLogin", v8, v9);
            return;
        } else {
            if (p16 != null) {
                p16.run();
            }
            return;
        }
    }

    public static void handleAuthError(android.app.Activity p7, org.json.JSONObject p8)
    {
        if ((p7 != null) && ((!p7.isFinishing()) && (!p7.isDestroyed()))) {
            com.yunke.yunxiaozhi.widget.LoginErrorDialog v8_1 = com.yunke.yunxiaozhi.ui.LoginUiHelper.optMessage(p8, p7.getString(com.yunke.yunxiaozhi.R$string.login_net_bad));
            if ((!v8_1.contains("账号未注册")) && ((!v8_1.contains("用户不存在")) && (!v8_1.contains("用户未注册")))) {
                if ((!v8_1.contains("密码输入")) && (!v8_1.contains("密码错误"))) {
                    com.yunke.yunxiaozhi.common.XzLog.toast(p7, v8_1);
                } else {
                    com.yunke.yunxiaozhi.widget.LoginErrorDialog v8_2 = new com.yunke.yunxiaozhi.widget.LoginErrorDialog;
                    v8_2(p7, 1, p7.getString(com.yunke.yunxiaozhi.R$string.login_pwd_error), p7.getString(com.yunke.yunxiaozhi.R$string.login_retry), 0);
                    v8_2.show();
                }
            } else {
                com.yunke.yunxiaozhi.ui.LoginSessionExecutor.showUnregisteredDialog(p7);
            }
        }
        return;
    }

    static boolean isAuthExpired(String p2, String p3)
    {
        int v1 = 1;
        if ((!"90001".equals(p2)) && ((!"90002".equals(p2)) && (!"401".equals(p2)))) {
            if ((p3) && (!p3.isEmpty())) {
                boolean v3_1 = p3.toLowerCase(java.util.Locale.US);
                if ((!v3_1.contains("失效")) && ((!v3_1.contains("过期")) && ((!v3_1.contains("重新登录")) && (!v3_1.contains("token"))))) {
                    v1 = 0;
                }
                return v1;
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    static boolean isAuthExpiredResponse(org.json.JSONObject p2)
    {
        if (p2) {
            return com.yunke.yunxiaozhi.ui.LoginSessionExecutor.isAuthExpired(p2.optString("code"), com.yunke.yunxiaozhi.ui.LoginUiHelper.optMessage(p2, ""));
        } else {
            return 0;
        }
    }

    static synthetic void lambda$showUnregisteredDialog$0(android.app.Activity p0, android.app.Dialog p1)
    {
        com.yunke.yunxiaozhi.common.XzLog.toast(p0, p0.getString(com.yunke.yunxiaozhi.R$string.login_register_hint));
        return;
    }

    private static void performSwitchSubject(android.app.Activity p14, String p15, String p16, String p17, String p18, org.json.JSONObject p19, org.json.JSONObject p20, String p21, org.json.JSONArray p22, String p23, Runnable p24, Runnable p25)
    {
        com.yunke.yunxiaozhi.ui.LoginSessionExecutor$2 v0_2 = p20.optString("companyCode");
        org.json.JSONObject v1_0 = p20.optString("userId");
        if (!"personal".equals(v0_2)) {
            v1_0 = "";
        } else {
            if (android.text.TextUtils.isEmpty(v1_0)) {
                v1_0 = p17;
            }
        }
        java.util.Map v11 = com.yunke.yunxiaozhi.data.LoginRequestFactory.switchSubject(v0_2, v1_0);
        com.yunke.yunxiaozhi.ui.LoginSessionExecutor$2 v13 = new com.yunke.yunxiaozhi.ui.LoginSessionExecutor$2;
        v13(p19, p14, p16, p20, p21, p18, p22, p23, p24, p25);
        com.yunke.yunxiaozhi.data.ApiClient.post(p15, "/usercenter/user/switchUserSubject", v11, p17, p18, v13);
        return;
    }

    private static void saveAndEnter(android.app.Activity p14, String p15, org.json.JSONObject p16, org.json.JSONObject p17, String p18, String p19, org.json.JSONArray p20, String p21, Runnable p22)
    {
        String v2_3;
        if (!android.text.TextUtils.isEmpty(p16.optString("userId"))) {
            v2_3 = p16.optString("userId");
        } else {
            v2_3 = p16.optString("id");
        }
        if (android.text.TextUtils.isEmpty(v2_3)) {
            v2_3 = p17.optString("userId");
        }
        String v3_3;
        if (!android.text.TextUtils.isEmpty(p16.optString("token"))) {
            v3_3 = p16.optString("token");
        } else {
            v3_3 = p19;
        }
        if ((!android.text.TextUtils.isEmpty(v2_3)) && (!android.text.TextUtils.isEmpty(v3_3))) {
            int v1_9;
            if (android.text.TextUtils.isEmpty(p16.optString("name"))) {
                v1_9 = com.yunke.yunxiaozhi.data.AuthStore.getName(p14);
            } else {
                v1_9 = p16.optString("name");
            }
            String v7;
            String v6 = v1_9;
            if (android.text.TextUtils.isEmpty(p18)) {
                int v1_13;
                if (android.text.TextUtils.isEmpty(p16.optString("phone"))) {
                    v1_13 = com.yunke.yunxiaozhi.data.AuthStore.getPhone(p14);
                } else {
                    v1_13 = p16.optString("phone");
                }
                v7 = v1_13;
            } else {
                v7 = p18;
            }
            int v5;
            if (!p16.has("userType")) {
                if (p17.optInt("userType", 0) != 1) {
                    v5 = 0;
                } else {
                    v5 = 1;
                }
            } else {
                v5 = "1".equals(p16.optString("userType"));
            }
            com.yunke.yunxiaozhi.data.AuthStore.saveHttpUrl(p14, p15);
            com.yunke.yunxiaozhi.data.AuthStore.save(p14, v2_3, v3_3, p17.optString("companyCode"), v5, v6, v7);
            if (!android.text.TextUtils.isEmpty(p21)) {
                com.yunke.yunxiaozhi.data.AuthStore.saveLoginSource(p14, p21);
            }
            if (p20 != null) {
                com.yunke.yunxiaozhi.data.AuthStore.saveIdentities(p14, p20);
            }
            try {
                android.webkit.WebStorage.getInstance().deleteAllData();
            } catch (android.content.Intent v0_14) {
                com.yunke.yunxiaozhi.common.XzLog.e("登录", "清理 WebStorage 失败，降级忽略", v0_14);
            }
            int v1_0 = new Object[1];
            v1_0[0] = p17.optString("company");
            com.yunke.yunxiaozhi.common.XzLog.i("登录", String.format(java.util.Locale.CHINA, "登录/切换主体成功 company=%s", v1_0));
            android.content.Intent v0_4 = new android.content.Intent(p14, com.yunke.yunxiaozhi.ui.H5Activity);
            v0_4.addFlags(268468224);
            p14.startActivity(v0_4);
            p14.finish();
            return;
        } else {
            if (p22 != null) {
                p22.run();
            }
            com.yunke.yunxiaozhi.common.XzLog.toast(p14, p14.getString(com.yunke.yunxiaozhi.R$string.login_net_bad));
            return;
        }
    }

    public static void showUnregisteredDialog(android.app.Activity p7)
    {
        if ((p7 != null) && ((!p7.isFinishing()) && (!p7.isDestroyed()))) {
            com.yunke.yunxiaozhi.widget.LoginErrorDialog v0_2 = new com.yunke.yunxiaozhi.widget.LoginErrorDialog;
            v0_2(p7, 2, p7.getString(com.yunke.yunxiaozhi.R$string.login_unregistered), p7.getString(com.yunke.yunxiaozhi.R$string.login_go_register), new com.yunke.yunxiaozhi.ui.LoginSessionExecutor$$ExternalSyntheticLambda0(p7));
            v0_2.show();
        }
        return;
    }

    public static void switchSubjectDirect(android.app.Activity p12, org.json.JSONObject p13, Runnable p14, Runnable p15)
    {
        if ((p12 != null) && (p13 != null)) {
            String v3 = com.yunke.yunxiaozhi.data.AuthStore.getUserId(p12);
            String v4 = com.yunke.yunxiaozhi.data.AuthStore.getToken(p12);
            if ((!android.text.TextUtils.isEmpty(v3)) && (!android.text.TextUtils.isEmpty(v4))) {
                String v1 = com.yunke.yunxiaozhi.data.AuthStore.getHttpUrl(p12);
                com.yunke.yunxiaozhi.ui.LoginSessionExecutor.performSwitchSubject(p12, v1, com.yunke.yunxiaozhi.data.AppEnvironment.resolveLoginTargetBaseUrl(com.yunke.yunxiaozhi.sso.WorkbenchSso.isWorkbenchInstalled(p12), v1, com.yunke.yunxiaozhi.ui.LoginUiHelper.identityDomain(p13), 0), v3, v4, 0, p13, com.yunke.yunxiaozhi.data.AuthStore.getPhone(p12), 0, 0, p14, p15);
                return;
            } else {
                if (p15 == null) {
                    if (p14 != null) {
                        p14.run();
                    }
                } else {
                    p15.run();
                }
                return;
            }
        } else {
            if (p14 != null) {
                p14.run();
            }
            return;
        }
    }
}

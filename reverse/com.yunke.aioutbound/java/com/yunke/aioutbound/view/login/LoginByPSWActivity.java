package com.yunke.aioutbound.view.login;
public final class LoginByPSWActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    public static final String ACTION_WECHAT_LOGIN_CALLBACK = "com.yunke.aioutbound.action.WECHAT_LOGIN_CALLBACK_PSW";
    public static final vf2 Companion = None;
    public static final String EXTRA_PASSWORD = "password";
    public static final String EXTRA_PHONE = "phone";
    public static final String EXTRA_SELECTED_CONFIG = "selected_config";
    public static final String EXTRA_USER_LIST = "user_list";
    public static final String EXTRA_WECHAT_CODE = "wechat_code";
    private u7 chooseIdentityLauncher;
    private String currentPassword;
    private String currentPhone;
    private android.content.BroadcastReceiver wechatLoginReceiver;
    private com.tencent.mm.opensdk.openapi.IWXAPI wxApi;

    static LoginByPSWActivity()
    {
        com.yunke.aioutbound.view.login.LoginByPSWActivity.Companion = new vf2();
        return;
    }

    public LoginByPSWActivity()
    {
        this.currentPhone = "";
        this.currentPassword = "";
        return;
    }

    public static final synthetic void access$handleWechatLoginCallback(com.yunke.aioutbound.view.login.LoginByPSWActivity p0, String p1)
    {
        p0.handleWechatLoginCallback(p1);
        return;
    }

    public static final synthetic void access$updateClearPasswordVisibility(com.yunke.aioutbound.view.login.LoginByPSWActivity p0)
    {
        p0.updateClearPasswordVisibility();
        return;
    }

    public static final synthetic void access$updateLoginButtonState(com.yunke.aioutbound.view.login.LoginByPSWActivity p0)
    {
        p0.updateLoginButtonState();
        return;
    }

    private final void handleWechatLoginCallback(String p11)
    {
        if ((p11 != 0) && (!kotlin.text.StringsKt.isBlank(p11))) {
            int v0_5 = ((com.yunke.aioutbound.view.login.LoginByPSWViewModel) this.viewModel());
            if (v0_5 != 0) {
                String v10_1 = v0_5.getContext();
                v10_1.getClass();
                if (com.yunke.lib_common.util.NetworkManager.INSTANCE.isNetworkAvailable(v10_1)) {
                    if (!kotlin.text.StringsKt.isBlank(p11)) {
                        cg2 v1_4 = new cg2(v10_1, p11, 0);
                        xf2 v2_2 = new xf2(v0_5, 0);
                        u v3_1 = new u(14, v0_5, v10_1);
                        String v5 = v10_1.getString(com.yunke.lib_common.R$string.login_logging_in);
                        v5.getClass();
                        com.yunke.module_base.vm.BaseViewModel.httpRequest$default(v0_5, v1_4, v2_2, v3_1, 1, v5, 0, 0, 96, 0);
                        return;
                    } else {
                        v0_5.getToastLd().postValue(v10_1.getString(com.yunke.lib_common.R$string.wechat_auth_failed));
                        return;
                    }
                } else {
                    v0_5.getToastLd().postValue(v10_1.getString(com.yunke.lib_common.R$string.login_network_error));
                    return;
                }
            }
        } else {
            int v11_7 = ((com.yunke.aioutbound.view.login.LoginByPSWViewModel) this.viewModel());
            if (v11_7 != 0) {
                int v11_8 = v11_7.getToastLd();
                if (v11_8 != 0) {
                    v11_8.postValue(this.getString(com.yunke.lib_common.R$string.wechat_auth_failed));
                }
            }
        }
        return;
    }

    private final void initChooseIdentityLauncher()
    {
        u7 v0_2 = this.registerForActivityResult(new t7(2), new de(this, 15));
        v0_2.getClass();
        this.chooseIdentityLauncher = v0_2;
        return;
    }

    private static final void initChooseIdentityLauncher$lambda$0(com.yunke.aioutbound.view.login.LoginByPSWActivity p5, androidx.activity.result.ActivityResult p6)
    {
        if (p6.a == -1) {
            com.yunke.aioutbound.view.login.LoginByPSWViewModel v6_13;
            com.yunke.aioutbound.view.login.LoginByPSWViewModel v6_6 = p6.b;
            String v0_2 = 0;
            if (v6_6 == null) {
                v6_13 = 0;
            } else {
                v6_13 = v6_6.getSerializableExtra("selected_config");
            }
            if ((v6_13 instanceof com.yunke.module_api.bean.CompanyConfigBean)) {
                v0_2 = ((com.yunke.module_api.bean.CompanyConfigBean) v6_13);
            }
            if ((v0_2 == null) || ((p5.currentPhone.length() <= 0) || (p5.currentPassword.length() <= 0))) {
                com.yunke.aioutbound.view.login.LoginByPSWViewModel v6_5 = p5.getTAG();
                v6_5.getClass();
                String v1_2 = p5.currentPhone;
                String v2 = p5.currentPassword;
                StringBuilder v3_1 = new StringBuilder("选择企业后登录失败: selectedConfig=");
                v3_1.append(v0_2);
                v3_1.append(", phone=");
                v3_1.append(v1_2);
                v3_1.append(", password=");
                v3_1.append(v2);
                com.yunke.lib_common.util.LogUtil.e(v6_5, v3_1.toString());
                com.yunke.aioutbound.view.login.LoginByPSWViewModel v6_8 = ((com.yunke.aioutbound.view.login.LoginByPSWViewModel) p5.viewModel());
                if (v6_8 != null) {
                    com.yunke.aioutbound.view.login.LoginByPSWViewModel v6_9 = v6_8.getToastLd();
                    if (v6_9 != null) {
                        v6_9.postValue(p5.getString(com.yunke.lib_common.R$string.select_company_failed_retry));
                    }
                }
            } else {
                com.yunke.lib_http.account.AccountManage.INSTANCE.saveDomain(v0_2.getYkPhoneHost());
                qe.a.e0();
                com.yunke.aioutbound.view.login.LoginByPSWViewModel v6_14 = ((com.yunke.aioutbound.view.login.LoginByPSWViewModel) p5.viewModel());
                if (v6_14 != null) {
                    v6_14.c(p5.currentPhone, p5.currentPassword, v0_2.getCompanyCode());
                    return;
                }
            }
        }
        return;
    }

    private final void initWechatSDK()
    {
        com.tencent.mm.opensdk.openapi.IWXAPI v0_1 = com.tencent.mm.opensdk.openapi.WXAPIFactory.createWXAPI(this, "your_wechat_app_id", 1);
        this.wxApi = v0_1;
        if (v0_1 != null) {
            v0_1.registerApp("your_wechat_app_id");
        }
        return;
    }

    private final boolean isPhoneValid(String p2)
    {
        boolean v1_0 = new kotlin.text.Regex;
        v1_0("^1[3-9]\\d{9}$");
        return v1_0.matches(p2);
    }

    public static synthetic kotlin.Unit l(com.yunke.aioutbound.view.login.LoginByPSWActivity p0, String p1, String p2)
    {
        return com.yunke.aioutbound.view.login.LoginByPSWActivity.setListener$lambda$0$0(p0, p1, p2);
    }

    private final void loginByWechat()
    {
        androidx.lifecycle.MutableLiveData v0_0 = this.wxApi;
        if (v0_0 == null) {
            androidx.lifecycle.MutableLiveData v0_9 = ((com.yunke.aioutbound.view.login.LoginByPSWViewModel) this.viewModel());
            if (v0_9 != null) {
                androidx.lifecycle.MutableLiveData v0_10 = v0_9.getToastLd();
                if (v0_10 != null) {
                    v0_10.postValue(this.getContext().getString(com.yunke.lib_common.R$string.wechat_not_installed));
                }
            }
        } else {
            v0_0.getClass();
            if (v0_0.isWXAppInstalled()) {
                androidx.lifecycle.MutableLiveData v0_1;
                androidx.lifecycle.MutableLiveData v0_12 = new com.tencent.mm.opensdk.modelmsg.SendAuth$Req();
                v0_12.scope = "snsapi_userinfo";
                v0_12.state = s12.d(System.currentTimeMillis(), "wechat_login_psw_");
                int v1_2 = this.wxApi;
                if (v1_2 == 0) {
                    v0_1 = 0;
                } else {
                    v0_1 = Boolean.valueOf(v1_2.sendReq(v0_12));
                }
                if (kotlin.jvm.internal.Intrinsics.areEqual(v0_1, Boolean.FALSE)) {
                    androidx.lifecycle.MutableLiveData v0_5 = ((com.yunke.aioutbound.view.login.LoginByPSWViewModel) this.viewModel());
                    if (v0_5 != null) {
                        androidx.lifecycle.MutableLiveData v0_6 = v0_5.getToastLd();
                        if (v0_6 != null) {
                            v0_6.postValue(this.getString(com.yunke.lib_common.R$string.wechat_start_failed_check_install));
                            return;
                        }
                    }
                }
            }
        }
        return;
    }

    public static synthetic void m(com.yunke.aioutbound.view.login.LoginByPSWActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.login.LoginByPSWActivity.setListener$lambda$0(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit n(com.yunke.aioutbound.view.login.LoginByPSWActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.login.LoginByPSWActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic void o(com.yunke.aioutbound.view.login.LoginByPSWActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.login.LoginByPSWActivity.setListener$lambda$1(p0, p1);
        return;
    }

    public static synthetic void p(com.yunke.aioutbound.view.login.LoginByPSWActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.login.LoginByPSWActivity.setListener$lambda$6(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.login.LoginByPSWActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.login.LoginByPSWActivity.setLiveDataListener$lambda$2(p0, p1);
    }

    public static synthetic void r(com.yunke.aioutbound.view.login.LoginByPSWActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.login.LoginByPSWActivity.setListener$lambda$3(p0, p1);
        return;
    }

    private final void registerWechatLoginReceiver()
    {
        this.wechatLoginReceiver = new gf(this, 8);
        af2.c0(this, this.wechatLoginReceiver, new android.content.IntentFilter("com.yunke.aioutbound.action.WECHAT_LOGIN_CALLBACK_PSW"), 4);
        return;
    }

    public static synthetic void s(com.yunke.aioutbound.view.login.LoginByPSWActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.aioutbound.view.login.LoginByPSWActivity.setListener$lambda$4(p0, p1, p2);
        return;
    }

    private final void setAgreementText()
    {
        androidx.appcompat.widget.AppCompatTextView v1_2 = ((com.yunke.aioutbound.databinding.ActivityLoginByPswBinding) this.viewBinding());
        if (v1_2 != null) {
            androidx.appcompat.widget.AppCompatTextView v1_3 = v1_2.tvText;
            if (v1_3 != null) {
                x8.a(v1_3, 0, 0, 0, 0);
            }
        }
        return;
    }

    private static final void setListener$lambda$0(com.yunke.aioutbound.view.login.LoginByPSWActivity p4, android.view.View p5)
    {
        androidx.lifecycle.MutableLiveData v5_6;
        androidx.lifecycle.MutableLiveData v5_7 = ((com.yunke.aioutbound.databinding.ActivityLoginByPswBinding) p4.viewBinding());
        int v0_1 = "";
        if (v5_7 == null) {
            v5_6 = "";
        } else {
            androidx.lifecycle.MutableLiveData v5_8 = v5_7.editPswPhone;
            if (v5_8 == null) {
            } else {
                androidx.lifecycle.MutableLiveData v5_12 = v5_8.getText();
                if (v5_12 == null) {
                } else {
                    androidx.lifecycle.MutableLiveData v5_4 = v5_12.toString();
                    if (v5_4 == null) {
                    } else {
                        v5_6 = kotlin.text.StringsKt.trim(v5_4).toString();
                        if (v5_6 == null) {
                        }
                    }
                }
            }
        }
        b70 v1_1 = ((com.yunke.aioutbound.databinding.ActivityLoginByPswBinding) p4.viewBinding());
        if (v1_1 != null) {
            b70 v1_2 = v1_1.editPsw;
            if (v1_2 != null) {
                b70 v1_3 = v1_2.getText();
                if (v1_3 != null) {
                    b70 v1_4 = v1_3.toString();
                    if (v1_4 != null) {
                        b70 v1_6 = kotlin.text.StringsKt.trim(v1_4).toString();
                        if (v1_6 != null) {
                            v0_1 = v1_6;
                        }
                    }
                }
            }
        }
        b70 v1_8 = ((com.yunke.aioutbound.databinding.ActivityLoginByPswBinding) p4.viewBinding());
        int v2_0 = 0;
        if (v1_8 != null) {
            b70 v1_9 = v1_8.checkbox;
            if ((v1_9 != null) && (v1_9.isChecked() == 1)) {
                v2_0 = 1;
            }
        }
        if (!kotlin.text.StringsKt.isBlank(v5_6)) {
            if (p4.isPhoneValid(v5_6)) {
                if (!kotlin.text.StringsKt.isBlank(v0_1)) {
                    if (v2_0 != 0) {
                        p4.currentPhone = v5_6;
                        p4.currentPassword = v0_1;
                        String v4_4 = ((com.yunke.aioutbound.view.login.LoginByPSWViewModel) p4.viewModel());
                        if (v4_4 != null) {
                            v4_4.b(v5_6, v0_1);
                        }
                    } else {
                        x8.b(p4, new b70(p4, v5_6, v0_1, 3));
                        return;
                    }
                } else {
                    androidx.lifecycle.MutableLiveData v5_10 = ((com.yunke.aioutbound.view.login.LoginByPSWViewModel) p4.viewModel());
                    if (v5_10 != null) {
                        androidx.lifecycle.MutableLiveData v5_11 = v5_10.getToastLd();
                        if (v5_11 != null) {
                            v5_11.postValue(p4.getContext().getString(com.yunke.lib_common.R$string.login_input_psw_hint));
                            return;
                        }
                    }
                }
            } else {
                androidx.lifecycle.MutableLiveData v5_14 = ((com.yunke.aioutbound.view.login.LoginByPSWViewModel) p4.viewModel());
                if (v5_14 != null) {
                    androidx.lifecycle.MutableLiveData v5_15 = v5_14.getToastLd();
                    if (v5_15 != null) {
                        v5_15.postValue(p4.getContext().getString(com.yunke.lib_common.R$string.login_phone_format_error));
                        return;
                    }
                }
            }
        } else {
            androidx.lifecycle.MutableLiveData v5_2 = ((com.yunke.aioutbound.view.login.LoginByPSWViewModel) p4.viewModel());
            if (v5_2 != null) {
                androidx.lifecycle.MutableLiveData v5_3 = v5_2.getToastLd();
                if (v5_3 != null) {
                    v5_3.postValue(p4.getContext().getString(com.yunke.lib_common.R$string.login_input_phone_error));
                    return;
                }
            }
        }
        return;
    }

    private static final kotlin.Unit setListener$lambda$0$0(com.yunke.aioutbound.view.login.LoginByPSWActivity p2, String p3, String p4)
    {
        android.widget.CheckBox v0_1 = ((com.yunke.aioutbound.databinding.ActivityLoginByPswBinding) p2.viewBinding());
        if (v0_1 != null) {
            android.widget.CheckBox v0_2 = v0_1.checkbox;
            if (v0_2 != null) {
                v0_2.setChecked(1);
            }
        }
        p2.currentPhone = p3;
        p2.currentPassword = p4;
        kotlin.Unit v2_2 = ((com.yunke.aioutbound.view.login.LoginByPSWViewModel) p2.viewModel());
        if (v2_2 != null) {
            v2_2.b(p3, p4);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final void setListener$lambda$1(com.yunke.aioutbound.view.login.LoginByPSWActivity p2, android.view.View p3)
    {
        p3 = p2.getContext();
        p3.getClass();
        com.alibaba.android.arouter.launcher.ARouter.getInstance().build("/App/LoginByCodeActivity").with(0).navigation(p3);
        p2.finish();
        return;
    }

    private static final void setListener$lambda$2(com.yunke.aioutbound.view.login.LoginByPSWActivity p1, android.view.View p2)
    {
        ee.z(p1.getContext(), "/App/ForgetPswActivity", 0, p1.getContext());
        return;
    }

    private static final void setListener$lambda$3(com.yunke.aioutbound.view.login.LoginByPSWActivity p1, android.view.View p2)
    {
        int v2_2;
        int v2_1 = ((com.yunke.aioutbound.databinding.ActivityLoginByPswBinding) p1.viewBinding());
        if (v2_1 == 0) {
            v2_2 = 0;
        } else {
            v2_2 = v2_1.checkbox;
        }
        if (v2_2 != 0) {
            v2_2.setChecked((v2_2.isChecked() ^ 1));
        }
        p1.updateLoginButtonState();
        return;
    }

    private static final void setListener$lambda$4(com.yunke.aioutbound.view.login.LoginByPSWActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        p0.togglePasswordVisibility(p2);
        return;
    }

    private static final void setListener$lambda$5(com.yunke.aioutbound.view.login.LoginByPSWActivity p0, android.view.View p1)
    {
        android.text.Editable v0_2 = ((com.yunke.aioutbound.databinding.ActivityLoginByPswBinding) p0.viewBinding());
        if (v0_2 != null) {
            android.text.Editable v0_3 = v0_2.editPsw;
            if (v0_3 != null) {
                android.text.Editable v0_4 = v0_3.getText();
                if (v0_4 != null) {
                    v0_4.clear();
                }
            }
        }
        return;
    }

    private static final void setListener$lambda$6(com.yunke.aioutbound.view.login.LoginByPSWActivity p0, android.view.View p1)
    {
        p0.loginByWechat();
        return;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.login.LoginByPSWActivity p2, Boolean p3)
    {
        if (p3.booleanValue()) {
            android.content.Context v3_2 = p2.getTAG();
            v3_2.getClass();
            com.yunke.lib_common.util.LogUtil.i(v3_2, "登录成功，跳转到主页");
            android.content.Context v3_3 = p2.getContext();
            v3_3.getClass();
            com.alibaba.android.arouter.launcher.ARouter.getInstance().build("/App/MainActivity").with(0).navigation(v3_3);
            p2.finish();
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.login.LoginByPSWActivity p3, yf2 p4)
    {
        android.content.Intent v0_0 = p3.getTAG();
        v0_0.getClass();
        com.yunke.lib_common.util.LogUtil.i(v0_0, "需要绑定手机号，跳转到绑定页面: openId=".concat(p4.a));
        android.content.Intent v0_1 = new android.content.Intent(p3, com.yunke.aioutbound.view.login.wxbind.WechatBindPhoneActivity);
        v0_1.putExtra("openId", p4.a);
        v0_1.putExtra("openToken", p4.b);
        p3.startActivity(v0_1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2(com.yunke.aioutbound.view.login.LoginByPSWActivity p6, java.util.List p7)
    {
        if ((((java.util.Collection) p7) != null) && (!((java.util.Collection) p7).isEmpty())) {
            if (p7.size() != 1) {
                int v0_3 = new android.content.Intent(p6, com.yunke.aioutbound.view.login.chooseidentity.ChooseIdentityActivity);
                v0_3.putExtra("user_list", new java.util.ArrayList(((java.util.Collection) p7)));
                v0_3.putExtra("phone", p6.currentPhone);
                v0_3.putExtra("password", p6.currentPassword);
                String v6_2 = p6.chooseIdentityLauncher;
                if (v6_2 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("chooseIdentityLauncher");
                    v6_2 = 0;
                }
                v6_2.a(v0_3);
            } else {
                String v7_6 = ((com.yunke.module_api.bean.CompanyConfigBean) p7.get(0));
                com.yunke.lib_http.account.AccountManage.INSTANCE.saveDomain(v7_6.getYkPhoneHost());
                qe.a.e0();
                int v0_8 = v7_6.getUserId();
                if ((kotlin.text.StringsKt.isBlank(v0_8)) || ((p6.currentPhone.length() <= 0) || (p6.currentPassword.length() <= 0))) {
                    String v7_7 = p6.getTAG();
                    v7_7.getClass();
                    String v2 = p6.currentPassword;
                    int v0_9 = qq0.m("用户信息不完整: userId=", v0_8, ", phone=", p6.currentPhone, ", password=");
                    v0_9.append(v2);
                    com.yunke.lib_common.util.LogUtil.e(v7_7, v0_9.toString());
                    String v7_9 = ((com.yunke.aioutbound.view.login.LoginByPSWViewModel) p6.viewModel());
                    if (v7_9 != null) {
                        String v7_10 = v7_9.getToastLd();
                        if (v7_10 != null) {
                            v7_10.postValue(p6.getString(com.yunke.lib_common.R$string.user_info_incomplete_retry));
                        }
                    }
                } else {
                    int v0_14 = ((com.yunke.aioutbound.view.login.LoginByPSWViewModel) p6.viewModel());
                    if (v0_14 != 0) {
                        v0_14.c(p6.currentPhone, p6.currentPassword, v7_6.getCompanyCode());
                    }
                }
            }
            return kotlin.Unit.INSTANCE;
        } else {
            String v7_13 = ((com.yunke.aioutbound.view.login.LoginByPSWViewModel) p6.viewModel());
            if (v7_13 != null) {
                String v7_14 = v7_13.getToastLd();
                if (v7_14 != null) {
                    v7_14.postValue(p6.getString(com.yunke.lib_common.R$string.no_related_user_info_found));
                }
            }
            return kotlin.Unit.INSTANCE;
        }
    }

    public static synthetic void t(com.yunke.aioutbound.view.login.LoginByPSWActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.login.LoginByPSWActivity.setListener$lambda$2(p0, p1);
        return;
    }

    private final void togglePasswordVisibility(boolean p4)
    {
        androidx.appcompat.widget.AppCompatEditText v3_2 = ((com.yunke.aioutbound.databinding.ActivityLoginByPswBinding) this.viewBinding());
        if (v3_2 != null) {
            androidx.appcompat.widget.AppCompatEditText v3_3 = v3_2.editPsw;
            if (v3_3 != null) {
                int v0_2 = v3_3.getSelectionStart();
                int v1 = v3_3.getSelectionEnd();
                if (p4 == 0) {
                    v3_3.setInputType(129);
                } else {
                    v3_3.setInputType(145);
                }
                int v4_4;
                int v4_3 = v3_3.getText();
                int v2 = 0;
                if (v4_3 == 0) {
                    v4_4 = 0;
                } else {
                    v4_4 = v4_3.length();
                }
                int v4_5 = kotlin.ranges.RangesKt.coerceAtMost(v0_2, v4_4);
                int v0_0 = v3_3.getText();
                if (v0_0 != 0) {
                    v2 = v0_0.length();
                }
                v3_3.setSelection(v4_5, kotlin.ranges.RangesKt.coerceAtMost(v1, v2));
            }
        }
        return;
    }

    public static synthetic void u(com.yunke.aioutbound.view.login.LoginByPSWActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.login.LoginByPSWActivity.setListener$lambda$5(p0, p1);
        return;
    }

    private final void updateClearPasswordVisibility()
    {
        int v0_1;
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityLoginByPswBinding) this.viewBinding());
        if (v0_2 == 0) {
            v0_1 = "";
        } else {
            int v0_5 = v0_2.editPsw;
            if (v0_5 == 0) {
            } else {
                int v0_6 = v0_5.getText();
                if (v0_6 == 0) {
                } else {
                    v0_1 = v0_6.toString();
                    if (v0_1 == 0) {
                    }
                }
            }
        }
        android.widget.ImageView v1_2 = ((com.yunke.aioutbound.databinding.ActivityLoginByPswBinding) this.viewBinding());
        if (v1_2 != null) {
            android.widget.ImageView v1_3 = v1_2.ivClearPsw;
            if (v1_3 != null) {
                int v0_4;
                if (v0_1.length() <= 0) {
                    v0_4 = 8;
                } else {
                    v0_4 = 0;
                }
                v1_3.setVisibility(v0_4);
            }
        }
        return;
    }

    private final void updateLoginButtonState()
    {
        int v0_3;
        int v0_4 = ((com.yunke.aioutbound.databinding.ActivityLoginByPswBinding) this.viewBinding());
        String v1 = "";
        if (v0_4 == 0) {
            v0_3 = "";
        } else {
            int v0_8 = v0_4.editPswPhone;
            if (v0_8 == 0) {
            } else {
                int v0_9 = v0_8.getText();
                if (v0_9 == 0) {
                } else {
                    int v0_1 = v0_9.toString();
                    if (v0_1 == 0) {
                    } else {
                        v0_3 = kotlin.text.StringsKt.trim(v0_1).toString();
                        if (v0_3 == 0) {
                        }
                    }
                }
            }
        }
        String v2_1 = ((com.yunke.aioutbound.databinding.ActivityLoginByPswBinding) this.viewBinding());
        if (v2_1 != null) {
            String v2_2 = v2_1.editPsw;
            if (v2_2 != null) {
                String v2_3 = v2_2.getText();
                if (v2_3 != null) {
                    String v2_4 = v2_3.toString();
                    if (v2_4 != null) {
                        String v2_6 = kotlin.text.StringsKt.trim(v2_4).toString();
                        if (v2_6 != null) {
                            v1 = v2_6;
                        }
                    }
                }
            }
        }
        androidx.appcompat.widget.AppCompatTextView v3_2 = ((com.yunke.aioutbound.databinding.ActivityLoginByPswBinding) this.viewBinding());
        if (v3_2 != null) {
            androidx.appcompat.widget.AppCompatTextView v3_3 = v3_2.tvLogin;
            if (v3_3 != null) {
                if ((v0_3.length() <= 0) || (v1.length() <= 0)) {
                    int v0_7 = 0;
                } else {
                    v0_7 = 1;
                }
                v3_3.setEnabled(v0_7);
            }
        }
        return;
    }

    public static synthetic kotlin.Unit v(com.yunke.aioutbound.view.login.LoginByPSWActivity p0, yf2 p1)
    {
        return com.yunke.aioutbound.view.login.LoginByPSWActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic void w(com.yunke.aioutbound.view.login.LoginByPSWActivity p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.aioutbound.view.login.LoginByPSWActivity.initChooseIdentityLauncher$lambda$0(p0, p1);
        return;
    }

    public void initData()
    {
        com.yunke.aioutbound.view.login.LoginByPSWViewModel v0_1 = ((com.yunke.aioutbound.view.login.LoginByPSWViewModel) this.viewModel());
        if (v0_1 != null) {
            v0_1.loadData(this);
        }
        this.initChooseIdentityLauncher();
        this.setAgreementText();
        this.initWechatSDK();
        return;
    }

    public void onDestroy()
    {
        String v0_0 = this.wechatLoginReceiver;
        if (v0_0 != null) {
            try {
                this.unregisterReceiver(v0_0);
            } catch (String v0_2) {
                String v1 = this.getTAG();
                v1.getClass();
                ec4.n("注销微信登录广播接收器失败: ", v0_2.getMessage(), v1);
            }
        }
        this.wechatLoginReceiver = 0;
        super.onDestroy();
        return;
    }

    public void setListener()
    {
        this.updateLoginButtonState();
        androidx.appcompat.widget.AppCompatImageView v0_7 = ((com.yunke.aioutbound.databinding.ActivityLoginByPswBinding) this.viewBinding());
        if (v0_7 != null) {
            androidx.appcompat.widget.AppCompatImageView v0_17 = v0_7.tvLogin;
            if (v0_17 != null) {
                v0_17.setOnClickListener(new tf2(this, 0));
            }
        }
        androidx.appcompat.widget.AppCompatImageView v0_1 = ((com.yunke.aioutbound.databinding.ActivityLoginByPswBinding) this.viewBinding());
        if (v0_1 != null) {
            androidx.appcompat.widget.AppCompatImageView v0_2 = v0_1.codeLogin;
            if (v0_2 != null) {
                v0_2.setOnClickListener(new tf2(this, 1));
            }
        }
        androidx.appcompat.widget.AppCompatImageView v0_5 = ((com.yunke.aioutbound.databinding.ActivityLoginByPswBinding) this.viewBinding());
        if (v0_5 != null) {
            androidx.appcompat.widget.AppCompatImageView v0_6 = v0_5.tvForgetPsw;
            if (v0_6 != null) {
                v0_6.setOnClickListener(new tf2(this, 2));
            }
        }
        androidx.appcompat.widget.AppCompatImageView v0_9 = ((com.yunke.aioutbound.databinding.ActivityLoginByPswBinding) this.viewBinding());
        if (v0_9 != null) {
            androidx.appcompat.widget.AppCompatImageView v0_10 = v0_9.clAgreement;
            if (v0_10 != null) {
                v0_10.setOnClickListener(new tf2(this, 3));
            }
        }
        androidx.appcompat.widget.AppCompatImageView v0_12 = ((com.yunke.aioutbound.databinding.ActivityLoginByPswBinding) this.viewBinding());
        if (v0_12 != null) {
            androidx.appcompat.widget.AppCompatImageView v0_13 = v0_12.editPswPhone;
            if (v0_13 != null) {
                v0_13.addTextChangedListener(new wf2(this, 0));
            }
        }
        androidx.appcompat.widget.AppCompatImageView v0_15 = ((com.yunke.aioutbound.databinding.ActivityLoginByPswBinding) this.viewBinding());
        if (v0_15 != null) {
            androidx.appcompat.widget.AppCompatImageView v0_16 = v0_15.editPsw;
            if (v0_16 != null) {
                v0_16.addTextChangedListener(new wf2(this, 1));
            }
        }
        androidx.appcompat.widget.AppCompatImageView v0_19 = ((com.yunke.aioutbound.databinding.ActivityLoginByPswBinding) this.viewBinding());
        if (v0_19 != null) {
            androidx.appcompat.widget.AppCompatImageView v0_20 = v0_19.cbShowPsw;
            if (v0_20 != null) {
                v0_20.setOnCheckedChangeListener(new xj(this, 5));
            }
        }
        androidx.appcompat.widget.AppCompatImageView v0_22 = ((com.yunke.aioutbound.databinding.ActivityLoginByPswBinding) this.viewBinding());
        if (v0_22 != null) {
            androidx.appcompat.widget.AppCompatImageView v0_23 = v0_22.ivClearPsw;
            if (v0_23 != null) {
                v0_23.setOnClickListener(new tf2(this, 4));
            }
        }
        this.updateClearPasswordVisibility();
        this.registerWechatLoginReceiver();
        androidx.appcompat.widget.AppCompatImageView v0_25 = ((com.yunke.aioutbound.databinding.ActivityLoginByPswBinding) this.viewBinding());
        if (v0_25 != null) {
            androidx.appcompat.widget.AppCompatImageView v0_26 = v0_25.ivWechatLogin;
            if (v0_26 != null) {
                v0_26.setOnClickListener(new tf2(this, 5));
            }
        }
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_6 = ((com.yunke.aioutbound.view.login.LoginByPSWViewModel) this.viewModel());
        if (v0_6 != null) {
            androidx.lifecycle.MutableLiveData v0_8 = v0_6.a;
            if (v0_8 != null) {
                v0_8.observe(this, new l32(3, new uf2(this, 2)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.login.LoginByPSWViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.b;
            if (v0_2 != null) {
                v0_2.observe(this, new l32(3, new uf2(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_5 = ((com.yunke.aioutbound.view.login.LoginByPSWViewModel) this.viewModel());
        if (v0_5 != null) {
            androidx.lifecycle.MutableLiveData v0_7 = v0_5.c;
            if (v0_7 != null) {
                v0_7.observe(this, new l32(3, new uf2(this, 1)));
            }
        }
        return;
    }
}

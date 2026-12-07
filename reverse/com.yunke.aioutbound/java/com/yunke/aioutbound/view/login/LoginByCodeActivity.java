package com.yunke.aioutbound.view.login;
public final class LoginByCodeActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    public static final String ACTION_WECHAT_LOGIN_CALLBACK = "com.yunke.aioutbound.action.WECHAT_LOGIN_CALLBACK";
    public static final ff2 Companion = None;
    public static final String EXTRA_CODE = "code";
    public static final String EXTRA_PHONE = "phone";
    public static final String EXTRA_SELECTED_CONFIG = "selected_config";
    public static final String EXTRA_USER_LIST = "user_list";
    public static final String EXTRA_WECHAT_CODE = "wechat_code";
    private u7 chooseIdentityLauncher;
    private android.os.CountDownTimer countDownTimer;
    private String currentCode;
    private un0 currentCountry;
    private String currentPhone;
    private boolean isCountingDown;
    private android.content.BroadcastReceiver wechatLoginReceiver;
    private com.tencent.mm.opensdk.openapi.IWXAPI wxApi;

    static LoginByCodeActivity()
    {
        com.yunke.aioutbound.view.login.LoginByCodeActivity.Companion = new ff2();
        return;
    }

    public LoginByCodeActivity()
    {
        this.currentPhone = "";
        this.currentCode = "";
        return;
    }

    public static synthetic void A(com.yunke.aioutbound.view.login.LoginByCodeActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.login.LoginByCodeActivity.setListener$lambda$2(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit B(com.yunke.aioutbound.view.login.LoginByCodeActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.login.LoginByCodeActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic void C(com.yunke.aioutbound.view.login.LoginByCodeActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.login.LoginByCodeActivity.initCountryCodePicker$lambda$0(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit D(com.yunke.aioutbound.view.login.LoginByCodeActivity p0, com.yunke.module_api.bean.WHBAppVersionBean p1)
    {
        return com.yunke.aioutbound.view.login.LoginByCodeActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit E(com.yunke.aioutbound.view.login.LoginByCodeActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.login.LoginByCodeActivity.setLiveDataListener$lambda$4(p0, p1);
    }

    public static synthetic kotlin.Unit F(com.yunke.aioutbound.view.login.LoginByCodeActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.login.LoginByCodeActivity.setLiveDataListener$lambda$3(p0, p1);
    }

    public static final synthetic android.content.Context access$getContext(com.yunke.aioutbound.view.login.LoginByCodeActivity p0)
    {
        return p0.getContext();
    }

    public static final synthetic void access$handleWechatLoginCallback(com.yunke.aioutbound.view.login.LoginByCodeActivity p0, String p1)
    {
        p0.handleWechatLoginCallback(p1);
        return;
    }

    public static final synthetic void access$setCountingDown$p(com.yunke.aioutbound.view.login.LoginByCodeActivity p0, boolean p1)
    {
        p0.isCountingDown = p1;
        return;
    }

    public static final synthetic void access$updateLoginButtonState(com.yunke.aioutbound.view.login.LoginByCodeActivity p0)
    {
        p0.updateLoginButtonState();
        return;
    }

    public static final synthetic com.yunke.aioutbound.databinding.ActivityLoginByCodeBinding access$viewBinding(com.yunke.aioutbound.view.login.LoginByCodeActivity p0)
    {
        return ((com.yunke.aioutbound.databinding.ActivityLoginByCodeBinding) p0.viewBinding());
    }

    public static final synthetic com.yunke.aioutbound.view.login.LoginByCodeViewModel access$viewModel(com.yunke.aioutbound.view.login.LoginByCodeActivity p0)
    {
        return ((com.yunke.aioutbound.view.login.LoginByCodeViewModel) p0.viewModel());
    }

    private final void exitApp()
    {
        x6.b = "";
        x6.c = "";
        x6.d = "";
        x6.e = "";
        String v0_3 = this.getSystemService("activity");
        v0_3.getClass();
        ((android.app.ActivityManager) v0_3).killBackgroundProcesses(this.getPackageName());
        android.os.Process.killProcess(android.os.Process.myPid());
        System.exit(0);
        RuntimeException v1_4 = new RuntimeException;
        v1_4("System.exit returned normally, while it was supposed to halt JVM.");
        throw v1_4;
    }

    private final String formatPhoneForSubmit(String p7)
    {
        String v6_1 = this.currentCountry;
        if (v6_1 != null) {
            try {
                StringBuilder v0_12 = tb3.c().p(p7, v6_1.a);
            } catch (Exception) {
                StringBuilder v0_14 = s12.j("[^0-9]", p7, "");
                if (v0_14.length() != 0) {
                    p7 = v6_1.b.concat(v0_14);
                }
                return p7;
            }
            if (v0_12.b() == 0) {
                StringBuilder v1_1 = v0_12.d();
                if ((v1_1.length() > 0) || (!v0_12.e())) {
                    return v1_1;
                }
            }
            StringBuilder v1_3 = new StringBuilder(20);
            v1_3.setLength(0);
            String v3_0 = v0_12.a();
            v1_3.append(tb3.f(v0_12));
            int v4 = ec4.x(1);
            if (v4 == 0) {
                v1_3.insert(0, v3_0).insert(0, 43);
            } else {
                if (v4 == 1) {
                    v1_3.insert(0, " ").insert(0, v3_0).insert(0, 43);
                } else {
                    if (v4 == 3) {
                        v1_3.insert(0, "-").insert(0, v3_0).insert(0, 43).insert(0, "tel:");
                    } else {
                    }
                }
            }
            return v1_3.toString();
        } else {
            return p7;
        }
    }

    private final void getVerificationCode(String p13)
    {
        android.content.Context v0_3;
        android.content.Context v0_4 = ((com.yunke.aioutbound.databinding.ActivityLoginByCodeBinding) this.viewBinding());
        if (v0_4 == null) {
            v0_3 = "";
        } else {
            android.content.Context v0_6 = v0_4.editCodePhone;
            if (v0_6 == null) {
            } else {
                android.content.Context v0_7 = v0_6.getText();
                if (v0_7 == null) {
                } else {
                    android.content.Context v0_1 = v0_7.toString();
                    if (v0_1 == null) {
                    } else {
                        v0_3 = kotlin.text.StringsKt.trim(v0_1).toString();
                        if (v0_3 == null) {
                        }
                    }
                }
            }
        }
        if (!kotlin.text.StringsKt.isBlank(v0_3)) {
            com.yunke.aioutbound.view.login.LoginByCodeViewModel v2_1 = ((com.yunke.aioutbound.view.login.LoginByCodeViewModel) this.viewModel());
            if (v2_1 != null) {
                int v12_1 = this.formatPhoneForSubmit(v0_3);
                v12_1.getClass();
                p13.getClass();
                android.content.Context v0_5 = v2_1.e();
                if (com.yunke.lib_common.util.NetworkManager.INSTANCE.isNetworkAvailable(v0_5)) {
                    if (!kotlin.text.StringsKt.isBlank(v12_1)) {
                        qf2 v3_1 = new qf2(v12_1, p13, 0);
                        if2 v4_1 = new if2(v2_1, v0_5, 0);
                        q81 v5_1 = new q81(18);
                        String v7 = v0_5.getString(com.yunke.lib_common.R$string.login_sending);
                        v7.getClass();
                        com.yunke.module_base.vm.BaseViewModel.httpRequest$default(v2_1, v3_1, v4_1, v5_1, 1, v7, 0, 0, 96, 0);
                    } else {
                        v2_1.getToastLd().postValue(v0_5.getString(com.yunke.lib_common.R$string.login_input_phone_error));
                        return;
                    }
                } else {
                    v2_1.getToastLd().postValue(v0_5.getString(com.yunke.lib_common.R$string.login_network_error));
                    return;
                }
            }
        }
        return;
    }

    private final void handleWechatLoginCallback(String p11)
    {
        if ((p11 != 0) && (!kotlin.text.StringsKt.isBlank(p11))) {
            int v0_5 = ((com.yunke.aioutbound.view.login.LoginByCodeViewModel) this.viewModel());
            if (v0_5 != 0) {
                String v10_1 = v0_5.e();
                if (com.yunke.lib_common.util.NetworkManager.INSTANCE.isNetworkAvailable(v10_1)) {
                    if (!kotlin.text.StringsKt.isBlank(p11)) {
                        sf2 v1_4 = new sf2(v10_1, p11, 0);
                        jf2 v2_2 = new jf2(v0_5, 0);
                        if2 v3_1 = new if2(v0_5, v10_1, 1);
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
            int v11_7 = ((com.yunke.aioutbound.view.login.LoginByCodeViewModel) this.viewModel());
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
        u7 v0_2 = this.registerForActivityResult(new t7(2), new de(this, 14));
        v0_2.getClass();
        this.chooseIdentityLauncher = v0_2;
        return;
    }

    private static final void initChooseIdentityLauncher$lambda$0(com.yunke.aioutbound.view.login.LoginByCodeActivity p5, androidx.activity.result.ActivityResult p6)
    {
        if (p6.a == -1) {
            com.yunke.aioutbound.view.login.LoginByCodeViewModel v6_13;
            com.yunke.aioutbound.view.login.LoginByCodeViewModel v6_6 = p6.b;
            String v0_2 = 0;
            if (v6_6 == null) {
                v6_13 = 0;
            } else {
                v6_13 = v6_6.getSerializableExtra("selected_config");
            }
            if ((v6_13 instanceof com.yunke.module_api.bean.CompanyConfigBean)) {
                v0_2 = ((com.yunke.module_api.bean.CompanyConfigBean) v6_13);
            }
            if ((v0_2 == null) || ((p5.currentPhone.length() <= 0) || (p5.currentCode.length() <= 0))) {
                com.yunke.aioutbound.view.login.LoginByCodeViewModel v6_5 = p5.getTAG();
                v6_5.getClass();
                String v1_2 = p5.currentPhone;
                String v2 = p5.currentCode;
                StringBuilder v3_1 = new StringBuilder("选择企业后登录失败: selectedConfig=");
                v3_1.append(v0_2);
                v3_1.append(", phone=");
                v3_1.append(v1_2);
                v3_1.append(", code=");
                v3_1.append(v2);
                com.yunke.lib_common.util.LogUtil.e(v6_5, v3_1.toString());
                com.yunke.aioutbound.view.login.LoginByCodeViewModel v6_8 = ((com.yunke.aioutbound.view.login.LoginByCodeViewModel) p5.viewModel());
                if (v6_8 != null) {
                    com.yunke.aioutbound.view.login.LoginByCodeViewModel v6_9 = v6_8.getToastLd();
                    if (v6_9 != null) {
                        v6_9.postValue(p5.getString(com.yunke.lib_common.R$string.select_company_failed_retry));
                    }
                }
            } else {
                com.yunke.lib_http.account.AccountManage.INSTANCE.saveDomain(v0_2.getYkPhoneHost());
                qe.a.e0();
                com.yunke.aioutbound.view.login.LoginByCodeViewModel v6_14 = ((com.yunke.aioutbound.view.login.LoginByCodeViewModel) p5.viewModel());
                if (v6_14 != null) {
                    v6_14.d(p5.currentPhone, p5.currentCode, v0_2.getCompanyCode());
                    return;
                }
            }
        }
        return;
    }

    private final void initCountryCodePicker()
    {
        android.widget.LinearLayout v0_2 = ((com.yunke.aioutbound.databinding.ActivityLoginByCodeBinding) this.viewBinding());
        if (v0_2 != null) {
            cf2 v1_2 = v0_2.tvCountryDialCode;
            if (v1_2 != null) {
                String v3_6 = new java.util.ArrayList();
                StringBuilder v4_2 = com.yunke.lib_common.util.SharedManage.INSTANCE.getString("key_last_login_country_iso", "");
                String v6_1 = 0;
                if (v4_2.length() == 0) {
                    v4_2 = 0;
                }
                v3_6.add(v4_2);
                StringBuilder v4_5;
                StringBuilder v4_9;
                StringBuilder v4_4 = this.getApplicationContext().getSystemService("phone");
                if (!(v4_4 instanceof android.telephony.TelephonyManager)) {
                    v4_5 = 0;
                } else {
                    v4_5 = ((android.telephony.TelephonyManager) v4_4);
                }
                StringBuilder v4_6;
                if (v4_5 == null) {
                    v4_6 = 0;
                } else {
                    v4_6 = v4_5.getSimCountryIso();
                    if ((v4_6 == null) || (kotlin.text.StringsKt.isBlank(v4_6))) {
                    } else {
                    }
                }
                v4_9 = kotlin.Result.constructor-impl(v4_6);
                if (kotlin.Result.isFailure-impl(v4_9)) {
                    v4_9 = 0;
                }
                v3_6.add(v4_9);
                StringBuilder v4_11 = java.util.Locale.getDefault().getCountry();
                v4_11.getClass();
                if (kotlin.text.StringsKt.isBlank(v4_11)) {
                    v4_11 = 0;
                }
                v3_6.add(v4_11);
                v3_6.add("US");
                int v2_7 = q40.f.p();
                String v5_8 = v3_6.size();
                int v7 = 0;
                while (v7 < v5_8) {
                    String v8_0 = v3_6.get(v7);
                    v7++;
                    String v8_1 = ((String) v8_0);
                    if ((v8_1 != null) && (!kotlin.text.StringsKt.isBlank(v8_1))) {
                        java.util.Iterator v9_3 = ((Iterable) v2_7).iterator();
                        while (v9_3.hasNext()) {
                            un0 v10_1 = v9_3.next();
                            if (kotlin.text.StringsKt.v(((un0) v10_1).a, v8_1)) {
                            }
                            un0 v10_2 = ((un0) v10_1);
                            if (v10_2 != null) {
                                int v2_0 = v10_2.a;
                                String v3_0 = v10_2.b;
                                StringBuilder v4_1 = new StringBuilder("default country resolved: ");
                                v4_1.append(v2_0);
                                v4_1.append(" ");
                                v4_1.append(v3_0);
                                com.yunke.lib_common.util.LogUtil.i("CountryCodeManager", v4_1.toString());
                            }
                        }
                        v10_1 = 0;
                    }
                    this.currentCountry = v10_2;
                    int v2_3 = v0_2.tvCountryFlag;
                    if (v2_3 != 0) {
                        v2_3.setText(v10_2.d);
                    }
                    v1_2.setText(v10_2.b);
                    android.widget.LinearLayout v0_1 = v0_2.ccPickerTrigger;
                    if (v0_1 != null) {
                        v0_1.setOnClickListener(new cf2(this, 1));
                    }
                }
                int v2_9 = ((Iterable) v2_7).iterator();
                while (v2_9.hasNext()) {
                    String v3_5 = v2_9.next();
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((un0) v3_5).a, "US")) {
                        v6_1 = v3_5;
                        break;
                    }
                }
                String v6_2 = ((un0) v6_1);
                if (v6_2 != null) {
                    v10_2 = v6_2;
                } else {
                    v10_2 = new un0("US", "+1", "United States", q40.r("US"));
                }
            }
        }
        return;
    }

    private static final void initCountryCodePicker$lambda$0(com.yunke.aioutbound.view.login.LoginByCodeActivity p0, android.view.View p1)
    {
        p0.showCountryPicker();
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

    private final boolean isPhoneValid(String p4)
    {
        int v0_0 = this.currentCountry;
        if (v0_0 == 0) {
            int v3_3 = new kotlin.text.Regex;
            v3_3("^1[3-9]\\d{9}$");
            return v3_3.matches(p4);
        } else {
            try {
                int v0_8 = v0_0.a;
                StringBuilder v1_0 = tb3.c();
                int v3_1 = v1_0.k(v1_0.p(p4, v0_8), v0_8);
                return v3_1;
            } catch (int v0_1) {
                int v3_2 = v3_1.getTAG();
                v3_2.getClass();
                int v0_2 = v0_1.getMessage();
                StringBuilder v1_2 = new StringBuilder("libphonenumber validate failed, fallback to digit check: ");
                v1_2.append(v0_2);
                com.yunke.lib_common.util.LogUtil.w(v3_2, v1_2.toString());
                int v3_4 = new kotlin.text.Regex;
                v3_4("[^0-9]");
                int v3_6 = v3_4.replace(p4, "").length();
                int v0_7 = 0;
                if (4 <= v3_6) {
                    if (v3_6 < 16) {
                        v0_7 = 1;
                    }
                }
                return v0_7;
            }
        }
    }

    public static synthetic kotlin.Unit l(com.yunke.aioutbound.view.login.LoginByCodeActivity p0)
    {
        return com.yunke.aioutbound.view.login.LoginByCodeActivity.setLiveDataListener$lambda$2$0(p0);
    }

    private final void loginByWechat()
    {
        androidx.lifecycle.MutableLiveData v0_0 = this.wxApi;
        if (v0_0 == null) {
            androidx.lifecycle.MutableLiveData v0_9 = ((com.yunke.aioutbound.view.login.LoginByCodeViewModel) this.viewModel());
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
                v0_12.state = s12.d(System.currentTimeMillis(), "wechat_login_");
                int v1_2 = this.wxApi;
                if (v1_2 == 0) {
                    v0_1 = 0;
                } else {
                    v0_1 = Boolean.valueOf(v1_2.sendReq(v0_12));
                }
                if (kotlin.jvm.internal.Intrinsics.areEqual(v0_1, Boolean.FALSE)) {
                    androidx.lifecycle.MutableLiveData v0_5 = ((com.yunke.aioutbound.view.login.LoginByCodeViewModel) this.viewModel());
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

    private final void loginLayout(boolean p3)
    {
        if (p3 == null) {
            androidx.constraintlayout.widget.ConstraintLayout v3_5 = ((com.yunke.aioutbound.databinding.ActivityLoginByCodeBinding) this.viewBinding());
            if (v3_5 != null) {
                androidx.constraintlayout.widget.ConstraintLayout v3_6 = v3_5.phoneLayout;
                if (v3_6 != null) {
                    v3_6.setVisibility(0);
                }
            }
            androidx.constraintlayout.widget.ConstraintLayout v2_2 = ((com.yunke.aioutbound.databinding.ActivityLoginByCodeBinding) this.viewBinding());
            if (v2_2 != null) {
                androidx.constraintlayout.widget.ConstraintLayout v2_3 = v2_2.workLayout;
                if (v2_3 != null) {
                    v2_3.setVisibility(8);
                }
            }
        } else {
            androidx.constraintlayout.widget.ConstraintLayout v3_2 = ((com.yunke.aioutbound.databinding.ActivityLoginByCodeBinding) this.viewBinding());
            if (v3_2 != null) {
                androidx.constraintlayout.widget.ConstraintLayout v3_3 = v3_2.phoneLayout;
                if (v3_3 != null) {
                    v3_3.setVisibility(8);
                }
            }
            androidx.constraintlayout.widget.ConstraintLayout v2_5 = ((com.yunke.aioutbound.databinding.ActivityLoginByCodeBinding) this.viewBinding());
            if (v2_5 != null) {
                androidx.constraintlayout.widget.ConstraintLayout v2_6 = v2_5.workLayout;
                if (v2_6 != null) {
                    v2_6.setVisibility(0);
                    return;
                }
            }
        }
        return;
    }

    public static synthetic void m(com.yunke.aioutbound.view.login.LoginByCodeActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.login.LoginByCodeActivity.setListener$lambda$6(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit n(com.yunke.aioutbound.view.login.LoginByCodeActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.login.LoginByCodeActivity.setLiveDataListener$lambda$7(p0, p1);
    }

    public static synthetic void o(com.yunke.aioutbound.view.login.LoginByCodeActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.login.LoginByCodeActivity.setListener$lambda$4(p0, p1);
        return;
    }

    private final void onFinish()
    {
        this.finish();
        this.exitFromRight();
        return;
    }

    public static synthetic void p(com.yunke.aioutbound.view.login.LoginByCodeActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.login.LoginByCodeActivity.setListener$lambda$0(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.login.LoginByCodeActivity p0, String p1, String p2)
    {
        return com.yunke.aioutbound.view.login.LoginByCodeActivity.setListener$lambda$1$0(p0, p1, p2);
    }

    public static synthetic void r(com.yunke.aioutbound.view.login.LoginByCodeActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.login.LoginByCodeActivity.setListener$lambda$3(p0, p1);
        return;
    }

    private final void registerWechatLoginReceiver()
    {
        this.wechatLoginReceiver = new gf(this, 7);
        af2.c0(this, this.wechatLoginReceiver, new android.content.IntentFilter("com.yunke.aioutbound.action.WECHAT_LOGIN_CALLBACK"), 4);
        return;
    }

    public static synthetic kotlin.Unit s(com.yunke.aioutbound.view.login.LoginByCodeActivity p0, kf2 p1)
    {
        return com.yunke.aioutbound.view.login.LoginByCodeActivity.setLiveDataListener$lambda$6(p0, p1);
    }

    private final void setAgreementText()
    {
        androidx.appcompat.widget.AppCompatTextView v1_2 = ((com.yunke.aioutbound.databinding.ActivityLoginByCodeBinding) this.viewBinding());
        if (v1_2 != null) {
            androidx.appcompat.widget.AppCompatTextView v1_3 = v1_2.tvText;
            if (v1_3 != null) {
                x8.a(v1_3, 0, 0, 0, 0);
            }
        }
        return;
    }

    private static final void setListener$lambda$0(com.yunke.aioutbound.view.login.LoginByCodeActivity p11, android.view.View p12)
    {
        int v12_3;
        int v12_4 = ((com.yunke.aioutbound.databinding.ActivityLoginByCodeBinding) p11.viewBinding());
        if (v12_4 == 0) {
            v12_3 = "";
        } else {
            int v12_6 = v12_4.editCodePhone;
            if (v12_6 == 0) {
            } else {
                int v12_10 = v12_6.getText();
                if (v12_10 == 0) {
                } else {
                    int v12_1 = v12_10.toString();
                    if (v12_1 == 0) {
                    } else {
                        v12_3 = kotlin.text.StringsKt.trim(v12_1).toString();
                        if (v12_3 == 0) {
                        }
                    }
                }
            }
        }
        if (!kotlin.text.StringsKt.isBlank(v12_3)) {
            if (p11.isPhoneValid(v12_3)) {
                com.yunke.aioutbound.view.login.LoginByCodeViewModel v1_1 = ((com.yunke.aioutbound.view.login.LoginByCodeViewModel) p11.viewModel());
                if (v1_1 != null) {
                    int v11_1 = p11.formatPhoneForSubmit(v12_3);
                    v11_1.getClass();
                    int v12_5 = v1_1.e();
                    if (com.yunke.lib_common.util.NetworkManager.INSTANCE.isNetworkAvailable(v12_5)) {
                        if (!kotlin.text.StringsKt.isBlank(v11_1)) {
                            com.yunke.module_base.vm.BaseViewModel.httpRequest$default(v1_1, new of2(v11_1, 0), new jf2(v1_1, 1), new jf2(v1_1, 2), 1, 0, 0, 0, 112, 0);
                        } else {
                            v1_1.getToastLd().postValue(v12_5.getString(com.yunke.lib_common.R$string.login_input_phone_error));
                            return;
                        }
                    } else {
                        v1_1.getToastLd().postValue(v12_5.getString(com.yunke.lib_common.R$string.login_network_error));
                        return;
                    }
                }
            } else {
                int v12_12 = ((com.yunke.aioutbound.view.login.LoginByCodeViewModel) p11.viewModel());
                if (v12_12 != 0) {
                    int v12_13 = v12_12.getToastLd();
                    if (v12_13 != 0) {
                        v12_13.postValue(p11.getContext().getString(com.yunke.lib_common.R$string.login_phone_format_error));
                        return;
                    }
                }
            }
        } else {
            int v12_15 = ((com.yunke.aioutbound.view.login.LoginByCodeViewModel) p11.viewModel());
            if (v12_15 != 0) {
                int v12_16 = v12_15.getToastLd();
                if (v12_16 != 0) {
                    v12_16.postValue(p11.getContext().getString(com.yunke.lib_common.R$string.login_input_phone_error));
                    return;
                }
            }
        }
        return;
    }

    private static final void setListener$lambda$1(com.yunke.aioutbound.view.login.LoginByCodeActivity p4, android.view.View p5)
    {
        androidx.lifecycle.MutableLiveData v5_6;
        androidx.lifecycle.MutableLiveData v5_7 = ((com.yunke.aioutbound.databinding.ActivityLoginByCodeBinding) p4.viewBinding());
        int v0_1 = "";
        if (v5_7 == null) {
            v5_6 = "";
        } else {
            androidx.lifecycle.MutableLiveData v5_8 = v5_7.editCodePhone;
            if (v5_8 == null) {
            } else {
                androidx.lifecycle.MutableLiveData v5_13 = v5_8.getText();
                if (v5_13 == null) {
                } else {
                    androidx.lifecycle.MutableLiveData v5_4 = v5_13.toString();
                    if (v5_4 == null) {
                    } else {
                        v5_6 = kotlin.text.StringsKt.trim(v5_4).toString();
                        if (v5_6 == null) {
                        }
                    }
                }
            }
        }
        b70 v1_1 = ((com.yunke.aioutbound.databinding.ActivityLoginByCodeBinding) p4.viewBinding());
        if (v1_1 != null) {
            b70 v1_2 = v1_1.editCode;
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
        b70 v1_8 = ((com.yunke.aioutbound.databinding.ActivityLoginByCodeBinding) p4.viewBinding());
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
                    androidx.lifecycle.MutableLiveData v5_9 = p4.formatPhoneForSubmit(v5_6);
                    if (v2_0 != 0) {
                        p4.currentPhone = v5_9;
                        p4.currentCode = v0_1;
                        String v4_4 = ((com.yunke.aioutbound.view.login.LoginByCodeViewModel) p4.viewModel());
                        if (v4_4 != null) {
                            v4_4.b(v5_9, v0_1);
                        }
                    } else {
                        x8.b(p4, new b70(p4, v5_9, v0_1, 2));
                        return;
                    }
                } else {
                    androidx.lifecycle.MutableLiveData v5_11 = ((com.yunke.aioutbound.view.login.LoginByCodeViewModel) p4.viewModel());
                    if (v5_11 != null) {
                        androidx.lifecycle.MutableLiveData v5_12 = v5_11.getToastLd();
                        if (v5_12 != null) {
                            v5_12.postValue(p4.getContext().getString(com.yunke.lib_common.R$string.login_input_code_error));
                            return;
                        }
                    }
                }
            } else {
                androidx.lifecycle.MutableLiveData v5_15 = ((com.yunke.aioutbound.view.login.LoginByCodeViewModel) p4.viewModel());
                if (v5_15 != null) {
                    androidx.lifecycle.MutableLiveData v5_16 = v5_15.getToastLd();
                    if (v5_16 != null) {
                        v5_16.postValue(p4.getContext().getString(com.yunke.lib_common.R$string.login_phone_format_error));
                        return;
                    }
                }
            }
        } else {
            androidx.lifecycle.MutableLiveData v5_2 = ((com.yunke.aioutbound.view.login.LoginByCodeViewModel) p4.viewModel());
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

    private static final kotlin.Unit setListener$lambda$1$0(com.yunke.aioutbound.view.login.LoginByCodeActivity p2, String p3, String p4)
    {
        android.widget.CheckBox v0_1 = ((com.yunke.aioutbound.databinding.ActivityLoginByCodeBinding) p2.viewBinding());
        if (v0_1 != null) {
            android.widget.CheckBox v0_2 = v0_1.checkbox;
            if (v0_2 != null) {
                v0_2.setChecked(1);
            }
        }
        p2.currentPhone = p3;
        p2.currentCode = p4;
        kotlin.Unit v2_2 = ((com.yunke.aioutbound.view.login.LoginByCodeViewModel) p2.viewModel());
        if (v2_2 != null) {
            v2_2.b(p3, p4);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final void setListener$lambda$2(com.yunke.aioutbound.view.login.LoginByCodeActivity p2, android.view.View p3)
    {
        ee.z(p2.getContext(), "/App/LoginByPSWActivity", 0, p2.getContext());
        p2.onFinish();
        return;
    }

    private static final void setListener$lambda$3(com.yunke.aioutbound.view.login.LoginByCodeActivity p0, android.view.View p1)
    {
        p0.loginLayout(1);
        return;
    }

    private static final void setListener$lambda$4(com.yunke.aioutbound.view.login.LoginByCodeActivity p0, android.view.View p1)
    {
        p0.loginLayout(0);
        return;
    }

    private static final void setListener$lambda$5(com.yunke.aioutbound.view.login.LoginByCodeActivity p2, android.view.View p3)
    {
        int v2_4 = ((com.yunke.aioutbound.view.login.LoginByCodeViewModel) p2.viewModel());
        if (v2_4 != 0) {
            Boolean v3_3 = com.yunke.lib_http.account.AccountManage.INSTANCE;
            v3_3.logout();
            v3_3.setBluetoothMode(com.yunke.lib_http.account.AccountManage$DeviceModeEnum.PHONE_BRIDGE);
            if (v3_3.getYkAccount() == null) {
                int v2_3;
                v3_3.setBluetoothMode(com.yunke.lib_http.account.AccountManage$DeviceModeEnum.BLUETOOTH);
                Boolean v3_0 = v2_4.getToastLd();
                int v2_2 = v2_4.getContext();
                if (v2_2 == 0) {
                    v2_3 = 0;
                } else {
                    v2_3 = v2_2.getString(com.yunke.lib_common.R$string.login_failed);
                }
                v3_0.postValue(v2_3);
            } else {
                a75.e = 0;
                Boolean v3_2 = v2_4.getContext();
                if (v3_2 != null) {
                    int v0_2 = v2_4.getTAG();
                    v0_2.getClass();
                    com.yunke.lib_common.util.LogUtil.i(v0_2, "工作台登录成功，通知 CallingService 重新初始化通话监听");
                    int v0_4 = new android.content.Intent(v3_2, com.yunke.lib_call.service.CallingService);
                    v0_4.setAction("action_reinit_call_monitor");
                    v3_2.startService(v0_4);
                }
                v2_4.c.postValue(Boolean.TRUE);
                return;
            }
        }
        return;
    }

    private static final void setListener$lambda$6(com.yunke.aioutbound.view.login.LoginByCodeActivity p1, android.view.View p2)
    {
        int v2_2;
        int v2_1 = ((com.yunke.aioutbound.databinding.ActivityLoginByCodeBinding) p1.viewBinding());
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

    private static final void setListener$lambda$7(com.yunke.aioutbound.view.login.LoginByCodeActivity p0, android.view.View p1)
    {
        p0.loginByWechat();
        return;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.login.LoginByCodeActivity p2, com.yunke.module_api.bean.WHBAppVersionBean p3)
    {
        if (p3 != null) {
            com.yunke.aioutbound.view.window.VersionDialog v0_1 = new com.yunke.aioutbound.view.window.VersionDialog(p2);
            v0_1.d();
            v0_1.e(p3);
            v0_1.d = new cs2(p2, 20);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.login.LoginByCodeActivity p1, String p2)
    {
        p2.getClass();
        if (p2.length() > 0) {
            qw4.d(p1, p2);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2(com.yunke.aioutbound.view.login.LoginByCodeActivity p2, Integer p3)
    {
        if (p3 != 0) {
            kw4.c(p2, p3.intValue(), new ef2(p2, 0));
        } else {
            kw4.b();
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2$0(com.yunke.aioutbound.view.login.LoginByCodeActivity p3)
    {
        androidx.lifecycle.MutableLiveData v3_4 = ((com.yunke.aioutbound.view.login.LoginByCodeViewModel) p3.viewModel());
        if (v3_4 != null) {
            kotlinx.coroutines.Job v0 = v3_4.i;
            if (v0 != null) {
                kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0, 0, 1, 0);
            }
            v3_4.i = 0;
            v3_4.h.postValue(0);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$3(com.yunke.aioutbound.view.login.LoginByCodeActivity p2, String p3)
    {
        if ((p3 != null) && (p3.length() != 0)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p3, "Register")) {
                p2.getVerificationCode(p3);
            } else {
                String v3_7;
                String v3_2 = ((com.yunke.aioutbound.databinding.ActivityLoginByCodeBinding) p2.viewBinding());
                if (v3_2 == null) {
                    v3_7 = "";
                } else {
                    String v3_3 = v3_2.editCodePhone;
                    if (v3_3 == null) {
                    } else {
                        String v3_4 = v3_3.getText();
                        if (v3_4 == null) {
                        } else {
                            String v3_5 = v3_4.toString();
                            if (v3_5 == null) {
                            } else {
                                v3_7 = kotlin.text.StringsKt.trim(v3_5).toString();
                                if (v3_7 == null) {
                                }
                            }
                        }
                    }
                }
                if (v3_7.length() > 0) {
                    android.content.Intent v0_3 = new android.content.Intent(p2, com.yunke.aioutbound.view.login.roles.SelectRolesActivity);
                    v0_3.putExtra("phone", p2.formatPhoneForSubmit(v3_7));
                    p2.startActivity(v0_3);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$4(com.yunke.aioutbound.view.login.LoginByCodeActivity p0, Boolean p1)
    {
        if (p1.booleanValue()) {
            androidx.appcompat.widget.AppCompatEditText v0_4 = ((com.yunke.aioutbound.databinding.ActivityLoginByCodeBinding) p0.startCountDown().viewBinding());
            if (v0_4 != null) {
                androidx.appcompat.widget.AppCompatEditText v0_5 = v0_4.editCode;
                if (v0_5 != null) {
                    v0_5.requestFocus();
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$5(com.yunke.aioutbound.view.login.LoginByCodeActivity p2, Boolean p3)
    {
        if (p3.booleanValue()) {
            android.content.Context v3_2 = p2.getTAG();
            v3_2.getClass();
            com.yunke.lib_common.util.LogUtil.i(v3_2, "登录成功，跳转到主页");
            android.content.Context v3_3 = p2.getContext();
            v3_3.getClass();
            com.alibaba.android.arouter.launcher.ARouter.getInstance().build("/App/MainActivity").with(0).navigation(v3_3);
            p2.onFinish();
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$6(com.yunke.aioutbound.view.login.LoginByCodeActivity p3, kf2 p4)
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

    private static final kotlin.Unit setLiveDataListener$lambda$7(com.yunke.aioutbound.view.login.LoginByCodeActivity p6, java.util.List p7)
    {
        if ((((java.util.Collection) p7) != null) && (!((java.util.Collection) p7).isEmpty())) {
            if (p7.size() != 1) {
                int v0_3 = new android.content.Intent(p6, com.yunke.aioutbound.view.login.chooseidentity.ChooseIdentityActivity);
                v0_3.putExtra("user_list", new java.util.ArrayList(((java.util.Collection) p7)));
                v0_3.putExtra("phone", p6.currentPhone);
                v0_3.putExtra("code", p6.currentCode);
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
                if ((kotlin.text.StringsKt.isBlank(v0_8)) || ((p6.currentPhone.length() <= 0) || (p6.currentCode.length() <= 0))) {
                    String v7_7 = p6.getTAG();
                    v7_7.getClass();
                    String v2 = p6.currentCode;
                    int v0_9 = qq0.m("用户信息不完整: userId=", v0_8, ", phone=", p6.currentPhone, ", code=");
                    v0_9.append(v2);
                    com.yunke.lib_common.util.LogUtil.e(v7_7, v0_9.toString());
                    String v7_9 = ((com.yunke.aioutbound.view.login.LoginByCodeViewModel) p6.viewModel());
                    if (v7_9 != null) {
                        String v7_10 = v7_9.getToastLd();
                        if (v7_10 != null) {
                            v7_10.postValue(p6.getString(com.yunke.lib_common.R$string.user_info_incomplete_retry));
                        }
                    }
                } else {
                    int v0_14 = ((com.yunke.aioutbound.view.login.LoginByCodeViewModel) p6.viewModel());
                    if (v0_14 != 0) {
                        v0_14.d(p6.currentPhone, p6.currentCode, v7_6.getCompanyCode());
                    }
                }
            }
            return kotlin.Unit.INSTANCE;
        } else {
            String v7_13 = ((com.yunke.aioutbound.view.login.LoginByCodeViewModel) p6.viewModel());
            if (v7_13 != null) {
                String v7_14 = v7_13.getToastLd();
                if (v7_14 != null) {
                    v7_14.postValue(p6.getString(com.yunke.lib_common.R$string.no_related_user_info_found));
                }
            }
            return kotlin.Unit.INSTANCE;
        }
    }

    private final void showCountryPicker()
    {
        int v0_1;
        int v0_0 = this.currentCountry;
        if (v0_0 == 0) {
            v0_1 = 0;
        } else {
            v0_1 = v0_0.a;
        }
        new com.yunke.aioutbound.view.login.country.CountryCodePickerDialog(this, v0_1, new df2(this, 8)).show();
        return;
    }

    private static final kotlin.Unit showCountryPicker$lambda$0(com.yunke.aioutbound.view.login.LoginByCodeActivity p3, un0 p4)
    {
        p4.getClass();
        p3.currentCountry = p4;
        com.yunke.lib_common.util.SharedManage.INSTANCE.putString("key_last_login_country_iso", p4.a);
        androidx.appcompat.widget.AppCompatTextView v0_6 = ((com.yunke.aioutbound.databinding.ActivityLoginByCodeBinding) p3.viewBinding());
        if (v0_6 != null) {
            androidx.appcompat.widget.AppCompatTextView v0_0 = v0_6.tvCountryFlag;
            if (v0_0 != null) {
                v0_0.setText(p4.d);
            }
        }
        androidx.appcompat.widget.AppCompatTextView v0_2 = ((com.yunke.aioutbound.databinding.ActivityLoginByCodeBinding) p3.viewBinding());
        if (v0_2 != null) {
            androidx.appcompat.widget.AppCompatTextView v0_3 = v0_2.tvCountryDialCode;
            if (v0_3 != null) {
                v0_3.setText(p4.b);
            }
        }
        p3.updateLoginButtonState();
        return kotlin.Unit.INSTANCE;
    }

    private final void startCountDown()
    {
        if (!this.isCountingDown) {
            this.isCountingDown = 1;
            hf2 v0_5 = ((com.yunke.aioutbound.databinding.ActivityLoginByCodeBinding) this.viewBinding());
            if (v0_5 != null) {
                hf2 v0_6 = v0_5.tvGetCode;
                if (v0_6 != null) {
                    v0_6.setEnabled(0);
                }
            }
            hf2 v0_2 = new hf2(this);
            this.countDownTimer = v0_2;
            v0_2.start();
            return;
        } else {
            return;
        }
    }

    public static synthetic void t(com.yunke.aioutbound.view.login.LoginByCodeActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.login.LoginByCodeActivity.setListener$lambda$1(p0, p1);
        return;
    }

    public static synthetic void u(com.yunke.aioutbound.view.login.LoginByCodeActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.login.LoginByCodeActivity.setListener$lambda$7(p0, p1);
        return;
    }

    private final void updateLoginButtonState()
    {
        int v0_3;
        int v0_4 = ((com.yunke.aioutbound.databinding.ActivityLoginByCodeBinding) this.viewBinding());
        String v1 = "";
        if (v0_4 == 0) {
            v0_3 = "";
        } else {
            int v0_8 = v0_4.editCodePhone;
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
        String v2_1 = ((com.yunke.aioutbound.databinding.ActivityLoginByCodeBinding) this.viewBinding());
        if (v2_1 != null) {
            String v2_2 = v2_1.editCode;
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
        androidx.appcompat.widget.AppCompatTextView v3_2 = ((com.yunke.aioutbound.databinding.ActivityLoginByCodeBinding) this.viewBinding());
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

    public static synthetic void v(com.yunke.aioutbound.view.login.LoginByCodeActivity p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.aioutbound.view.login.LoginByCodeActivity.initChooseIdentityLauncher$lambda$0(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit w(com.yunke.aioutbound.view.login.LoginByCodeActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.login.LoginByCodeActivity.setLiveDataListener$lambda$5(p0, p1);
    }

    private final void workModel()
    {
        String v0_2 = com.yunke.lib_common.util.AppUtil.INSTANCE.isAppInstalled(this, "com.yunke.enterprisep");
        int v1_2 = this.getTAG();
        v1_2.getClass();
        androidx.appcompat.widget.AppCompatTextView v2_8 = new StringBuilder("是否安装了工作台 isInstall=");
        v2_8.append(v0_2);
        v2_8.append(" ");
        com.yunke.lib_common.util.LogUtil.w(v1_2, v2_8.toString());
        if (v0_2 != null) {
            String v0_1 = x6.f();
            androidx.appcompat.widget.AppCompatTextView v2_1 = this.getTAG();
            v2_1.getClass();
            StringBuilder v4_1 = new StringBuilder("是否安装了工作台 phone=");
            v4_1.append(v0_1);
            v4_1.append(" ");
            com.yunke.lib_common.util.LogUtil.w(v2_1, v4_1.toString());
            v0_1.getClass();
            if (v0_1.length() > 0) {
                this.loginLayout(1);
                androidx.appcompat.widget.AppCompatTextView v2_5 = ((com.yunke.aioutbound.databinding.ActivityLoginByCodeBinding) this.viewBinding());
                if (v2_5 != null) {
                    androidx.appcompat.widget.AppCompatTextView v2_6 = v2_5.tvWorkAccount;
                    if (v2_6 != null) {
                        v2_6.setVisibility(0);
                    }
                }
                android.widget.TextView v6_2 = ((com.yunke.aioutbound.databinding.ActivityLoginByCodeBinding) this.viewBinding());
                if (v6_2 != null) {
                    android.widget.TextView v6_3 = v6_2.tvPhone;
                    if (v6_3 != null) {
                        v6_3.setText(v0_1);
                    }
                }
                return;
            }
        }
        this.loginLayout(0);
        return;
    }

    public static synthetic kotlin.Unit x(com.yunke.aioutbound.view.login.LoginByCodeActivity p0, un0 p1)
    {
        return com.yunke.aioutbound.view.login.LoginByCodeActivity.showCountryPicker$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit y(com.yunke.aioutbound.view.login.LoginByCodeActivity p0, Integer p1)
    {
        return com.yunke.aioutbound.view.login.LoginByCodeActivity.setLiveDataListener$lambda$2(p0, p1);
    }

    public static synthetic void z(com.yunke.aioutbound.view.login.LoginByCodeActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.login.LoginByCodeActivity.setListener$lambda$5(p0, p1);
        return;
    }

    public void initData()
    {
        com.yunke.aioutbound.view.login.LoginByCodeViewModel v0_3 = ((com.yunke.aioutbound.databinding.ActivityLoginByCodeBinding) this.viewBinding());
        if (v0_3 != null) {
            com.yunke.aioutbound.view.login.LoginByCodeViewModel v0_4 = v0_3.tvCodeLogin;
            if (v0_4 != null) {
                int v1_0;
                if (!com.yunke.lib_http.account.AccountManage.INSTANCE.isPublicDomain()) {
                    v1_0 = 8;
                } else {
                    v1_0 = 0;
                }
                v0_4.setVisibility(v1_0);
            }
        }
        com.yunke.aioutbound.view.login.LoginByCodeViewModel v0_2 = ((com.yunke.aioutbound.view.login.LoginByCodeViewModel) this.viewModel());
        if (v0_2 != null) {
            v0_2.loadData(this);
        }
        this.initChooseIdentityLauncher();
        this.setAgreementText();
        this.workModel();
        this.initWechatSDK();
        this.initCountryCodePicker();
        return;
    }

    public void onActivityResult(int p2, int p3, android.content.Intent p4)
    {
        super.onActivityResult(p2, p3, p4);
        if (p2 == 41217) {
            androidx.lifecycle.MutableLiveData v2_3 = ((com.yunke.aioutbound.view.login.LoginByCodeViewModel) this.viewModel());
            if (v2_3 != null) {
                int v3_3 = v2_3.j;
                if (v3_3 != 0) {
                    if (!this.getPackageManager().canRequestPackageInstalls()) {
                        v2_3.j = 0;
                        v2_3.getToastLd().postValue(this.getString(com.yunke.lib_common.R$string.install_permission_denied));
                    } else {
                        v2_3.j = 0;
                        v2_3.c(this, v3_3);
                        return;
                    }
                }
            }
        }
        return;
    }

    public void onBackPressed()
    {
        super.onBackPressed();
        this.exitApp();
        return;
    }

    public void onDestroy()
    {
        int v0_0 = this.countDownTimer;
        if (v0_0 != 0) {
            v0_0.cancel();
        }
        this.countDownTimer = 0;
        String v1_1 = this.wechatLoginReceiver;
        if (v1_1 != null) {
            try {
                this.unregisterReceiver(v1_1);
            } catch (String v1_2) {
                String v2 = this.getTAG();
                v2.getClass();
                ec4.n("注销微信登录广播接收器失败: ", v1_2.getMessage(), v2);
            }
        }
        this.wechatLoginReceiver = 0;
        super.onDestroy();
        return;
    }

    public void onResume()
    {
        super.onResume();
        com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_logout").postLiveData(Boolean.TRUE);
        return;
    }

    public void setListener()
    {
        this.updateLoginButtonState();
        androidx.appcompat.widget.AppCompatImageView v0_7 = ((com.yunke.aioutbound.databinding.ActivityLoginByCodeBinding) this.viewBinding());
        if (v0_7 != null) {
            androidx.appcompat.widget.AppCompatImageView v0_14 = v0_7.tvGetCode;
            if (v0_14 != null) {
                v0_14.setOnClickListener(new cf2(this, 2));
            }
        }
        androidx.appcompat.widget.AppCompatImageView v0_1 = ((com.yunke.aioutbound.databinding.ActivityLoginByCodeBinding) this.viewBinding());
        if (v0_1 != null) {
            androidx.appcompat.widget.AppCompatImageView v0_2 = v0_1.tvLogin;
            if (v0_2 != null) {
                v0_2.setOnClickListener(new cf2(this, 3));
            }
        }
        androidx.appcompat.widget.AppCompatImageView v0_5 = ((com.yunke.aioutbound.databinding.ActivityLoginByCodeBinding) this.viewBinding());
        if (v0_5 != null) {
            androidx.appcompat.widget.AppCompatImageView v0_6 = v0_5.passLogin;
            if (v0_6 != null) {
                v0_6.setOnClickListener(new cf2(this, 4));
            }
        }
        androidx.appcompat.widget.AppCompatImageView v0_9 = ((com.yunke.aioutbound.databinding.ActivityLoginByCodeBinding) this.viewBinding());
        if (v0_9 != null) {
            androidx.appcompat.widget.AppCompatImageView v0_10 = v0_9.tvWorkAccount;
            if (v0_10 != null) {
                v0_10.setOnClickListener(new cf2(this, 5));
            }
        }
        androidx.appcompat.widget.AppCompatImageView v0_12 = ((com.yunke.aioutbound.databinding.ActivityLoginByCodeBinding) this.viewBinding());
        if (v0_12 != null) {
            androidx.appcompat.widget.AppCompatImageView v0_13 = v0_12.tvCodeLogin;
            if (v0_13 != null) {
                v0_13.setOnClickListener(new cf2(this, 6));
            }
        }
        androidx.appcompat.widget.AppCompatImageView v0_16 = ((com.yunke.aioutbound.databinding.ActivityLoginByCodeBinding) this.viewBinding());
        if (v0_16 != null) {
            androidx.appcompat.widget.AppCompatImageView v0_17 = v0_16.tvWorkLogin;
            if (v0_17 != null) {
                v0_17.setOnClickListener(new cf2(this, 7));
            }
        }
        androidx.appcompat.widget.AppCompatImageView v0_19 = ((com.yunke.aioutbound.databinding.ActivityLoginByCodeBinding) this.viewBinding());
        if (v0_19 != null) {
            androidx.appcompat.widget.AppCompatImageView v0_20 = v0_19.clAgreement;
            if (v0_20 != null) {
                v0_20.setOnClickListener(new cf2(this, 8));
            }
        }
        androidx.appcompat.widget.AppCompatImageView v0_22 = ((com.yunke.aioutbound.databinding.ActivityLoginByCodeBinding) this.viewBinding());
        if (v0_22 != null) {
            androidx.appcompat.widget.AppCompatImageView v0_23 = v0_22.editCodePhone;
            if (v0_23 != null) {
                v0_23.addTextChangedListener(new gf2(this, 0));
            }
        }
        androidx.appcompat.widget.AppCompatImageView v0_25 = ((com.yunke.aioutbound.databinding.ActivityLoginByCodeBinding) this.viewBinding());
        if (v0_25 != null) {
            androidx.appcompat.widget.AppCompatImageView v0_26 = v0_25.editCode;
            if (v0_26 != null) {
                v0_26.addTextChangedListener(new gf2(this, 1));
            }
        }
        androidx.appcompat.widget.AppCompatImageView v0_28 = ((com.yunke.aioutbound.databinding.ActivityLoginByCodeBinding) this.viewBinding());
        if (v0_28 != null) {
            androidx.appcompat.widget.AppCompatImageView v0_29 = v0_28.ivWechatLogin;
            if (v0_29 != null) {
                v0_29.setOnClickListener(new cf2(this, 0));
            }
        }
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_6 = ((com.yunke.aioutbound.view.login.LoginByCodeViewModel) this.viewModel());
        if (v0_6 != null) {
            androidx.lifecycle.MutableLiveData v0_14 = v0_6.f;
            if (v0_14 != null) {
                v0_14.observe(this, new l32(2, new df2(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.login.LoginByCodeViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.g;
            if (v0_2 != null) {
                v0_2.observe(this, new l32(2, new df2(this, 1)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_5 = ((com.yunke.aioutbound.view.login.LoginByCodeViewModel) this.viewModel());
        if (v0_5 != null) {
            androidx.lifecycle.MutableLiveData v0_7 = v0_5.h;
            if (v0_7 != null) {
                v0_7.observe(this, new l32(2, new df2(this, 2)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_9 = ((com.yunke.aioutbound.view.login.LoginByCodeViewModel) this.viewModel());
        if (v0_9 != null) {
            androidx.lifecycle.MutableLiveData v0_10 = v0_9.a;
            if (v0_10 != null) {
                v0_10.observe(this, new l32(2, new df2(this, 3)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_12 = ((com.yunke.aioutbound.view.login.LoginByCodeViewModel) this.viewModel());
        if (v0_12 != null) {
            androidx.lifecycle.MutableLiveData v0_13 = v0_12.b;
            if (v0_13 != null) {
                v0_13.observe(this, new l32(2, new df2(this, 4)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_16 = ((com.yunke.aioutbound.view.login.LoginByCodeViewModel) this.viewModel());
        if (v0_16 != null) {
            androidx.lifecycle.MutableLiveData v0_17 = v0_16.c;
            if (v0_17 != null) {
                v0_17.observe(this, new l32(2, new df2(this, 5)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_19 = ((com.yunke.aioutbound.view.login.LoginByCodeViewModel) this.viewModel());
        if (v0_19 != null) {
            androidx.lifecycle.MutableLiveData v0_20 = v0_19.d;
            if (v0_20 != null) {
                v0_20.observe(this, new l32(2, new df2(this, 6)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_22 = ((com.yunke.aioutbound.view.login.LoginByCodeViewModel) this.viewModel());
        if (v0_22 != null) {
            androidx.lifecycle.MutableLiveData v0_23 = v0_22.e;
            if (v0_23 != null) {
                v0_23.observe(this, new l32(2, new df2(this, 7)));
            }
        }
        return;
    }
}

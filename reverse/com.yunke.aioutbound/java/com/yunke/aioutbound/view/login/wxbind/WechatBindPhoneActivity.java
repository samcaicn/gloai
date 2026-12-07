package com.yunke.aioutbound.view.login.wxbind;
public final class WechatBindPhoneActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    public static final g05 Companion = None;
    public static final String EXTRA_OPEN_ID = "openId";
    public static final String EXTRA_OPEN_TOKEN = "openToken";
    private static final String TAG = "WechatBindPhoneActivity";
    private android.os.CountDownTimer countDownTimer;
    private boolean isCountingDown;
    private String openId;
    private String openToken;

    static WechatBindPhoneActivity()
    {
        com.yunke.aioutbound.view.login.wxbind.WechatBindPhoneActivity.Companion = new g05();
        return;
    }

    public WechatBindPhoneActivity()
    {
        this.openId = "";
        this.openToken = "";
        return;
    }

    public static final synthetic android.content.Context access$getContext(com.yunke.aioutbound.view.login.wxbind.WechatBindPhoneActivity p0)
    {
        return p0.getContext();
    }

    public static final synthetic void access$setCountingDown$p(com.yunke.aioutbound.view.login.wxbind.WechatBindPhoneActivity p0, boolean p1)
    {
        p0.isCountingDown = p1;
        return;
    }

    public static final synthetic void access$updateConfirmButtonState(com.yunke.aioutbound.view.login.wxbind.WechatBindPhoneActivity p0)
    {
        p0.updateConfirmButtonState();
        return;
    }

    public static final synthetic com.yunke.aioutbound.databinding.ActivityBindWechatBinding access$viewBinding(com.yunke.aioutbound.view.login.wxbind.WechatBindPhoneActivity p0)
    {
        return ((com.yunke.aioutbound.databinding.ActivityBindWechatBinding) p0.viewBinding());
    }

    private final boolean isPhoneValid(String p2)
    {
        boolean v1_0 = new kotlin.text.Regex;
        v1_0("^1[3-9]\\d{9}$");
        return v1_0.matches(p2);
    }

    public static synthetic kotlin.Unit l(com.yunke.aioutbound.view.login.wxbind.WechatBindPhoneActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.login.wxbind.WechatBindPhoneActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic void m(com.yunke.aioutbound.view.login.wxbind.WechatBindPhoneActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.login.wxbind.WechatBindPhoneActivity.setListener$lambda$1(p0, p1);
        return;
    }

    public static synthetic void n(com.yunke.aioutbound.view.login.wxbind.WechatBindPhoneActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.login.wxbind.WechatBindPhoneActivity.setListener$lambda$0(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.login.wxbind.WechatBindPhoneActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.login.wxbind.WechatBindPhoneActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    private static final void setListener$lambda$0(com.yunke.aioutbound.view.login.wxbind.WechatBindPhoneActivity p10, android.view.View p11)
    {
        int v11_3;
        int v11_4 = ((com.yunke.aioutbound.databinding.ActivityBindWechatBinding) p10.viewBinding());
        if (v11_4 == 0) {
            v11_3 = "";
        } else {
            int v11_5 = v11_4.editCodePhone;
            if (v11_5 == 0) {
            } else {
                int v11_11 = v11_5.getText();
                if (v11_11 == 0) {
                } else {
                    int v11_1 = v11_11.toString();
                    if (v11_1 == 0) {
                    } else {
                        v11_3 = kotlin.text.StringsKt.trim(v11_1).toString();
                        if (v11_3 == 0) {
                        }
                    }
                }
            }
        }
        if (!kotlin.text.StringsKt.isBlank(v11_3)) {
            if (p10.isPhoneValid(v11_3)) {
                int v0_3 = ((com.yunke.aioutbound.view.login.wxbind.WechatBindPhoneViewModel) p10.viewModel());
                if (v0_3 != 0) {
                    String v10_2 = v0_3.getContext();
                    v10_2.getClass();
                    if (com.yunke.lib_common.util.NetworkManager.INSTANCE.isNetworkAvailable(v10_2)) {
                        if (!kotlin.text.StringsKt.isBlank(v11_3)) {
                            k05 v1_4 = new k05(v11_3, 0);
                            u v2_2 = new u(26, v0_3, v10_2);
                            m63 v3_1 = new m63(22);
                            String v5 = v10_2.getString(com.yunke.lib_common.R$string.login_sending);
                            v5.getClass();
                            com.yunke.module_base.vm.BaseViewModel.httpRequest$default(v0_3, v1_4, v2_2, v3_1, 1, v5, 0, 0, 96, 0);
                        } else {
                            v0_3.getToastLd().postValue(v10_2.getString(com.yunke.lib_common.R$string.login_input_phone_error));
                            return;
                        }
                    } else {
                        v0_3.getToastLd().postValue(v10_2.getString(com.yunke.lib_common.R$string.login_network_error));
                        return;
                    }
                }
            } else {
                int v11_13 = ((com.yunke.aioutbound.view.login.wxbind.WechatBindPhoneViewModel) p10.viewModel());
                if (v11_13 != 0) {
                    int v11_14 = v11_13.getToastLd();
                    if (v11_14 != 0) {
                        v11_14.postValue(p10.getContext().getString(com.yunke.lib_common.R$string.login_phone_format_error));
                        return;
                    }
                }
            }
        } else {
            int v11_16 = ((com.yunke.aioutbound.view.login.wxbind.WechatBindPhoneViewModel) p10.viewModel());
            if (v11_16 != 0) {
                int v11_17 = v11_16.getToastLd();
                if (v11_17 != 0) {
                    v11_17.postValue(p10.getContext().getString(com.yunke.lib_common.R$string.login_input_phone_error));
                    return;
                }
            }
        }
        return;
    }

    private static final void setListener$lambda$1(com.yunke.aioutbound.view.login.wxbind.WechatBindPhoneActivity p18, android.view.View p19)
    {
        boolean v6;
        String v1_25 = ((com.yunke.aioutbound.databinding.ActivityBindWechatBinding) p18.viewBinding());
        if (v1_25 == null) {
            v6 = "";
        } else {
            String v1_34 = v1_25.editCodePhone;
            if (v1_34 == null) {
            } else {
                String v1_35 = v1_34.getText();
                if (v1_35 == null) {
                } else {
                    String v1_6 = v1_35.toString();
                    if (v1_6 == null) {
                    } else {
                        String v1_19 = kotlin.text.StringsKt.trim(v1_6).toString();
                        if (v1_19 != null) {
                            v6 = v1_19;
                        }
                    }
                }
            }
        }
        boolean v7;
        String v1_22 = ((com.yunke.aioutbound.databinding.ActivityBindWechatBinding) p18.viewBinding());
        if (v1_22 == null) {
            v7 = "";
        } else {
            String v1_23 = v1_22.editCode;
            if (v1_23 == null) {
            } else {
                String v1_24 = v1_23.getText();
                if (v1_24 == null) {
                } else {
                    String v1_26 = v1_24.toString();
                    if (v1_26 == null) {
                    } else {
                        String v1_28 = kotlin.text.StringsKt.trim(v1_26).toString();
                        if (v1_28 != null) {
                            v7 = v1_28;
                        }
                    }
                }
            }
        }
        if (!kotlin.text.StringsKt.isBlank(v6)) {
            if (p18.isPhoneValid(v6)) {
                if (!kotlin.text.StringsKt.isBlank(v7)) {
                    String v1_33 = ((com.yunke.aioutbound.view.login.wxbind.WechatBindPhoneViewModel) p18.viewModel());
                    if (v1_33 != null) {
                        String v4 = p18.openId;
                        String v5 = p18.openToken;
                        v4.getClass();
                        v5.getClass();
                        String v8_0 = v1_33.getContext();
                        v8_0.getClass();
                        if (com.yunke.lib_common.util.NetworkManager.INSTANCE.isNetworkAvailable(v8_0)) {
                            if ((!kotlin.text.StringsKt.isBlank(v4)) && (!kotlin.text.StringsKt.isBlank(v5))) {
                                if (!kotlin.text.StringsKt.isBlank(v6)) {
                                    if (!kotlin.text.StringsKt.isBlank(v7)) {
                                        j05 v3_1 = new j05(v4, v5, v6, v7, v8_0, 0);
                                        nt4 v10_1 = new nt4(v1_33, 1);
                                        m63 v11_1 = new m63(23);
                                        String v13 = v8_0.getString(com.yunke.lib_common.R$string.login_logging_in);
                                        v13.getClass();
                                        com.yunke.module_base.vm.BaseViewModel.httpRequest$default(v1_33, v3_1, v10_1, v11_1, 1, v13, 0, 0, 96, 0);
                                        return;
                                    } else {
                                        v1_33.getToastLd().postValue(v8_0.getString(com.yunke.lib_common.R$string.login_input_code_error));
                                        return;
                                    }
                                } else {
                                    v1_33.getToastLd().postValue(v8_0.getString(com.yunke.lib_common.R$string.login_input_phone_error));
                                    return;
                                }
                            } else {
                                v1_33.getToastLd().postValue(v8_0.getString(com.yunke.lib_common.R$string.wechat_auth_info_missing));
                            }
                        } else {
                            v1_33.getToastLd().postValue(v8_0.getString(com.yunke.lib_common.R$string.login_network_error));
                            return;
                        }
                    }
                } else {
                    String v1_10 = ((com.yunke.aioutbound.view.login.wxbind.WechatBindPhoneViewModel) p18.viewModel());
                    if (v1_10 != null) {
                        String v1_11 = v1_10.getToastLd();
                        if (v1_11 != null) {
                            v1_11.postValue(p18.getContext().getString(com.yunke.lib_common.R$string.login_input_code_error));
                            return;
                        }
                    }
                }
            } else {
                String v1_13 = ((com.yunke.aioutbound.view.login.wxbind.WechatBindPhoneViewModel) p18.viewModel());
                if (v1_13 != null) {
                    String v1_14 = v1_13.getToastLd();
                    if (v1_14 != null) {
                        v1_14.postValue(p18.getContext().getString(com.yunke.lib_common.R$string.login_phone_format_error));
                        return;
                    }
                }
            }
        } else {
            String v1_17 = ((com.yunke.aioutbound.view.login.wxbind.WechatBindPhoneViewModel) p18.viewModel());
            if (v1_17 != null) {
                String v1_18 = v1_17.getToastLd();
                if (v1_18 != null) {
                    v1_18.postValue(p18.getContext().getString(com.yunke.lib_common.R$string.login_input_phone_error));
                    return;
                }
            }
        }
        return;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.login.wxbind.WechatBindPhoneActivity p0, Boolean p1)
    {
        if (p1.booleanValue()) {
            p0.startCountDown();
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.login.wxbind.WechatBindPhoneActivity p2, Boolean p3)
    {
        if (p3.booleanValue()) {
            android.content.Context v3_2 = p2.getTAG();
            v3_2.getClass();
            com.yunke.lib_common.util.LogUtil.i(v3_2, "绑定成功，跳转到主页");
            android.content.Context v3_3 = p2.getContext();
            v3_3.getClass();
            com.alibaba.android.arouter.launcher.ARouter.getInstance().build("/App/MainActivity").with(0).navigation(v3_3);
            p2.finish();
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void startCountDown()
    {
        if (!this.isCountingDown) {
            this.isCountingDown = 1;
            i05 v0_5 = ((com.yunke.aioutbound.databinding.ActivityBindWechatBinding) this.viewBinding());
            if (v0_5 != null) {
                i05 v0_6 = v0_5.tvGetCode;
                if (v0_6 != null) {
                    v0_6.setEnabled(0);
                }
            }
            i05 v0_2 = new i05(this);
            this.countDownTimer = v0_2;
            v0_2.start();
            return;
        } else {
            return;
        }
    }

    private final void updateConfirmButtonState()
    {
        int v0_3;
        int v0_4 = ((com.yunke.aioutbound.databinding.ActivityBindWechatBinding) this.viewBinding());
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
        String v2_1 = ((com.yunke.aioutbound.databinding.ActivityBindWechatBinding) this.viewBinding());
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
        androidx.appcompat.widget.AppCompatTextView v3_2 = ((com.yunke.aioutbound.databinding.ActivityBindWechatBinding) this.viewBinding());
        if (v3_2 != null) {
            androidx.appcompat.widget.AppCompatTextView v3_3 = v3_2.tvConfirm;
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

    public void initData()
    {
        androidx.lifecycle.MutableLiveData v0_3 = ((com.yunke.aioutbound.view.login.wxbind.WechatBindPhoneViewModel) this.viewModel());
        if (v0_3 != null) {
            String v1_5 = this.getApplicationContext();
            v1_5.getClass();
            v0_3.loadData(v1_5);
        }
        androidx.lifecycle.MutableLiveData v0_1 = this.getIntent().getStringExtra("openId");
        String v1_1 = "";
        if (v0_1 == null) {
            v0_1 = "";
        }
        this.openId = v0_1;
        androidx.lifecycle.MutableLiveData v0_4 = this.getIntent().getStringExtra("openToken");
        if (v0_4 != null) {
            v1_1 = v0_4;
        }
        this.openToken = v1_1;
        if ((!kotlin.text.StringsKt.isBlank(this.openId)) && (!kotlin.text.StringsKt.isBlank(this.openToken))) {
            return;
        } else {
            androidx.lifecycle.MutableLiveData v0_9 = this.getTAG();
            v0_9.getClass();
            com.yunke.lib_common.util.LogUtil.e(v0_9, "微信授权信息缺失，无法绑定手机号");
            androidx.lifecycle.MutableLiveData v0_11 = ((com.yunke.aioutbound.view.login.wxbind.WechatBindPhoneViewModel) this.viewModel());
            if (v0_11 != null) {
                androidx.lifecycle.MutableLiveData v0_12 = v0_11.getToastLd();
                if (v0_12 != null) {
                    v0_12.postValue(this.getString(com.yunke.lib_common.R$string.wechat_auth_info_missing));
                }
            }
            this.finish();
            return;
        }
    }

    public void onDestroy()
    {
        int v0_0 = this.countDownTimer;
        if (v0_0 != 0) {
            v0_0.cancel();
        }
        this.countDownTimer = 0;
        super.onDestroy();
        return;
    }

    public void setListener()
    {
        this.updateConfirmButtonState();
        androidx.appcompat.widget.AppCompatEditText v0_7 = ((com.yunke.aioutbound.databinding.ActivityBindWechatBinding) this.viewBinding());
        if (v0_7 != null) {
            androidx.appcompat.widget.AppCompatEditText v0_11 = v0_7.tvGetCode;
            if (v0_11 != null) {
                v0_11.setOnClickListener(new e05(this, 0));
            }
        }
        androidx.appcompat.widget.AppCompatEditText v0_1 = ((com.yunke.aioutbound.databinding.ActivityBindWechatBinding) this.viewBinding());
        if (v0_1 != null) {
            androidx.appcompat.widget.AppCompatEditText v0_2 = v0_1.tvConfirm;
            if (v0_2 != null) {
                v0_2.setOnClickListener(new e05(this, 1));
            }
        }
        androidx.appcompat.widget.AppCompatEditText v0_5 = ((com.yunke.aioutbound.databinding.ActivityBindWechatBinding) this.viewBinding());
        if (v0_5 != null) {
            androidx.appcompat.widget.AppCompatEditText v0_6 = v0_5.editCodePhone;
            if (v0_6 != null) {
                v0_6.addTextChangedListener(new h05(this, 0));
            }
        }
        androidx.appcompat.widget.AppCompatEditText v0_9 = ((com.yunke.aioutbound.databinding.ActivityBindWechatBinding) this.viewBinding());
        if (v0_9 != null) {
            androidx.appcompat.widget.AppCompatEditText v0_10 = v0_9.editCode;
            if (v0_10 != null) {
                v0_10.addTextChangedListener(new h05(this, 1));
            }
        }
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_4 = ((com.yunke.aioutbound.view.login.wxbind.WechatBindPhoneViewModel) this.viewModel());
        if (v0_4 != null) {
            androidx.lifecycle.MutableLiveData v0_5 = v0_4.a;
            if (v0_5 != null) {
                v0_5.observe(this, new k04(19, new f05(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.login.wxbind.WechatBindPhoneViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.b;
            if (v0_2 != null) {
                v0_2.observe(this, new k04(19, new f05(this, 1)));
            }
        }
        return;
    }
}

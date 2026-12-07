package com.yunke.aioutbound.view.login.forget;
public final class ForgetPswActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    private final java.util.List codeInputs;
    private android.os.CountDownTimer countDownTimer;
    private String currentPhone;
    private boolean isCountingDown;

    public ForgetPswActivity()
    {
        this.codeInputs = new java.util.ArrayList();
        this.currentPhone = "";
        return;
    }

    public static synthetic CharSequence A(androidx.appcompat.widget.AppCompatEditText p0)
    {
        return com.yunke.aioutbound.view.login.forget.ForgetPswActivity.getVerificationCode$lambda$0(p0);
    }

    public static final synthetic void access$checkCodeComplete(com.yunke.aioutbound.view.login.forget.ForgetPswActivity p0)
    {
        p0.checkCodeComplete();
        return;
    }

    public static final synthetic java.util.List access$getCodeInputs$p(com.yunke.aioutbound.view.login.forget.ForgetPswActivity p0)
    {
        return p0.codeInputs;
    }

    public static final synthetic android.content.Context access$getContext(com.yunke.aioutbound.view.login.forget.ForgetPswActivity p0)
    {
        return p0.getContext();
    }

    public static final synthetic void access$setCountingDown$p(com.yunke.aioutbound.view.login.forget.ForgetPswActivity p0, boolean p1)
    {
        p0.isCountingDown = p1;
        return;
    }

    public static final synthetic void access$updateSendCodeButtonState(com.yunke.aioutbound.view.login.forget.ForgetPswActivity p0)
    {
        p0.updateSendCodeButtonState();
        return;
    }

    public static final synthetic com.yunke.aioutbound.databinding.ActivityLoginForgetPswBinding access$viewBinding(com.yunke.aioutbound.view.login.forget.ForgetPswActivity p0)
    {
        return ((com.yunke.aioutbound.databinding.ActivityLoginForgetPswBinding) p0.viewBinding());
    }

    private final void checkCodeComplete()
    {
        int v0_1 = kotlin.collections.CollectionsKt.o(((Iterable) this.codeInputs), "", 0, 0, new q81(5), 30);
        androidx.appcompat.widget.AppCompatTextView v7_2 = ((com.yunke.aioutbound.databinding.ActivityLoginForgetPswBinding) this.viewBinding());
        if (v7_2 != null) {
            androidx.appcompat.widget.AppCompatTextView v7_3 = v7_2.tvConfirmCode;
            if (v7_3 != null) {
                int v0_3;
                if (v0_1.length() != 6) {
                    v0_3 = 0;
                } else {
                    v0_3 = 1;
                }
                v7_3.setEnabled(v0_3);
            }
        }
        return;
    }

    private static final CharSequence checkCodeComplete$lambda$0(androidx.appcompat.widget.AppCompatEditText p0)
    {
        p0.getClass();
        String v0_1 = p0.getText();
        if (v0_1 != null) {
            String v0_2 = v0_1.toString();
            if (v0_2 != null) {
                return v0_2;
            }
        }
        return "";
    }

    private final String getVerificationCode()
    {
        return kotlin.collections.CollectionsKt.o(((Iterable) this.codeInputs), "", 0, 0, new q81(6), 30);
    }

    private static final CharSequence getVerificationCode$lambda$0(androidx.appcompat.widget.AppCompatEditText p0)
    {
        p0.getClass();
        String v0_1 = p0.getText();
        if (v0_1 != null) {
            String v0_2 = v0_1.toString();
            if (v0_2 != null) {
                return v0_2;
            }
        }
        return "";
    }

    private final void initCodeInputs()
    {
        androidx.appcompat.widget.AppCompatEditText v0_1 = ((com.yunke.aioutbound.databinding.ActivityLoginForgetPswBinding) this.viewBinding());
        if (v0_1 != null) {
            this.codeInputs.clear();
            androidx.appcompat.widget.AppCompatEditText v1_5 = v0_1.etCode1;
            java.util.List v2_4 = this.codeInputs;
            v1_5.getClass();
            v2_4.add(v1_5);
            androidx.appcompat.widget.AppCompatEditText v1_0 = v0_1.etCode2;
            java.util.List v2_0 = this.codeInputs;
            v1_0.getClass();
            v2_0.add(v1_0);
            androidx.appcompat.widget.AppCompatEditText v1_1 = v0_1.etCode3;
            java.util.List v2_1 = this.codeInputs;
            v1_1.getClass();
            v2_1.add(v1_1);
            androidx.appcompat.widget.AppCompatEditText v1_2 = v0_1.etCode4;
            java.util.List v2_2 = this.codeInputs;
            v1_2.getClass();
            v2_2.add(v1_2);
            androidx.appcompat.widget.AppCompatEditText v1_3 = v0_1.etCode5;
            java.util.List v2_3 = this.codeInputs;
            v1_3.getClass();
            v2_3.add(v1_3);
            androidx.appcompat.widget.AppCompatEditText v0_2 = v0_1.etCode6;
            java.util.List v3_1 = this.codeInputs;
            v0_2.getClass();
            v3_1.add(v0_2);
        }
        return;
    }

    private final boolean isPhoneValid(String p2)
    {
        boolean v1_0 = new kotlin.text.Regex;
        v1_0("^1[3-9]\\d{9}$");
        return v1_0.matches(p2);
    }

    public static synthetic boolean l(androidx.appcompat.widget.AppCompatEditText p0, int p1, com.yunke.aioutbound.view.login.forget.ForgetPswActivity p2, android.view.View p3, int p4, android.view.KeyEvent p5)
    {
        return com.yunke.aioutbound.view.login.forget.ForgetPswActivity.setupCodeInputListeners$lambda$0$0(p0, p1, p2, p3, p4, p5);
    }

    public static synthetic kotlin.Unit m(com.yunke.aioutbound.view.login.forget.ForgetPswActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.login.forget.ForgetPswActivity.setLiveDataListener$lambda$2(p0, p1);
    }

    public static synthetic void n(com.yunke.aioutbound.view.login.forget.ForgetPswActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.login.forget.ForgetPswActivity.setupBackButton$lambda$0(p0, p1);
        return;
    }

    public static synthetic void o(com.yunke.aioutbound.view.login.forget.ForgetPswActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.login.forget.ForgetPswActivity.setupStep2Listeners$lambda$0$0(p0, p1);
        return;
    }

    public static synthetic void p(com.yunke.aioutbound.view.login.forget.ForgetPswActivity p0, com.yunke.aioutbound.databinding.ActivityLoginForgetPswBinding p1, android.widget.CompoundButton p2, boolean p3)
    {
        com.yunke.aioutbound.view.login.forget.ForgetPswActivity.setupStep3Listeners$lambda$0$0(p0, p1, p2, p3);
        return;
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.login.forget.ForgetPswActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.login.forget.ForgetPswActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic void r(com.yunke.aioutbound.view.login.forget.ForgetPswActivity p0)
    {
        com.yunke.aioutbound.view.login.forget.ForgetPswActivity.setLiveDataListener$lambda$2$0(p0);
        return;
    }

    public static synthetic void s(androidx.appcompat.widget.AppCompatEditText p0, android.view.View p1, boolean p2)
    {
        com.yunke.aioutbound.view.login.forget.ForgetPswActivity.setupCodeInputListeners$lambda$0$1(p0, p1, p2);
        return;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.login.forget.ForgetPswActivity p0, Boolean p1)
    {
        if (p1.booleanValue()) {
            String v1_5;
            String v1_7 = ((com.yunke.aioutbound.databinding.ActivityLoginForgetPswBinding) p0.viewBinding());
            if (v1_7 == null) {
                v1_5 = "";
            } else {
                String v1_8 = v1_7.editPsw;
                if (v1_8 == null) {
                } else {
                    String v1_2 = v1_8.getText();
                    if (v1_2 == null) {
                    } else {
                        String v1_3 = v1_2.toString();
                        if (v1_3 == null) {
                        } else {
                            v1_5 = kotlin.text.StringsKt.trim(v1_3).toString();
                            if (v1_5 == null) {
                            }
                        }
                    }
                }
            }
            p0.startCountDown().showStep2(v1_5);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.login.forget.ForgetPswActivity p0, Boolean p1)
    {
        if (p1.booleanValue()) {
            p0.showStep3();
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2(com.yunke.aioutbound.view.login.forget.ForgetPswActivity p3, Boolean p4)
    {
        if (p4.booleanValue()) {
            android.os.Handler v4_5 = ((com.yunke.aioutbound.view.login.forget.ForgetViewModel) p3.viewModel());
            if (v4_5 != null) {
                android.os.Handler v4_6 = v4_5.getToastLd();
                if (v4_6 != null) {
                    v4_6.postValue(p3.getContext().getString(com.yunke.lib_common.R$string.forget_reset_success));
                }
            }
            new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new pe1(p3, 3), 1500);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final void setLiveDataListener$lambda$2$0(com.yunke.aioutbound.view.login.forget.ForgetPswActivity p0)
    {
        p0.finish();
        return;
    }

    private final void setupBackButton()
    {
        android.widget.ImageButton v0_1 = ((com.yunke.aioutbound.databinding.ActivityLoginForgetPswBinding) this.viewBinding());
        if (v0_1 != null) {
            android.widget.ImageButton v0_2 = v0_1.ibBack;
            if (v0_2 != null) {
                v0_2.setOnClickListener(new dm1(0, this));
            }
        }
        return;
    }

    private static final void setupBackButton$lambda$0(com.yunke.aioutbound.view.login.forget.ForgetPswActivity p0, android.view.View p1)
    {
        p0.finish();
        return;
    }

    private final void setupCodeInputListeners()
    {
        java.util.Iterator v0_2 = ((Iterable) this.codeInputs).iterator();
        int v1_2 = 0;
        while (v0_2.hasNext()) {
            androidx.appcompat.widget.AppCompatEditText v2_0 = v0_2.next();
            int v3 = (v1_2 + 1);
            if (v1_2 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            androidx.appcompat.widget.AppCompatEditText v2_1 = ((androidx.appcompat.widget.AppCompatEditText) v2_0);
            v2_1.addTextChangedListener(new gm1(v1_2, this));
            v2_1.setOnKeyListener(new bm1(v2_1, v1_2, this));
            v2_1.setOnFocusChangeListener(new ca(v2_1, 1));
            v1_2 = v3;
        }
        return;
    }

    private static final boolean setupCodeInputListeners$lambda$0$0(androidx.appcompat.widget.AppCompatEditText p0, int p1, com.yunke.aioutbound.view.login.forget.ForgetPswActivity p2, android.view.View p3, int p4, android.view.KeyEvent p5)
    {
        if ((p4 == 67) && (p5.getAction() == 0)) {
            android.text.Editable v0_1;
            android.text.Editable v0_11 = p0.getText();
            if (v0_11 == null) {
                v0_1 = "";
            } else {
                v0_1 = v0_11.toString();
                if (v0_1 == null) {
                }
            }
            if ((v0_1.length() == 0) && (p1 > 0)) {
                int v1_1 = (p1 - 1);
                ((androidx.appcompat.widget.AppCompatEditText) p2.codeInputs.get(v1_1)).requestFocus();
                android.text.Editable v0_9 = ((androidx.appcompat.widget.AppCompatEditText) p2.codeInputs.get(v1_1)).getText();
                if (v0_9 != null) {
                    v0_9.clear();
                }
            }
        }
        return 0;
    }

    private static final void setupCodeInputListeners$lambda$0$1(androidx.appcompat.widget.AppCompatEditText p0, android.view.View p1, boolean p2)
    {
        if (p2) {
            p0.selectAll();
        }
        return;
    }

    private final void setupStep1Listeners()
    {
        com.yunke.aioutbound.databinding.ActivityLoginForgetPswBinding v0_1 = ((com.yunke.aioutbound.databinding.ActivityLoginForgetPswBinding) this.viewBinding());
        if (v0_1 != null) {
            v0_1.editPsw.addTextChangedListener(new a9(this, 10));
            v0_1.ivClearPsw.setOnClickListener(new t01(v0_1, 5));
            v0_1.tvSendCode.setOnClickListener(new em1(v0_1, this, 0));
        }
        return;
    }

    private static final void setupStep1Listeners$lambda$0$0(com.yunke.aioutbound.databinding.ActivityLoginForgetPswBinding p0, android.view.View p1)
    {
        android.text.Editable v0_2 = p0.editPsw.getText();
        if (v0_2 != null) {
            v0_2.clear();
        }
        return;
    }

    private static final void setupStep1Listeners$lambda$0$1(com.yunke.aioutbound.databinding.ActivityLoginForgetPswBinding p10, com.yunke.aioutbound.view.login.forget.ForgetPswActivity p11, android.view.View p12)
    {
        int v10_2;
        int v10_3 = p10.editPsw.getText();
        if (v10_3 == 0) {
            v10_2 = "";
        } else {
            int v10_5 = v10_3.toString();
            if (v10_5 == 0) {
            } else {
                v10_2 = kotlin.text.StringsKt.trim(v10_5).toString();
                if (v10_2 == 0) {
                }
            }
        }
        if (!kotlin.text.StringsKt.isBlank(v10_2)) {
            if (p11.isPhoneValid(v10_2)) {
                com.yunke.aioutbound.view.login.forget.ForgetViewModel v0_1 = ((com.yunke.aioutbound.view.login.forget.ForgetViewModel) p11.viewModel());
                if (v0_1 != null) {
                    String v11_2 = v0_1.getContext();
                    v11_2.getClass();
                    if (com.yunke.lib_common.util.NetworkManager.INSTANCE.isNetworkAvailable(v11_2)) {
                        if (!kotlin.text.StringsKt.isBlank(v10_2)) {
                            com.yunke.module_base.vm.BaseViewModel.httpRequest$default(v0_1, new km1(v10_2, 0), new dx0(v0_1, v10_2, v11_2, 1), new jm1(v0_1, v11_2, 0), 1, 0, 0, 0, 112, 0);
                        } else {
                            v0_1.getToastLd().postValue(v11_2.getString(com.yunke.lib_common.R$string.login_input_phone_error));
                            return;
                        }
                    } else {
                        v0_1.getToastLd().postValue(v11_2.getString(com.yunke.lib_common.R$string.login_network_error));
                        return;
                    }
                }
            } else {
                int v10_9 = ((com.yunke.aioutbound.view.login.forget.ForgetViewModel) p11.viewModel());
                if (v10_9 != 0) {
                    int v10_10 = v10_9.getToastLd();
                    if (v10_10 != 0) {
                        v10_10.postValue(p11.getContext().getString(com.yunke.lib_common.R$string.login_phone_format_error));
                        return;
                    }
                }
            }
        } else {
            int v10_13 = ((com.yunke.aioutbound.view.login.forget.ForgetViewModel) p11.viewModel());
            if (v10_13 != 0) {
                int v10_14 = v10_13.getToastLd();
                if (v10_14 != 0) {
                    v10_14.postValue(p11.getContext().getString(com.yunke.lib_common.R$string.login_input_phone_error));
                    return;
                }
            }
        }
        return;
    }

    private final void setupStep2Listeners()
    {
        androidx.appcompat.widget.AppCompatTextView v0_1 = ((com.yunke.aioutbound.databinding.ActivityLoginForgetPswBinding) this.viewBinding());
        if (v0_1 != null) {
            v0_1.tvConfirmCode.setOnClickListener(new dm1(1, this));
            v0_1.tvResend.setOnClickListener(new dm1(2, this));
        }
        return;
    }

    private static final void setupStep2Listeners$lambda$0$0(com.yunke.aioutbound.view.login.forget.ForgetPswActivity p11, android.view.View p12)
    {
        String v12_0 = p11.getVerificationCode();
        if (v12_0.length() == 6) {
            com.yunke.aioutbound.view.login.forget.ForgetViewModel v1_2 = ((com.yunke.aioutbound.view.login.forget.ForgetViewModel) p11.viewModel());
            if (v1_2 != null) {
                int v11_1 = p11.currentPhone;
                v11_1.getClass();
                int v0_0 = v1_2.getContext();
                v0_0.getClass();
                if (com.yunke.lib_common.util.NetworkManager.INSTANCE.isNetworkAvailable(v0_0)) {
                    if (!kotlin.text.StringsKt.isBlank(v11_1)) {
                        if (!kotlin.text.StringsKt.isBlank(v12_0)) {
                            nm1 v2_5 = new nm1(v11_1, v12_0, 0);
                            im1 v3_2 = new im1(v1_2, 2);
                            jm1 v4_1 = new jm1(v1_2, v0_0, 1);
                            String v6 = v0_0.getString(com.yunke.lib_common.R$string.verifying);
                            v6.getClass();
                            com.yunke.module_base.vm.BaseViewModel.httpRequest$default(v1_2, v2_5, v3_2, v4_1, 1, v6, 0, 0, 96, 0);
                        } else {
                            v1_2.getToastLd().postValue(v0_0.getString(com.yunke.lib_common.R$string.login_input_code_error));
                            return;
                        }
                    } else {
                        v1_2.getToastLd().postValue(v0_0.getString(com.yunke.lib_common.R$string.login_input_phone_error));
                        return;
                    }
                } else {
                    v1_2.getToastLd().postValue(v0_0.getString(com.yunke.lib_common.R$string.login_network_error));
                    return;
                }
            }
        } else {
            String v12_8 = ((com.yunke.aioutbound.view.login.forget.ForgetViewModel) p11.viewModel());
            if (v12_8 != null) {
                String v12_9 = v12_8.getToastLd();
                if (v12_9 != null) {
                    v12_9.postValue(p11.getContext().getString(com.yunke.lib_common.R$string.login_input_code_error));
                    return;
                }
            }
        }
        return;
    }

    private static final void setupStep2Listeners$lambda$0$1(com.yunke.aioutbound.view.login.forget.ForgetPswActivity p1, android.view.View p2)
    {
        if (!p1.isCountingDown) {
            com.yunke.aioutbound.view.login.forget.ForgetViewModel v2_2 = ((com.yunke.aioutbound.view.login.forget.ForgetViewModel) p1.viewModel());
            if (v2_2 != null) {
                v2_2.b(p1.currentPhone, "forget");
            }
        }
        return;
    }

    private final void setupStep3Listeners()
    {
        com.yunke.aioutbound.databinding.ActivityLoginForgetPswBinding v0_1 = ((com.yunke.aioutbound.databinding.ActivityLoginForgetPswBinding) this.viewBinding());
        if (v0_1 != null) {
            v0_1.cbShowPsw.setOnCheckedChangeListener(new fm1(0, this, v0_1));
            v0_1.cbShowAginPsw.setOnCheckedChangeListener(new fm1(1, this, v0_1));
            v0_1.tvConfirmNewPsw.setOnClickListener(new em1(v0_1, this, 1));
        }
        return;
    }

    private static final void setupStep3Listeners$lambda$0$0(com.yunke.aioutbound.view.login.forget.ForgetPswActivity p0, com.yunke.aioutbound.databinding.ActivityLoginForgetPswBinding p1, android.widget.CompoundButton p2, boolean p3)
    {
        p0.togglePasswordVisibility(p1.editPass, p3);
        return;
    }

    private static final void setupStep3Listeners$lambda$0$1(com.yunke.aioutbound.view.login.forget.ForgetPswActivity p0, com.yunke.aioutbound.databinding.ActivityLoginForgetPswBinding p1, android.widget.CompoundButton p2, boolean p3)
    {
        p0.togglePasswordVisibility(p1.editPassAgain, p3);
        return;
    }

    private static final void setupStep3Listeners$lambda$0$2(com.yunke.aioutbound.databinding.ActivityLoginForgetPswBinding p11, com.yunke.aioutbound.view.login.forget.ForgetPswActivity p12, android.view.View p13)
    {
        int v13_1;
        int v13_5 = p11.editPass.getText();
        android.content.Context v0_0 = "";
        if (v13_5 == 0) {
            v13_1 = "";
        } else {
            int v13_6 = v13_5.toString();
            if (v13_6 == 0) {
            } else {
                v13_1 = kotlin.text.StringsKt.trim(v13_6).toString();
                if (v13_1 == 0) {
                }
            }
        }
        int v11_13 = p11.editPassAgain.getText();
        if (v11_13 != 0) {
            int v11_14 = v11_13.toString();
            if (v11_14 != 0) {
                int v11_16 = kotlin.text.StringsKt.trim(v11_14).toString();
                if (v11_16 != 0) {
                    v0_0 = v11_16;
                }
            }
        }
        if (!kotlin.text.StringsKt.isBlank(v13_1)) {
            int v11_18 = p12.validatePasswordFormat(v13_1);
            if (v11_18.length() <= 0) {
                if (!kotlin.text.StringsKt.isBlank(v0_0)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v13_1, v0_0)) {
                        int v11_21 = p12.getVerificationCode();
                        com.yunke.aioutbound.view.login.forget.ForgetViewModel v1_2 = ((com.yunke.aioutbound.view.login.forget.ForgetViewModel) p12.viewModel());
                        if (v1_2 != null) {
                            String v12_14 = p12.currentPhone;
                            v12_14.getClass();
                            v11_21.getClass();
                            android.content.Context v0_2 = v1_2.getContext();
                            v0_2.getClass();
                            if (com.yunke.lib_common.util.NetworkManager.INSTANCE.isNetworkAvailable(v0_2)) {
                                if (!kotlin.text.StringsKt.isBlank(v12_14)) {
                                    if (!kotlin.text.StringsKt.isBlank(v11_21)) {
                                        if (!kotlin.text.StringsKt.isBlank(v13_1)) {
                                            mm1 v2_6 = new mm1(v12_14, v11_21, v13_1, 0);
                                            im1 v3_2 = new im1(v1_2, 0);
                                            im1 v4_1 = new im1(v1_2, 1);
                                            String v6 = v0_2.getString(com.yunke.lib_common.R$string.resetting);
                                            v6.getClass();
                                            com.yunke.module_base.vm.BaseViewModel.httpRequest$default(v1_2, v2_6, v3_2, v4_1, 1, v6, 0, 0, 96, 0);
                                        } else {
                                            v1_2.getToastLd().postValue(v0_2.getString(com.yunke.lib_common.R$string.please_input_new_password));
                                            return;
                                        }
                                    } else {
                                        v1_2.getToastLd().postValue(v0_2.getString(com.yunke.lib_common.R$string.login_input_code_error));
                                        return;
                                    }
                                } else {
                                    v1_2.getToastLd().postValue(v0_2.getString(com.yunke.lib_common.R$string.login_input_phone_error));
                                    return;
                                }
                            } else {
                                v1_2.getToastLd().postValue(v0_2.getString(com.yunke.lib_common.R$string.login_network_error));
                                return;
                            }
                        }
                    } else {
                        int v11_4 = ((com.yunke.aioutbound.view.login.forget.ForgetViewModel) p12.viewModel());
                        if (v11_4 != 0) {
                            int v11_5 = v11_4.getToastLd();
                            if (v11_5 != 0) {
                                v11_5.postValue(p12.getContext().getString(com.yunke.lib_common.R$string.forget_password_not_match));
                                return;
                            }
                        }
                    }
                } else {
                    int v11_7 = ((com.yunke.aioutbound.view.login.forget.ForgetViewModel) p12.viewModel());
                    if (v11_7 != 0) {
                        int v11_8 = v11_7.getToastLd();
                        if (v11_8 != 0) {
                            v11_8.postValue(p12.getContext().getString(com.yunke.lib_common.R$string.forget_confirm_password));
                            return;
                        }
                    }
                }
            } else {
                String v12_10 = ((com.yunke.aioutbound.view.login.forget.ForgetViewModel) p12.viewModel());
                if (v12_10 != null) {
                    String v12_11 = v12_10.getToastLd();
                    if (v12_11 != null) {
                        v12_11.postValue(v11_18);
                        return;
                    }
                }
            }
        } else {
            int v11_11 = ((com.yunke.aioutbound.view.login.forget.ForgetViewModel) p12.viewModel());
            if (v11_11 != 0) {
                int v11_12 = v11_11.getToastLd();
                if (v11_12 != 0) {
                    v11_12.postValue(p12.getContext().getString(com.yunke.lib_common.R$string.forget_input_new_password));
                    return;
                }
            }
        }
        return;
    }

    private final void showStep1()
    {
        androidx.constraintlayout.widget.ConstraintLayout v2_3 = ((com.yunke.aioutbound.databinding.ActivityLoginForgetPswBinding) this.viewBinding());
        if (v2_3 != null) {
            v2_3.clVerifyPhone.setVisibility(0);
            v2_3.clVerifyCode.setVisibility(8);
            v2_3.clCreateNewPsw.setVisibility(8);
        }
        return;
    }

    private final void showStep2(String p5)
    {
        this.currentPhone = p5;
        android.text.Editable v0_2 = ((com.yunke.aioutbound.databinding.ActivityLoginForgetPswBinding) this.viewBinding());
        if (v0_2 != null) {
            v0_2.clVerifyPhone.setVisibility(8);
            v0_2.clVerifyCode.setVisibility(0);
            v0_2.clCreateNewPsw.setVisibility(8);
            if (p5.length() == 11) {
                p5 = ec4.c(p5.substring(0, 3), "****", p5.substring(7));
            }
            v0_2.tvPhone.setText(p5);
            java.util.Iterator v5_4 = ((Iterable) this.codeInputs).iterator();
            while (v5_4.hasNext()) {
                android.text.Editable v0_6 = ((androidx.appcompat.widget.AppCompatEditText) v5_4.next()).getText();
                if (v0_6 != null) {
                    v0_6.clear();
                }
            }
            androidx.appcompat.widget.AppCompatEditText v4_3 = ((androidx.appcompat.widget.AppCompatEditText) kotlin.collections.CollectionsKt.firstOrNull(this.codeInputs));
            if (v4_3 != null) {
                v4_3.requestFocus();
            }
        }
        return;
    }

    private final void showStep3()
    {
        android.text.Editable v2_4 = ((com.yunke.aioutbound.databinding.ActivityLoginForgetPswBinding) this.viewBinding());
        if (v2_4 != null) {
            v2_4.clVerifyPhone.setVisibility(8);
            v2_4.clVerifyCode.setVisibility(8);
            v2_4.clCreateNewPsw.setVisibility(0);
            android.text.Editable v0_1 = v2_4.editPass.getText();
            if (v0_1 != null) {
                v0_1.clear();
            }
            android.text.Editable v2_3 = v2_4.editPassAgain.getText();
            if (v2_3 != null) {
                v2_3.clear();
            }
        }
        return;
    }

    private final void startCountDown()
    {
        if (!this.isCountingDown) {
            this.isCountingDown = 1;
            hm1 v0_8 = ((com.yunke.aioutbound.databinding.ActivityLoginForgetPswBinding) this.viewBinding());
            if (v0_8 != null) {
                hm1 v0_9 = v0_8.tvSendCode;
                if (v0_9 != null) {
                    v0_9.setEnabled(0);
                }
            }
            hm1 v0_2 = ((com.yunke.aioutbound.databinding.ActivityLoginForgetPswBinding) this.viewBinding());
            if (v0_2 != null) {
                hm1 v0_3 = v0_2.tvResend;
                if (v0_3 != null) {
                    v0_3.setEnabled(0);
                }
            }
            hm1 v0_6 = new hm1(this);
            this.countDownTimer = v0_6;
            v0_6.start();
            return;
        } else {
            return;
        }
    }

    public static synthetic void t(com.yunke.aioutbound.view.login.forget.ForgetPswActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.login.forget.ForgetPswActivity.setupStep2Listeners$lambda$0$1(p0, p1);
        return;
    }

    private final void togglePasswordVisibility(androidx.appcompat.widget.AppCompatEditText p3, boolean p4)
    {
        if (p3 != null) {
            int v2_1 = p3.getSelectionStart();
            int v0 = p3.getSelectionEnd();
            if (p4 == 0) {
                p3.setInputType(129);
            } else {
                p3.setInputType(145);
            }
            int v4_2;
            int v4_1 = p3.getText();
            int v1 = 0;
            if (v4_1 == 0) {
                v4_2 = 0;
            } else {
                v4_2 = v4_1.length();
            }
            int v2_0 = kotlin.ranges.RangesKt.coerceAtMost(v2_1, v4_2);
            int v4_3 = p3.getText();
            if (v4_3 != 0) {
                v1 = v4_3.length();
            }
            p3.setSelection(v2_0, kotlin.ranges.RangesKt.coerceAtMost(v0, v1));
            return;
        } else {
            return;
        }
    }

    public static synthetic CharSequence u(androidx.appcompat.widget.AppCompatEditText p0)
    {
        return com.yunke.aioutbound.view.login.forget.ForgetPswActivity.checkCodeComplete$lambda$0(p0);
    }

    private final void updateSendCodeButtonState()
    {
        boolean v0_3;
        boolean v0_4 = ((com.yunke.aioutbound.databinding.ActivityLoginForgetPswBinding) this.viewBinding());
        if (!v0_4) {
            v0_3 = "";
        } else {
            boolean v0_6 = v0_4.editPsw;
            if (!v0_6) {
            } else {
                boolean v0_7 = v0_6.getText();
                if (!v0_7) {
                } else {
                    boolean v0_1 = v0_7.toString();
                    if (!v0_1) {
                    } else {
                        v0_3 = kotlin.text.StringsKt.trim(v0_1).toString();
                        if (!v0_3) {
                        }
                    }
                }
            }
        }
        androidx.appcompat.widget.AppCompatTextView v1_1 = ((com.yunke.aioutbound.databinding.ActivityLoginForgetPswBinding) this.viewBinding());
        if (v1_1 != null) {
            androidx.appcompat.widget.AppCompatTextView v1_2 = v1_1.tvSendCode;
            if (v1_2 != null) {
                if ((v0_3.length() <= 0) || ((!this.isPhoneValid(v0_3)) || (this.isCountingDown))) {
                    int v3_2 = 0;
                } else {
                    v3_2 = 1;
                }
                v1_2.setEnabled(v3_2);
            }
        }
        return;
    }

    public static synthetic kotlin.Unit v(com.yunke.aioutbound.view.login.forget.ForgetPswActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.login.forget.ForgetPswActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    private final String validatePasswordFormat(String p12)
    {
        if (p12.length() >= 8) {
            Object[] v0_3 = 0;
            int v1_1 = 0;
            while (v1_1 < p12.length()) {
                if (!Character.isUpperCase(p12.charAt(v1_1))) {
                    v1_1++;
                } else {
                    int v1_0 = 1;
                }
                int v2_2 = 0;
                while (v2_2 < p12.length()) {
                    if (!Character.isLowerCase(p12.charAt(v2_2))) {
                        v2_2++;
                    } else {
                        int v2_3 = 1;
                    }
                    int v4_3 = 0;
                    while (v4_3 < p12.length()) {
                        if (!Character.isDigit(p12.charAt(v4_3))) {
                            v4_3++;
                        } else {
                            int v4_4 = 1;
                        }
                        int v5_3 = 0;
                        while (v5_3 < p12.length()) {
                            if (Character.isLetterOrDigit(p12.charAt(v5_3))) {
                                v5_3++;
                            } else {
                                v0_3 = 1;
                                break;
                            }
                        }
                        int v5_5 = new java.util.ArrayList();
                        if (v1_0 == 0) {
                            int v12_4 = this.getContext().getString(com.yunke.lib_common.R$string.forget_password_require_uppercase);
                            v12_4.getClass();
                            v5_5.add(v12_4);
                        }
                        if (v2_3 == 0) {
                            int v12_6 = this.getContext().getString(com.yunke.lib_common.R$string.forget_password_require_lowercase);
                            v12_6.getClass();
                            v5_5.add(v12_6);
                        }
                        if (v4_4 == 0) {
                            int v12_8 = this.getContext().getString(com.yunke.lib_common.R$string.forget_password_require_digit);
                            v12_8.getClass();
                            v5_5.add(v12_8);
                        }
                        if (v0_3 == null) {
                            int v12_10 = this.getContext().getString(com.yunke.lib_common.R$string.forget_password_require_special);
                            v12_10.getClass();
                            v5_5.add(v12_10);
                        }
                        if (v5_5.isEmpty()) {
                            return "";
                        } else {
                            String v6_3 = this.getContext().getString(com.yunke.lib_common.R$string.forget_password_separator);
                            v6_3.getClass();
                            String v11_1 = this.getContext().getString(com.yunke.lib_common.R$string.forget_password_must_contain, new Object[] {kotlin.collections.CollectionsKt.o(v5_5, v6_3, 0, 0, 0, 62)}));
                            v11_1.getClass();
                            return v11_1;
                        }
                    }
                    v4_4 = 0;
                }
                v2_3 = 0;
            }
            v1_0 = 0;
        } else {
            String v11_3 = this.getContext().getString(com.yunke.lib_common.R$string.forget_password_length_error);
            v11_3.getClass();
            return v11_3;
        }
    }

    public static synthetic void w(com.yunke.aioutbound.databinding.ActivityLoginForgetPswBinding p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.login.forget.ForgetPswActivity.setupStep1Listeners$lambda$0$0(p0, p1);
        return;
    }

    public static synthetic void x(com.yunke.aioutbound.databinding.ActivityLoginForgetPswBinding p0, com.yunke.aioutbound.view.login.forget.ForgetPswActivity p1, android.view.View p2)
    {
        com.yunke.aioutbound.view.login.forget.ForgetPswActivity.setupStep1Listeners$lambda$0$1(p0, p1, p2);
        return;
    }

    public static synthetic void y(com.yunke.aioutbound.databinding.ActivityLoginForgetPswBinding p0, com.yunke.aioutbound.view.login.forget.ForgetPswActivity p1, android.view.View p2)
    {
        com.yunke.aioutbound.view.login.forget.ForgetPswActivity.setupStep3Listeners$lambda$0$2(p0, p1, p2);
        return;
    }

    public static synthetic void z(com.yunke.aioutbound.view.login.forget.ForgetPswActivity p0, com.yunke.aioutbound.databinding.ActivityLoginForgetPswBinding p1, android.widget.CompoundButton p2, boolean p3)
    {
        com.yunke.aioutbound.view.login.forget.ForgetPswActivity.setupStep3Listeners$lambda$0$1(p0, p1, p2, p3);
        return;
    }

    public void initData()
    {
        com.yunke.aioutbound.view.login.forget.ForgetViewModel v0_1 = ((com.yunke.aioutbound.view.login.forget.ForgetViewModel) this.viewModel());
        if (v0_1 != null) {
            android.content.Context v1 = this.getApplicationContext();
            v1.getClass();
            v0_1.loadData(v1);
        }
        this.initCodeInputs();
        this.showStep1();
        return;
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
        this.setupCodeInputListeners();
        this.setupStep1Listeners();
        this.setupStep2Listeners();
        this.setupStep3Listeners();
        this.setupBackButton();
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_6 = ((com.yunke.aioutbound.view.login.forget.ForgetViewModel) this.viewModel());
        if (v0_6 != null) {
            androidx.lifecycle.MutableLiveData v0_8 = v0_6.a;
            if (v0_8 != null) {
                v0_8.observe(this, new z(25, new cm1(0, this)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.login.forget.ForgetViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.b;
            if (v0_2 != null) {
                v0_2.observe(this, new z(25, new cm1(1, this)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_5 = ((com.yunke.aioutbound.view.login.forget.ForgetViewModel) this.viewModel());
        if (v0_5 != null) {
            androidx.lifecycle.MutableLiveData v0_7 = v0_5.c;
            if (v0_7 != null) {
                v0_7.observe(this, new z(25, new cm1(2, this)));
            }
        }
        return;
    }
}

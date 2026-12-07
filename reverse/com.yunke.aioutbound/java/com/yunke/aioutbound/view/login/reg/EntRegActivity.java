package com.yunke.aioutbound.view.login.reg;
public final class EntRegActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    public static final xf1 Companion = None;
    public static final String EXTRA_PHONE = "phone";
    private String companyCode;
    private android.os.CountDownTimer countDownTimer;
    private boolean isCountingDown;
    private String name;
    private String phone;

    static EntRegActivity()
    {
        com.yunke.aioutbound.view.login.reg.EntRegActivity.Companion = new xf1();
        return;
    }

    public EntRegActivity()
    {
        this.phone = "";
        this.companyCode = "";
        this.name = "";
        return;
    }

    public static final synthetic android.content.Context access$getContext(com.yunke.aioutbound.view.login.reg.EntRegActivity p0)
    {
        return p0.getContext();
    }

    public static final synthetic void access$setCountingDown$p(com.yunke.aioutbound.view.login.reg.EntRegActivity p0, boolean p1)
    {
        p0.isCountingDown = p1;
        return;
    }

    public static final synthetic void access$updateNextButtonState(com.yunke.aioutbound.view.login.reg.EntRegActivity p0)
    {
        p0.updateNextButtonState();
        return;
    }

    public static final synthetic void access$updateRegisterButtonState(com.yunke.aioutbound.view.login.reg.EntRegActivity p0)
    {
        p0.updateRegisterButtonState();
        return;
    }

    private final boolean isInStep1()
    {
        int v1_3 = ((com.yunke.aioutbound.databinding.ActivityRegByEntBinding) this.viewBinding());
        if (v1_3 != 0) {
            int v1_4 = v1_3.clStep1;
            if ((v1_4 != 0) && (v1_4.getVisibility() == 0)) {
                return 1;
            }
        }
        return 0;
    }

    private final boolean isPasswordValid(String p2)
    {
        boolean v1_0 = new kotlin.text.Regex;
        v1_0("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$");
        return v1_0.matches(p2);
    }

    public static synthetic kotlin.Unit l(com.yunke.aioutbound.view.login.reg.EntRegActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.login.reg.EntRegActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic void m(com.yunke.aioutbound.view.login.reg.EntRegActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.login.reg.EntRegActivity.showStep2$lambda$2(p0, p1);
        return;
    }

    public static synthetic void n(com.yunke.aioutbound.view.login.reg.EntRegActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.aioutbound.view.login.reg.EntRegActivity.showStep2$lambda$0(p0, p1, p2);
        return;
    }

    private final void nextStep()
    {
        androidx.lifecycle.MutableLiveData v0_3;
        androidx.lifecycle.MutableLiveData v0_4 = ((com.yunke.aioutbound.databinding.ActivityRegByEntBinding) this.viewBinding());
        int v1_0 = "";
        if (v0_4 == null) {
            v0_3 = "";
        } else {
            androidx.lifecycle.MutableLiveData v0_16 = v0_4.editCompanyCode;
            if (v0_16 == null) {
            } else {
                androidx.lifecycle.MutableLiveData v0_23 = v0_16.getText();
                if (v0_23 == null) {
                } else {
                    androidx.lifecycle.MutableLiveData v0_1 = v0_23.toString();
                    if (v0_1 == null) {
                    } else {
                        v0_3 = kotlin.text.StringsKt.trim(v0_1).toString();
                        if (v0_3 == null) {
                        }
                    }
                }
            }
        }
        this.companyCode = v0_3;
        androidx.lifecycle.MutableLiveData v0_6 = ((com.yunke.aioutbound.databinding.ActivityRegByEntBinding) this.viewBinding());
        if (v0_6 != null) {
            androidx.lifecycle.MutableLiveData v0_7 = v0_6.editName;
            if (v0_7 != null) {
                androidx.lifecycle.MutableLiveData v0_8 = v0_7.getText();
                if (v0_8 != null) {
                    androidx.lifecycle.MutableLiveData v0_9 = v0_8.toString();
                    if (v0_9 != null) {
                        androidx.lifecycle.MutableLiveData v0_11 = kotlin.text.StringsKt.trim(v0_9).toString();
                        if (v0_11 != null) {
                            v1_0 = v0_11;
                        }
                    }
                }
            }
        }
        this.name = v1_0;
        if (!kotlin.text.StringsKt.isBlank(this.companyCode)) {
            if (!kotlin.text.StringsKt.isBlank(this.name)) {
                this.showStep2();
                return;
            } else {
                androidx.lifecycle.MutableLiveData v0_18 = ((com.yunke.aioutbound.view.login.reg.EntRegViewModel) this.viewModel());
                if (v0_18 != null) {
                    androidx.lifecycle.MutableLiveData v0_19 = v0_18.getToastLd();
                    if (v0_19 != null) {
                        v0_19.postValue(this.getString(com.yunke.lib_common.R$string.reg_please_input_name));
                    }
                }
            }
        } else {
            androidx.lifecycle.MutableLiveData v0_21 = ((com.yunke.aioutbound.view.login.reg.EntRegViewModel) this.viewModel());
            if (v0_21 != null) {
                androidx.lifecycle.MutableLiveData v0_22 = v0_21.getToastLd();
                if (v0_22 != null) {
                    v0_22.postValue(this.getString(com.yunke.lib_common.R$string.reg_please_input_company_code));
                    return;
                }
            }
        }
        return;
    }

    public static synthetic void o(com.yunke.aioutbound.view.login.reg.EntRegActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.login.reg.EntRegActivity.setListener$lambda$0(p0, p1);
        return;
    }

    public static synthetic void p(com.yunke.aioutbound.view.login.reg.EntRegActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.aioutbound.view.login.reg.EntRegActivity.showStep2$lambda$1(p0, p1, p2);
        return;
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.login.reg.EntRegActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.login.reg.EntRegActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic kotlin.Unit r(com.yunke.aioutbound.view.login.reg.EntRegActivity p0, String p1, String p2)
    {
        return com.yunke.aioutbound.view.login.reg.EntRegActivity.register$lambda$0(p0, p1, p2);
    }

    private final void register()
    {
        com.yunke.aioutbound.databinding.ActivityRegByEntBinding v4;
        com.yunke.module_base.vm.BaseViewModel v0_14 = ((com.yunke.aioutbound.databinding.ActivityRegByEntBinding) this.viewBinding());
        int v1_4 = "";
        if (v0_14 == null) {
            v4 = "";
        } else {
            com.yunke.module_base.vm.BaseViewModel v0_27 = v0_14.editCodeStep2;
            if (v0_27 == null) {
            } else {
                com.yunke.module_base.vm.BaseViewModel v0_38 = v0_27.getText();
                if (v0_38 == null) {
                } else {
                    com.yunke.module_base.vm.BaseViewModel v0_4 = v0_38.toString();
                    if (v0_4 == null) {
                    } else {
                        com.yunke.module_base.vm.BaseViewModel v0_13 = kotlin.text.StringsKt.trim(v0_4).toString();
                        if (v0_13 != null) {
                            v4 = v0_13;
                        }
                    }
                }
            }
        }
        boolean v7;
        com.yunke.module_base.vm.BaseViewModel v0_16 = ((com.yunke.aioutbound.databinding.ActivityRegByEntBinding) this.viewBinding());
        if (v0_16 == null) {
            v7 = "";
        } else {
            com.yunke.module_base.vm.BaseViewModel v0_17 = v0_16.editPass;
            if (v0_17 == null) {
            } else {
                com.yunke.module_base.vm.BaseViewModel v0_18 = v0_17.getText();
                if (v0_18 == null) {
                } else {
                    com.yunke.module_base.vm.BaseViewModel v0_19 = v0_18.toString();
                    if (v0_19 == null) {
                    } else {
                        com.yunke.module_base.vm.BaseViewModel v0_21 = kotlin.text.StringsKt.trim(v0_19).toString();
                        if (v0_21 != null) {
                            v7 = v0_21;
                        }
                    }
                }
            }
        }
        com.yunke.module_base.vm.BaseViewModel v0_23 = ((com.yunke.aioutbound.databinding.ActivityRegByEntBinding) this.viewBinding());
        if (v0_23 != null) {
            com.yunke.module_base.vm.BaseViewModel v0_24 = v0_23.editPassAgain;
            if (v0_24 != null) {
                com.yunke.module_base.vm.BaseViewModel v0_25 = v0_24.getText();
                if (v0_25 != null) {
                    com.yunke.module_base.vm.BaseViewModel v0_26 = v0_25.toString();
                    if (v0_26 != null) {
                        com.yunke.module_base.vm.BaseViewModel v0_29 = kotlin.text.StringsKt.trim(v0_26).toString();
                        if (v0_29 != null) {
                            v1_4 = v0_29;
                        }
                    }
                }
            }
        }
        com.yunke.module_base.vm.BaseViewModel v0_31 = ((com.yunke.aioutbound.databinding.ActivityRegByEntBinding) this.viewBinding());
        com.yunke.aioutbound.view.login.reg.EntRegViewModel v2_0 = 0;
        if (v0_31 != null) {
            com.yunke.module_base.vm.BaseViewModel v0_32 = v0_31.checkbox;
            if ((v0_32 != null) && (v0_32.isChecked() == 1)) {
                v2_0 = 1;
            }
        }
        if (!kotlin.text.StringsKt.isBlank(v4)) {
            if (!kotlin.text.StringsKt.isBlank(v7)) {
                if (this.isPasswordValid(v7)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v7, v1_4)) {
                        if (v2_0 != null) {
                            com.yunke.aioutbound.view.login.reg.EntRegViewModel v2_2 = ((com.yunke.aioutbound.view.login.reg.EntRegViewModel) this.viewModel());
                            if (v2_2 != null) {
                                v2_2.b(this.phone, v4, this.companyCode, this.name, v7);
                            }
                        } else {
                            x8.b(this, new b70(this, v4, v7, 1));
                            return;
                        }
                    } else {
                        com.yunke.module_base.vm.BaseViewModel v0_43 = ((com.yunke.aioutbound.view.login.reg.EntRegViewModel) this.viewModel());
                        if (v0_43 != null) {
                            com.yunke.module_base.vm.BaseViewModel v0_1 = v0_43.getToastLd();
                            if (v0_1 != null) {
                                v0_1.postValue(this.getString(com.yunke.lib_common.R$string.reg_password_not_match));
                                return;
                            }
                        }
                    }
                } else {
                    com.yunke.module_base.vm.BaseViewModel v0_3 = ((com.yunke.aioutbound.view.login.reg.EntRegViewModel) this.viewModel());
                    if (v0_3 != null) {
                        com.yunke.module_base.vm.BaseViewModel v0_5 = v0_3.getToastLd();
                        if (v0_5 != null) {
                            v0_5.postValue(this.getString(com.yunke.lib_common.R$string.reg_password_format_error));
                            return;
                        }
                    }
                }
            } else {
                com.yunke.module_base.vm.BaseViewModel v0_7 = ((com.yunke.aioutbound.view.login.reg.EntRegViewModel) this.viewModel());
                if (v0_7 != null) {
                    com.yunke.module_base.vm.BaseViewModel v0_8 = v0_7.getToastLd();
                    if (v0_8 != null) {
                        v0_8.postValue(this.getString(com.yunke.lib_common.R$string.reg_please_input_password));
                        return;
                    }
                }
            }
        } else {
            com.yunke.module_base.vm.BaseViewModel v0_10 = ((com.yunke.aioutbound.view.login.reg.EntRegViewModel) this.viewModel());
            if (v0_10 != null) {
                com.yunke.module_base.vm.BaseViewModel v0_11 = v0_10.getToastLd();
                if (v0_11 != null) {
                    v0_11.postValue(this.getContext().getString(com.yunke.lib_common.R$string.login_input_code_error));
                    return;
                }
            }
        }
        return;
    }

    private static final kotlin.Unit register$lambda$0(com.yunke.aioutbound.view.login.reg.EntRegActivity p7, String p8, String p9)
    {
        com.yunke.aioutbound.view.login.reg.EntRegViewModel v1_1 = ((com.yunke.aioutbound.view.login.reg.EntRegViewModel) p7.viewModel());
        if (v1_1 != null) {
            v1_1.b(p7.phone, p8, p7.companyCode, p7.name, p9);
        }
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic void s(com.yunke.aioutbound.view.login.reg.EntRegActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.login.reg.EntRegActivity.setListener$lambda$1(p0, p1);
        return;
    }

    private final void setAgreementText()
    {
        androidx.appcompat.widget.AppCompatTextView v1_2 = ((com.yunke.aioutbound.databinding.ActivityRegByEntBinding) this.viewBinding());
        if (v1_2 != null) {
            androidx.appcompat.widget.AppCompatTextView v1_3 = v1_2.tvText;
            if (v1_3 != null) {
                x8.a(v1_3, 0, 0, 0, 0);
            }
        }
        return;
    }

    private static final void setListener$lambda$0(com.yunke.aioutbound.view.login.reg.EntRegActivity p0, android.view.View p1)
    {
        if (p0.isInStep1()) {
            p0.finish();
            return;
        } else {
            p0.showStep1();
            return;
        }
    }

    private static final void setListener$lambda$1(com.yunke.aioutbound.view.login.reg.EntRegActivity p0, android.view.View p1)
    {
        p0.nextStep();
        return;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.login.reg.EntRegActivity p0, Boolean p1)
    {
        if (p1.booleanValue()) {
            int v1_8 = ((com.yunke.aioutbound.databinding.ActivityRegByEntBinding) p0.viewBinding());
            if (v1_8 != 0) {
                int v1_9 = v1_8.clStep1;
                if ((v1_9 != 0) && (v1_9.getVisibility() == 0)) {
                    p0.startCountDown();
                    return kotlin.Unit.INSTANCE;
                }
            }
            int v1_4 = ((com.yunke.aioutbound.databinding.ActivityRegByEntBinding) p0.viewBinding());
            if (v1_4 != 0) {
                int v1_5 = v1_4.clStep2;
                if ((v1_5 != 0) && (v1_5.getVisibility() == 0)) {
                    p0.startCountDown();
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.login.reg.EntRegActivity p2, Boolean p3)
    {
        if (p3.booleanValue()) {
            android.content.Context v3_2 = p2.getTAG();
            v3_2.getClass();
            com.yunke.lib_common.util.LogUtil.i(v3_2, "注册成功，跳转到主页");
            android.content.Context v3_3 = p2.getContext();
            v3_3.getClass();
            com.alibaba.android.arouter.launcher.ARouter.getInstance().build("/App/MainActivity").with(0).navigation(v3_3);
            p2.finish();
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void showStep1()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_4 = ((com.yunke.aioutbound.databinding.ActivityRegByEntBinding) this.viewBinding());
        if (v0_4 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_11 = v0_4.saleTitle;
            if (v0_11 != null) {
                v0_11.setText(this.getString(com.yunke.lib_common.R$string.reg_ent_step_1));
            }
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_2 = ((com.yunke.aioutbound.databinding.ActivityRegByEntBinding) this.viewBinding());
        if (v0_2 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_3 = v0_2.tvTitle;
            if (v0_3 != null) {
                v0_3.setText(this.getString(com.yunke.lib_common.R$string.reg_ent_title));
            }
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_6 = ((com.yunke.aioutbound.databinding.ActivityRegByEntBinding) this.viewBinding());
        if (v0_6 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_7 = v0_6.clStep1;
            if (v0_7 != null) {
                v0_7.setVisibility(0);
            }
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_9 = ((com.yunke.aioutbound.databinding.ActivityRegByEntBinding) this.viewBinding());
        if (v0_9 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v0_10 = v0_9.clStep2;
            if (v0_10 != null) {
                v0_10.setVisibility(8);
            }
        }
        this.updateNextButtonState();
        return;
    }

    private final void showStep2()
    {
        androidx.appcompat.widget.AppCompatEditText v0_7 = ((com.yunke.aioutbound.databinding.ActivityRegByEntBinding) this.viewBinding());
        if (v0_7 != null) {
            androidx.appcompat.widget.AppCompatEditText v0_16 = v0_7.saleTitle;
            if (v0_16 != null) {
                v0_16.setText(this.getString(com.yunke.lib_common.R$string.reg_ent_step_2));
            }
        }
        androidx.appcompat.widget.AppCompatEditText v0_5 = ((com.yunke.aioutbound.databinding.ActivityRegByEntBinding) this.viewBinding());
        if (v0_5 != null) {
            androidx.appcompat.widget.AppCompatEditText v0_6 = v0_5.tvTitle;
            if (v0_6 != null) {
                v0_6.setText(this.getString(com.yunke.lib_common.R$string.reg_set_password_title));
            }
        }
        androidx.appcompat.widget.AppCompatEditText v0_9 = ((com.yunke.aioutbound.databinding.ActivityRegByEntBinding) this.viewBinding());
        if (v0_9 != null) {
            androidx.appcompat.widget.AppCompatEditText v0_10 = v0_9.clStep1;
            if (v0_10 != null) {
                v0_10.setVisibility(8);
            }
        }
        androidx.appcompat.widget.AppCompatEditText v0_12 = ((com.yunke.aioutbound.databinding.ActivityRegByEntBinding) this.viewBinding());
        if (v0_12 != null) {
            androidx.appcompat.widget.AppCompatEditText v0_13 = v0_12.clStep2;
            if (v0_13 != null) {
                v0_13.setVisibility(0);
            }
        }
        androidx.appcompat.widget.AppCompatEditText v0_15 = ((com.yunke.aioutbound.databinding.ActivityRegByEntBinding) this.viewBinding());
        if (v0_15 != null) {
            androidx.appcompat.widget.AppCompatEditText v0_17 = v0_15.cbShowPsw;
            if (v0_17 != null) {
                v0_17.setOnCheckedChangeListener(new vf1(this, 0));
            }
        }
        androidx.appcompat.widget.AppCompatEditText v0_19 = ((com.yunke.aioutbound.databinding.ActivityRegByEntBinding) this.viewBinding());
        if (v0_19 != null) {
            androidx.appcompat.widget.AppCompatEditText v0_20 = v0_19.cbShowAginPsw;
            if (v0_20 != null) {
                v0_20.setOnCheckedChangeListener(new vf1(this, 1));
            }
        }
        androidx.appcompat.widget.AppCompatEditText v0_22 = ((com.yunke.aioutbound.databinding.ActivityRegByEntBinding) this.viewBinding());
        if (v0_22 != null) {
            androidx.appcompat.widget.AppCompatEditText v0_23 = v0_22.clAgreement;
            if (v0_23 != null) {
                v0_23.setOnClickListener(new uf1(this, 2));
            }
        }
        androidx.appcompat.widget.AppCompatEditText v0_25 = ((com.yunke.aioutbound.databinding.ActivityRegByEntBinding) this.viewBinding());
        if (v0_25 != null) {
            androidx.appcompat.widget.AppCompatEditText v0_26 = v0_25.tvReg;
            if (v0_26 != null) {
                v0_26.setOnClickListener(new uf1(this, 3));
            }
        }
        androidx.appcompat.widget.AppCompatEditText v0_28 = ((com.yunke.aioutbound.databinding.ActivityRegByEntBinding) this.viewBinding());
        if (v0_28 != null) {
            androidx.appcompat.widget.AppCompatEditText v0_29 = v0_28.editPass;
            if (v0_29 != null) {
                v0_29.addTextChangedListener(new yf1(this, 2));
            }
        }
        androidx.appcompat.widget.AppCompatEditText v0_31 = ((com.yunke.aioutbound.databinding.ActivityRegByEntBinding) this.viewBinding());
        if (v0_31 != null) {
            androidx.appcompat.widget.AppCompatEditText v0_32 = v0_31.editPassAgain;
            if (v0_32 != null) {
                v0_32.addTextChangedListener(new yf1(this, 3));
            }
        }
        androidx.appcompat.widget.AppCompatEditText v0_34 = ((com.yunke.aioutbound.databinding.ActivityRegByEntBinding) this.viewBinding());
        if (v0_34 != null) {
            androidx.appcompat.widget.AppCompatEditText v0_35 = v0_34.tvGetCodeStep2;
            if (v0_35 != null) {
                v0_35.setOnClickListener(new uf1(this, 4));
            }
        }
        androidx.appcompat.widget.AppCompatEditText v0_2 = ((com.yunke.aioutbound.databinding.ActivityRegByEntBinding) this.viewBinding());
        if (v0_2 != null) {
            androidx.appcompat.widget.AppCompatEditText v0_3 = v0_2.editCodeStep2;
            if (v0_3 != null) {
                v0_3.addTextChangedListener(new yf1(this, 4));
            }
        }
        this.setAgreementText();
        return;
    }

    private static final void showStep2$lambda$0(com.yunke.aioutbound.view.login.reg.EntRegActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        int v1_2;
        int v1_1 = ((com.yunke.aioutbound.databinding.ActivityRegByEntBinding) p0.viewBinding());
        if (v1_1 == 0) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.editPass;
        }
        p0.togglePasswordVisibility(v1_2, p2);
        return;
    }

    private static final void showStep2$lambda$1(com.yunke.aioutbound.view.login.reg.EntRegActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        int v1_2;
        int v1_1 = ((com.yunke.aioutbound.databinding.ActivityRegByEntBinding) p0.viewBinding());
        if (v1_1 == 0) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.editPassAgain;
        }
        p0.togglePasswordVisibility(v1_2, p2);
        return;
    }

    private static final void showStep2$lambda$2(com.yunke.aioutbound.view.login.reg.EntRegActivity p0, android.view.View p1)
    {
        int v0_3;
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityRegByEntBinding) p0.viewBinding());
        if (v0_2 == 0) {
            v0_3 = 0;
        } else {
            v0_3 = v0_2.checkbox;
        }
        if (v0_3 != 0) {
            v0_3.setChecked((v0_3.isChecked() ^ 1));
        }
        return;
    }

    private static final void showStep2$lambda$3(com.yunke.aioutbound.view.login.reg.EntRegActivity p0, android.view.View p1)
    {
        p0.register();
        return;
    }

    private static final void showStep2$lambda$4(com.yunke.aioutbound.view.login.reg.EntRegActivity p10, android.view.View p11)
    {
        if (!kotlin.text.StringsKt.isBlank(p10.phone)) {
            int v0_4 = ((com.yunke.aioutbound.view.login.reg.EntRegViewModel) p10.viewModel());
            if (v0_4 != 0) {
                int v10_8 = p10.phone;
                v10_8.getClass();
                String v11_1 = v0_4.getContext();
                v11_1.getClass();
                if (com.yunke.lib_common.util.NetworkManager.INSTANCE.isNetworkAvailable(v11_1)) {
                    if (!kotlin.text.StringsKt.isBlank(v10_8)) {
                        ag1 v1_4 = new ag1(v10_8, "Register", 0);
                        u v2_2 = new u(12, v0_4, v11_1);
                        q81 v3_2 = new q81(3);
                        String v5 = v11_1.getString(com.yunke.lib_common.R$string.login_sending);
                        v5.getClass();
                        com.yunke.module_base.vm.BaseViewModel.httpRequest$default(v0_4, v1_4, v2_2, v3_2, 1, v5, 0, 0, 96, 0);
                    } else {
                        v0_4.getToastLd().postValue(v11_1.getString(com.yunke.lib_common.R$string.login_input_phone_error));
                        return;
                    }
                } else {
                    v0_4.getToastLd().postValue(v11_1.getString(com.yunke.lib_common.R$string.login_network_error));
                    return;
                }
            }
        } else {
            String v11_7 = ((com.yunke.aioutbound.view.login.reg.EntRegViewModel) p10.viewModel());
            if (v11_7 != null) {
                String v11_8 = v11_7.getToastLd();
                if (v11_8 != null) {
                    v11_8.postValue(p10.getContext().getString(com.yunke.lib_common.R$string.login_input_phone_error));
                    return;
                }
            }
        }
        return;
    }

    private final void startCountDown()
    {
        if (!this.isCountingDown) {
            int v0_4;
            this.isCountingDown = 1;
            int v0_3 = ((com.yunke.aioutbound.databinding.ActivityRegByEntBinding) this.viewBinding());
            if (v0_3 == 0) {
                v0_4 = 0;
            } else {
                v0_4 = v0_3.tvGetCodeStep2;
            }
            if (v0_4 != 0) {
                v0_4.setEnabled(0);
            }
            zf1 v1_2 = new zf1(v0_4, this);
            this.countDownTimer = v1_2;
            v1_2.start();
            return;
        } else {
            return;
        }
    }

    public static synthetic void t(com.yunke.aioutbound.view.login.reg.EntRegActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.login.reg.EntRegActivity.showStep2$lambda$3(p0, p1);
        return;
    }

    private final void togglePasswordVisibility(android.widget.EditText p3, boolean p4)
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

    public static synthetic void u(com.yunke.aioutbound.view.login.reg.EntRegActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.login.reg.EntRegActivity.showStep2$lambda$4(p0, p1);
        return;
    }

    private final void updateNextButtonState()
    {
        int v0_1;
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityRegByEntBinding) this.viewBinding());
        String v1 = "";
        if (v0_2 == 0) {
            v0_1 = "";
        } else {
            int v0_6 = v0_2.editCompanyCode;
            if (v0_6 == 0) {
            } else {
                int v0_7 = v0_6.getText();
                if (v0_7 == 0) {
                } else {
                    v0_1 = v0_7.toString();
                    if (v0_1 == 0) {
                    }
                }
            }
        }
        String v2_1 = ((com.yunke.aioutbound.databinding.ActivityRegByEntBinding) this.viewBinding());
        if (v2_1 != null) {
            String v2_2 = v2_1.editName;
            if (v2_2 != null) {
                String v2_3 = v2_2.getText();
                if (v2_3 != null) {
                    String v2_4 = v2_3.toString();
                    if (v2_4 != null) {
                        v1 = v2_4;
                    }
                }
            }
        }
        androidx.appcompat.widget.AppCompatTextView v3_2 = ((com.yunke.aioutbound.databinding.ActivityRegByEntBinding) this.viewBinding());
        if (v3_2 != null) {
            androidx.appcompat.widget.AppCompatTextView v3_3 = v3_2.tvNextStep;
            if (v3_3 != null) {
                if ((v0_1.length() <= 0) || (v1.length() <= 0)) {
                    int v0_5 = 0;
                } else {
                    v0_5 = 1;
                }
                v3_3.setEnabled(v0_5);
            }
        }
        return;
    }

    private final void updateRegisterButtonState()
    {
        int v0_1;
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityRegByEntBinding) this.viewBinding());
        String v1 = "";
        if (v0_2 == 0) {
            v0_1 = "";
        } else {
            int v0_4 = v0_2.editCodeStep2;
            if (v0_4 == 0) {
            } else {
                int v0_8 = v0_4.getText();
                if (v0_8 == 0) {
                } else {
                    v0_1 = v0_8.toString();
                    if (v0_1 == 0) {
                    }
                }
            }
        }
        String v2_4;
        String v2_1 = ((com.yunke.aioutbound.databinding.ActivityRegByEntBinding) this.viewBinding());
        if (v2_1 == null) {
            v2_4 = "";
        } else {
            String v2_2 = v2_1.editPass;
            if (v2_2 == null) {
            } else {
                String v2_3 = v2_2.getText();
                if (v2_3 == null) {
                } else {
                    v2_4 = v2_3.toString();
                    if (v2_4 == null) {
                    }
                }
            }
        }
        String v3_1 = ((com.yunke.aioutbound.databinding.ActivityRegByEntBinding) this.viewBinding());
        if (v3_1 != null) {
            String v3_2 = v3_1.editPassAgain;
            if (v3_2 != null) {
                String v3_3 = v3_2.getText();
                if (v3_3 != null) {
                    String v3_4 = v3_3.toString();
                    if (v3_4 != null) {
                        v1 = v3_4;
                    }
                }
            }
        }
        androidx.appcompat.widget.AppCompatTextView v4_2 = ((com.yunke.aioutbound.databinding.ActivityRegByEntBinding) this.viewBinding());
        if (v4_2 != null) {
            androidx.appcompat.widget.AppCompatTextView v4_3 = v4_2.tvReg;
            if (v4_3 != null) {
                if ((v0_1.length() <= 0) || ((v2_4.length() <= 0) || (v1.length() <= 0))) {
                    int v0_7 = 0;
                } else {
                    v0_7 = 1;
                }
                v4_3.setEnabled(v0_7);
            }
        }
        return;
    }

    public void initData()
    {
        String v0_2 = ((com.yunke.aioutbound.view.login.reg.EntRegViewModel) this.viewModel());
        if (v0_2 != null) {
            String v1_1 = this.getApplicationContext();
            v1_1.getClass();
            v0_2.loadData(v1_1);
        }
        String v0_1 = this.getIntent().getStringExtra("phone");
        if (v0_1 == null) {
            v0_1 = "";
        }
        this.phone = v0_1;
        this.showStep1();
        return;
    }

    public void onBackPressed()
    {
        if (this.isInStep1()) {
            super.onBackPressed();
            return;
        } else {
            this.showStep1();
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
        androidx.appcompat.widget.AppCompatEditText v0_4 = ((com.yunke.aioutbound.databinding.ActivityRegByEntBinding) this.viewBinding());
        if (v0_4 != null) {
            androidx.appcompat.widget.AppCompatEditText v0_11 = v0_4.ibBack;
            if (v0_11 != null) {
                v0_11.setOnClickListener(new uf1(this, 0));
            }
        }
        androidx.appcompat.widget.AppCompatEditText v0_2 = ((com.yunke.aioutbound.databinding.ActivityRegByEntBinding) this.viewBinding());
        if (v0_2 != null) {
            androidx.appcompat.widget.AppCompatEditText v0_3 = v0_2.tvNextStep;
            if (v0_3 != null) {
                v0_3.setOnClickListener(new uf1(this, 1));
            }
        }
        androidx.appcompat.widget.AppCompatEditText v0_6 = ((com.yunke.aioutbound.databinding.ActivityRegByEntBinding) this.viewBinding());
        if (v0_6 != null) {
            androidx.appcompat.widget.AppCompatEditText v0_7 = v0_6.editCompanyCode;
            if (v0_7 != null) {
                v0_7.addTextChangedListener(new yf1(this, 0));
            }
        }
        androidx.appcompat.widget.AppCompatEditText v0_9 = ((com.yunke.aioutbound.databinding.ActivityRegByEntBinding) this.viewBinding());
        if (v0_9 != null) {
            androidx.appcompat.widget.AppCompatEditText v0_10 = v0_9.editName;
            if (v0_10 != null) {
                v0_10.addTextChangedListener(new yf1(this, 1));
            }
        }
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_4 = ((com.yunke.aioutbound.view.login.reg.EntRegViewModel) this.viewModel());
        if (v0_4 != null) {
            androidx.lifecycle.MutableLiveData v0_5 = v0_4.a;
            if (v0_5 != null) {
                v0_5.observe(this, new z(23, new wf1(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.login.reg.EntRegViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.b;
            if (v0_2 != null) {
                v0_2.observe(this, new z(23, new wf1(this, 1)));
            }
        }
        return;
    }
}

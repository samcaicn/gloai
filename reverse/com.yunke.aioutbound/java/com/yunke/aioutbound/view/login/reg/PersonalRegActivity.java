package com.yunke.aioutbound.view.login.reg;
public final class PersonalRegActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    public static final ta3 Companion = None;
    public static final String EXTRA_PHONE = "phone";
    private android.os.CountDownTimer countDownTimer;
    private boolean isCountingDown;
    private String phone;

    static PersonalRegActivity()
    {
        com.yunke.aioutbound.view.login.reg.PersonalRegActivity.Companion = new ta3();
        return;
    }

    public PersonalRegActivity()
    {
        this.phone = "";
        return;
    }

    public static final synthetic android.content.Context access$getContext(com.yunke.aioutbound.view.login.reg.PersonalRegActivity p0)
    {
        return p0.getContext();
    }

    public static final synthetic void access$setCountingDown$p(com.yunke.aioutbound.view.login.reg.PersonalRegActivity p0, boolean p1)
    {
        p0.isCountingDown = p1;
        return;
    }

    public static final synthetic void access$updateRegisterButtonState(com.yunke.aioutbound.view.login.reg.PersonalRegActivity p0)
    {
        p0.updateRegisterButtonState();
        return;
    }

    public static final synthetic com.yunke.aioutbound.databinding.ActivityRegByPersonalBinding access$viewBinding(com.yunke.aioutbound.view.login.reg.PersonalRegActivity p0)
    {
        return ((com.yunke.aioutbound.databinding.ActivityRegByPersonalBinding) p0.viewBinding());
    }

    private final boolean isPasswordValid(String p2)
    {
        boolean v1_0 = new kotlin.text.Regex;
        v1_0("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&.])[A-Za-z\\d@$!%*?&.]{8,}$");
        return v1_0.matches(p2);
    }

    public static synthetic kotlin.Unit l(com.yunke.aioutbound.view.login.reg.PersonalRegActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.login.reg.PersonalRegActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic void m(com.yunke.aioutbound.view.login.reg.PersonalRegActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.aioutbound.view.login.reg.PersonalRegActivity.setListener$lambda$2(p0, p1, p2);
        return;
    }

    public static synthetic void n(com.yunke.aioutbound.view.login.reg.PersonalRegActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.login.reg.PersonalRegActivity.setListener$lambda$4(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.login.reg.PersonalRegActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.login.reg.PersonalRegActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic void p(com.yunke.aioutbound.view.login.reg.PersonalRegActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.login.reg.PersonalRegActivity.setListener$lambda$5(p0, p1);
        return;
    }

    public static synthetic void q(com.yunke.aioutbound.view.login.reg.PersonalRegActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.login.reg.PersonalRegActivity.setListener$lambda$0(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit r(com.yunke.aioutbound.view.login.reg.PersonalRegActivity p0, String p1, String p2, String p3, String p4)
    {
        return com.yunke.aioutbound.view.login.reg.PersonalRegActivity.register$lambda$0(p0, p1, p2, p3, p4);
    }

    private final void register()
    {
        com.yunke.aioutbound.databinding.ActivityRegByPersonalBinding v5;
        String v0_28 = ((com.yunke.aioutbound.databinding.ActivityRegByPersonalBinding) this.viewBinding());
        int v1_5 = "";
        if (v0_28 == null) {
            v5 = "";
        } else {
            String v0_41 = v0_28.editCompanyCode;
            if (v0_41 == null) {
            } else {
                String v0_53 = v0_41.getText();
                if (v0_53 == null) {
                } else {
                    String v0_5 = v0_53.toString();
                    if (v0_5 == null) {
                    } else {
                        String v0_18 = kotlin.text.StringsKt.trim(v0_5).toString();
                        if (v0_18 != null) {
                            v5 = v0_18;
                        }
                    }
                }
            }
        }
        com.yunke.aioutbound.databinding.ActivityRegByPersonalBinding v6;
        String v0_30 = ((com.yunke.aioutbound.databinding.ActivityRegByPersonalBinding) this.viewBinding());
        if (v0_30 == null) {
            v6 = "";
        } else {
            String v0_31 = v0_30.editName;
            if (v0_31 == null) {
            } else {
                String v0_32 = v0_31.getText();
                if (v0_32 == null) {
                } else {
                    String v0_33 = v0_32.toString();
                    if (v0_33 == null) {
                    } else {
                        String v0_35 = kotlin.text.StringsKt.trim(v0_33).toString();
                        if (v0_35 != null) {
                            v6 = v0_35;
                        }
                    }
                }
            }
        }
        com.yunke.aioutbound.databinding.ActivityRegByPersonalBinding v4;
        String v0_37 = ((com.yunke.aioutbound.databinding.ActivityRegByPersonalBinding) this.viewBinding());
        if (v0_37 == null) {
            v4 = "";
        } else {
            String v0_38 = v0_37.editCode;
            if (v0_38 == null) {
            } else {
                String v0_39 = v0_38.getText();
                if (v0_39 == null) {
                } else {
                    String v0_40 = v0_39.toString();
                    if (v0_40 == null) {
                    } else {
                        String v0_43 = kotlin.text.StringsKt.trim(v0_40).toString();
                        if (v0_43 != null) {
                            v4 = v0_43;
                        }
                    }
                }
            }
        }
        boolean v7;
        String v0_45 = ((com.yunke.aioutbound.databinding.ActivityRegByPersonalBinding) this.viewBinding());
        if (v0_45 == null) {
            v7 = "";
        } else {
            String v0_46 = v0_45.editPass;
            if (v0_46 == null) {
            } else {
                String v0_47 = v0_46.getText();
                if (v0_47 == null) {
                } else {
                    String v0_48 = v0_47.toString();
                    if (v0_48 == null) {
                    } else {
                        String v0_50 = kotlin.text.StringsKt.trim(v0_48).toString();
                        if (v0_50 != null) {
                            v7 = v0_50;
                        }
                    }
                }
            }
        }
        String v0_52 = ((com.yunke.aioutbound.databinding.ActivityRegByPersonalBinding) this.viewBinding());
        if (v0_52 != null) {
            String v0_54 = v0_52.editPassAgain;
            if (v0_54 != null) {
                String v0_55 = v0_54.getText();
                if (v0_55 != null) {
                    String v0_56 = v0_55.toString();
                    if (v0_56 != null) {
                        String v0_58 = kotlin.text.StringsKt.trim(v0_56).toString();
                        if (v0_58 != null) {
                            v1_5 = v0_58;
                        }
                    }
                }
            }
        }
        String v0_60 = ((com.yunke.aioutbound.databinding.ActivityRegByPersonalBinding) this.viewBinding());
        ar v2_0 = 0;
        if (v0_60 != null) {
            String v0_1 = v0_60.checkbox;
            if ((v0_1 != null) && (v0_1.isChecked() == 1)) {
                v2_0 = 1;
            }
        }
        if (!kotlin.text.StringsKt.isBlank(this.phone)) {
            if (!kotlin.text.StringsKt.isBlank(v4)) {
                if (!kotlin.text.StringsKt.isBlank(v7)) {
                    if (this.isPasswordValid(v7)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v7, v1_5)) {
                            if (v2_0 != null) {
                                String v8_2 = ((com.yunke.aioutbound.view.login.reg.PersonalRegViewModel) this.viewModel());
                                if (v8_2 != null) {
                                    v8_2.b(this.phone, v4, v6, v7);
                                }
                            } else {
                                x8.b(this, new ar(this, v4, v5, v6, v7));
                                return;
                            }
                        } else {
                            String v0_12 = ((com.yunke.aioutbound.view.login.reg.PersonalRegViewModel) this.viewModel());
                            if (v0_12 != null) {
                                String v0_14 = v0_12.getToastLd();
                                if (v0_14 != null) {
                                    v0_14.postValue(this.getString(com.yunke.lib_common.R$string.reg_password_not_match));
                                    return;
                                }
                            }
                        }
                    } else {
                        String v0_16 = ((com.yunke.aioutbound.view.login.reg.PersonalRegViewModel) this.viewModel());
                        if (v0_16 != null) {
                            String v0_17 = v0_16.getToastLd();
                            if (v0_17 != null) {
                                v0_17.postValue(this.getString(com.yunke.lib_common.R$string.reg_password_format_error));
                                return;
                            }
                        }
                    }
                } else {
                    String v0_20 = ((com.yunke.aioutbound.view.login.reg.PersonalRegViewModel) this.viewModel());
                    if (v0_20 != null) {
                        String v0_21 = v0_20.getToastLd();
                        if (v0_21 != null) {
                            v0_21.postValue(this.getString(com.yunke.lib_common.R$string.reg_please_input_password));
                            return;
                        }
                    }
                }
            } else {
                String v0_23 = ((com.yunke.aioutbound.view.login.reg.PersonalRegViewModel) this.viewModel());
                if (v0_23 != null) {
                    String v0_24 = v0_23.getToastLd();
                    if (v0_24 != null) {
                        v0_24.postValue(this.getContext().getString(com.yunke.lib_common.R$string.login_input_code_error));
                        return;
                    }
                }
            }
        } else {
            String v0_26 = ((com.yunke.aioutbound.view.login.reg.PersonalRegViewModel) this.viewModel());
            if (v0_26 != null) {
                String v0_27 = v0_26.getToastLd();
                if (v0_27 != null) {
                    v0_27.postValue(this.getContext().getString(com.yunke.lib_common.R$string.login_input_phone_error));
                    return;
                }
            }
        }
        return;
    }

    private static final kotlin.Unit register$lambda$0(com.yunke.aioutbound.view.login.reg.PersonalRegActivity p0, String p1, String p2, String p3, String p4)
    {
        com.yunke.aioutbound.view.login.reg.PersonalRegViewModel v2_1 = ((com.yunke.aioutbound.view.login.reg.PersonalRegViewModel) p0.viewModel());
        if (v2_1 != null) {
            v2_1.b(p0.phone, p1, p3, p4);
        }
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic void s(com.yunke.aioutbound.view.login.reg.PersonalRegActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.aioutbound.view.login.reg.PersonalRegActivity.setListener$lambda$1(p0, p1, p2);
        return;
    }

    private final void setAgreementText()
    {
        androidx.appcompat.widget.AppCompatTextView v1_2 = ((com.yunke.aioutbound.databinding.ActivityRegByPersonalBinding) this.viewBinding());
        if (v1_2 != null) {
            androidx.appcompat.widget.AppCompatTextView v1_3 = v1_2.tvText;
            if (v1_3 != null) {
                x8.a(v1_3, 0, 0, 0, 0);
            }
        }
        return;
    }

    private static final void setListener$lambda$0(com.yunke.aioutbound.view.login.reg.PersonalRegActivity p0, android.view.View p1)
    {
        p0.finish();
        return;
    }

    private static final void setListener$lambda$1(com.yunke.aioutbound.view.login.reg.PersonalRegActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        int v1_2;
        int v1_1 = ((com.yunke.aioutbound.databinding.ActivityRegByPersonalBinding) p0.viewBinding());
        if (v1_1 == 0) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.editPass;
        }
        p0.togglePasswordVisibility(v1_2, p2);
        return;
    }

    private static final void setListener$lambda$2(com.yunke.aioutbound.view.login.reg.PersonalRegActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        int v1_2;
        int v1_1 = ((com.yunke.aioutbound.databinding.ActivityRegByPersonalBinding) p0.viewBinding());
        if (v1_1 == 0) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.editPassAgain;
        }
        p0.togglePasswordVisibility(v1_2, p2);
        return;
    }

    private static final void setListener$lambda$3(com.yunke.aioutbound.view.login.reg.PersonalRegActivity p10, android.view.View p11)
    {
        if (!kotlin.text.StringsKt.isBlank(p10.phone)) {
            int v0_4 = ((com.yunke.aioutbound.view.login.reg.PersonalRegViewModel) p10.viewModel());
            if (v0_4 != 0) {
                int v10_8 = p10.phone;
                v10_8.getClass();
                String v11_1 = v0_4.getContext();
                v11_1.getClass();
                if (com.yunke.lib_common.util.NetworkManager.INSTANCE.isNetworkAvailable(v11_1)) {
                    if (!kotlin.text.StringsKt.isBlank(v10_8)) {
                        wa3 v1_4 = new wa3(v10_8, "Register", 0);
                        u v2_2 = new u(18, v0_4, v11_1);
                        m63 v3_2 = new m63(2);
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
            String v11_7 = ((com.yunke.aioutbound.view.login.reg.PersonalRegViewModel) p10.viewModel());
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

    private static final void setListener$lambda$4(com.yunke.aioutbound.view.login.reg.PersonalRegActivity p0, android.view.View p1)
    {
        int v0_3;
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityRegByPersonalBinding) p0.viewBinding());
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

    private static final void setListener$lambda$5(com.yunke.aioutbound.view.login.reg.PersonalRegActivity p0, android.view.View p1)
    {
        p0.register();
        return;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.login.reg.PersonalRegActivity p0, Boolean p1)
    {
        if (p1.booleanValue()) {
            p0.startCountDown();
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.login.reg.PersonalRegActivity p2, Boolean p3)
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

    private final void startCountDown()
    {
        if (!this.isCountingDown) {
            this.isCountingDown = 1;
            va3 v0_5 = ((com.yunke.aioutbound.databinding.ActivityRegByPersonalBinding) this.viewBinding());
            if (v0_5 != null) {
                va3 v0_6 = v0_5.tvGetCode;
                if (v0_6 != null) {
                    v0_6.setEnabled(0);
                }
            }
            va3 v0_2 = new va3(this);
            this.countDownTimer = v0_2;
            v0_2.start();
            return;
        } else {
            return;
        }
    }

    public static synthetic void t(com.yunke.aioutbound.view.login.reg.PersonalRegActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.login.reg.PersonalRegActivity.setListener$lambda$3(p0, p1);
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

    private final void updateRegisterButtonState()
    {
        int v0_1;
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityRegByPersonalBinding) this.viewBinding());
        String v1 = "";
        if (v0_2 == 0) {
            v0_1 = "";
        } else {
            int v0_4 = v0_2.editCode;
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
        String v2_1 = ((com.yunke.aioutbound.databinding.ActivityRegByPersonalBinding) this.viewBinding());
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
        String v3_1 = ((com.yunke.aioutbound.databinding.ActivityRegByPersonalBinding) this.viewBinding());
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
        androidx.appcompat.widget.AppCompatTextView v4_2 = ((com.yunke.aioutbound.databinding.ActivityRegByPersonalBinding) this.viewBinding());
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
        String v0_2 = ((com.yunke.aioutbound.view.login.reg.PersonalRegViewModel) this.viewModel());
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
        this.setAgreementText();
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
        androidx.appcompat.widget.AppCompatEditText v0_4 = ((com.yunke.aioutbound.databinding.ActivityRegByPersonalBinding) this.viewBinding());
        if (v0_4 != null) {
            androidx.appcompat.widget.AppCompatEditText v0_15 = v0_4.ibBack;
            if (v0_15 != null) {
                v0_15.setOnClickListener(new qa3(this, 0));
            }
        }
        androidx.appcompat.widget.AppCompatEditText v0_2 = ((com.yunke.aioutbound.databinding.ActivityRegByPersonalBinding) this.viewBinding());
        if (v0_2 != null) {
            androidx.appcompat.widget.AppCompatEditText v0_3 = v0_2.cbShowPsw;
            if (v0_3 != null) {
                v0_3.setOnCheckedChangeListener(new ra3(this, 0));
            }
        }
        androidx.appcompat.widget.AppCompatEditText v0_6 = ((com.yunke.aioutbound.databinding.ActivityRegByPersonalBinding) this.viewBinding());
        if (v0_6 != null) {
            androidx.appcompat.widget.AppCompatEditText v0_7 = v0_6.cbShowAginPsw;
            if (v0_7 != null) {
                v0_7.setOnCheckedChangeListener(new ra3(this, 1));
            }
        }
        androidx.appcompat.widget.AppCompatEditText v0_9 = ((com.yunke.aioutbound.databinding.ActivityRegByPersonalBinding) this.viewBinding());
        if (v0_9 != null) {
            androidx.appcompat.widget.AppCompatEditText v0_10 = v0_9.tvGetCode;
            if (v0_10 != null) {
                v0_10.setOnClickListener(new qa3(this, 1));
            }
        }
        androidx.appcompat.widget.AppCompatEditText v0_12 = ((com.yunke.aioutbound.databinding.ActivityRegByPersonalBinding) this.viewBinding());
        if (v0_12 != null) {
            androidx.appcompat.widget.AppCompatEditText v0_13 = v0_12.clAgreement;
            if (v0_13 != null) {
                v0_13.setOnClickListener(new qa3(this, 2));
            }
        }
        androidx.appcompat.widget.AppCompatEditText v0_16 = ((com.yunke.aioutbound.databinding.ActivityRegByPersonalBinding) this.viewBinding());
        if (v0_16 != null) {
            androidx.appcompat.widget.AppCompatEditText v0_17 = v0_16.tvReg;
            if (v0_17 != null) {
                v0_17.setOnClickListener(new qa3(this, 3));
            }
        }
        androidx.appcompat.widget.AppCompatEditText v0_19 = ((com.yunke.aioutbound.databinding.ActivityRegByPersonalBinding) this.viewBinding());
        if (v0_19 != null) {
            androidx.appcompat.widget.AppCompatEditText v0_20 = v0_19.editCode;
            if (v0_20 != null) {
                v0_20.addTextChangedListener(new ua3(this, 0));
            }
        }
        androidx.appcompat.widget.AppCompatEditText v0_22 = ((com.yunke.aioutbound.databinding.ActivityRegByPersonalBinding) this.viewBinding());
        if (v0_22 != null) {
            androidx.appcompat.widget.AppCompatEditText v0_23 = v0_22.editPass;
            if (v0_23 != null) {
                v0_23.addTextChangedListener(new ua3(this, 1));
            }
        }
        androidx.appcompat.widget.AppCompatEditText v0_25 = ((com.yunke.aioutbound.databinding.ActivityRegByPersonalBinding) this.viewBinding());
        if (v0_25 != null) {
            androidx.appcompat.widget.AppCompatEditText v0_26 = v0_25.editPassAgain;
            if (v0_26 != null) {
                v0_26.addTextChangedListener(new ua3(this, 2));
            }
        }
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_4 = ((com.yunke.aioutbound.view.login.reg.PersonalRegViewModel) this.viewModel());
        if (v0_4 != null) {
            androidx.lifecycle.MutableLiveData v0_5 = v0_4.a;
            if (v0_5 != null) {
                v0_5.observe(this, new l32(17, new sa3(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.login.reg.PersonalRegViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.b;
            if (v0_2 != null) {
                v0_2.observe(this, new l32(17, new sa3(this, 1)));
            }
        }
        return;
    }
}

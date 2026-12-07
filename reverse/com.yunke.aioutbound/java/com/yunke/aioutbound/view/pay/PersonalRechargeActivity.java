package com.yunke.aioutbound.view.pay;
public final class PersonalRechargeActivity extends com.yunke.module_base.view.activity.ViewModelActivity implements com.yunke.lib_common.listener.OnItemClickListener {
    private double PER_MINUTE_YUAN;
    private final ka3 amountListener;
    private final la3 amountTextWatcher;
    private com.yunke.aioutbound.view.pay.RechargeAmountAdapter mAmountAdapter;
    private com.yunke.aioutbound.view.pay.PersonalRechargeAdapter mPersonalAdapter;
    private com.yunke.aioutbound.view.pay.PayQrCodeDialog payQrCodeDialog;
    private String pendingQrAmountText;

    public PersonalRechargeActivity()
    {
        this.pendingQrAmountText = "";
        this.PER_MINUTE_YUAN = 4594572339843380019;
        this.amountTextWatcher = new la3(this);
        this.amountListener = new ka3(this);
        return;
    }

    public static synthetic kotlin.Unit A(com.yunke.aioutbound.view.pay.PersonalRechargeActivity p0, com.yunke.aioutbound.bean.QrPayBean p1)
    {
        return com.yunke.aioutbound.view.pay.PersonalRechargeActivity.setLiveDataListener$lambda$3(p0, p1);
    }

    public static synthetic kotlin.Unit B(com.yunke.aioutbound.view.pay.PersonalRechargeActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.pay.PersonalRechargeActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit C(com.yunke.aioutbound.view.pay.PersonalRechargeActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.pay.PersonalRechargeActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static final synthetic void access$delaySetAmount(com.yunke.aioutbound.view.pay.PersonalRechargeActivity p0)
    {
        p0.delaySetAmount();
        return;
    }

    public static final synthetic com.yunke.aioutbound.view.pay.RechargeAmountAdapter access$getMAmountAdapter$p(com.yunke.aioutbound.view.pay.PersonalRechargeActivity p0)
    {
        return p0.mAmountAdapter;
    }

    public static final synthetic com.yunke.aioutbound.view.pay.PersonalRechargeAdapter access$getMPersonalAdapter$p(com.yunke.aioutbound.view.pay.PersonalRechargeActivity p0)
    {
        return p0.mPersonalAdapter;
    }

    public static final synthetic void access$setAmount(com.yunke.aioutbound.view.pay.PersonalRechargeActivity p0, int p1)
    {
        p0.setAmount(p1);
        return;
    }

    public static final synthetic com.yunke.aioutbound.databinding.ActivityPersonalRechargeBinding access$viewBinding(com.yunke.aioutbound.view.pay.PersonalRechargeActivity p0)
    {
        return ((com.yunke.aioutbound.databinding.ActivityPersonalRechargeBinding) p0.viewBinding());
    }

    private final void delaySetAmount()
    {
        android.widget.EditText v0_1 = ((com.yunke.aioutbound.databinding.ActivityPersonalRechargeBinding) this.viewBinding());
        if (v0_1 != null) {
            android.widget.EditText v0_2 = v0_1.customLayout;
            if (v0_2 != null) {
                android.widget.EditText v0_3 = v0_2.etAmount;
                if (v0_3 != null) {
                    v0_3.postDelayed(new pe1(this, 22), 500);
                }
            }
        }
        return;
    }

    private static final void delaySetAmount$lambda$0(com.yunke.aioutbound.view.pay.PersonalRechargeActivity p5)
    {
        int v3_1;
        java.util.Iterator v0_0 = p5.mPersonalAdapter;
        if (v0_0 == null) {
            v3_1 = 0;
        } else {
            java.util.Iterator v0_2 = v0_0.getList();
            if (v0_2 == null) {
            } else {
                java.util.Iterator v0_3 = ((Iterable) v0_2);
                java.util.ArrayList v2_0 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v0_3));
                java.util.Iterator v0_1 = v0_3.iterator();
                v3_1 = 0;
                while (v0_1.hasNext()) {
                    if (((com.yunke.module_api.bean.SubscriptionBean) v0_1.next()).isSelect()) {
                        v3_1 = 1;
                    }
                    v2_0.add(kotlin.Unit.INSTANCE);
                }
            }
        }
        if (v3_1 == 0) {
            p5.setAmount(0);
        }
        return;
    }

    public static synthetic kotlin.Unit l(com.yunke.aioutbound.view.pay.PersonalRechargeActivity p0, Integer p1)
    {
        return com.yunke.aioutbound.view.pay.PersonalRechargeActivity.setLiveDataListener$lambda$6(p0, p1);
    }

    public static synthetic kotlin.Unit m(com.yunke.aioutbound.view.pay.PersonalRechargeActivity p0)
    {
        return com.yunke.aioutbound.view.pay.PersonalRechargeActivity.showQrPayDialog$lambda$1(p0);
    }

    public static synthetic kotlin.Unit n(com.yunke.aioutbound.view.pay.PersonalRechargeActivity p0, kotlin.jvm.internal.Ref$ObjectRef p1, kotlin.jvm.internal.Ref$ObjectRef p2, int p3)
    {
        return com.yunke.aioutbound.view.pay.PersonalRechargeActivity.onPay$lambda$1(p0, p1, p2, p3);
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.pay.PersonalRechargeActivity p0)
    {
        return com.yunke.aioutbound.view.pay.PersonalRechargeActivity.setListener$lambda$0(p0);
    }

    private final void onPay()
    {
        int v0_1 = new kotlin.jvm.internal.Ref$ObjectRef();
        v0_1.element = com.yunke.module_api.bean.RechargeTypeEnum.CUSTOMIZED_RECHARGE;
        kotlin.jvm.internal.Ref$ObjectRef v1_2 = new kotlin.jvm.internal.Ref$ObjectRef();
        v1_2.element = "";
        java.util.Iterator v2_6 = this.mPersonalAdapter;
        if (v2_6 != null) {
            java.util.Iterator v2_0 = v2_6.getList();
            if (v2_0 != null) {
                java.util.Iterator v2_1 = ((Iterable) v2_0);
                java.util.ArrayList v3_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v2_1));
                java.util.Iterator v2_2 = v2_1.iterator();
                while (v2_2.hasNext()) {
                    kotlin.Unit v4_5 = ((com.yunke.module_api.bean.SubscriptionBean) v2_2.next());
                    if (v4_5.isSelect()) {
                        v0_1.element = com.yunke.module_api.bean.RechargeTypeEnum.PERSONAL_RECHARGE;
                        v1_2.element = v4_5.getId();
                    }
                    v3_1.add(kotlin.Unit.INSTANCE);
                }
            }
        }
        String v6_5;
        java.util.Iterator v2_4 = new com.yunke.aioutbound.view.pay.PayTypeDialog(this.getContext(), new dx0(this, v0_1, v1_2, 2));
        v2_4.show();
        String v6_2 = ((com.yunke.aioutbound.databinding.ActivityPersonalRechargeBinding) this.viewBinding());
        if (v6_2 == null) {
            v6_5 = 0;
        } else {
            String v6_3 = v6_2.tvAmount;
            if (v6_3 == null) {
            } else {
                String v6_4 = v6_3.getText();
                if (v6_4 == null) {
                } else {
                    v6_5 = v6_4.toString();
                }
            }
        }
        v2_4.e(v6_5, 0);
        return;
    }

    private final void onPay(com.yunke.module_api.bean.RechargeTypeEnum p12, int p13, String p14, String p15)
    {
        Exception v0_5;
        Exception v0_0 = this.getTAG();
        v0_0.getClass();
        com.yunke.aioutbound.view.pay.PersonalRechargeViewModel v1_4 = new StringBuilder("type=");
        v1_4.append(p12);
        v1_4.append("   payType=");
        v1_4.append(p13);
        com.yunke.lib_common.util.LogUtil.w(v0_0, s12.l(v1_4, "  rechargePoints=", p15, "   packageId=", p14));
        Exception v0_2 = ((com.yunke.aioutbound.databinding.ActivityPersonalRechargeBinding) this.viewBinding());
        if (v0_2 == null) {
            v0_5 = 0;
        } else {
            Exception v0_3 = v0_2.tvAmount;
            if (v0_3 == null) {
            } else {
                Exception v0_4 = v0_3.getText();
                if (v0_4 == null) {
                } else {
                    v0_5 = v0_4.toString();
                }
            }
        }
        com.yunke.aioutbound.view.pay.PersonalRechargeViewModel v1_3 = ((com.yunke.aioutbound.view.pay.PersonalRechargeViewModel) this.viewModel());
        if (v1_3 != null) {
            p12.getClass();
            p14.getClass();
            if (v0_5 == null) {
                v0_5 = "";
            }
            v1_3.g = v0_5;
            int v6_1 = new kotlin.jvm.internal.Ref$IntRef();
            if ((p12 == com.yunke.module_api.bean.RechargeTypeEnum.CUSTOMIZED_RECHARGE) && ((p15 != null) && (p15.length() > 0))) {
                try {
                    v6_1.element = Integer.parseInt(p15);
                } catch (Exception v0_6) {
                    v0_6.printStackTrace();
                }
            }
            com.yunke.module_base.vm.BaseViewModel.httpRequest$default(v1_3, new ho(p12, p13, p14, v6_1, 0), new eo(p13, v1_3), 0, 1, 0, 0, 0, 116, 0);
        }
        return;
    }

    private static final kotlin.Unit onPay$lambda$1(com.yunke.aioutbound.view.pay.PersonalRechargeActivity p1, kotlin.jvm.internal.Ref$ObjectRef p2, kotlin.jvm.internal.Ref$ObjectRef p3, int p4)
    {
        String v0_2;
        com.yunke.module_api.bean.RechargeTypeEnum v2_2 = ((com.yunke.module_api.bean.RechargeTypeEnum) p2.element);
        String v3_2 = ((String) p3.element);
        String v0_4 = ((com.yunke.aioutbound.databinding.ActivityPersonalRechargeBinding) p1.viewBinding());
        if (v0_4 == null) {
            v0_2 = 0;
        } else {
            String v0_5 = v0_4.customLayout;
            if (v0_5 == null) {
            } else {
                String v0_0 = v0_5.etAmount;
                if (v0_0 == null) {
                } else {
                    String v0_1 = v0_0.getText();
                    if (v0_1 == null) {
                    } else {
                        v0_2 = v0_1.toString();
                    }
                }
            }
        }
        p1.onPay(v2_2, p4, v3_2, v0_2);
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.pay.PersonalRechargeActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.pay.PersonalRechargeActivity.showQrPayDialog$lambda$0(p0, p1);
    }

    private final void payTips()
    {
        new com.yunke.module_base.view.dialog.MessageDialog(this.getContext()).onShow().setContent(this.getContext().getString(com.yunke.lib_common.R$string.no_payment_completed)).setConfirm(this.getContext().getString(com.yunke.lib_common.R$string.i_have_paid)).setCancel(this.getContext().getString(com.yunke.lib_common.R$string.unpaid)).setOnClickListener(new ma3(this));
        return;
    }

    public static synthetic CharSequence q(CharSequence p0, int p1, int p2, android.text.Spanned p3, int p4, int p5)
    {
        return com.yunke.aioutbound.view.pay.PersonalRechargeActivity.setListener$lambda$2(p0, p1, p2, p3, p4, p5);
    }

    public static synthetic kotlin.Unit r(com.yunke.aioutbound.view.pay.PersonalRechargeActivity p0)
    {
        return com.yunke.aioutbound.view.pay.PersonalRechargeActivity.showQrPayDialog$lambda$2(p0);
    }

    public static synthetic kotlin.Unit s(com.yunke.aioutbound.view.pay.PersonalRechargeActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.pay.PersonalRechargeActivity.setLiveDataListener$lambda$7(p0, p1);
    }

    private final void setAmount(int p6)
    {
        android.widget.TextView v0_1 = ((com.yunke.aioutbound.databinding.ActivityPersonalRechargeBinding) this.viewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvAmount;
            if (v0_2 != null) {
                v0_2.setText(String.valueOf(new android.icu.math.BigDecimal(String.valueOf(p6)).multiply(new android.icu.math.BigDecimal(String.valueOf(this.PER_MINUTE_YUAN)))));
            }
        }
        int v6_1;
        if (p6 <= 0) {
            v6_1 = 0;
        } else {
            v6_1 = 1;
        }
        this.setPayStatus(v6_1);
        return;
    }

    private final void setAmount(String p2)
    {
        android.widget.TextView v0_1 = ((com.yunke.aioutbound.databinding.ActivityPersonalRechargeBinding) this.viewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvAmount;
            if (v0_2 != null) {
                v0_2.setText(p2);
            }
        }
        this.setPayStatus(1);
        return;
    }

    private final void setBalance(com.yunke.module_api.bean.CompanyBalanceBean p4)
    {
        android.widget.TextView v0_4 = ((com.yunke.aioutbound.databinding.ActivityPersonalRechargeBinding) this.viewBinding());
        if (v0_4 != null) {
            android.widget.TextView v0_8 = v0_4.tvMinuteValue;
            if (v0_8 != null) {
                v0_8.setText(p4.getTotalMinuter());
            }
        }
        android.widget.TextView v0_2 = ((com.yunke.aioutbound.databinding.ActivityPersonalRechargeBinding) this.viewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.tvPackageBalance;
            if (v0_3 != null) {
                v0_3.setText(this.getString(com.yunke.lib_common.R$string.complimentary_minutes, new Object[] {String.valueOf(p4.getMinutes())})));
            }
        }
        android.widget.TextView v0_6 = ((com.yunke.aioutbound.databinding.ActivityPersonalRechargeBinding) this.viewBinding());
        if (v0_6 != null) {
            android.widget.TextView v0_7 = v0_6.tvCustomBalance;
            if (v0_7 != null) {
                v0_7.setText(this.getString(com.yunke.lib_common.R$string.recharge_minutes, new Object[] {String.valueOf(p4.getCustomizeMinutes())})));
            }
        }
        return;
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.pay.PersonalRechargeActivity p0)
    {
        p0.onBackPressed();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$1(com.yunke.aioutbound.view.pay.PersonalRechargeActivity p0)
    {
        p0.onPay();
        return kotlin.Unit.INSTANCE;
    }

    private static final CharSequence setListener$lambda$2(CharSequence p0, int p1, int p2, android.text.Spanned p3, int p4, int p5)
    {
        String v0_3 = p0.subSequence(p1, p2).toString();
        StringBuilder v1_2 = new StringBuilder();
        int v2_1 = v0_3.length();
        p3 = 0;
        while (p3 < v2_1) {
            p4 = v0_3.charAt(p3);
            if (Character.isDigit(p4)) {
                v1_2.append(p4);
            }
            p3++;
        }
        return v1_2.toString();
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.pay.PersonalRechargeActivity p0, java.util.List p1)
    {
        kotlin.Unit v0_1 = p0.mPersonalAdapter;
        if (v0_1 != null) {
            p1.getClass();
            v0_1.setList(p1);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.pay.PersonalRechargeActivity p0, java.util.List p1)
    {
        kotlin.Unit v0_1 = p0.mAmountAdapter;
        if (v0_1 != null) {
            p1.getClass();
            v0_1.setList(p1);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2(com.yunke.aioutbound.view.pay.PersonalRechargeActivity p0, Boolean p1)
    {
        p0.payTips();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$3(com.yunke.aioutbound.view.pay.PersonalRechargeActivity p0, com.yunke.aioutbound.bean.QrPayBean p1)
    {
        p1.getClass();
        p0.showQrPayDialog(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$4(com.yunke.aioutbound.view.pay.PersonalRechargeActivity p0, com.yunke.aioutbound.bean.QrPayResultBean p1)
    {
        p1.getClass();
        p0.showQrPayResult(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$5(com.yunke.aioutbound.view.pay.PersonalRechargeActivity p0, com.yunke.module_api.bean.CompanyBalanceBean p1)
    {
        p1.getClass();
        p0.setBalance(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$6(com.yunke.aioutbound.view.pay.PersonalRechargeActivity p0, Integer p1)
    {
        kotlin.Unit v0_3 = ((com.yunke.aioutbound.databinding.ActivityPersonalRechargeBinding) p0.viewBinding());
        if (v0_3 != null) {
            kotlin.Unit v0_4 = v0_3.ivSubscription;
            if (v0_4 != null) {
                p1.getClass();
                v0_4.setImageResource(p1.intValue());
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$7(com.yunke.aioutbound.view.pay.PersonalRechargeActivity p0, String p1)
    {
        kotlin.Unit v0_2 = ((com.yunke.aioutbound.databinding.ActivityPersonalRechargeBinding) p0.viewBinding());
        if (v0_2 != null) {
            kotlin.Unit v0_3 = v0_2.tvDate;
            if (v0_3 != null) {
                v0_3.setText(p1);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$8(com.yunke.aioutbound.view.pay.PersonalRechargeActivity p2, Boolean p3)
    {
        if (!p3.booleanValue()) {
            androidx.constraintlayout.widget.ConstraintLayout v3_8 = ((com.yunke.aioutbound.databinding.ActivityPersonalRechargeBinding) p2.viewBinding());
            if (v3_8 != null) {
                androidx.constraintlayout.widget.ConstraintLayout v3_9 = v3_8.customLayout;
                if (v3_9 != null) {
                    androidx.constraintlayout.widget.ConstraintLayout v3_2 = v3_9.customLayout;
                    if (v3_2 != null) {
                        v3_2.setVisibility(8);
                    }
                }
            }
            androidx.constraintlayout.widget.ConstraintLayout v2_2 = ((com.yunke.aioutbound.databinding.ActivityPersonalRechargeBinding) p2.viewBinding());
            if (v2_2 != null) {
                androidx.constraintlayout.widget.ConstraintLayout v2_3 = v2_2.customLayout;
                if (v2_3 != null) {
                    androidx.constraintlayout.widget.ConstraintLayout v2_4 = v2_3.noSubscriptionLayout;
                    if (v2_4 != null) {
                        v2_4.setVisibility(0);
                    }
                }
            }
        } else {
            androidx.constraintlayout.widget.ConstraintLayout v3_4 = ((com.yunke.aioutbound.databinding.ActivityPersonalRechargeBinding) p2.viewBinding());
            if (v3_4 != null) {
                androidx.constraintlayout.widget.ConstraintLayout v3_5 = v3_4.customLayout;
                if (v3_5 != null) {
                    androidx.constraintlayout.widget.ConstraintLayout v3_6 = v3_5.customLayout;
                    if (v3_6 != null) {
                        v3_6.setVisibility(0);
                    }
                }
            }
            androidx.constraintlayout.widget.ConstraintLayout v2_6 = ((com.yunke.aioutbound.databinding.ActivityPersonalRechargeBinding) p2.viewBinding());
            if (v2_6 != null) {
                androidx.constraintlayout.widget.ConstraintLayout v2_7 = v2_6.customLayout;
                if (v2_7 != null) {
                    androidx.constraintlayout.widget.ConstraintLayout v2_8 = v2_7.noSubscriptionLayout;
                    if (v2_8 != null) {
                        v2_8.setVisibility(8);
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void setPayStatus(boolean p2)
    {
        android.widget.TextView v0_2 = ((com.yunke.aioutbound.databinding.ActivityPersonalRechargeBinding) this.viewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.tvPay;
            if (v0_3 != null) {
                v0_3.setEnabled(p2);
            }
        }
        android.widget.TextView v0_5 = ((com.yunke.aioutbound.databinding.ActivityPersonalRechargeBinding) this.viewBinding());
        if (v0_5 != null) {
            android.widget.TextView v0_1 = v0_5.tvPay;
            if (v0_1 != null) {
                v0_1.setClickable(p2);
            }
        }
        android.widget.TextView v1_2 = ((com.yunke.aioutbound.databinding.ActivityPersonalRechargeBinding) this.viewBinding());
        if (v1_2 != null) {
            android.widget.TextView v1_3 = v1_2.tvPay;
            if (v1_3 != null) {
                int v2_1;
                if (p2 == 0) {
                    v2_1 = co3.shape_theme_bt_solid_bg_disable;
                } else {
                    v2_1 = co3.shape_theme_bt_solid_bg;
                }
                v1_3.setBackgroundResource(v2_1);
            }
        }
        return;
    }

    private final void showQrPayDialog(com.yunke.aioutbound.bean.QrPayBean p10)
    {
        this.pendingQrAmountText = p10.getAmountText();
        String v0_2 = this.payQrCodeDialog;
        if (v0_2 != null) {
            v0_2.dismiss();
        }
        String v0_6 = ((com.yunke.aioutbound.view.pay.PersonalRechargeViewModel) this.viewModel());
        if (v0_6 != null) {
            String v2_0 = p10.getOrderId();
            v0_6.c();
            if ((v2_0 != null) && (v2_0.length() != 0)) {
                en3 v3_2 = new en3(androidx.lifecycle.ViewModelKt.getViewModelScope(v0_6), new co(2, v0_6));
                v3_2.d(v2_0);
                v0_6.h = v3_2;
            } else {
                String v0_1 = v0_6.getTAG();
                v0_1.getClass();
                com.yunke.lib_common.util.LogUtil.w(v0_1, "startQrPayWatch 忽略：orderNo 为空");
            }
        }
        en3 v3_4 = new com.yunke.aioutbound.view.pay.PayQrCodeDialog(this.getContext(), p10, new ia3(this, 8), new ha3(this, 1), new ha3(this, 2));
        v3_4.show();
        this.payQrCodeDialog = v3_4;
        return;
    }

    private static final kotlin.Unit showQrPayDialog$lambda$0(com.yunke.aioutbound.view.pay.PersonalRechargeActivity p10, String p11)
    {
        com.yunke.aioutbound.bean.QrPayResultBean v0_1 = ((com.yunke.aioutbound.view.pay.PersonalRechargeViewModel) p10.viewModel());
        if (v0_1 != null) {
            int v10_5 = v0_1.h;
            if (v10_5 != 0) {
                v10_5.b(p11, new f(v0_1, 10));
            } else {
                if ((p11 != null) && (p11.length() != 0)) {
                    com.yunke.module_base.vm.BaseViewModel.httpRequest$default(v0_1, new fo(p11, 0), new co(0, v0_1), new co(1, v0_1), 1, 0, 0, 0, 48, 0);
                } else {
                    v0_1.e.postValue(new com.yunke.aioutbound.bean.QrPayResultBean(0, 0, 2, 0));
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit showQrPayDialog$lambda$1(com.yunke.aioutbound.view.pay.PersonalRechargeActivity p4)
    {
        com.yunke.aioutbound.bean.QrPayResultBean v0_1 = ((com.yunke.aioutbound.view.pay.PersonalRechargeViewModel) p4.viewModel());
        if (v0_1 != null) {
            v0_1.c();
        }
        p4.showQrPayResult(new com.yunke.aioutbound.bean.QrPayResultBean(0, 0, 2, 0));
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit showQrPayDialog$lambda$2(com.yunke.aioutbound.view.pay.PersonalRechargeActivity p1)
    {
        int v0_1 = ((com.yunke.aioutbound.view.pay.PersonalRechargeViewModel) p1.viewModel());
        if (v0_1 != 0) {
            v0_1.c();
        }
        p1.payQrCodeDialog = 0;
        return kotlin.Unit.INSTANCE;
    }

    private final void showQrPayResult(com.yunke.aioutbound.bean.QrPayResultBean p4)
    {
        int v0_2 = ((com.yunke.aioutbound.view.pay.PersonalRechargeViewModel) this.viewModel());
        if (v0_2 != 0) {
            v0_2.c();
        }
        int v0_10 = this.payQrCodeDialog;
        if (v0_10 != 0) {
            v0_10.dismiss();
        }
        int v0_1 = 0;
        this.payQrCodeDialog = 0;
        int v1_0 = p4.getAmountYuan();
        if (v1_0 == 0) {
            v0_1 = this.pendingQrAmountText;
        } else {
            if (v1_0.length() > 0) {
                v0_1 = v1_0;
            }
            if (v0_1 == 0) {
            }
        }
        if (!p4.getSuccess()) {
            com.yunke.aioutbound.view.pay.PayResultDialog v4_3 = new com.yunke.aioutbound.view.pay.PayResultDialog(this.getContext());
            v4_3.setIcon(ep3.ic_recharge_failure);
            int v0_6 = this.getString(com.yunke.lib_common.R$string.pay_scan_incomplete_title);
            v0_6.getClass();
            v4_3.f(v0_6);
            int v0_8 = this.getString(com.yunke.lib_common.R$string.pay_scan_incomplete_content);
            v0_8.getClass();
            v4_3.e(v0_8);
            String v3_1 = this.getString(com.yunke.lib_common.R$string.pay_scan_close);
            v3_1.getClass();
            v4_3.d(v3_1);
            v4_3.show();
            return;
        } else {
            com.yunke.aioutbound.view.pay.PayResultDialog v4_5 = new com.yunke.aioutbound.view.pay.PayResultDialog(this.getContext());
            v4_5.setIcon(ep3.ic_recharge_success);
            int v1_4 = this.getString(com.yunke.lib_common.R$string.pay_success);
            v1_4.getClass();
            v4_5.f(v1_4);
            int v0_12 = this.getString(com.yunke.lib_common.R$string.pay_scan_success_content, new Object[] {v0_1}));
            v0_12.getClass();
            v4_5.e(v0_12);
            int v0_14 = this.getString(com.yunke.lib_common.R$string.pay_scan_done);
            v0_14.getClass();
            v4_5.d(v0_14);
            v4_5.a = new ha3(this, 0);
            v4_5.show();
            return;
        }
    }

    private static final kotlin.Unit showQrPayResult$lambda$1(com.yunke.aioutbound.view.pay.PersonalRechargeActivity p2)
    {
        com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_pay_success").postLiveData(Boolean.TRUE);
        p2.onBackPressed();
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic kotlin.Unit t(com.yunke.aioutbound.view.pay.PersonalRechargeActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.pay.PersonalRechargeActivity.setLiveDataListener$lambda$8(p0, p1);
    }

    public static synthetic kotlin.Unit u(com.yunke.aioutbound.view.pay.PersonalRechargeActivity p0, com.yunke.aioutbound.bean.QrPayResultBean p1)
    {
        return com.yunke.aioutbound.view.pay.PersonalRechargeActivity.setLiveDataListener$lambda$4(p0, p1);
    }

    public static synthetic kotlin.Unit v(com.yunke.aioutbound.view.pay.PersonalRechargeActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.pay.PersonalRechargeActivity.setLiveDataListener$lambda$2(p0, p1);
    }

    public static synthetic kotlin.Unit w(com.yunke.aioutbound.view.pay.PersonalRechargeActivity p0)
    {
        return com.yunke.aioutbound.view.pay.PersonalRechargeActivity.showQrPayResult$lambda$1(p0);
    }

    public static synthetic kotlin.Unit x(com.yunke.aioutbound.view.pay.PersonalRechargeActivity p0, com.yunke.module_api.bean.CompanyBalanceBean p1)
    {
        return com.yunke.aioutbound.view.pay.PersonalRechargeActivity.setLiveDataListener$lambda$5(p0, p1);
    }

    public static synthetic void y(com.yunke.aioutbound.view.pay.PersonalRechargeActivity p0)
    {
        com.yunke.aioutbound.view.pay.PersonalRechargeActivity.delaySetAmount$lambda$0(p0);
        return;
    }

    public static synthetic kotlin.Unit z(com.yunke.aioutbound.view.pay.PersonalRechargeActivity p0)
    {
        return com.yunke.aioutbound.view.pay.PersonalRechargeActivity.setListener$lambda$1(p0);
    }

    public void initData()
    {
        androidx.recyclerview.widget.RecyclerView v0_1 = com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1084227584);
        com.yunke.aioutbound.view.pay.RechargeAmountAdapter v1_18 = ((com.yunke.aioutbound.databinding.ActivityPersonalRechargeBinding) this.viewBinding());
        if (v1_18 != null) {
            com.yunke.aioutbound.view.pay.RechargeAmountAdapter v1_20 = v1_18.personalRv;
            if (v1_20 != null) {
                v1_20.addItemDecoration(new com.yunke.lib_common.recycler.SpaceItemDecoration(v0_1));
            }
        }
        this.mPersonalAdapter = new com.yunke.aioutbound.view.pay.PersonalRechargeAdapter(this);
        com.yunke.aioutbound.view.pay.RechargeAmountAdapter v1_3 = ((com.yunke.aioutbound.databinding.ActivityPersonalRechargeBinding) this.viewBinding());
        if (v1_3 != null) {
            com.yunke.aioutbound.view.pay.RechargeAmountAdapter v1_5 = v1_3.personalRv;
            if (v1_5 != null) {
                v1_5.setAdapter(this.mPersonalAdapter);
            }
        }
        com.yunke.aioutbound.view.pay.RechargeAmountAdapter v1_7 = ((com.yunke.aioutbound.databinding.ActivityPersonalRechargeBinding) this.viewBinding());
        if (v1_7 != null) {
            com.yunke.aioutbound.view.pay.RechargeAmountAdapter v1_8 = v1_7.customLayout;
            if (v1_8 != null) {
                com.yunke.aioutbound.view.pay.RechargeAmountAdapter v1_9 = v1_8.tvSubTitle;
                if (v1_9 != null) {
                    v1_9.setText(this.getString(com.yunke.lib_common.R$string.per_minute_yuan, new Object[] {String.valueOf(this.PER_MINUTE_YUAN)})));
                }
            }
        }
        com.yunke.aioutbound.view.pay.RechargeAmountAdapter v1_11 = ((com.yunke.aioutbound.databinding.ActivityPersonalRechargeBinding) this.viewBinding());
        if (v1_11 != null) {
            com.yunke.aioutbound.view.pay.RechargeAmountAdapter v1_12 = v1_11.customLayout;
            if (v1_12 != null) {
                com.yunke.aioutbound.view.pay.RechargeAmountAdapter v1_13 = v1_12.recyclerView;
                if (v1_13 != null) {
                    v1_13.addItemDecoration(new com.yunke.lib_common.recycler.SpaceItemDecoration(v0_1));
                }
            }
        }
        androidx.recyclerview.widget.RecyclerView v0_3 = ((com.yunke.aioutbound.databinding.ActivityPersonalRechargeBinding) this.viewBinding());
        if (v0_3 != null) {
            androidx.recyclerview.widget.RecyclerView v0_4 = v0_3.customLayout;
            if (v0_4 != null) {
                androidx.recyclerview.widget.RecyclerView v0_5 = v0_4.recyclerView;
                if (v0_5 != null) {
                    v0_5.setLayoutManager(new androidx.recyclerview.widget.GridLayoutManager(this.getContext(), 3));
                }
            }
        }
        this.mAmountAdapter = new com.yunke.aioutbound.view.pay.RechargeAmountAdapter(this.amountListener);
        androidx.recyclerview.widget.RecyclerView v0_9 = ((com.yunke.aioutbound.databinding.ActivityPersonalRechargeBinding) this.viewBinding());
        if (v0_9 != null) {
            androidx.recyclerview.widget.RecyclerView v0_10 = v0_9.customLayout;
            if (v0_10 != null) {
                androidx.recyclerview.widget.RecyclerView v0_11 = v0_10.recyclerView;
                if (v0_11 != null) {
                    v0_11.setAdapter(this.mAmountAdapter);
                }
            }
        }
        this.setAmount(0);
        androidx.recyclerview.widget.RecyclerView v0_14 = ((com.yunke.aioutbound.view.pay.PersonalRechargeViewModel) this.viewModel());
        if (v0_14 != null) {
            v0_14.loadData(this.getContext());
        }
        return;
    }

    public void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        int v2_3 = this.getWindow().getDecorView();
        v2_3.getClass();
        v2_3.setSystemUiVisibility(1280);
        this.getWindow().setStatusBarColor(0);
        this.setStatusBarLightOrDark(1);
        return;
    }

    public void onItemClick(android.view.View p4, int p5, com.yunke.module_api.bean.SubscriptionBean p6)
    {
        p4.getClass();
        p6.getClass();
        java.util.Iterator v4_3 = this.mAmountAdapter;
        if (v4_3 != null) {
            java.util.Iterator v4_8 = v4_3.getList();
            if (v4_8 != null) {
                java.util.Iterator v4_9 = ((Iterable) v4_8);
                java.util.ArrayList v5_0 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v4_9));
                java.util.Iterator v4_1 = v4_9.iterator();
                while (v4_1.hasNext()) {
                    ((lc) v4_1.next()).c(0);
                    v5_0.add(kotlin.Unit.INSTANCE);
                }
            }
        }
        java.util.Iterator v4_2 = this.mAmountAdapter;
        if (v4_2 != null) {
            v4_2.notifyDataSetChanged();
        }
        java.util.Iterator v4_4 = this.mPersonalAdapter;
        if (v4_4 != null) {
            java.util.Iterator v4_5 = v4_4.getList();
            if (v4_5 != null) {
                java.util.Iterator v4_6 = ((Iterable) v4_5);
                java.util.ArrayList v5_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v4_6));
                java.util.Iterator v4_7 = v4_6.iterator();
                while (v4_7.hasNext()) {
                    android.widget.EditText v0_5 = ((com.yunke.module_api.bean.SubscriptionBean) v4_7.next());
                    v0_5.setSelect(kotlin.jvm.internal.Intrinsics.areEqual(v0_5.getId(), p6.getId()));
                    if (v0_5.isSelect()) {
                        this.setAmount(y35.G0(p6.getPrice()));
                        android.widget.EditText v0_10 = ((com.yunke.aioutbound.databinding.ActivityPersonalRechargeBinding) this.viewBinding());
                        if (v0_10 != null) {
                            android.widget.EditText v0_11 = v0_10.customLayout;
                            if (v0_11 != null) {
                                android.widget.EditText v0_12 = v0_11.etAmount;
                                if (v0_12 != null) {
                                    v0_12.setText("");
                                }
                            }
                        }
                    }
                    v5_2.add(kotlin.Unit.INSTANCE);
                }
            }
        }
        com.yunke.aioutbound.view.pay.PersonalRechargeAdapter v3_1 = this.mPersonalAdapter;
        if (v3_1 != null) {
            v3_1.notifyDataSetChanged();
        }
        return;
    }

    public bridge synthetic void onItemClick(android.view.View p1, int p2, Object p3)
    {
        this.onItemClick(p1, p2, ((com.yunke.module_api.bean.SubscriptionBean) p3));
        return;
    }

    public void setListener()
    {
        ja3 v1_10;
        int v0_0 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        ja3 v1_6 = ((com.yunke.aioutbound.databinding.ActivityPersonalRechargeBinding) this.viewBinding());
        int v2_0 = 0;
        if (v1_6 == null) {
            v1_10 = 0;
        } else {
            v1_10 = v1_6.ibBack;
        }
        v0_0.setOnTouchListener(v1_10, new ha3(this, 3));
        ja3 v1_1 = ((com.yunke.aioutbound.databinding.ActivityPersonalRechargeBinding) this.viewBinding());
        if (v1_1 != null) {
            v2_0 = v1_1.tvPay;
        }
        v0_0.setOnTouchListener(v2_0, new ha3(this, 4));
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityPersonalRechargeBinding) this.viewBinding());
        if (v0_2 != 0) {
            int v0_3 = v0_2.customLayout;
            if (v0_3 != 0) {
                int v0_4 = v0_3.etAmount;
                if (v0_4 != 0) {
                    v0_4.addTextChangedListener(this.amountTextWatcher);
                }
            }
        }
        android.widget.EditText v5_2 = ((com.yunke.aioutbound.databinding.ActivityPersonalRechargeBinding) this.viewBinding());
        if (v5_2 != null) {
            android.widget.EditText v5_3 = v5_2.customLayout;
            if (v5_3 != null) {
                android.widget.EditText v5_4 = v5_3.etAmount;
                if (v5_4 != null) {
                    int v0_6 = new android.text.InputFilter$LengthFilter(10);
                    ja3 v1_9 = new ja3(0);
                    android.text.InputFilter[] v3_3 = new android.text.InputFilter[2];
                    v3_3[0] = v0_6;
                    v3_3[1] = v1_9;
                    v5_4.setFilters(v3_3);
                }
            }
        }
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_8 = ((com.yunke.aioutbound.view.pay.PersonalRechargeViewModel) this.viewModel());
        if (v0_8 != null) {
            androidx.lifecycle.MutableLiveData v0_16 = v0_8.i;
            if (v0_16 != null) {
                v0_16.observe(this, new l32(16, new ia3(this, 9)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_3 = ((com.yunke.aioutbound.view.pay.PersonalRechargeViewModel) this.viewModel());
        if (v0_3 != null) {
            androidx.lifecycle.MutableLiveData v0_4 = v0_3.a;
            if (v0_4 != null) {
                v0_4.observe(this, new l32(16, new ia3(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_7 = ((com.yunke.aioutbound.view.pay.PersonalRechargeViewModel) this.viewModel());
        if (v0_7 != null) {
            androidx.lifecycle.MutableLiveData v0_9 = v0_7.c;
            if (v0_9 != null) {
                v0_9.observe(this, new l32(16, new ia3(this, 1)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_11 = ((com.yunke.aioutbound.view.pay.PersonalRechargeViewModel) this.viewModel());
        if (v0_11 != null) {
            androidx.lifecycle.MutableLiveData v0_12 = v0_11.d;
            if (v0_12 != null) {
                v0_12.observe(this, new l32(16, new ia3(this, 2)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_14 = ((com.yunke.aioutbound.view.pay.PersonalRechargeViewModel) this.viewModel());
        if (v0_14 != null) {
            androidx.lifecycle.MutableLiveData v0_15 = v0_14.e;
            if (v0_15 != null) {
                v0_15.observe(this, new l32(16, new ia3(this, 3)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_18 = ((com.yunke.aioutbound.view.pay.PersonalRechargeViewModel) this.viewModel());
        if (v0_18 != null) {
            androidx.lifecycle.MutableLiveData v0_19 = v0_18.b;
            if (v0_19 != null) {
                v0_19.observe(this, new l32(16, new ia3(this, 4)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_21 = ((com.yunke.aioutbound.view.pay.PersonalRechargeViewModel) this.viewModel());
        if (v0_21 != null) {
            androidx.lifecycle.MutableLiveData v0_22 = v0_21.j;
            if (v0_22 != null) {
                v0_22.observe(this, new l32(16, new ia3(this, 5)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_24 = ((com.yunke.aioutbound.view.pay.PersonalRechargeViewModel) this.viewModel());
        if (v0_24 != null) {
            androidx.lifecycle.MutableLiveData v0_25 = v0_24.k;
            if (v0_25 != null) {
                v0_25.observe(this, new l32(16, new ia3(this, 6)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_0 = ((com.yunke.aioutbound.view.pay.PersonalRechargeViewModel) this.viewModel());
        if (v0_0 != null) {
            androidx.lifecycle.MutableLiveData v0_1 = v0_0.l;
            if (v0_1 != null) {
                v0_1.observe(this, new l32(16, new ia3(this, 7)));
            }
        }
        return;
    }
}

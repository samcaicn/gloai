package com.yunke.aioutbound.view.pay;
public final class RechargeActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    private static final int CATEGORY_ALL = 0;
    private static final int CATEGORY_PREMIUM = 1;
    public static final wq3 Companion;
    private final double PER_MINUTE_YUAN;
    private final zq3 amountListener;
    private final ar3 amountTextWatcher;
    private final br3 annualItemClickListener;
    private com.yunke.module_api.bean.CompanyBalanceBean companyBalance;
    private int currentCategory;
    private xq3 currentSubType;
    private int effectiveType;
    private com.yunke.aioutbound.view.pay.RechargeAmountAdapter mAmountAdapter;
    private com.yunke.aioutbound.view.pay.MonthlyPackageAdapter mAnnualAdapter;
    private com.yunke.aioutbound.view.pay.MonthlyPackageAdapter mMonthlyAdapter;
    private com.yunke.aioutbound.view.pay.MonthlyPackageAdapter mPkAdapter;
    private final cr3 monthlyItemClickListener;
    private int packageCount;
    private com.yunke.aioutbound.view.pay.PayQrCodeDialog payQrCodeDialog;
    private String pendingQrAmountText;
    private java.util.List rawAnnualList;
    private java.util.List rawMonthlyList;
    private com.yunke.module_api.bean.RechargePackageBean selectedPkg;
    private boolean suppressTabCallback;
    private final fr3 unlimitedItemClickListener;

    static RechargeActivity()
    {
        com.yunke.aioutbound.view.pay.RechargeActivity.Companion = new wq3();
        return;
    }

    public RechargeActivity()
    {
        this.pendingQrAmountText = "";
        this.PER_MINUTE_YUAN = 4594572339843380019;
        this.currentSubType = xq3.a;
        this.effectiveType = 1;
        this.packageCount = 1;
        this.rawMonthlyList = kotlin.collections.CollectionsKt.emptyList();
        this.rawAnnualList = kotlin.collections.CollectionsKt.emptyList();
        this.unlimitedItemClickListener = new fr3(this);
        this.monthlyItemClickListener = new cr3(this);
        this.annualItemClickListener = new br3(this);
        this.amountTextWatcher = new ar3(this);
        this.amountListener = new zq3(this);
        return;
    }

    public static synthetic kotlin.Unit A(com.yunke.aioutbound.view.pay.RechargeActivity p0, String p1, int p2, int p3, String p4, int p5)
    {
        return com.yunke.aioutbound.view.pay.RechargeActivity.onPay$lambda$3(p0, p1, p2, p3, p4, p5);
    }

    public static synthetic kotlin.Unit B(com.yunke.aioutbound.view.pay.RechargeActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.pay.RechargeActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic kotlin.Unit C(com.yunke.aioutbound.view.pay.RechargeActivity p0, com.yunke.aioutbound.bean.QrPayResultBean p1)
    {
        return com.yunke.aioutbound.view.pay.RechargeActivity.setLiveDataListener$lambda$6(p0, p1);
    }

    public static synthetic kotlin.Unit D(com.yunke.aioutbound.view.pay.RechargeActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.pay.RechargeActivity.setLiveDataListener$lambda$8(p0, p1);
    }

    public static synthetic kotlin.Unit E(com.yunke.aioutbound.view.pay.RechargeActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.pay.RechargeActivity.setLiveDataListener$lambda$3(p0, p1);
    }

    public static synthetic kotlin.Unit F(com.yunke.aioutbound.view.pay.RechargeActivity p0)
    {
        return com.yunke.aioutbound.view.pay.RechargeActivity.showQrPayDialog$lambda$1(p0);
    }

    public static synthetic kotlin.Unit G(com.yunke.aioutbound.view.pay.RechargeActivity p0)
    {
        return com.yunke.aioutbound.view.pay.RechargeActivity.setListener$lambda$3(p0);
    }

    public static synthetic kotlin.Unit H(com.yunke.aioutbound.view.pay.RechargeActivity p0, com.yunke.module_api.bean.RechargeTypeEnum p1, com.yunke.module_api.bean.RechargePackageBean p2, String p3, int p4, int p5)
    {
        return com.yunke.aioutbound.view.pay.RechargeActivity.onPay$lambda$2(p0, p1, p2, p3, p4, p5);
    }

    public static synthetic kotlin.Unit I(com.yunke.aioutbound.view.pay.RechargeActivity p0, com.yunke.aioutbound.bean.QrPayBean p1)
    {
        return com.yunke.aioutbound.view.pay.RechargeActivity.setLiveDataListener$lambda$5(p0, p1);
    }

    public static synthetic kotlin.Unit J(com.yunke.aioutbound.view.pay.RechargeActivity p0)
    {
        return com.yunke.aioutbound.view.pay.RechargeActivity.setListener$lambda$0(p0);
    }

    public static synthetic kotlin.Unit K(com.yunke.aioutbound.view.pay.RechargeActivity p0)
    {
        return com.yunke.aioutbound.view.pay.RechargeActivity.setListener$lambda$1(p0);
    }

    public static synthetic CharSequence L(CharSequence p0, int p1, int p2, android.text.Spanned p3, int p4, int p5)
    {
        return com.yunke.aioutbound.view.pay.RechargeActivity.setListener$lambda$2(p0, p1, p2, p3, p4, p5);
    }

    public static final synthetic void access$clearPackageSelection(com.yunke.aioutbound.view.pay.RechargeActivity p0)
    {
        p0.clearPackageSelection();
        return;
    }

    public static final synthetic void access$delaySetAmount(com.yunke.aioutbound.view.pay.RechargeActivity p0)
    {
        p0.delaySetAmount();
        return;
    }

    public static final synthetic com.yunke.aioutbound.view.pay.RechargeAmountAdapter access$getMAmountAdapter$p(com.yunke.aioutbound.view.pay.RechargeActivity p0)
    {
        return p0.mAmountAdapter;
    }

    public static final synthetic com.yunke.aioutbound.view.pay.MonthlyPackageAdapter access$getMAnnualAdapter$p(com.yunke.aioutbound.view.pay.RechargeActivity p0)
    {
        return p0.mAnnualAdapter;
    }

    public static final synthetic com.yunke.aioutbound.view.pay.MonthlyPackageAdapter access$getMMonthlyAdapter$p(com.yunke.aioutbound.view.pay.RechargeActivity p0)
    {
        return p0.mMonthlyAdapter;
    }

    public static final synthetic com.yunke.aioutbound.view.pay.MonthlyPackageAdapter access$getMPkAdapter$p(com.yunke.aioutbound.view.pay.RechargeActivity p0)
    {
        return p0.mPkAdapter;
    }

    public static final synthetic boolean access$getSuppressTabCallback$p(com.yunke.aioutbound.view.pay.RechargeActivity p0)
    {
        return p0.suppressTabCallback;
    }

    public static final synthetic void access$selectPackage(com.yunke.aioutbound.view.pay.RechargeActivity p0, com.yunke.module_api.bean.RechargePackageBean p1)
    {
        p0.selectPackage(p1);
        return;
    }

    public static final synthetic void access$selectSubTab(com.yunke.aioutbound.view.pay.RechargeActivity p0, int p1)
    {
        p0.selectSubTab(p1);
        return;
    }

    public static final synthetic void access$setAmount(com.yunke.aioutbound.view.pay.RechargeActivity p0, int p1)
    {
        p0.setAmount(p1);
        return;
    }

    public static final synthetic com.yunke.aioutbound.databinding.ActivityRechargeBinding access$viewBinding(com.yunke.aioutbound.view.pay.RechargeActivity p0)
    {
        return ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) p0.viewBinding());
    }

    private final android.os.Bundle balanceBundle()
    {
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putSerializable("extra_company_balance", this.companyBalance);
        return v0_1;
    }

    private final CharSequence buildPackageTag()
    {
        int v0_0 = this.selectedPkg;
        if (v0_0 != 0) {
            int v1_0;
            int v1_8 = yq3.$EnumSwitchMapping$0[this.currentSubType.ordinal()];
            if (v1_8 == 1) {
                v1_0 = com.yunke.lib_common.R$string.minutes;
            } else {
                if (v1_8 == 3) {
                    v1_0 = com.yunke.lib_common.R$string.recharge_annual_minutes_unit;
                } else {
                    v1_0 = com.yunke.lib_common.R$string.minutes_per_month;
                }
            }
            int v3_3 = this.getString(this.tabTitleRes(this.currentSubType));
            v3_3.getClass();
            int v0_1 = v0_0.getMinutes();
            int v1_2 = this.getString(v1_0);
            android.text.SpannableStringBuilder v4_1 = new StringBuilder();
            v4_1.append(v0_1);
            v4_1.append(v1_2);
            int v0_2 = v4_1.toString();
            int v1_4 = this.getString(com.yunke.lib_common.R$string.recharge_package_times, new Object[] {Integer.valueOf(this.packageCount)}));
            v1_4.getClass();
            android.text.SpannableStringBuilder v4_6 = new android.text.SpannableStringBuilder();
            int v5 = v4_6.length();
            v4_6.append(v3_3);
            int v3_4 = v4_6.length();
            v4_6.append(" ");
            int v7 = v4_6.length();
            v4_6.append(v0_2);
            int v0_3 = v4_6.length();
            v4_6.append(" ");
            int v6_1 = v4_6.length();
            v4_6.append(v1_4);
            v4_6.setSpan(new android.text.style.StyleSpan(1), v5, v3_4, 33);
            v4_6.setSpan(new android.text.style.ForegroundColorSpan(this.getColor(com.yunke.lib_common.R$color.minute_gray_800)), v5, v3_4, 33);
            v4_6.setSpan(new android.text.style.ForegroundColorSpan(this.getColor(un3.color_stepper_symbol)), v7, v0_3, 33);
            v4_6.setSpan(new android.text.style.ForegroundColorSpan(this.getColor(un3.color_price_red)), v6_1, v4_6.length(), 33);
            android.text.style.StyleSpan v10_3 = new android.text.style.StyleSpan;
            v10_3(1);
            v4_6.setSpan(v10_3, v6_1, v4_6.length(), 33);
            return v4_6;
        } else {
            return "";
        }
    }

    private final void clearPackageSelection()
    {
        this.selectedPkg = 0;
        this.packageCount = 1;
        int v0_7 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v0_7 != 0) {
            int v0_8 = v0_7.stepperLayout;
            if (v0_8 != 0) {
                v0_8.setVisibility(8);
            }
        }
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v0_2 != 0) {
            int v0_3 = v0_2.tvCount;
            if (v0_3 != 0) {
                v0_3.setText("1");
            }
        }
        android.widget.TextView v2_2 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v2_2 != null) {
            android.widget.TextView v2_3 = v2_2.tvMinus;
            if (v2_3 != null) {
                v2_3.setAlpha(1065353216);
            }
        }
        return;
    }

    private final void delaySetAmount()
    {
        android.widget.EditText v0_1 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v0_1 != null) {
            android.widget.EditText v0_2 = v0_1.customLayout;
            if (v0_2 != null) {
                android.widget.EditText v0_3 = v0_2.etAmount;
                if (v0_3 != null) {
                    v0_3.postDelayed(new pe1(this, 25), 500);
                }
            }
        }
        return;
    }

    private static final void delaySetAmount$lambda$0(com.yunke.aioutbound.view.pay.RechargeActivity p5)
    {
        int v3_1;
        java.util.Iterator v0_0 = p5.mPkAdapter;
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
                    if (((com.yunke.module_api.bean.RechargePackageBean) v0_1.next()).isSelect()) {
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

    public static synthetic kotlin.Unit l(com.yunke.aioutbound.view.pay.RechargeActivity p0)
    {
        return com.yunke.aioutbound.view.pay.RechargeActivity.showQrPayDialog$lambda$2(p0);
    }

    public static synthetic kotlin.Unit m(com.yunke.aioutbound.view.pay.RechargeActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.pay.RechargeActivity.setLiveDataListener$lambda$2(p0, p1);
    }

    private final String monthlyEffectiveTip()
    {
        int v0_1;
        if (this.effectiveType != 1) {
            v0_1 = com.yunke.lib_common.R$string.recharge_next_month_effective_hint;
        } else {
            v0_1 = com.yunke.lib_common.R$string.recharge_monthly_tip;
        }
        String v2_1 = this.getString(v0_1);
        v2_1.getClass();
        return v2_1;
    }

    public static synthetic void n(com.yunke.aioutbound.view.pay.RechargeActivity p0)
    {
        com.yunke.aioutbound.view.pay.RechargeActivity.delaySetAmount$lambda$0(p0);
        return;
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.pay.RechargeActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.pay.RechargeActivity.showQrPayDialog$lambda$0(p0, p1);
    }

    private final void onPay()
    {
        int v0_2;
        int v0_5 = this.currentSubType.ordinal();
        if (v0_5 == 0) {
            v0_2 = this.mPkAdapter;
        } else {
            if (v0_5 == 1) {
                v0_2 = this.mMonthlyAdapter;
            } else {
                if (v0_5 != 2) {
                    wq1.q();
                    return;
                } else {
                    v0_2 = this.mAnnualAdapter;
                }
            }
        }
        com.yunke.module_api.bean.RechargePackageBean v7;
        String v2_0 = 0;
        if (v0_2 == 0) {
            v7 = 0;
        } else {
            int v0_3 = v0_2.getList();
            if (v0_3 == 0) {
            } else {
                int v0_6 = ((Iterable) v0_3).iterator();
                while (v0_6.hasNext()) {
                    int v3_6 = v0_6.next();
                    if (((com.yunke.module_api.bean.RechargePackageBean) v3_6).isSelect()) {
                    }
                    v7 = ((com.yunke.module_api.bean.RechargePackageBean) v3_6);
                }
                v3_6 = 0;
            }
        }
        String v8;
        int v0_8 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v0_8 == 0) {
            v8 = 0;
        } else {
            int v0_9 = v0_8.customLayout;
            if (v0_9 == 0) {
            } else {
                int v0_10 = v0_9.etAmount;
                if (v0_10 == 0) {
                } else {
                    int v0_11 = v0_10.getText();
                    if (v0_11 == 0) {
                    } else {
                        v8 = v0_11.toString();
                    }
                }
            }
        }
        int v0_13;
        if (v7 == null) {
            v0_13 = 0;
        } else {
            v0_13 = this.buildPackageTag();
        }
        if ((v7 == null) || (this.currentSubType != xq3.b)) {
            String v14 = 0;
        } else {
            v14 = this.monthlyEffectiveTip();
        }
        vq3 v9_0;
        int v3_0 = 0;
        if (v7 == null) {
            v9_0 = 0;
        } else {
            v9_0 = this.packageCount;
        }
        if (this.currentSubType != xq3.a) {
            if (v7 != null) {
                String v11 = v7.getId();
                if (v11 != null) {
                    com.yunke.module_api.bean.RechargeTypeEnum v12;
                    if (this.currentSubType != xq3.b) {
                        v12 = 0;
                    } else {
                        v12 = this.effectiveType;
                    }
                    android.widget.TextView v15_10 = new com.yunke.aioutbound.view.pay.PayTypeDialog;
                    v15_10(this.getContext(), new vq3(this, v11, v12, v9_0, v14));
                    v15_10.show();
                    CharSequence v4_11 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
                    if (v4_11 != null) {
                        CharSequence v4_12 = v4_11.tvAmount;
                        if (v4_12 != null) {
                            CharSequence v4_13 = v4_12.getText();
                            if (v4_13 != null) {
                                v2_0 = v4_13.toString();
                            }
                        }
                    }
                    v15_10.e(v2_0, 1);
                    v15_10.f(v0_13);
                    android.widget.TextView v15_2 = ((com.yunke.aioutbound.databinding.DialogPayTypeBinding) v15_10.getMViewBinding());
                    if (v15_2 != null) {
                        android.widget.TextView v15_3 = v15_2.tvEffectiveTip;
                        if (v15_3 != null) {
                            if ((v14 == null) || (v14.length() == 0)) {
                                v3_0 = 8;
                            }
                            v15_3.setVisibility(v3_0);
                            v15_3.setText(v14);
                        }
                    }
                }
            }
        } else {
            int v3_2;
            if (v7 == null) {
                if ((v8 != null) && (!kotlin.text.StringsKt.isBlank(v8))) {
                    v3_2 = com.yunke.module_api.bean.RechargeTypeEnum.CUSTOMIZED_RECHARGE;
                } else {
                    return;
                }
            } else {
                v3_2 = com.yunke.module_api.bean.RechargeTypeEnum.PACKAGE_PURCHASE;
            }
            int v3_4 = new com.yunke.aioutbound.view.pay.PayTypeDialog(this.getContext(), new uq3(this, v3_2, v7, v8, v9_0));
            v3_4.show();
            android.widget.TextView v15_5 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
            if (v15_5 != null) {
                android.widget.TextView v15_6 = v15_5.tvAmount;
                if (v15_6 != null) {
                    android.widget.TextView v15_7 = v15_6.getText();
                    if (v15_7 != null) {
                        v2_0 = v15_7.toString();
                    }
                }
            }
            v3_4.e(v2_0, 1);
            v3_4.f(v0_13);
            return;
        }
        return;
    }

    private final void onPay(com.yunke.module_api.bean.RechargeTypeEnum p15, int p16, String p17, String p18, int p19, int p20, String p21)
    {
        int v3_5;
        int v3_2 = this.getTAG();
        v3_2.getClass();
        com.yunke.aioutbound.view.pay.RechargeViewModel v4_4 = new StringBuilder("type=");
        v4_4.append(p15);
        v4_4.append("   payType=");
        v4_4.append(p16);
        qq0.x(v4_4, "  rechargePoints=", p18, "   packageId=", p17);
        v4_4.append("   effectiveType=");
        v4_4.append(p19);
        v4_4.append("   packageQuantity=");
        v4_4.append(p20);
        com.yunke.lib_common.util.LogUtil.w(v3_2, v4_4.toString());
        int v3_1 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v3_1 == 0) {
            v3_5 = 0;
        } else {
            int v3_3 = v3_1.tvAmount;
            if (v3_3 == 0) {
            } else {
                int v3_4 = v3_3.getText();
                if (v3_4 == 0) {
                } else {
                    v3_5 = v3_4.toString();
                }
            }
        }
        com.yunke.aioutbound.view.pay.RechargeViewModel v14_2 = ((com.yunke.aioutbound.view.pay.RechargeViewModel) this.viewModel());
        if (v14_2 != null) {
            p15.getClass();
            p17.getClass();
            if (v3_5 == 0) {
                v3_5 = "";
            }
            v14_2.k = v3_5;
            com.yunke.aioutbound.view.pay.RechargeViewModel v4_2 = new kotlin.jvm.internal.Ref$IntRef();
            if ((p15 == com.yunke.module_api.bean.RechargeTypeEnum.CUSTOMIZED_RECHARGE) && ((p18 != null) && (p18.length() > 0))) {
                try {
                    v4_2.element = Integer.parseInt(p18);
                } catch (Exception v0_2) {
                    v0_2.printStackTrace();
                }
            }
            com.yunke.module_base.vm.BaseViewModel.httpRequest$default(v14_2, new ur3(p15, p16, p17, v4_2, p19, p20, 0), new yq0(v14_2, p16, 2, p21), 0, 1, 0, 0, 0, 116, 0);
        }
        return;
    }

    public static synthetic void onPay$default(com.yunke.aioutbound.view.pay.RechargeActivity p1, com.yunke.module_api.bean.RechargeTypeEnum p2, int p3, String p4, String p5, int p6, int p7, String p8, int p9, Object p10)
    {
        if ((p9 & 16) != 0) {
            p6 = 0;
        }
        if ((p9 & 32) != 0) {
            p7 = 0;
        }
        if ((p9 & 64) != 0) {
            p8 = 0;
        }
        p1.onPay(p2, p3, p4, p5, p6, p7, p8);
        return;
    }

    private static final kotlin.Unit onPay$lambda$2(com.yunke.aioutbound.view.pay.RechargeActivity p10, com.yunke.module_api.bean.RechargeTypeEnum p11, com.yunke.module_api.bean.RechargePackageBean p12, String p13, int p14, int p15)
    {
        String v12_1;
        if (p12 == null) {
            v12_1 = 0;
        } else {
            v12_1 = p12.getId();
        }
        if (v12_1 == null) {
            v12_1 = "";
        }
        com.yunke.aioutbound.view.pay.RechargeActivity.onPay$default(p10, p11, p15, v12_1, p13, 0, p14, 0, 80, 0);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit onPay$lambda$3(com.yunke.aioutbound.view.pay.RechargeActivity p8, String p9, int p10, int p11, String p12, int p13)
    {
        p8.onPay(com.yunke.module_api.bean.RechargeTypeEnum.PACKAGE_PURCHASE, p13, p9, 0, p10, p11, p12);
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.pay.RechargeActivity p0)
    {
        return com.yunke.aioutbound.view.pay.RechargeActivity.showQrPayResult$lambda$1(p0);
    }

    private final void payTips()
    {
        new com.yunke.module_base.view.dialog.MessageDialog(this.getContext()).onShow().setContent(this.getContext().getString(com.yunke.lib_common.R$string.no_payment_completed)).setConfirm(this.getContext().getString(com.yunke.lib_common.R$string.i_have_paid)).setCancel(this.getContext().getString(com.yunke.lib_common.R$string.unpaid)).setOnClickListener(new dr3(this));
        return;
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.pay.RechargeActivity p0)
    {
        return com.yunke.aioutbound.view.pay.RechargeActivity.setListener$lambda$4(p0);
    }

    public static synthetic kotlin.Unit r(com.yunke.aioutbound.view.pay.RechargeActivity p0)
    {
        return com.yunke.aioutbound.view.pay.RechargeActivity.setListener$lambda$5(p0);
    }

    private final void rebuildSubTabs()
    {
        com.google.android.material.tabs.TabLayout$Tab v0_1 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v0_1 != null) {
            com.google.android.material.tabs.TabLayout$Tab v0_3 = v0_1.tabRecharge;
            if (v0_3 != null) {
                this.suppressTabCallback = 1;
                v0_3.removeAllTabs();
                int v1_2 = ((Iterable) this.subTabsOf(this.currentCategory)).iterator();
                while (v1_2.hasNext()) {
                    v0_3.addTab(v0_3.newTab().setText(this.tabTitleRes(((xq3) v1_2.next()))).setCustomView(ap3.item_recharge_tab));
                }
                com.google.android.material.tabs.TabLayout$Tab v0_2 = v0_3.getTabAt(0);
                if (v0_2 != null) {
                    v0_2.select();
                }
                this.suppressTabCallback = 0;
                this.selectSubTab(0);
            }
        }
        return;
    }

    private final void refreshCategoryData()
    {
        com.yunke.aioutbound.view.pay.MonthlyPackageAdapter v0_0 = this.mMonthlyAdapter;
        if (v0_0 != null) {
            java.util.ArrayList v1_0;
            java.util.Iterator v2_1 = this.rawMonthlyList;
            if (this.currentCategory != 0) {
                v1_0 = jg4.R0(v2_1);
            } else {
                v2_1.getClass();
                java.util.Iterator v2_2 = ((Iterable) v2_1);
                v1_0 = new java.util.ArrayList();
                java.util.Iterator v2_0 = v2_2.iterator();
                while (v2_0.hasNext()) {
                    Object v3_1 = v2_0.next();
                    if (((com.yunke.module_api.bean.RechargePackageBean) v3_1).getApplicableModelScope() != 2) {
                        v1_0.add(v3_1);
                    }
                }
            }
            v0_0.setList(v1_0);
        }
        com.yunke.aioutbound.view.pay.MonthlyPackageAdapter v0_1 = this.mAnnualAdapter;
        if (v0_1 != null) {
            v0_1.setList(jg4.R0(this.rawAnnualList));
        }
        return;
    }

    private final void refreshCountUi()
    {
        String v0_4 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v0_4 != null) {
            String v0_9 = v0_4.tvCount;
            if (v0_9 != null) {
                v0_9.setText(String.valueOf(this.packageCount));
            }
        }
        String v0_2 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v0_2 != null) {
            String v0_3 = v0_2.tvMinus;
            if (v0_3 != null) {
                int v1_1;
                if (this.packageCount <= 1) {
                    v1_1 = 1053609165;
                } else {
                    v1_1 = 1065353216;
                }
                v0_3.setAlpha(v1_1);
            }
        }
        String v0_5 = this.selectedPkg;
        if (v0_5 != null) {
            this.setAmount(y35.G0((v0_5.getPrice() * ((float) this.packageCount))));
        }
        return;
    }

    private final void resetAmount()
    {
        int v0_1 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v0_1 != 0) {
            int v0_2 = v0_1.tvAmount;
            if (v0_2 != 0) {
                v0_2.setText("0");
            }
        }
        this.clearPackageSelection();
        this.setPayStatus(0);
        return;
    }

    public static synthetic kotlin.Unit s(com.yunke.aioutbound.view.pay.RechargeActivity p0)
    {
        return com.yunke.aioutbound.view.pay.RechargeActivity.setListener$lambda$9(p0);
    }

    private final void selectCategory(int p5)
    {
        this.currentCategory = p5;
        android.widget.TextView v0_7 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        int v1 = 0;
        if (v0_7 != null) {
            android.widget.TextView v0_8 = v0_7.tvSegAllModels;
            if (v0_8 != null) {
                int v3;
                if (p5 != 0) {
                    v3 = 0;
                } else {
                    v3 = 1;
                }
                v0_8.setSelected(v3);
            }
        }
        android.widget.TextView v0_1 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvSegPremiumModels;
            if (v0_2 != null) {
                if (p5 == 1) {
                    v1 = 1;
                }
                v0_2.setSelected(v1);
            }
        }
        android.widget.TextView v0_5 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v0_5 != null) {
            android.widget.TextView v0_6 = v0_5.tvCategoryDesc;
            if (v0_6 != null) {
                int v5_1;
                if (p5 != 0) {
                    v5_1 = com.yunke.lib_common.R$string.recharge_category_premium_models_desc;
                } else {
                    v5_1 = com.yunke.lib_common.R$string.recharge_category_all_models_desc;
                }
                v0_6.setText(v5_1);
            }
        }
        this.rebuildSubTabs();
        return;
    }

    private final void selectPackage(com.yunke.module_api.bean.RechargePackageBean p2)
    {
        this.selectedPkg = p2;
        this.packageCount = 1;
        android.widget.LinearLayout v2_3 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v2_3 != null) {
            android.widget.LinearLayout v2_4 = v2_3.stepperLayout;
            if (v2_4 != null) {
                v2_4.setVisibility(0);
            }
        }
        this.refreshCountUi();
        return;
    }

    private final void selectSubTab(int p5)
    {
        android.widget.EditText v5_10 = ((xq3) kotlin.collections.CollectionsKt.getOrNull(this.subTabsOf(this.currentCategory), p5));
        if (v5_10 == null) {
            v5_10 = xq3.a;
        }
        this.currentSubType = v5_10;
        String v0_3 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        int v1 = 8;
        if (v0_3 != null) {
            String v0_12 = v0_3.tabUnlimitedLayout;
            if (v0_12 != null) {
                xq3 v3_1;
                if (v5_10 != xq3.a) {
                    v3_1 = 8;
                } else {
                    v3_1 = 0;
                }
                v0_12.setVisibility(v3_1);
            }
        }
        String v0_15 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v0_15 != null) {
            String v0_16 = v0_15.tabMonthlyLayout;
            if (v0_16 != null) {
                xq3 v3_3;
                if (v5_10 != xq3.b) {
                    v3_3 = 8;
                } else {
                    v3_3 = 0;
                }
                v0_16.setVisibility(v3_3);
            }
        }
        String v0_18 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v0_18 != null) {
            String v0_19 = v0_18.tabAnnualLayout;
            if (v0_19 != null) {
                if (v5_10 == xq3.c) {
                    v1 = 0;
                }
                v0_19.setVisibility(v1);
            }
        }
        android.widget.EditText v5_7 = this.mPkAdapter;
        if (v5_7 != null) {
            android.widget.EditText v5_8 = v5_7.getList();
            if (v5_8 != null) {
                android.widget.EditText v5_11 = ((Iterable) v5_8).iterator();
                while (v5_11.hasNext()) {
                    ((com.yunke.module_api.bean.RechargePackageBean) v5_11.next()).setSelect(0);
                }
            }
        }
        android.widget.EditText v5_12 = this.mPkAdapter;
        if (v5_12 != null) {
            v5_12.notifyDataSetChanged();
        }
        android.widget.EditText v5_13 = this.mMonthlyAdapter;
        if (v5_13 != null) {
            android.widget.EditText v5_14 = v5_13.getList();
            if (v5_14 != null) {
                android.widget.EditText v5_16 = ((Iterable) v5_14).iterator();
                while (v5_16.hasNext()) {
                    ((com.yunke.module_api.bean.RechargePackageBean) v5_16.next()).setSelect(0);
                }
            }
        }
        android.widget.EditText v5_17 = this.mMonthlyAdapter;
        if (v5_17 != null) {
            v5_17.notifyDataSetChanged();
        }
        android.widget.EditText v5_18 = this.mAnnualAdapter;
        if (v5_18 != null) {
            android.widget.EditText v5_19 = v5_18.getList();
            if (v5_19 != null) {
                android.widget.EditText v5_21 = ((Iterable) v5_19).iterator();
                while (v5_21.hasNext()) {
                    ((com.yunke.module_api.bean.RechargePackageBean) v5_21.next()).setSelect(0);
                }
            }
        }
        android.widget.EditText v5_22 = this.mAnnualAdapter;
        if (v5_22 != null) {
            v5_22.notifyDataSetChanged();
        }
        android.widget.EditText v5_23 = this.mAmountAdapter;
        if (v5_23 != null) {
            android.widget.EditText v5_24 = v5_23.getList();
            if (v5_24 != null) {
                android.widget.EditText v5_26 = ((Iterable) v5_24).iterator();
                while (v5_26.hasNext()) {
                    ((lc) v5_26.next()).c(0);
                }
            }
        }
        android.widget.EditText v5_27 = this.mAmountAdapter;
        if (v5_27 != null) {
            v5_27.notifyDataSetChanged();
        }
        android.widget.EditText v5_2 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v5_2 != null) {
            android.widget.EditText v5_3 = v5_2.customLayout;
            if (v5_3 != null) {
                android.widget.EditText v5_4 = v5_3.etAmount;
                if (v5_4 != null) {
                    v5_4.setText("");
                }
            }
        }
        this.resetAmount();
        this.setEffectiveType(1);
        this.refreshCategoryData();
        this.updateTitleTipsVisibility();
        return;
    }

    private final void setAmount(int p6)
    {
        android.widget.TextView v0_1 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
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
        android.widget.TextView v0_1 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvAmount;
            if (v0_2 != null) {
                v0_2.setText(p2);
            }
        }
        this.setPayStatus(1);
        return;
    }

    private final void setEffectiveType(int p3)
    {
        this.effectiveType = p3;
        int v0 = 1;
        if (p3 != 1) {
            v0 = 0;
        }
        android.widget.TextView v3_8 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v3_8 != null) {
            android.widget.TextView v3_9 = v3_8.tvEffCurrentMonth;
            if (v3_9 != null) {
                v3_9.setSelected(v0);
            }
        }
        android.widget.TextView v3_2 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v3_2 != null) {
            android.widget.TextView v3_3 = v3_2.tvEffNextMonth;
            if (v3_3 != null) {
                v3_3.setSelected((v0 ^ 1));
            }
        }
        android.widget.TextView v3_5 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v3_5 != null) {
            android.widget.TextView v3_6 = v3_5.tvEffHint;
            if (v3_6 != null) {
                int v1_1;
                if (v0 == 0) {
                    v1_1 = com.yunke.lib_common.R$string.recharge_next_month_effective_hint;
                } else {
                    v1_1 = com.yunke.lib_common.R$string.recharge_monthly_tip;
                }
                v3_6.setText(v1_1);
            }
        }
        this.updateMonthlyWarning(v0);
        return;
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.pay.RechargeActivity p0)
    {
        p0.onBackPressed();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$1(com.yunke.aioutbound.view.pay.RechargeActivity p0)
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

    private static final kotlin.Unit setListener$lambda$3(com.yunke.aioutbound.view.pay.RechargeActivity p1)
    {
        if (p1.currentCategory != 0) {
            p1.selectCategory(0);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$4(com.yunke.aioutbound.view.pay.RechargeActivity p2)
    {
        if (p2.currentCategory != 1) {
            p2.selectCategory(1);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$5(com.yunke.aioutbound.view.pay.RechargeActivity p2)
    {
        ee.z(p2.getContext(), "/App/MonthlyMinuteDetailActivity", p2.balanceBundle(), p2.getContext());
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$6(com.yunke.aioutbound.view.pay.RechargeActivity p1)
    {
        p1.setEffectiveType(1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$7(com.yunke.aioutbound.view.pay.RechargeActivity p1)
    {
        p1.setEffectiveType(2);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$8(com.yunke.aioutbound.view.pay.RechargeActivity p2)
    {
        int v0_0 = p2.packageCount;
        if (v0_0 > 1) {
            p2.packageCount = (v0_0 - 1);
            p2.refreshCountUi();
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$9(com.yunke.aioutbound.view.pay.RechargeActivity p1)
    {
        p1.packageCount = (p1.packageCount + 1);
        p1.refreshCountUi();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.pay.RechargeActivity p0, java.util.List p1)
    {
        kotlin.Unit v0_1 = p0.mPkAdapter;
        if (v0_1 != null) {
            p1.getClass();
            v0_1.setList(p1);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.pay.RechargeActivity p0, java.util.List p1)
    {
        p1.getClass();
        p0.rawMonthlyList = p1;
        p0.refreshCategoryData();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2(com.yunke.aioutbound.view.pay.RechargeActivity p0, java.util.List p1)
    {
        p1.getClass();
        p0.rawAnnualList = p1;
        p0.refreshCategoryData();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$3(com.yunke.aioutbound.view.pay.RechargeActivity p0, java.util.List p1)
    {
        kotlin.Unit v0_1 = p0.mAmountAdapter;
        if (v0_1 != null) {
            p1.getClass();
            v0_1.setList(p1);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$4(com.yunke.aioutbound.view.pay.RechargeActivity p0, Boolean p1)
    {
        p0.payTips();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$5(com.yunke.aioutbound.view.pay.RechargeActivity p0, com.yunke.aioutbound.bean.QrPayBean p1)
    {
        p1.getClass();
        p0.showQrPayDialog(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$6(com.yunke.aioutbound.view.pay.RechargeActivity p0, com.yunke.aioutbound.bean.QrPayResultBean p1)
    {
        p1.getClass();
        p0.showQrPayResult(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$7(com.yunke.aioutbound.view.pay.RechargeActivity p2, com.yunke.module_api.bean.CompanyBalanceBean p3)
    {
        p2.companyBalance = p3;
        int v0_3 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) p2.viewBinding());
        if (v0_3 != 0) {
            int v0_5 = v0_3.tvMinuteValue;
            if (v0_5 != 0) {
                v0_5.setText(p3.getTotalMinuter());
            }
        }
        if (p3.getDeductStrategy() != 1) {
            android.widget.TextView v2_2 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) p2.viewBinding());
            if (v2_2 != null) {
                android.widget.TextView v2_3 = v2_2.tvUnlimitedMinutes;
                if (v2_3 != null) {
                    v2_3.setText(String.valueOf((p3.getCustomizeMinutes() + p3.getMinutes())));
                }
            }
        } else {
            android.widget.TextView v2_5 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) p2.viewBinding());
            if (v2_5 != null) {
                android.widget.TextView v2_6 = v2_5.tvUnlimitedMinutes;
                if (v2_6 != null) {
                    v2_6.setText(String.valueOf((p3.getUserCustomizeMinutes() + p3.getUserMinutes())));
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$8(com.yunke.aioutbound.view.pay.RechargeActivity p0, String p1)
    {
        kotlin.Unit v0_2 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) p0.viewBinding());
        if (v0_2 != null) {
            kotlin.Unit v0_3 = v0_2.tvMonthlyMinutes;
            if (v0_3 != null) {
                v0_3.setText(p1);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$9(com.yunke.aioutbound.view.pay.RechargeActivity p2, String p3)
    {
        int v0_2;
        int v0_1 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) p2.viewBinding());
        android.widget.LinearLayout v1 = 0;
        if (v0_1 == 0) {
            v0_2 = 0;
        } else {
            v0_2 = v0_1.tvAccountTip;
        }
        int v2_6 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) p2.viewBinding());
        if (v2_6 != 0) {
            v1 = v2_6.tipAccountLayout;
        }
        if ((p3 != null) && (p3.length() != 0)) {
            if (v0_2 != 0) {
                v0_2.setText(p3);
            }
            if (v1 != null) {
                v1.setVisibility(0);
            }
        } else {
            if (v1 != null) {
                v1.setVisibility(8);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void setPayStatus(boolean p2)
    {
        android.widget.TextView v0_2 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.tvPay;
            if (v0_3 != null) {
                v0_3.setEnabled(p2);
            }
        }
        android.widget.TextView v0_5 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v0_5 != null) {
            android.widget.TextView v0_1 = v0_5.tvPay;
            if (v0_1 != null) {
                v0_1.setClickable(p2);
            }
        }
        android.widget.TextView v1_2 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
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

    private final void showQrPayDialog(com.yunke.aioutbound.bean.QrPayBean p9)
    {
        this.pendingQrAmountText = p9.getAmountText();
        String v0_2 = this.payQrCodeDialog;
        if (v0_2 != null) {
            v0_2.dismiss();
        }
        String v0_7 = ((com.yunke.aioutbound.view.pay.RechargeViewModel) this.viewModel());
        if (v0_7 != null) {
            String v1_0 = p9.getOrderId();
            v0_7.c();
            if ((v1_0 != null) && (v1_0.length() != 0)) {
                en3 v2_2 = new en3(androidx.lifecycle.ViewModelKt.getViewModelScope(v0_7), new mr3(v0_7, 7));
                v2_2.d(v1_0);
                v0_7.l = v2_2;
            } else {
                String v0_1 = v0_7.getTAG();
                v0_1.getClass();
                com.yunke.lib_common.util.LogUtil.w(v0_1, "startQrPayWatch 忽略：orderNo 为空");
            }
        }
        en3 v2_4 = new com.yunke.aioutbound.view.pay.PayQrCodeDialog(this.getContext(), p9, new tq3(this, 2), new sq3(this, 10), new sq3(this, 11));
        v2_4.show();
        this.payQrCodeDialog = v2_4;
        return;
    }

    private static final kotlin.Unit showQrPayDialog$lambda$0(com.yunke.aioutbound.view.pay.RechargeActivity p10, String p11)
    {
        com.yunke.aioutbound.bean.QrPayResultBean v0_1 = ((com.yunke.aioutbound.view.pay.RechargeViewModel) p10.viewModel());
        if (v0_1 != null) {
            int v10_6 = v0_1.l;
            if (v10_6 != 0) {
                v10_6.b(p11, new ef2(v0_1, 11));
            } else {
                if ((p11 != null) && (p11.length() != 0)) {
                    com.yunke.module_base.vm.BaseViewModel.httpRequest$default(v0_1, new nr3(p11, 0), new mr3(v0_1, 5), new mr3(v0_1, 6), 1, 0, 0, 0, 48, 0);
                } else {
                    v0_1.j.postValue(new com.yunke.aioutbound.bean.QrPayResultBean(0, 0, 2, 0));
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit showQrPayDialog$lambda$1(com.yunke.aioutbound.view.pay.RechargeActivity p4)
    {
        com.yunke.aioutbound.bean.QrPayResultBean v0_1 = ((com.yunke.aioutbound.view.pay.RechargeViewModel) p4.viewModel());
        if (v0_1 != null) {
            v0_1.c();
        }
        p4.showQrPayResult(new com.yunke.aioutbound.bean.QrPayResultBean(0, 0, 2, 0));
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit showQrPayDialog$lambda$2(com.yunke.aioutbound.view.pay.RechargeActivity p1)
    {
        int v0_1 = ((com.yunke.aioutbound.view.pay.RechargeViewModel) p1.viewModel());
        if (v0_1 != 0) {
            v0_1.c();
        }
        p1.payQrCodeDialog = 0;
        return kotlin.Unit.INSTANCE;
    }

    private final void showQrPayResult(com.yunke.aioutbound.bean.QrPayResultBean p4)
    {
        int v0_2 = ((com.yunke.aioutbound.view.pay.RechargeViewModel) this.viewModel());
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
            v4_5.a = new sq3(this, 0);
            v4_5.show();
            return;
        }
    }

    private static final kotlin.Unit showQrPayResult$lambda$1(com.yunke.aioutbound.view.pay.RechargeActivity p2)
    {
        com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_pay_success").postLiveData(Boolean.TRUE);
        p2.onBackPressed();
        return kotlin.Unit.INSTANCE;
    }

    private final java.util.List subTabsOf(int p1)
    {
        if (p1 != null) {
            return kotlin.collections.CollectionsKt.listOf(new xq3[] {xq3.b, xq3.c}));
        } else {
            return kotlin.collections.CollectionsKt.listOf(new xq3[] {xq3.a, xq3.b}));
        }
    }

    public static synthetic kotlin.Unit t(com.yunke.aioutbound.view.pay.RechargeActivity p0)
    {
        return com.yunke.aioutbound.view.pay.RechargeActivity.setListener$lambda$6(p0);
    }

    private final int tabTitleRes(xq3 p1)
    {
        int v0_4 = yq3.$EnumSwitchMapping$0[p1.ordinal()];
        if (v0_4 == 1) {
            return com.yunke.lib_common.R$string.recharge_unlimited_tab;
        } else {
            if (v0_4 == 2) {
                return com.yunke.lib_common.R$string.recharge_monthly_tab;
            } else {
                if (v0_4 != 3) {
                    wq1.q();
                    return 0;
                } else {
                    return com.yunke.lib_common.R$string.recharge_annual_tab;
                }
            }
        }
    }

    public static synthetic kotlin.Unit u(com.yunke.aioutbound.view.pay.RechargeActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.pay.RechargeActivity.setLiveDataListener$lambda$9(p0, p1);
    }

    private final void updateMonthlyWarning(boolean p3)
    {
        int v3_1;
        int vtmp2 = java.util.Calendar.getInstance().get(5);
        int v1_0 = 0;
        if ((p3 == 0) || (vtmp2 < 21)) {
            v3_1 = 0;
        } else {
            v3_1 = 1;
        }
        int v2_3;
        int v2_2 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v2_2 == 0) {
            v2_3 = 0;
        } else {
            v2_3 = v2_2.tvMonthlyWarning;
        }
        if (v2_3 != 0) {
            if (v3_1 == 0) {
                v1_0 = 8;
            }
            v2_3.setVisibility(v1_0);
        }
        if (v2_3 != 0) {
            v2_3.setSelected(v3_1);
        }
        return;
    }

    private final void updateTitleTipsVisibility()
    {
        android.widget.TextView v0_1 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.pkLayout;
            if (v0_2 != null) {
                android.widget.TextView v0_3 = v0_2.tvTitleTips;
                if (v0_3 != null) {
                    if ((!com.yunke.lib_http.account.AccountManage.INSTANCE.isPersonal()) || (this.currentSubType != xq3.a)) {
                        int v2_2 = 8;
                    } else {
                        v2_2 = 0;
                    }
                    v0_3.setVisibility(v2_2);
                }
            }
        }
        return;
    }

    public static synthetic kotlin.Unit v(com.yunke.aioutbound.view.pay.RechargeActivity p0)
    {
        return com.yunke.aioutbound.view.pay.RechargeActivity.setListener$lambda$7(p0);
    }

    public static synthetic kotlin.Unit w(com.yunke.aioutbound.view.pay.RechargeActivity p0, com.yunke.module_api.bean.CompanyBalanceBean p1)
    {
        return com.yunke.aioutbound.view.pay.RechargeActivity.setLiveDataListener$lambda$7(p0, p1);
    }

    public static synthetic kotlin.Unit x(com.yunke.aioutbound.view.pay.RechargeActivity p0)
    {
        return com.yunke.aioutbound.view.pay.RechargeActivity.setListener$lambda$8(p0);
    }

    public static synthetic kotlin.Unit y(com.yunke.aioutbound.view.pay.RechargeActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.pay.RechargeActivity.setLiveDataListener$lambda$4(p0, p1);
    }

    public static synthetic kotlin.Unit z(com.yunke.aioutbound.view.pay.RechargeActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.pay.RechargeActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public void initData()
    {
        com.yunke.aioutbound.view.pay.RechargeViewModel v0_24 = com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1084227584);
        this.mPkAdapter = new com.yunke.aioutbound.view.pay.MonthlyPackageAdapter(this.unlimitedItemClickListener, com.yunke.lib_common.R$string.minutes);
        com.yunke.aioutbound.view.pay.MonthlyPackageAdapter v1_4 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v1_4 != null) {
            com.yunke.aioutbound.view.pay.MonthlyPackageAdapter v1_7 = v1_4.pkLayout;
            if (v1_7 != null) {
                com.yunke.aioutbound.view.pay.MonthlyPackageAdapter v1_11 = v1_7.recyclerView;
                if (v1_11 != null) {
                    v1_11.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.getContext()));
                }
            }
        }
        com.yunke.aioutbound.view.pay.MonthlyPackageAdapter v1_14 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v1_14 != null) {
            com.yunke.aioutbound.view.pay.MonthlyPackageAdapter v1_15 = v1_14.pkLayout;
            if (v1_15 != null) {
                com.yunke.aioutbound.view.pay.MonthlyPackageAdapter v1_16 = v1_15.recyclerView;
                if (v1_16 != null) {
                    v1_16.setNestedScrollingEnabled(0);
                }
            }
        }
        com.yunke.aioutbound.view.pay.MonthlyPackageAdapter v1_18 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v1_18 != null) {
            com.yunke.aioutbound.view.pay.MonthlyPackageAdapter v1_19 = v1_18.pkLayout;
            if (v1_19 != null) {
                com.yunke.aioutbound.view.pay.MonthlyPackageAdapter v1_20 = v1_19.recyclerView;
                if (v1_20 != null) {
                    v1_20.setAdapter(this.mPkAdapter);
                }
            }
        }
        com.yunke.aioutbound.view.pay.MonthlyPackageAdapter v1_22 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v1_22 != null) {
            com.yunke.aioutbound.view.pay.MonthlyPackageAdapter v1_23 = v1_22.customLayout;
            if (v1_23 != null) {
                com.yunke.aioutbound.view.pay.MonthlyPackageAdapter v1_24 = v1_23.tvSubTitle;
                if (v1_24 != null) {
                    v1_24.setText(this.getString(com.yunke.lib_common.R$string.per_minute_yuan, new Object[] {String.valueOf(this.PER_MINUTE_YUAN)})));
                }
            }
        }
        com.yunke.aioutbound.view.pay.MonthlyPackageAdapter v1_27 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v1_27 != null) {
            com.yunke.aioutbound.view.pay.MonthlyPackageAdapter v1_28 = v1_27.customLayout;
            if (v1_28 != null) {
                com.yunke.aioutbound.view.pay.MonthlyPackageAdapter v1_29 = v1_28.recyclerView;
                if (v1_29 != null) {
                    v1_29.addItemDecoration(new com.yunke.lib_common.recycler.SpaceItemDecoration(v0_24));
                }
            }
        }
        com.yunke.aioutbound.view.pay.RechargeViewModel v0_26 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v0_26 != null) {
            com.yunke.aioutbound.view.pay.RechargeViewModel v0_27 = v0_26.customLayout;
            if (v0_27 != null) {
                com.yunke.aioutbound.view.pay.RechargeViewModel v0_28 = v0_27.recyclerView;
                if (v0_28 != null) {
                    v0_28.setLayoutManager(new androidx.recyclerview.widget.GridLayoutManager(this.getContext(), 3));
                }
            }
        }
        this.mAmountAdapter = new com.yunke.aioutbound.view.pay.RechargeAmountAdapter(this.amountListener);
        com.yunke.aioutbound.view.pay.RechargeViewModel v0_32 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v0_32 != null) {
            com.yunke.aioutbound.view.pay.RechargeViewModel v0_33 = v0_32.customLayout;
            if (v0_33 != null) {
                com.yunke.aioutbound.view.pay.RechargeViewModel v0_34 = v0_33.recyclerView;
                if (v0_34 != null) {
                    v0_34.setAdapter(this.mAmountAdapter);
                }
            }
        }
        this.mMonthlyAdapter = new com.yunke.aioutbound.view.pay.MonthlyPackageAdapter(this.monthlyItemClickListener, 0, 2, 0);
        com.yunke.aioutbound.view.pay.RechargeViewModel v0_3 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v0_3 != null) {
            com.yunke.aioutbound.view.pay.RechargeViewModel v0_4 = v0_3.rvMonthlyPackages;
            if (v0_4 != null) {
                v0_4.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.getContext()));
            }
        }
        com.yunke.aioutbound.view.pay.RechargeViewModel v0_6 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v0_6 != null) {
            com.yunke.aioutbound.view.pay.RechargeViewModel v0_7 = v0_6.rvMonthlyPackages;
            if (v0_7 != null) {
                v0_7.setAdapter(this.mMonthlyAdapter);
            }
        }
        com.yunke.aioutbound.view.pay.RechargeViewModel v0_9 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v0_9 != null) {
            com.yunke.aioutbound.view.pay.RechargeViewModel v0_10 = v0_9.rvMonthlyPackages;
            if (v0_10 != null) {
                v0_10.setNestedScrollingEnabled(0);
            }
        }
        this.mAnnualAdapter = new com.yunke.aioutbound.view.pay.MonthlyPackageAdapter(this.annualItemClickListener, com.yunke.lib_common.R$string.recharge_annual_minutes_unit);
        com.yunke.aioutbound.view.pay.RechargeViewModel v0_14 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v0_14 != null) {
            com.yunke.aioutbound.view.pay.RechargeViewModel v0_15 = v0_14.rvAnnualPackages;
            if (v0_15 != null) {
                v0_15.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.getContext()));
            }
        }
        com.yunke.aioutbound.view.pay.RechargeViewModel v0_17 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v0_17 != null) {
            com.yunke.aioutbound.view.pay.RechargeViewModel v0_18 = v0_17.rvAnnualPackages;
            if (v0_18 != null) {
                v0_18.setAdapter(this.mAnnualAdapter);
            }
        }
        com.yunke.aioutbound.view.pay.RechargeViewModel v0_20 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v0_20 != null) {
            com.yunke.aioutbound.view.pay.RechargeViewModel v0_21 = v0_20.rvAnnualPackages;
            if (v0_21 != null) {
                v0_21.setNestedScrollingEnabled(0);
            }
        }
        this.selectCategory(0);
        this.resetAmount();
        com.yunke.aioutbound.view.pay.RechargeViewModel v0_23 = ((com.yunke.aioutbound.view.pay.RechargeViewModel) this.viewModel());
        if (v0_23 != null) {
            v0_23.loadData(this.getContext());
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

    public void setListener()
    {
        sq3 v1_26;
        com.yunke.lib_common.listener.ViewClick v0 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        sq3 v1_18 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        android.widget.TextView v2 = 0;
        if (v1_18 == null) {
            v1_26 = 0;
        } else {
            v1_26 = v1_18.ibBack;
        }
        sq3 v1_12;
        v0.setOnTouchListener(v1_26, new sq3(this, 1));
        sq3 v1_11 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v1_11 == null) {
            v1_12 = 0;
        } else {
            v1_12 = v1_11.tvPay;
        }
        v0.setOnTouchListener(v1_12, new sq3(this, 2));
        sq3 v1_15 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v1_15 != null) {
            sq3 v1_16 = v1_15.customLayout;
            if (v1_16 != null) {
                sq3 v1_17 = v1_16.etAmount;
                if (v1_17 != null) {
                    v1_17.addTextChangedListener(this.amountTextWatcher);
                }
            }
        }
        sq3 v1_20 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v1_20 != null) {
            sq3 v1_21 = v1_20.customLayout;
            if (v1_21 != null) {
                sq3 v1_22 = v1_21.etAmount;
                if (v1_22 != null) {
                    int v3_10 = new android.text.InputFilter$LengthFilter(10);
                    ja3 v6_2 = new ja3(1);
                    android.text.InputFilter[] v5_1 = new android.text.InputFilter[2];
                    v5_1[0] = v3_10;
                    v5_1[1] = v6_2;
                    v1_22.setFilters(v5_1);
                }
            }
        }
        sq3 v1_25;
        sq3 v1_24 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v1_24 == null) {
            v1_25 = 0;
        } else {
            v1_25 = v1_24.tvSegAllModels;
        }
        sq3 v1_29;
        v0.setOnClickListener(v1_25, new sq3(this, 3));
        sq3 v1_28 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v1_28 == null) {
            v1_29 = 0;
        } else {
            v1_29 = v1_28.tvSegPremiumModels;
        }
        v0.setOnClickListener(v1_29, new sq3(this, 4));
        sq3 v1_31 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v1_31 != null) {
            sq3 v1_32 = v1_31.tabRecharge;
            if (v1_32 != null) {
                v1_32.addOnTabSelectedListener(new er3(this));
            }
        }
        sq3 v1_35;
        sq3 v1_34 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v1_34 == null) {
            v1_35 = 0;
        } else {
            v1_35 = v1_34.cardMonthly;
        }
        sq3 v1_38;
        v0.setOnClickListener(v1_35, new sq3(this, 5));
        sq3 v1_37 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v1_37 == null) {
            v1_38 = 0;
        } else {
            v1_38 = v1_37.tvEffCurrentMonth;
        }
        sq3 v1_2;
        v0.setOnClickListener(v1_38, new sq3(this, 6));
        sq3 v1_1 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v1_1 == null) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.tvEffNextMonth;
        }
        sq3 v1_5;
        v0.setOnClickListener(v1_2, new sq3(this, 7));
        sq3 v1_4 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v1_4 == null) {
            v1_5 = 0;
        } else {
            v1_5 = v1_4.tvMinus;
        }
        v0.setOnClickListener(v1_5, new sq3(this, 8));
        sq3 v1_7 = ((com.yunke.aioutbound.databinding.ActivityRechargeBinding) this.viewBinding());
        if (v1_7 != null) {
            v2 = v1_7.tvPlus;
        }
        v0.setOnClickListener(v2, new sq3(this, 9));
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_11 = ((com.yunke.aioutbound.view.pay.RechargeViewModel) this.viewModel());
        if (v0_11 != null) {
            androidx.lifecycle.MutableLiveData v0_19 = v0_11.a;
            if (v0_19 != null) {
                v0_19.observe(this, new l32(23, new tq3(this, 1)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_6 = ((com.yunke.aioutbound.view.pay.RechargeViewModel) this.viewModel());
        if (v0_6 != null) {
            androidx.lifecycle.MutableLiveData v0_7 = v0_6.b;
            if (v0_7 != null) {
                v0_7.observe(this, new l32(23, new tq3(this, 3)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_10 = ((com.yunke.aioutbound.view.pay.RechargeViewModel) this.viewModel());
        if (v0_10 != null) {
            androidx.lifecycle.MutableLiveData v0_12 = v0_10.c;
            if (v0_12 != null) {
                v0_12.observe(this, new l32(23, new tq3(this, 4)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_14 = ((com.yunke.aioutbound.view.pay.RechargeViewModel) this.viewModel());
        if (v0_14 != null) {
            androidx.lifecycle.MutableLiveData v0_15 = v0_14.d;
            if (v0_15 != null) {
                v0_15.observe(this, new l32(23, new tq3(this, 5)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_17 = ((com.yunke.aioutbound.view.pay.RechargeViewModel) this.viewModel());
        if (v0_17 != null) {
            androidx.lifecycle.MutableLiveData v0_18 = v0_17.h;
            if (v0_18 != null) {
                v0_18.observe(this, new l32(23, new tq3(this, 6)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_21 = ((com.yunke.aioutbound.view.pay.RechargeViewModel) this.viewModel());
        if (v0_21 != null) {
            androidx.lifecycle.MutableLiveData v0_22 = v0_21.i;
            if (v0_22 != null) {
                v0_22.observe(this, new l32(23, new tq3(this, 7)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_24 = ((com.yunke.aioutbound.view.pay.RechargeViewModel) this.viewModel());
        if (v0_24 != null) {
            androidx.lifecycle.MutableLiveData v0_25 = v0_24.j;
            if (v0_25 != null) {
                v0_25.observe(this, new l32(23, new tq3(this, 8)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_27 = ((com.yunke.aioutbound.view.pay.RechargeViewModel) this.viewModel());
        if (v0_27 != null) {
            androidx.lifecycle.MutableLiveData v0_28 = v0_27.e;
            if (v0_28 != null) {
                v0_28.observe(this, new l32(23, new tq3(this, 9)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_0 = ((com.yunke.aioutbound.view.pay.RechargeViewModel) this.viewModel());
        if (v0_0 != null) {
            androidx.lifecycle.MutableLiveData v0_1 = v0_0.f;
            if (v0_1 != null) {
                v0_1.observe(this, new l32(23, new tq3(this, 10)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_3 = ((com.yunke.aioutbound.view.pay.RechargeViewModel) this.viewModel());
        if (v0_3 != null) {
            androidx.lifecycle.MutableLiveData v0_4 = v0_3.g;
            if (v0_4 != null) {
                v0_4.observe(this, new l32(23, new tq3(this, 0)));
            }
        }
        return;
    }
}

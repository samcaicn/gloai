package com.yunke.aioutbound.view.clue;
public final class ClueFilterDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static final synthetic int f;
    public final int a;
    public kotlin.jvm.functions.Function1 b;
    public java.util.List c;
    public final java.util.Map d;
    public final java.util.List e;

    public ClueFilterDialog(android.content.Context p25, int p26)
    {
        p25.getClass();
        com.yunke.aioutbound.view.clue.ClueFilterDialog v0_1 = super(p25, com.yunke.module_base.R$style.FullScreenDialogTheme);
        v0_1.a = p26;
        v0_1.c = kotlin.collections.CollectionsKt.emptyList();
        kotlin.Triple v4 = "续存";
        kotlin.Triple v6 = "迁出";
        kotlin.Triple v3_4 = kotlin.TuplesKt.to("status", kotlin.TuplesKt.to("经营状态", kotlin.collections.CollectionsKt.listOf(new String[] {"不限", "注销"}))));
        v6 = "1-5年";
        kotlin.TuplesKt.to("registerTime", kotlin.TuplesKt.to("注册时间", kotlin.collections.CollectionsKt.listOf(new String[] {"不限", "15年以上"}))));
        kotlin.Triple v16 = "500-1000人";
        String v13 = "20-50人";
        String v15 = "100-500人";
        kotlin.TuplesKt.to("companySize", kotlin.TuplesKt.to("公司规模", kotlin.collections.CollectionsKt.listOf(new String[] {"不限", "1000人以上"}))));
        kotlin.TuplesKt.to("unlockTime", kotlin.TuplesKt.to("线索解锁时间", kotlin.collections.CollectionsKt.listOf(new String[] {"不限", "今天解锁", "近3天解锁", "近7天解锁"}))));
        kotlin.TuplesKt.to("lastCallTime", kotlin.TuplesKt.to("最后一次外呼时间", kotlin.collections.CollectionsKt.listOf(new String[] {"不限", "未发起外呼", "15天内无外呼", "自定义"}))));
        kotlin.TuplesKt.to("fetchStatus", kotlin.TuplesKt.to("客户领取状态", kotlin.collections.CollectionsKt.listOf(new String[] {"全部", "未领取", "已领取", "领取失败"}))));
        v0_1.d = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {v3_4, kotlin.TuplesKt.to("aiCallTask", kotlin.TuplesKt.to("是否创建外呼", kotlin.collections.CollectionsKt.listOf(new String[] {"不限", "已创建", "未创建"}))))}));
        java.util.List v1_3 = new kotlin.Triple(Integer.valueOf(jo3.clIndustry), Integer.valueOf(jo3.tvIndustryValue), "industry");
        kotlin.Triple v3_3 = new kotlin.Triple(Integer.valueOf(jo3.clStatus), Integer.valueOf(jo3.tvStatusValue), "status");
        new kotlin.Triple(Integer.valueOf(jo3.clRegisterTime), Integer.valueOf(jo3.tvRegisterTimeValue), "registerTime");
        new kotlin.Triple(Integer.valueOf(jo3.clCompanySize), Integer.valueOf(jo3.tvCompanySizeValue), "companySize");
        kotlin.Triple v5_8 = new kotlin.Triple(Integer.valueOf(jo3.clUnlockTime), Integer.valueOf(jo3.tvUnlockTimeValue), "unlockTime");
        new kotlin.Triple(Integer.valueOf(jo3.clLastCallTime), Integer.valueOf(jo3.tvLastCallTimeValue), "lastCallTime");
        kotlin.Triple v17 = v3_3;
        kotlin.Triple v20 = v5_8;
        kotlin.Triple v22 = new kotlin.Triple(Integer.valueOf(jo3.clFetchStatus), Integer.valueOf(jo3.tvFetchStatusValue), "fetchStatus");
        v0_1.e = kotlin.collections.CollectionsKt.listOf(new kotlin.Triple[] {v1_3, new kotlin.Triple(Integer.valueOf(jo3.clAiCallTask), Integer.valueOf(jo3.tvAiCallTaskValue), "aiCallTask")}));
        return;
    }

    public synthetic ClueFilterDialog(android.content.Context p1, int p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public final ih0 c()
    {
        boolean v1_4 = Integer.valueOf(1);
        java.util.Date v2_8 = Integer.valueOf(2);
        com.yunke.aioutbound.databinding.DialogClueFilterBinding v3_1 = ((com.yunke.aioutbound.databinding.DialogClueFilterBinding) this.getMViewBinding());
        if (v3_1 != null) {
            java.util.Locale v4_4;
            java.util.Locale v4_2 = v3_1.tvIndustryValue.getText();
            if (v4_2 == null) {
                v4_4 = "不限";
            } else {
                v4_4 = v4_2.toString();
                if (v4_4 == null) {
                }
            }
            int v0_20;
            String v8_0 = 0;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v4_4, "不限")) {
                if (!kotlin.text.StringsKt.q(v4_4, " > ")) {
                    v0_20 = new kotlin.Pair(v4_4, 0);
                } else {
                    java.util.Locale v4_7 = kotlin.text.StringsKt.S(v4_4, new String[] {" > "}), 0, 6);
                    v0_20 = new kotlin.Pair(v4_7.get(0), v4_7.get(1));
                }
            } else {
                v0_20 = new kotlin.Pair(0, 0);
            }
            int v0_26;
            String v10_2 = ((String) v0_20.component1());
            String v11_2 = ((String) v0_20.component2());
            int v0_25 = v3_1.tvFetchStatusValue.getText();
            if (v0_25 == 0) {
                v0_26 = "全部";
            } else {
                v0_26 = v0_25.toString();
                if (v0_26 == 0) {
                }
            }
            Integer v19;
            java.util.Locale v4_9 = v0_26.hashCode();
            if (v4_9 == 24343938) {
                if (v0_26.equals("已领取")) {
                    v19 = v1_4;
                } else {
                    v19 = 0;
                }
            } else {
                if (v4_9 == 26611898) {
                    if (v0_26.equals("未领取")) {
                        v19 = Integer.valueOf(0);
                    }
                } else {
                    if ((v4_9 == 1184588324) && (v0_26.equals("领取失败"))) {
                        v19 = v2_8;
                    }
                }
            }
            int v0_33;
            int v0_32 = v3_1.tvAiCallTaskValue.getText();
            if (v0_32 == 0) {
                v0_33 = 0;
            } else {
                v0_33 = v0_32.toString();
            }
            int v0_1;
            int v20;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_33, "已创建")) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_33, "未创建")) {
                    v20 = 0;
                } else {
                    v0_1 = Boolean.FALSE;
                    v20 = v0_1;
                }
            } else {
                v0_1 = Boolean.TRUE;
            }
            int v0_4;
            int v0_3 = v3_1.tvLastCallTimeValue.getText();
            if (v0_3 == 0) {
                v0_4 = 0;
            } else {
                v0_4 = v0_3.toString();
            }
            boolean v16;
            if (v0_4 == 0) {
                v16 = 0;
            } else {
                int v6_0 = v0_4.hashCode();
                if (v6_0 == -1987584666) {
                    if (v0_4.equals("15天内无外呼")) {
                        v16 = v2_8;
                        if ((!v16) || ((v16.intValue() != 3) || (v0_4 == 0))) {
                            String v17 = 0;
                            String v18 = 0;
                        } else {
                            v17 = kotlin.text.StringsKt.trim(kotlin.text.StringsKt.P(v0_4, "之后无外呼", "")).toString();
                            v18 = new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault()).format(java.util.Calendar.getInstance().getTime());
                        }
                        int v0_9 = v3_1.tvStatusValue.getText();
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v0_9, "不限")) {
                            v0_9 = 0;
                        }
                        int v12_0;
                        if (v0_9 == 0) {
                            v12_0 = 0;
                        } else {
                            v12_0 = v0_9.toString();
                        }
                        int v0_12 = v3_1.tvRegisterTimeValue.getText();
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v0_12, "不限")) {
                            v0_12 = 0;
                        }
                        int v13_0;
                        if (v0_12 == 0) {
                            v13_0 = 0;
                        } else {
                            v13_0 = v0_12.toString();
                        }
                        int v0_15 = v3_1.tvCompanySizeValue.getText();
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v0_15, "不限")) {
                            v0_15 = 0;
                        }
                        int v14_0;
                        if (v0_15 == 0) {
                            v14_0 = 0;
                        } else {
                            v14_0 = v0_15.toString();
                        }
                        int v0_18 = v3_1.tvUnlockTimeValue.getText();
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v0_18, "不限")) {
                            v0_18 = 0;
                        }
                        if (v0_18 != 0) {
                            v8_0 = v0_18.toString();
                        }
                        return new ih0(v10_2, v11_2, v12_0, v13_0, v14_0, v8_0, v16, v17, v18, v19, v20);
                    } else {
                        v1_4 = Integer.valueOf(3);
                    }
                } else {
                    if (v6_0 == -704857450) {
                        if (!v0_4.equals("未发起外呼")) {
                        }
                    } else {
                        if ((v6_0 == 657891) && (v0_4.equals("不限"))) {
                        }
                    }
                }
                v16 = v1_4;
            }
        } else {
            return new ih0(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
        }
    }

    public final void d()
    {
        int v2_0;
        com.yunke.lib_common.animation.AnimationUtil v0_1 = new com.yunke.lib_common.animation.AnimationUtil();
        android.content.Context v1 = this.getContext();
        v1.getClass();
        int v2_2 = ((com.yunke.aioutbound.databinding.DialogClueFilterBinding) this.getMViewBinding());
        if (v2_2 == 0) {
            v2_0 = 0;
        } else {
            v2_0 = v2_2.contentLayout;
        }
        v0_1.startAnimation(v1, v2_0, com.yunke.module_base.R$anim.view_out_from_down, new lh0(this));
        return;
    }

    public final void e()
    {
        int v4_1;
        this.show();
        com.yunke.lib_common.animation.AnimationUtil v0_1 = new com.yunke.lib_common.animation.AnimationUtil();
        android.content.Context v1 = this.getContext();
        v1.getClass();
        int v4_3 = ((com.yunke.aioutbound.databinding.DialogClueFilterBinding) this.getMViewBinding());
        if (v4_3 == 0) {
            v4_1 = 0;
        } else {
            v4_1 = v4_3.contentLayout;
        }
        v0_1.startAnimation(v1, v4_1, com.yunke.module_base.R$anim.view_in_from_down, 0);
        return;
    }

    public final void f()
    {
        if (!this.c.isEmpty()) {
            String v0_2 = "不限";
            int v1_8 = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"不限"}));
            String v2_1 = ((Iterable) this.c).iterator();
            while (v2_1.hasNext()) {
                v1_8.add(((com.yunke.module_api.bean.IndustryClassifyBean) v2_1.next()).getName());
            }
            String v2_3 = ((com.yunke.aioutbound.databinding.DialogClueFilterBinding) this.getMViewBinding());
            if (v2_3 != null) {
                String v2_4 = v2_3.tvIndustryValue;
                if (v2_4 != null) {
                    String v2_5 = v2_4.getText();
                    if (v2_5 != null) {
                        String v2_6 = v2_5.toString();
                        if (v2_6 != null) {
                            v0_2 = v2_6;
                        }
                    }
                }
            }
            na v3_3 = new na(new android.view.ContextThemeWrapper(this.getContext(), com.yunke.module_base.R$style.baseDialog));
            v3_3.setTitle("选择行业大类");
            String v2_11 = new String[0];
            v3_3.setSingleChoiceItems(((CharSequence[]) ((java.util.Collection) v1_8).toArray(v2_11)), kotlin.ranges.RangesKt.coerceAtLeast(v1_8.indexOf(v0_2), 0), new ch0(this, 1));
            v3_3.setNegativeButton(this.getContext().getString(com.yunke.lib_common.R$string.cancel), new ot(3));
            v3_3.show();
            return;
        } else {
            int v1_7 = new na(new android.view.ContextThemeWrapper(this.getContext(), com.yunke.module_base.R$style.baseDialog));
            v1_7.setTitle("所属行业");
            v1_7.setMessage("行业数据加载中，请稍后再试");
            v1_7.setPositiveButton(this.getContext().getString(com.yunke.lib_common.R$string.confirm), new ot(6));
            v1_7.show();
            return;
        }
    }

    public final void initData()
    {
        android.widget.TextView v0_17 = ((com.yunke.aioutbound.databinding.DialogClueFilterBinding) this.getMViewBinding());
        if (v0_17 != null) {
            android.widget.TextView v0_22 = v0_17.contentLayout;
            if (v0_22 != null) {
                v0_22.setOnClickListener(new u2(9));
            }
        }
        android.widget.TextView v0_10 = ((com.yunke.aioutbound.databinding.DialogClueFilterBinding) this.getMViewBinding());
        if (v0_10 != null) {
            android.widget.TextView v0_16 = v0_10.getRoot();
            if (v0_16 != null) {
                v0_16.setOnClickListener(new fh0(this, 0));
            }
        }
        android.widget.TextView v0_19 = ((com.yunke.aioutbound.databinding.DialogClueFilterBinding) this.getMViewBinding());
        if (v0_19 != null) {
            android.widget.TextView v0_20 = v0_19.ibClose;
            if (v0_20 != null) {
                v0_20.setOnClickListener(new fh0(this, 1));
            }
        }
        int v3_4;
        android.widget.TextView v0_21 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        int v3_3 = ((com.yunke.aioutbound.databinding.DialogClueFilterBinding) this.getMViewBinding());
        if (v3_3 == 0) {
            v3_4 = 0;
        } else {
            v3_4 = v3_3.btnReset;
        }
        int v3_7;
        v0_21.setOnClickListener(v3_4, new gh0(this, 0));
        int v3_6 = ((com.yunke.aioutbound.databinding.DialogClueFilterBinding) this.getMViewBinding());
        if (v3_6 == 0) {
            v3_7 = 0;
        } else {
            v3_7 = v3_6.btnConfirm;
        }
        v0_21.setOnClickListener(v3_7, new gh0(this, 1));
        android.widget.TextView v0_25 = ((Iterable) this.e).iterator();
        while (v0_25.hasNext()) {
            String v2_1 = ((kotlin.Triple) v0_25.next());
            android.view.View v5_2 = ((Number) v2_1.component1()).intValue();
            kotlinx.coroutines.CoroutineDispatcher v6_2 = ((Number) v2_1.component2()).intValue();
            String v2_3 = ((String) v2_1.component3());
            n v7_1 = ((com.yunke.aioutbound.databinding.DialogClueFilterBinding) this.getMViewBinding());
            if (v7_1 != null) {
                n v7_2 = v7_1.getRoot();
                if (v7_2 != null) {
                    android.view.View v5_3 = v7_2.findViewById(v5_2);
                    if (v5_3 != null) {
                        v5_3.setOnClickListener(new n(v6_2, 8, v2_3, this));
                    }
                }
            }
        }
        android.widget.TextView v0_26 = this.a;
        if (v0_26 == null) {
            kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.GlobalScope.INSTANCE, kotlinx.coroutines.Dispatchers.getIO(), 0, new kh0(this, 0), 2, 0);
        }
        androidx.constraintlayout.widget.ConstraintLayout v11_4 = ((com.yunke.aioutbound.databinding.DialogClueFilterBinding) this.getMViewBinding());
        if (v11_4 != null) {
            if (v0_26 != null) {
                v11_4.tvUnlockTimeLabel.setVisibility(0);
                v11_4.clUnlockTime.setVisibility(0);
                v11_4.tvLastCallTimeLabel.setVisibility(0);
                v11_4.clLastCallTime.setVisibility(0);
                v11_4.tvAiCallTaskLabel.setVisibility(8);
                v11_4.clAiCallTask.setVisibility(8);
                v11_4.tvIndustryLabel.setVisibility(8);
                v11_4.clIndustry.setVisibility(8);
                v11_4.tvStatusLabel.setVisibility(8);
                v11_4.clStatus.setVisibility(8);
                v11_4.tvRegisterTimeLabel.setVisibility(8);
                v11_4.clRegisterTime.setVisibility(8);
                v11_4.tvCompanySizeLabel.setVisibility(8);
                v11_4.clCompanySize.setVisibility(8);
                return;
            } else {
                v11_4.tvIndustryLabel.setVisibility(0);
                v11_4.clIndustry.setVisibility(0);
                v11_4.tvStatusLabel.setVisibility(0);
                v11_4.clStatus.setVisibility(0);
                v11_4.tvRegisterTimeLabel.setVisibility(0);
                v11_4.clRegisterTime.setVisibility(0);
                v11_4.tvCompanySizeLabel.setVisibility(0);
                v11_4.clCompanySize.setVisibility(0);
                v11_4.tvUnlockTimeLabel.setVisibility(8);
                v11_4.clUnlockTime.setVisibility(8);
                v11_4.tvLastCallTimeLabel.setVisibility(8);
                v11_4.clLastCallTime.setVisibility(8);
                v11_4.tvAiCallTaskLabel.setVisibility(8);
                v11_4.clAiCallTask.setVisibility(8);
                return;
            }
        } else {
            return;
        }
    }
}

package com.yunke.aioutbound.view.skb;
public final class SkbFilterDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static final synthetic int g;
    public final int a;
    public kotlin.jvm.functions.Function1 b;
    public ib4 c;
    public java.util.List d;
    public final java.util.Map e;
    public final java.util.List f;

    public SkbFilterDialog(android.content.Context p18, int p19)
    {
        p18.getClass();
        com.yunke.aioutbound.view.skb.SkbFilterDialog v0_1 = super(p18, com.yunke.module_base.R$style.FullScreenDialogTheme);
        v0_1.a = p19;
        v0_1.d = kotlin.collections.CollectionsKt.emptyList();
        String v4 = "近3天";
        String v5 = "1-5年";
        v0_1.e = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("createTime", kotlin.TuplesKt.to("线索解锁时间", kotlin.collections.CollectionsKt.listOf(new String[] {"不限", "自定义"})))), kotlin.TuplesKt.to("registerTime", kotlin.TuplesKt.to("注册时间", kotlin.collections.CollectionsKt.listOf(new String[] {"不限", "15年以上"})))), kotlin.TuplesKt.to("fetchStatus", kotlin.TuplesKt.to("客户领取状态", kotlin.collections.CollectionsKt.listOf(new String[] {"全部", "未领取", "已领取"})))), kotlin.TuplesKt.to("lastCallTime", kotlin.TuplesKt.to("最后一次外呼时间", kotlin.collections.CollectionsKt.listOf(new String[] {"不限", "未发起外呼", "15天内无外呼", "自定义"})))), kotlin.TuplesKt.to("aiCallTask", kotlin.TuplesKt.to("是否创建外呼", kotlin.collections.CollectionsKt.listOf(new String[] {"不限", "已创建", "未创建"}))))}));
        kotlin.Triple v11_2 = new kotlin.Triple(Integer.valueOf(jo3.clIndustry), Integer.valueOf(jo3.tvIndustryValue), "industry");
        new kotlin.Triple(Integer.valueOf(jo3.clCreateTime), Integer.valueOf(jo3.tvCreateTimeValue), "createTime");
        new kotlin.Triple(Integer.valueOf(jo3.clRegisterTime), Integer.valueOf(jo3.tvRegisterTimeValue), "registerTime");
        new kotlin.Triple(Integer.valueOf(jo3.clFetchStatus), Integer.valueOf(jo3.tvFetchStatusValue), "fetchStatus");
        new kotlin.Triple(Integer.valueOf(jo3.clLastCallTime), Integer.valueOf(jo3.tvLastCallTimeValue), "lastCallTime");
        v0_1.f = kotlin.collections.CollectionsKt.listOf(new kotlin.Triple[] {v11_2, new kotlin.Triple(Integer.valueOf(jo3.clAiCallTask), Integer.valueOf(jo3.tvAiCallTaskValue), "aiCallTask")}));
        return;
    }

    public synthetic SkbFilterDialog(android.content.Context p1, int p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public final ab4 c()
    {
        boolean v0_12 = ((com.yunke.aioutbound.databinding.DialogSkbFilterBinding) this.getMViewBinding());
        if (v0_12) {
            String v1_1;
            String v1_6 = v0_12.etKeywordValue.getText();
            if (v1_6 == null) {
                v1_1 = 0;
            } else {
                String v1_0 = v1_6.toString();
                if (v1_0 == null) {
                } else {
                    v1_1 = kotlin.text.StringsKt.trim(v1_0).toString();
                }
            }
            String v3_3;
            String v3_1 = v0_12.tvIndustryValue.getText();
            if (v3_1 == null) {
                v3_3 = "不限";
            } else {
                v3_3 = v3_1.toString();
                if (v3_3 == null) {
                }
            }
            String v3_6;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_3, "不限")) {
                int v5_4;
                if (!kotlin.text.StringsKt.q(v3_3, " > ")) {
                    v5_4 = new kotlin.Pair(v3_3, 0);
                } else {
                    String v3_4 = kotlin.text.StringsKt.S(v3_3, new String[] {" > "}), 0, 6);
                    v5_4 = new kotlin.Pair(v3_4.get(0), v3_4.get(1));
                }
                v3_6 = v5_4;
            } else {
                v3_6 = new kotlin.Pair(0, 0);
            }
            String v3_12;
            String v9_2 = ((String) v3_6.component1());
            String v10_2 = ((String) v3_6.component2());
            String v3_10 = v0_12.etRegAddressValue.getText();
            if (v3_10 == null) {
                v3_12 = 0;
            } else {
                String v3_11 = v3_10.toString();
                if (v3_11 == null) {
                } else {
                    v3_12 = kotlin.text.StringsKt.trim(v3_11).toString();
                }
            }
            int v5_10;
            int v5_9 = v0_12.tvCreateTimeValue.getText();
            if (v5_9 == 0) {
                v5_10 = 0;
            } else {
                v5_10 = v5_9.toString();
            }
            ab4 v7_8;
            ab4 v7_7 = v0_12.tvRegisterTimeValue.getText();
            if (v7_7 == null) {
                v7_8 = 0;
            } else {
                v7_8 = v7_7.toString();
            }
            String v8_16;
            String v8_15 = v0_12.tvFetchStatusValue.getText();
            if (v8_15 == null) {
                v8_16 = 0;
            } else {
                v8_16 = v8_15.toString();
            }
            String v11_5;
            String v11_4 = v0_12.tvLastCallTimeValue.getText();
            if (v11_4 == null) {
                v11_5 = 0;
            } else {
                v11_5 = v11_4.toString();
            }
            boolean v0_2;
            boolean v0_1 = v0_12.tvAiCallTaskValue.getText();
            if (!v0_1) {
                v0_2 = 0;
            } else {
                v0_2 = v0_1.toString();
            }
            int v14;
            String v8_1;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v8_16, "未领取")) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v8_16, "已领取")) {
                    v14 = 0;
                } else {
                    v8_1 = Boolean.TRUE;
                    v14 = v8_1;
                }
            } else {
                v8_1 = Boolean.FALSE;
            }
            int v18;
            boolean v0_4;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_2, "已创建")) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_2, "未创建")) {
                    v18 = 0;
                } else {
                    v0_4 = Boolean.FALSE;
                    v18 = v0_4;
                }
            } else {
                v0_4 = Boolean.TRUE;
            }
            Integer v15;
            if (v11_5 == null) {
                v15 = 0;
            } else {
                String v6_3;
                String v8_5 = v11_5.hashCode();
                if (v8_5 == -1987584666) {
                    if (v11_5.equals("15天内无外呼")) {
                        v6_3 = Integer.valueOf(2);
                    } else {
                        v6_3 = Integer.valueOf(3);
                    }
                } else {
                    if (v8_5 == -704857450) {
                        if (v11_5.equals("未发起外呼")) {
                            v6_3 = Integer.valueOf(1);
                        }
                    } else {
                        if ((v8_5 == 657891) && (v11_5.equals("不限"))) {
                        }
                    }
                }
                v15 = v6_3;
            }
            if ((v15 == null) || ((v15.intValue() != 3) || (v11_5 == null))) {
                String v16 = 0;
                String v17 = 0;
            } else {
                v16 = kotlin.text.StringsKt.trim(kotlin.text.StringsKt.P(v11_5, "之后无外呼", "")).toString();
                v17 = new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault()).format(java.util.Calendar.getInstance().getTime());
            }
            if ((v1_1 != null) && (v1_1.length() != 0)) {
                String v8_11 = v1_1;
            } else {
                v8_11 = 0;
            }
            if ((v3_12 != null) && (v3_12.length() != 0)) {
                String v11_1 = v3_12;
            } else {
                v11_1 = 0;
            }
            int v12_5;
            if (kotlin.jvm.internal.Intrinsics.areEqual(v5_10, "不限")) {
                v12_5 = 0;
            } else {
                v12_5 = v5_10;
            }
            int v13_0;
            if (kotlin.jvm.internal.Intrinsics.areEqual(v7_8, "不限")) {
                v13_0 = 0;
            } else {
                v13_0 = v7_8;
            }
            return new ab4(v8_11, v9_2, v10_2, v11_1, v12_5, v13_0, v14, v15, v16, v17, v18, 3072);
        } else {
            return new ab4(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 8191);
        }
    }

    public final void d()
    {
        int v2_0;
        com.yunke.lib_common.animation.AnimationUtil v0_1 = new com.yunke.lib_common.animation.AnimationUtil();
        android.content.Context v1 = this.getContext();
        v1.getClass();
        int v2_2 = ((com.yunke.aioutbound.databinding.DialogSkbFilterBinding) this.getMViewBinding());
        if (v2_2 == 0) {
            v2_0 = 0;
        } else {
            v2_0 = v2_2.contentLayout;
        }
        v0_1.startAnimation(v1, v2_0, com.yunke.module_base.R$anim.view_out_from_down, new db4(this));
        return;
    }

    public final void e()
    {
        int v4_1;
        this.show();
        com.yunke.lib_common.animation.AnimationUtil v0_1 = new com.yunke.lib_common.animation.AnimationUtil();
        android.content.Context v1 = this.getContext();
        v1.getClass();
        int v4_3 = ((com.yunke.aioutbound.databinding.DialogSkbFilterBinding) this.getMViewBinding());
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
        if (!this.d.isEmpty()) {
            String v0_2 = "不限";
            int v1_8 = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"不限"}));
            String v2_1 = ((Iterable) this.d).iterator();
            while (v2_1.hasNext()) {
                v1_8.add(((com.yunke.module_api.bean.IndustryClassifyBean) v2_1.next()).getName());
            }
            String v2_3 = ((com.yunke.aioutbound.databinding.DialogSkbFilterBinding) this.getMViewBinding());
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
            v3_3.setSingleChoiceItems(((CharSequence[]) ((java.util.Collection) v1_8).toArray(v2_11)), kotlin.ranges.RangesKt.coerceAtLeast(v1_8.indexOf(v0_2), 0), new va4(this, 1));
            v3_3.setNegativeButton(this.getContext().getString(com.yunke.lib_common.R$string.cancel), new ot(10));
            v3_3.show();
            return;
        } else {
            int v1_7 = new na(new android.view.ContextThemeWrapper(this.getContext(), com.yunke.module_base.R$style.baseDialog));
            v1_7.setTitle("所属行业");
            v1_7.setMessage("行业数据加载中，请稍后再试");
            v1_7.setPositiveButton(this.getContext().getString(com.yunke.lib_common.R$string.confirm), new ot(9));
            v1_7.show();
            return;
        }
    }

    public final void initData()
    {
        android.widget.TextView v0_13 = ((com.yunke.aioutbound.databinding.DialogSkbFilterBinding) this.getMViewBinding());
        if (v0_13 != null) {
            android.widget.TextView v0_18 = v0_13.contentLayout;
            if (v0_18 != null) {
                v0_18.setOnClickListener(new u2(26));
            }
        }
        android.widget.TextView v0_11 = ((com.yunke.aioutbound.databinding.DialogSkbFilterBinding) this.getMViewBinding());
        if (v0_11 != null) {
            android.widget.TextView v0_12 = v0_11.getRoot();
            if (v0_12 != null) {
                v0_12.setOnClickListener(new xa4(this, 0));
            }
        }
        android.widget.TextView v0_15 = ((com.yunke.aioutbound.databinding.DialogSkbFilterBinding) this.getMViewBinding());
        if (v0_15 != null) {
            android.widget.TextView v0_16 = v0_15.ibClose;
            if (v0_16 != null) {
                v0_16.setOnClickListener(new xa4(this, 1));
            }
        }
        android.view.View v3_8;
        android.widget.TextView v0_17 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        android.view.View v3_7 = ((com.yunke.aioutbound.databinding.DialogSkbFilterBinding) this.getMViewBinding());
        if (v3_7 == null) {
            v3_8 = 0;
        } else {
            v3_8 = v3_7.btnReset;
        }
        android.view.View v3_11;
        v0_17.setOnClickListener(v3_8, new ya4(this, 0));
        android.view.View v3_10 = ((com.yunke.aioutbound.databinding.DialogSkbFilterBinding) this.getMViewBinding());
        if (v3_10 == null) {
            v3_11 = 0;
        } else {
            v3_11 = v3_10.btnConfirm;
        }
        v0_17.setOnClickListener(v3_11, new ya4(this, 1));
        android.widget.TextView v0_21 = ((Iterable) this.f).iterator();
        while (v0_21.hasNext()) {
            int v2_1 = ((kotlin.Triple) v0_21.next());
            android.view.View v3_2 = ((Number) v2_1.component1()).intValue();
            kotlinx.coroutines.GlobalScope v5_2 = ((Number) v2_1.component2()).intValue();
            int v2_3 = ((String) v2_1.component3());
            s04 v6_1 = ((com.yunke.aioutbound.databinding.DialogSkbFilterBinding) this.getMViewBinding());
            if (v6_1 != null) {
                s04 v6_2 = v6_1.getRoot();
                if (v6_2 != null) {
                    android.view.View v3_3 = v6_2.findViewById(v3_2);
                    if (v3_3 != null) {
                        v3_3.setOnClickListener(new s04(v2_3, this, v5_2));
                    }
                }
            }
        }
        android.widget.TextView v0_22 = this.a;
        if (v0_22 == null) {
            kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.GlobalScope.INSTANCE, kotlinx.coroutines.Dispatchers.getIO(), 0, new cb4(this, 0), 2, 0);
        }
        androidx.constraintlayout.widget.ConstraintLayout v11_3 = ((com.yunke.aioutbound.databinding.DialogSkbFilterBinding) this.getMViewBinding());
        if (v11_3 != null) {
            if (v0_22 != null) {
                v11_3.tvKeywordLabel.setVisibility(8);
                v11_3.clKeyword.setVisibility(8);
                v11_3.tvIndustryLabel.setVisibility(8);
                v11_3.clIndustry.setVisibility(8);
                v11_3.clRegAddress.setVisibility(8);
                v11_3.tvCreateTimeLabel.setVisibility(0);
                v11_3.clCreateTime.setVisibility(0);
                v11_3.tvRegisterTimeLabel.setVisibility(8);
                v11_3.clRegisterTime.setVisibility(8);
                v11_3.tvLastCallTimeLabel.setVisibility(0);
                v11_3.clLastCallTime.setVisibility(0);
                v11_3.tvAiCallTaskLabel.setVisibility(8);
                v11_3.clAiCallTask.setVisibility(8);
                return;
            } else {
                v11_3.tvIndustryLabel.setVisibility(0);
                v11_3.clIndustry.setVisibility(0);
                v11_3.tvCreateTimeLabel.setVisibility(0);
                v11_3.clCreateTime.setVisibility(0);
                v11_3.tvRegisterTimeLabel.setVisibility(0);
                v11_3.clRegisterTime.setVisibility(0);
                v11_3.tvLastCallTimeLabel.setVisibility(8);
                v11_3.clLastCallTime.setVisibility(8);
                v11_3.tvAiCallTaskLabel.setVisibility(8);
                v11_3.clAiCallTask.setVisibility(8);
                return;
            }
        } else {
            return;
        }
    }
}

package com.yunke.helper.ui.materialHome.aiWork;
public final class AiSnsSettingActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int f = 8;
    private com.yunke.helper.ui.databinding.ActivityAiSnsSettingBinding a;
    private java.util.ArrayList b;
    private com.zhy.view.flowlayout.b c;
    private com.yunke.helper.ui.materialHome.aiWork.adapter.AiSnsSettingAdapter d;
    private final kotlin.Lazy e;

    static AiSnsSettingActivity()
    {
        return;
    }

    public AiSnsSettingActivity()
    {
        this.e = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsSettingViewModel), new com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity$special$$inlined$viewModels$default$3(0, this));
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity.Z(p0, p1, p2);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity.b0(p0, p1);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity.a0(p0, p1, p2);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityAiSnsSettingBinding M(com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiWork.adapter.AiSnsSettingAdapter N(com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity p0)
    {
        return p0.d;
    }

    public static final synthetic com.zhy.view.flowlayout.b O(com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity p0)
    {
        return p0.c;
    }

    public static final synthetic java.util.ArrayList P(com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsSettingViewModel Q(com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity p0)
    {
        return p0.X();
    }

    public static final synthetic void R(com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity p0)
    {
        p0.Y();
        return;
    }

    public static final synthetic java.util.Set S(com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity p0, String p1)
    {
        return p0.c0(p1);
    }

    public static final synthetic void T(com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity p0, int p1)
    {
        p0.f0(p1);
        return;
    }

    public static final synthetic void U(com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity p0, int p1)
    {
        p0.g0(p1);
        return;
    }

    public static final synthetic void V(com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity p0, java.util.ArrayList p1)
    {
        p0.b = p1;
        return;
    }

    private final com.yunke.common.net.request.AiSnsInteractionInfoBody W()
    {
        String v1_0;
        com.yunke.common.net.request.AiSnsInteractionInfoBody v0_1 = new com.yunke.common.net.request.AiSnsInteractionInfoBody();
        String v1_1 = this.b;
        int v2_0 = 2;
        if ((v1_1 != null) && (!v1_1.isEmpty())) {
            v1_0 = 2;
        } else {
            v1_0 = 1;
        }
        String v1_2;
        v0_1.setRange(v1_0);
        Object v4_0 = this.b;
        if (v4_0 == null) {
            v1_2 = "";
        } else {
            v1_2 = kotlin.collections.CollectionsKt.joinToString$default(v4_0, ",", 0, 0, 0, 0, 0, 62, 0);
            if (v1_2 == null) {
            }
        }
        v0_1.setLabels(v1_2);
        v0_1.setLimit(50);
        String v1_4 = this.a;
        if (v1_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_4 = 0;
        }
        if (!v1_4.tvFive.isSelected()) {
            String v1_7 = this.a;
            if (v1_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_7 = 0;
            }
            if (!v1_7.tvTen.isSelected()) {
                v2_0 = 3;
            }
        } else {
            v2_0 = 1;
        }
        v0_1.setFrequency(v2_0);
        String v1_10 = this.a;
        if (v1_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_10 = 0;
        }
        v0_1.setLike((v1_10.tvLiveLeft.isSelected() ^ 1));
        String v1_14 = this.d;
        if (v1_14 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v1_14 = 0;
        }
        String v1_15 = v1_14.getData();
        java.util.ArrayList v6_2 = new java.util.ArrayList();
        String v1_16 = v1_15.iterator();
        String v3_2 = 0;
        while (v1_16.hasNext()) {
            Object v4_3 = v1_16.next();
            String v7_2 = (v3_2 + 1);
            if (v3_2 < null) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            String v8_4 = this.d;
            if (v8_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v8_4 = 0;
            }
            String v3_4 = v8_4.getViewByPosition(v3_2, 2131364754);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_4, "null cannot be cast to non-null type com.kyleduo.switchbutton.SwitchButton");
            if (((com.kyleduo.switchbutton.SwitchButton) v3_4).isChecked()) {
                v6_2.add(v4_3);
            }
            v3_2 = v7_2;
        }
        v0_1.setNoReplyIds(kotlin.collections.CollectionsKt.joinToString$default(v6_2, ",", 0, 0, 0, 0, com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity$createAiSnsMomentsInfoBody$1$noReplyId$2.a, 30, 0));
        return v0_1;
    }

    private final com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsSettingViewModel X()
    {
        return ((com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsSettingViewModel) this.e.getValue());
    }

    private final void Y()
    {
        this.c = new com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity$initLabelAdapter$1(this, this.b);
        com.zhy.view.flowlayout.TagFlowLayout v0_2 = this.a;
        String v1_1 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        com.zhy.view.flowlayout.TagFlowLayout v0_1 = v0_2.glLable;
        String v2_0 = this.c;
        if (v2_0 != null) {
            v1_1 = v2_0;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLabelFlowAdapter");
        }
        v0_1.setAdapter(v1_1);
        return;
    }

    private static final void Z(com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity p2, android.widget.CompoundButton p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        if (p4 != null) {
            com.zhy.view.flowlayout.TagFlowLayout v3_3 = p2.a;
            com.yunke.helper.ui.databinding.ActivityAiSnsSettingBinding v4_1 = 0;
            if (v3_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_3 = 0;
            }
            v3_3.labelRadio.setChecked(0);
            com.zhy.view.flowlayout.TagFlowLayout v3_1 = p2.a;
            if (v3_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_1 = 0;
            }
            v3_1.glLable.setVisibility(8);
            android.widget.TextView v2_1 = p2.a;
            if (v2_1 != null) {
                v4_1 = v2_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v4_1.tvLabel.setVisibility(8);
        }
        return;
    }

    private static final void a0(com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity p2, android.widget.CompoundButton p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        if (p4 != null) {
            android.widget.RadioButton v3_1 = p2.a;
            com.yunke.helper.ui.databinding.ActivityAiSnsSettingBinding v4_1 = 0;
            if (v3_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_1 = 0;
            }
            v3_1.allRadio.setChecked(0);
            android.widget.TextView v2_1 = p2.a;
            if (v2_1 != null) {
                v4_1 = v2_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v4_1.tvLabel.setVisibility(0);
        }
        return;
    }

    private static final void b0(com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        int v4_5 = p3.a;
        com.yunke.helper.ui.databinding.ActivityAiSnsSettingBinding v0_0 = 0;
        if (v4_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_5 = 0;
        }
        int v4_6;
        if (!v4_5.tvFive.isSelected()) {
            int v4_2 = p3.a;
            if (v4_2 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_2 = 0;
            }
            if (!v4_2.tvTen.isSelected()) {
                v4_6 = 80;
            } else {
                v4_6 = 50;
            }
        } else {
            v4_6 = 20;
        }
        com.yunke.common.utils.b0.q("key_ai_sns_count", v4_6);
        int v4_7 = p3.a;
        if (v4_7 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_7 = 0;
        }
        int v4_16;
        if (!v4_7.tvToday.isSelected()) {
            int v4_10 = p3.a;
            if (v4_10 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_10 = 0;
            }
            if (!v4_10.tvThree.isSelected()) {
                int v4_13 = p3.a;
                if (v4_13 != 0) {
                    v0_0 = v4_13;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                if (!v0_0.tvSeven.isSelected()) {
                    v4_16 = 30;
                } else {
                    v4_16 = 7;
                }
            } else {
                v4_16 = 3;
            }
        } else {
            v4_16 = 0;
        }
        com.yunke.common.utils.b0.q("key_ai_sns_date", v4_16);
        p3.X().g(p3, p3.W());
        return;
    }

    private final java.util.Set c0(String p9)
    {
        if ((p9 != null) && (p9.length() != 0)) {
            return kotlin.sequences.SequencesKt.toSet(kotlin.sequences.SequencesKt.filter(kotlin.sequences.SequencesKt.map(kotlin.collections.CollectionsKt.asSequence(kotlin.text.StringsKt.split$default(p9, new String[] {",", "，"}), 0, 0, 6, 0)), com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity$parseToIdSet$1.a), com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity$parseToIdSet$2.a));
        } else {
            return kotlin.collections.SetsKt.emptySet();
        }
    }

    private final void d0(int p3, android.widget.RadioButton p4)
    {
        android.graphics.drawable.Drawable v3_1 = this.getResources().getDrawable(p3);
        v3_1.setBounds(0, 0, 50, 50);
        p4.setCompoundDrawables(v3_1, 0, 0, 0);
        return;
    }

    private final void e0(int p9)
    {
        java.util.List v0_0 = this.a;
        java.util.List v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        java.util.List v0_3 = v0_0.tvToday;
        java.util.List v3_0 = this.a;
        if (v3_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_0 = 0;
        }
        java.util.List v3_1 = v3_0.tvThree;
        int v4_0 = this.a;
        if (v4_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_0 = 0;
        }
        int v4_1 = v4_0.tvSeven;
        int v5_0 = this.a;
        if (v5_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_0 = 0;
        }
        java.util.List v0_2 = kotlin.collections.CollectionsKt.listOf(new android.widget.TextView[] {v0_3, v3_1, v4_1, v5_0.tvMonth}));
        java.util.List v3_2 = this.a;
        if (v3_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_2 = 0;
        }
        java.util.List v3_3 = v3_2.ivToday;
        int v4_2 = this.a;
        if (v4_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_2 = 0;
        }
        int v4_3 = v4_2.ivThree;
        int v5_2 = this.a;
        if (v5_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_2 = 0;
        }
        int v5_3 = v5_2.ivSeven;
        int v6_0 = this.a;
        if (v6_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_0 = 0;
        }
        java.util.List v3_5 = kotlin.collections.CollectionsKt.listOf(new android.widget.ImageView[] {v3_3, v4_3, v5_3, v6_0.ivMonth}));
        int v4_4 = this.a;
        if (v4_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_4 = 0;
        }
        int v4_5 = v4_4.clDateToday;
        int v5_4 = this.a;
        if (v5_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_4 = 0;
        }
        int v5_5 = v5_4.clDataThree;
        int v6_2 = this.a;
        if (v6_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_2 = 0;
        }
        int v6_3 = v6_2.clDateSeven;
        android.widget.ImageView v7_0 = this.a;
        if (v7_0 != null) {
            v1_0 = v7_0;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        java.util.List v1_3 = kotlin.collections.CollectionsKt.listOf(new androidx.constraintlayout.widget.ConstraintLayout[] {v4_5, v5_5, v6_3, v1_0.clDateMonth}));
        int v2_1 = v0_2.size();
        int v5_6 = 0;
        while (v5_6 < v2_1) {
            int v6_4;
            if (v5_6 != p9) {
                v6_4 = 0;
            } else {
                v6_4 = 1;
            }
            int v6_5;
            ((android.widget.TextView) v0_2.get(v5_6)).setSelected(v6_4);
            ((androidx.constraintlayout.widget.ConstraintLayout) v1_3.get(v5_6)).setSelected(v6_4);
            android.widget.ImageView v7_5 = v3_5.get(v5_6);
            if (v6_4 == 0) {
                v6_5 = 8;
            } else {
                v6_5 = 0;
            }
            ((android.widget.ImageView) v7_5).setVisibility(v6_5);
            v5_6++;
        }
        return;
    }

    private final void f0(int p9)
    {
        java.util.List v0_0 = this.a;
        java.util.List v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        java.util.List v0_3 = v0_0.tvFive;
        java.util.List v3_0 = this.a;
        if (v3_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_0 = 0;
        }
        java.util.List v3_1 = v3_0.tvTen;
        int v4_0 = this.a;
        if (v4_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_0 = 0;
        }
        java.util.List v0_2 = kotlin.collections.CollectionsKt.listOf(new android.widget.TextView[] {v0_3, v3_1, v4_0.tvFifteen}));
        java.util.List v3_2 = this.a;
        if (v3_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_2 = 0;
        }
        java.util.List v3_3 = v3_2.ivFive;
        int v4_2 = this.a;
        if (v4_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_2 = 0;
        }
        int v4_3 = v4_2.ivTen;
        int v5_0 = this.a;
        if (v5_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_0 = 0;
        }
        java.util.List v3_5 = kotlin.collections.CollectionsKt.listOf(new android.widget.ImageView[] {v3_3, v4_3, v5_0.ivFifteen}));
        int v4_4 = this.a;
        if (v4_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_4 = 0;
        }
        int v4_5 = v4_4.clLowFrequency;
        int v5_2 = this.a;
        if (v5_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_2 = 0;
        }
        int v5_3 = v5_2.clMediumFrequency;
        int v6_0 = this.a;
        if (v6_0 != 0) {
            v1_0 = v6_0;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        java.util.List v1_3 = kotlin.collections.CollectionsKt.listOf(new androidx.constraintlayout.widget.ConstraintLayout[] {v4_5, v5_3, v1_0.clHighFrequency}));
        int v2_1 = v0_2.size();
        int v5_4 = 0;
        while (v5_4 < v2_1) {
            int v6_1;
            if (v5_4 != p9) {
                v6_1 = 0;
            } else {
                v6_1 = 1;
            }
            int v6_2;
            ((android.widget.TextView) v0_2.get(v5_4)).setSelected(v6_1);
            ((androidx.constraintlayout.widget.ConstraintLayout) v1_3.get(v5_4)).setSelected(v6_1);
            android.widget.ImageView v7_4 = v3_5.get(v5_4);
            if (v6_1 == 0) {
                v6_2 = 8;
            } else {
                v6_2 = 0;
            }
            ((android.widget.ImageView) v7_4).setVisibility(v6_2);
            v5_4++;
        }
        return;
    }

    private final void g0(int p9)
    {
        java.util.List v0_0 = this.a;
        java.util.List v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        java.util.List v0_3 = v0_0.tvLiveLeft;
        java.util.List v3_0 = this.a;
        if (v3_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_0 = 0;
        }
        java.util.List v0_2 = kotlin.collections.CollectionsKt.listOf(new android.widget.TextView[] {v0_3, v3_0.tvLiveRight}));
        java.util.List v3_2 = this.a;
        if (v3_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_2 = 0;
        }
        java.util.List v3_3 = v3_2.ivLiveLeft;
        int v4_0 = this.a;
        if (v4_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_0 = 0;
        }
        java.util.List v3_5 = kotlin.collections.CollectionsKt.listOf(new android.widget.ImageView[] {v3_3, v4_0.ivLiveRight}));
        int v4_2 = this.a;
        if (v4_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_2 = 0;
        }
        int v4_3 = v4_2.clLiveLeft;
        int v5_0 = this.a;
        if (v5_0 != 0) {
            v1_0 = v5_0;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        java.util.List v1_3 = kotlin.collections.CollectionsKt.listOf(new androidx.constraintlayout.widget.ConstraintLayout[] {v4_3, v1_0.clLiveRight}));
        int v2_1 = v0_2.size();
        int v5_1 = 0;
        while (v5_1 < v2_1) {
            int v6_0;
            if (v5_1 != p9) {
                v6_0 = 0;
            } else {
                v6_0 = 1;
            }
            int v6_1;
            ((android.widget.TextView) v0_2.get(v5_1)).setSelected(v6_0);
            ((androidx.constraintlayout.widget.ConstraintLayout) v1_3.get(v5_1)).setSelected(v6_0);
            android.widget.ImageView v7_4 = v3_5.get(v5_1);
            if (v6_0 == 0) {
                v6_1 = 8;
            } else {
                v6_1 = 0;
            }
            ((android.widget.ImageView) v7_4).setVisibility(v6_1);
            v5_1++;
        }
        return;
    }

    private final void h0()
    {
        java.util.HashSet v4_1 = new java.util.HashSet();
        java.util.ArrayList v0_9 = com.yunke.common.utils.b0.h("key_wechat_friend_label", "");
        java.util.ArrayList v5_1 = new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(v0_9)) {
            v5_1.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v0_9, new com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity$showSelectLabel$1().getType())));
        }
        java.util.ArrayList v0_3 = this.b;
        if (v0_3 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3);
            if (v0_3.size() > 0) {
                java.util.ArrayList v0_5 = this.b;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_5);
                v4_1.addAll(v0_5);
            }
        }
        new com.yunke.helper.ui.SelectLabel2Dialog("选择微信标签", "更新微信好友标签", this, v4_1, v5_1).g(new com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity$showSelectLabel$2(this)).show();
        return;
    }

    private final void initLiveData()
    {
        this.X().e();
        this.X().f().observe(this, new com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity$initLiveData$1(this)));
        this.X().d().observe(this, new com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity$initLiveData$2(this)));
        return;
    }

    private final void initRv()
    {
        this.d = new com.yunke.helper.ui.materialHome.aiWork.adapter.AiSnsSettingAdapter();
        androidx.recyclerview.widget.RecyclerView v0_5 = this.a;
        String v2 = 0;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.rvReply.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        androidx.recyclerview.widget.RecyclerView v0_3 = new androidx.recyclerview.widget.DividerItemDecoration(this, 1);
        androidx.recyclerview.widget.RecyclerView v3_4 = androidx.core.content.ContextCompat.getDrawable(this, 2131232651);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_4);
        v0_3.setDrawable(v3_4);
        androidx.recyclerview.widget.RecyclerView v3_5 = this.a;
        if (v3_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_5 = 0;
        }
        v3_5.rvReply.addItemDecoration(v0_3);
        androidx.recyclerview.widget.RecyclerView v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_6 = v0_4.rvReply;
        String v1_0 = this.d;
        if (v1_0 != null) {
            v2 = v1_0;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v0_6.setAdapter(v2);
        return;
    }

    protected void initView()
    {
        com.lihang.ShadowLayout v0_0 = this.a;
        com.yunke.helper.ui.materialHome.aiWork.s v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.D(new com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity$initView$1(this));
        this.b = new java.util.ArrayList();
        com.lihang.ShadowLayout v0_13 = this.a;
        if (v0_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_13 = 0;
        }
        com.lihang.ShadowLayout v0_31;
        com.yunke.helper.ui.materialHome.aiWork.r v3_0 = 1;
        v0_13.allRadio.setChecked(1);
        com.lihang.ShadowLayout v0_30 = this.X().a();
        if (v0_30 == 20) {
            v0_31 = 0;
        } else {
            if (v0_30 == 50) {
                v0_31 = 1;
            } else {
                v0_31 = 2;
            }
        }
        this.f0(v0_31);
        this.g0(1);
        String v4_3 = this.X().b();
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append("---viewModel.getDate()--");
        v7_1.append(v4_3);
        com.yunke.util.LogUtils.a.c(v7_1.toString());
        com.lihang.ShadowLayout v0_34 = this.X().b();
        if (v0_34 == null) {
            v3_0 = 0;
        } else {
            if (v0_34 != 3) {
                if (v0_34 == 7) {
                    v3_0 = 2;
                } else {
                    v3_0 = 3;
                }
            }
        }
        this.e0(v3_0);
        com.lihang.ShadowLayout v0_36 = this.a;
        if (v0_36 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_36 = 0;
        }
        com.lihang.ShadowLayout v0_37 = v0_36.allRadio;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_37, "binding.allRadio");
        this.d0(2131232853, v0_37);
        com.lihang.ShadowLayout v0_38 = this.a;
        if (v0_38 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_38 = 0;
        }
        com.lihang.ShadowLayout v0_39 = v0_38.labelRadio;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_39, "binding.labelRadio");
        this.d0(2131232853, v0_39);
        com.lihang.ShadowLayout v0_40 = this.a;
        if (v0_40 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_40 = 0;
        }
        v0_40.allRadio.setOnCheckedChangeListener(new com.yunke.helper.ui.materialHome.aiWork.q(this));
        com.lihang.ShadowLayout v0_42 = this.a;
        if (v0_42 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_42 = 0;
        }
        v0_42.labelRadio.setOnCheckedChangeListener(new com.yunke.helper.ui.materialHome.aiWork.r(this));
        com.lihang.ShadowLayout v0_44 = this.a;
        if (v0_44 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_44 = 0;
        }
        v0_44.slAll.setOnClickListener(this);
        com.lihang.ShadowLayout v0_2 = this.a;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.slLabel.setOnClickListener(this);
        com.lihang.ShadowLayout v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.tvLabel.setOnClickListener(this);
        com.lihang.ShadowLayout v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.clLowFrequency.setOnClickListener(this);
        com.lihang.ShadowLayout v0_9 = this.a;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.clMediumFrequency.setOnClickListener(this);
        com.lihang.ShadowLayout v0_11 = this.a;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        v0_11.clHighFrequency.setOnClickListener(this);
        com.lihang.ShadowLayout v0_14 = this.a;
        if (v0_14 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_14 = 0;
        }
        v0_14.clLiveLeft.setOnClickListener(this);
        com.lihang.ShadowLayout v0_16 = this.a;
        if (v0_16 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_16 = 0;
        }
        v0_16.clLiveRight.setOnClickListener(this);
        com.lihang.ShadowLayout v0_18 = this.a;
        if (v0_18 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_18 = 0;
        }
        v0_18.clDataThree.setOnClickListener(this);
        com.lihang.ShadowLayout v0_20 = this.a;
        if (v0_20 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_20 = 0;
        }
        v0_20.clDateToday.setOnClickListener(this);
        com.lihang.ShadowLayout v0_22 = this.a;
        if (v0_22 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_22 = 0;
        }
        v0_22.clDateSeven.setOnClickListener(this);
        com.lihang.ShadowLayout v0_24 = this.a;
        if (v0_24 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_24 = 0;
        }
        v0_24.clDateMonth.setOnClickListener(this);
        this.initRv();
        com.lihang.ShadowLayout v0_26 = this.a;
        if (v0_26 != null) {
            v1_0 = v0_26;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        com.blankj.utilcode.util.u.q(v1_0.slBtn, 3000, new com.yunke.helper.ui.materialHome.aiWork.s(this));
        this.initLiveData();
        return;
    }

    public void onClick(android.view.View p8)
    {
        int v8_3;
        int v0_0 = 0;
        if (p8 == 0) {
            v8_3 = 0;
        } else {
            v8_3 = Integer.valueOf(p8.getId());
        }
        com.yunke.helper.ui.databinding.ActivityAiSnsSettingBinding v1_3 = this.a;
        if (v1_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_3 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityAiSnsSettingBinding v1_11 = v1_3.slAll.getId();
        if ((v8_3 == 0) || (v8_3.intValue() != v1_11)) {
            com.yunke.helper.ui.databinding.ActivityAiSnsSettingBinding v1_23 = this.a;
            if (v1_23 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_23 = 0;
            }
            com.yunke.helper.ui.databinding.ActivityAiSnsSettingBinding v1_25 = v1_23.slLabel.getId();
            if ((v8_3 == 0) || (v8_3.intValue() != v1_25)) {
                com.yunke.helper.ui.databinding.ActivityAiSnsSettingBinding v1_27 = this.a;
                if (v1_27 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_27 = 0;
                }
                com.yunke.helper.ui.databinding.ActivityAiSnsSettingBinding v1_29 = v1_27.tvLabel.getId();
                if ((v8_3 == 0) || (v8_3.intValue() != v1_29)) {
                    com.yunke.helper.ui.databinding.ActivityAiSnsSettingBinding v1_30 = this.a;
                    if (v1_30 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_30 = 0;
                    }
                    com.yunke.helper.ui.databinding.ActivityAiSnsSettingBinding v1_32 = v1_30.clLowFrequency.getId();
                    if ((v8_3 == 0) || (v8_3.intValue() != v1_32)) {
                        com.yunke.helper.ui.databinding.ActivityAiSnsSettingBinding v1_33 = this.a;
                        if (v1_33 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_33 = 0;
                        }
                        com.yunke.helper.ui.databinding.ActivityAiSnsSettingBinding v1_35 = v1_33.clMediumFrequency.getId();
                        if ((v8_3 == 0) || (v8_3.intValue() != v1_35)) {
                            com.yunke.helper.ui.databinding.ActivityAiSnsSettingBinding v1_0 = this.a;
                            if (v1_0 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v1_0 = 0;
                            }
                            com.yunke.helper.ui.databinding.ActivityAiSnsSettingBinding v1_2 = v1_0.clHighFrequency.getId();
                            if ((v8_3 == 0) || (v8_3.intValue() != v1_2)) {
                                com.yunke.helper.ui.databinding.ActivityAiSnsSettingBinding v1_4 = this.a;
                                if (v1_4 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v1_4 = 0;
                                }
                                com.yunke.helper.ui.databinding.ActivityAiSnsSettingBinding v1_7 = v1_4.clLiveRight.getId();
                                if ((v8_3 == 0) || (v8_3.intValue() != v1_7)) {
                                    com.yunke.helper.ui.databinding.ActivityAiSnsSettingBinding v1_8 = this.a;
                                    if (v1_8 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v1_8 = 0;
                                    }
                                    com.yunke.helper.ui.databinding.ActivityAiSnsSettingBinding v1_10 = v1_8.clLiveLeft.getId();
                                    if ((v8_3 == 0) || (v8_3.intValue() != v1_10)) {
                                        com.yunke.helper.ui.databinding.ActivityAiSnsSettingBinding v1_12 = this.a;
                                        if (v1_12 == null) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            v1_12 = 0;
                                        }
                                        com.yunke.helper.ui.databinding.ActivityAiSnsSettingBinding v1_14 = v1_12.clDateToday.getId();
                                        if ((v8_3 == 0) || (v8_3.intValue() != v1_14)) {
                                            com.yunke.helper.ui.databinding.ActivityAiSnsSettingBinding v1_15 = this.a;
                                            if (v1_15 == null) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v1_15 = 0;
                                            }
                                            com.yunke.helper.ui.databinding.ActivityAiSnsSettingBinding v1_17 = v1_15.clDataThree.getId();
                                            if ((v8_3 == 0) || (v8_3.intValue() != v1_17)) {
                                                com.yunke.helper.ui.databinding.ActivityAiSnsSettingBinding v1_18 = this.a;
                                                if (v1_18 == null) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    v1_18 = 0;
                                                }
                                                com.yunke.helper.ui.databinding.ActivityAiSnsSettingBinding v1_20 = v1_18.clDateSeven.getId();
                                                if ((v8_3 == 0) || (v8_3.intValue() != v1_20)) {
                                                    com.yunke.helper.ui.databinding.ActivityAiSnsSettingBinding v1_21 = this.a;
                                                    if (v1_21 != null) {
                                                        v0_0 = v1_21;
                                                    } else {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    }
                                                    int v0_2 = v0_0.clDateMonth.getId();
                                                    if ((v8_3 != 0) && (v8_3.intValue() == v0_2)) {
                                                        this.e0(3);
                                                    }
                                                    return;
                                                } else {
                                                    this.e0(2);
                                                    return;
                                                }
                                            } else {
                                                this.e0(1);
                                                return;
                                            }
                                        } else {
                                            this.e0(0);
                                            return;
                                        }
                                    } else {
                                        this.g0(0);
                                        return;
                                    }
                                } else {
                                    this.g0(1);
                                    return;
                                }
                            } else {
                                this.f0(2);
                                return;
                            }
                        } else {
                            this.f0(1);
                            return;
                        }
                    } else {
                        this.f0(0);
                        return;
                    }
                } else {
                    this.h0();
                    return;
                }
            } else {
                int v8_7 = this.a;
                if (v8_7 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v8_7 = 0;
                }
                int v8_8 = v8_7.labelRadio;
                com.yunke.helper.ui.databinding.ActivityAiSnsSettingBinding v1_26 = this.a;
                if (v1_26 != null) {
                    v0_0 = v1_26;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v8_8.setChecked((v0_0.labelRadio.isChecked() ^ 1));
                return;
            }
        } else {
            int v8_4 = this.a;
            if (v8_4 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v8_4 = 0;
            }
            int v8_5 = v8_4.allRadio;
            com.yunke.helper.ui.databinding.ActivityAiSnsSettingBinding v1_22 = this.a;
            if (v1_22 != null) {
                v0_0 = v1_22;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v8_5.setChecked((v0_0.allRadio.isChecked() ^ 1));
            return;
        }
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_5 = this.getWindow().getDecorView();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "window.decorView");
        v0_5.setSystemUiVisibility(1280);
        this.getWindow().setStatusBarColor(this.getResources().getColor(2131100677));
        int v0_2 = com.yunke.helper.ui.databinding.ActivityAiSnsSettingBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.from(this))");
        this.a = v0_2;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        this.setRootView(v0_2.getRoot());
        return 0;
    }
}

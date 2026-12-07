package com.yunke.helper.ui.function.fragment;
public final class FunctionSendCollectedFragment extends com.yunke.view.YunkeBaseFragment implements android.view.View$OnClickListener, com.yunke.helper.ui.function.ActivityButtonClickReceiver {
    public static final int l = 8;
    private com.yunke.helper.ui.databinding.FragmentSendCollectedBinding e;
    private final kotlin.Lazy f;
    private final java.util.Map g;
    private String h;
    private final kotlin.Lazy i;
    private final kotlin.Lazy j;
    private final kotlin.Lazy k;

    static FunctionSendCollectedFragment()
    {
        return;
    }

    public FunctionSendCollectedFragment()
    {
        kotlin.Lazy v0_7 = new com.yunke.helper.ui.function.fragment.FunctionSendCollectedFragment$special$$inlined$viewModels$default$1(this);
        this.f = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.function.viewModel.TabViewModels), new com.yunke.helper.ui.function.fragment.FunctionSendCollectedFragment$special$$inlined$viewModels$default$2(v0_7), new com.yunke.helper.ui.function.fragment.FunctionSendCollectedFragment$special$$inlined$viewModels$default$3(v0_7, this));
        this.g = new java.util.LinkedHashMap();
        this.h = "";
        this.i = kotlin.LazyKt.lazy(new com.yunke.helper.ui.function.fragment.FunctionSendCollectedFragment$tabUIItems$2(this));
        this.j = kotlin.LazyKt.lazy(new com.yunke.helper.ui.function.fragment.FunctionSendCollectedFragment$labelLeftList$2(this));
        this.k = kotlin.LazyKt.lazy(new com.yunke.helper.ui.function.fragment.FunctionSendCollectedFragment$labelViewMap$2(this));
        return;
    }

    private final java.util.List A()
    {
        return ((java.util.List) this.i.getValue());
    }

    private final com.yunke.helper.ui.function.viewModel.TabViewModels B()
    {
        return ((com.yunke.helper.ui.function.viewModel.TabViewModels) this.f.getValue());
    }

    private final void C(com.yunke.repository.model.HomeFunctionItem p25)
    {
        try {
            int v0_1 = p25.getTabItem().size();
            int v2 = 0;
        } catch (Exception) {
            return;
        }
        while (v2 < v0_1) {
            com.yunke.common.net.entity.OperationCacheEntity v3_4;
            if (!kotlin.text.StringsKt.contains$default(((com.yunke.repository.model.TabItem) p25.getTabItem().get(v2)).getTabText(), "好友", 0, 2, 0)) {
                v3_4 = "key_collection_send_group_cache_setting";
            } else {
                v3_4 = "key_collection_to_friend_cache";
            }
            String v4_1 = com.yunke.helper.ui.function.FunctionUiHelper.a;
            com.yunke.common.net.entity.OperationCacheEntity v3_5 = v4_1.g(v3_4);
            if (v3_5 != null) {
                com.yunke.helper.ui.function.viewModel.TabViewModels v5_1 = this.B();
                String v6_2 = v4_1.h(String.valueOf(v2));
                String v7_0 = v3_5.getLabelType();
                String v9 = "0";
                if (v7_0 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_0, "operationCacheEntity.labelType ?: \"0\"");
                } else {
                    v7_0 = "0";
                }
                String v16 = v4_1.h(v7_0);
                String v7_1 = v3_5.getLabelType();
                if (v7_1 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "operationCacheEntity.labelType ?: \"0\"");
                    v9 = v7_1;
                } else {
                }
                String v11;
                java.util.HashMap v17 = kotlin.collections.MapsKt.hashMapOf(new kotlin.Pair[] {kotlin.TuplesKt.to(v4_1.h(v9), v3_5.getSplit())}));
                String v4_5 = v3_5.getKey();
                if (v4_5 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_5, "operationCacheEntity.key ?: \"\"");
                    v11 = v4_5;
                } else {
                    v11 = "";
                }
                String v12;
                String v4_6 = v3_5.getMessage();
                if (v4_6 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_6, "operationCacheEntity.message ?: \"\"");
                    v12 = v4_6;
                } else {
                    v12 = "";
                }
                String v4_9;
                boolean v13 = v3_5.isFirstPhoto();
                String v4_7 = v3_5.getAddStartIndex();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_7, "operationCacheEntity.addStartIndex");
                String v4_8 = kotlin.text.StringsKt.toIntOrNull(v4_7);
                if (v4_8 == null) {
                    v4_9 = 0;
                } else {
                    v4_9 = v4_8.intValue();
                }
                String v14 = String.valueOf((v4_9 + 1));
                String v4_11 = v3_5.getIntervalTime();
                if (v4_11 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_11, "operationCacheEntity.intervalTime ?: \"5\"");
                } else {
                    v4_11 = "5";
                }
                v5_1.l(v6_2, new com.yunke.helper.ui.function.GroupGeneralTabSetting(v11, v12, v13, v14, v4_11, v16, v17, 0, 0, 0, v3_5.getmSendList(), 896, 0));
            }
            v2++;
        }
        return;
    }

    private final void E(String p26)
    {
        com.yunke.helper.ui.function.viewModel.TabViewModels v2_2 = com.yunke.util.LogUtils.a;
        com.yunke.helper.ui.function.viewModel.TabViewModels v3_9 = this.B().h().getValue();
        String v4_0 = new StringBuilder();
        v4_0.append("--viewModel.tab.value--");
        v4_0.append(v3_9);
        v4_0.append("----tab--");
        v4_0.append(p26);
        v2_2.c(v4_0.toString());
        com.yunke.helper.ui.function.viewModel.TabViewModels v3_3 = com.yunke.util.GsonUtils.a.d(this.g);
        String v4_3 = new StringBuilder();
        v4_3.append("---labelMap--");
        v4_3.append(v3_3);
        v2_2.c(v4_3.toString());
        com.yunke.helper.ui.function.viewModel.TabViewModels v2_5 = ((com.yunke.helper.ui.function.GroupGeneralTabSetting) this.B().j(this.h));
        com.yunke.helper.ui.function.viewModel.TabViewModels v3_6 = this.B();
        String v4_4 = this.h;
        androidx.constraintlayout.widget.ConstraintLayout v6_0 = this.e;
        java.util.List v8 = 0;
        if (v6_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_0 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v6_2 = v6_0.layoutLabel.clLabelCenter;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_2, "binding.layoutLabel.clLabelCenter");
        androidx.constraintlayout.widget.ConstraintLayout v9_1 = this.e;
        if (v9_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v9_1 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v9_3 = v9_1.layoutLabel.clLabelRight;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_3, "binding.layoutLabel.clLabelRight");
        String v17 = com.yunke.helper.ui.function.FunctionUiHelper.a.j(v6_2, v9_3);
        java.util.Map v18 = kotlin.collections.MapsKt.toMutableMap(this.g);
        android.text.Editable v5_9 = this.e;
        if (v5_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_9 = 0;
        }
        String v12 = v5_9.layoutSmall.etSmall.getText().toString();
        android.text.Editable v5_13 = this.e;
        if (v5_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_13 = 0;
        }
        String v13 = v5_13.layoutComment.etCommentMessage.getText().toString();
        android.text.Editable v5_17 = this.e;
        if (v5_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_17 = 0;
        }
        boolean v14 = v5_17.layoutFirst.swFirstBtn.m();
        android.text.Editable v5_20 = this.e;
        if (v5_20 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_20 = 0;
        }
        String v15 = v5_20.layoutStartIndex.editStartIndexCount.getText().toString();
        android.text.Editable v5_1 = this.e;
        if (v5_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_1 = 0;
        }
        String v16 = v5_1.layoutTime.editTime.getText().toString();
        if (v2_5 != null) {
            v8 = v2_5.v();
        }
        v3_6.l(v4_4, new com.yunke.helper.ui.function.GroupGeneralTabSetting(v12, v13, v14, v15, v16, v17, v18, 0, 0, 0, v8, 896, 0));
        this.g.clear();
        this.B().m(p26);
        return;
    }

    private final void H(String p21)
    {
        android.widget.TextView v2_2;
        com.yunke.repository.model.FunctionUiModelKt.updateUIState(this.A(), p21);
        android.widget.TextView v2_1 = ((com.yunke.repository.model.TabItem) this.B().i().getValue());
        com.yunke.helper.ui.databinding.FragmentSendCollectedBinding v3 = 0;
        if (v2_1 == null) {
            v2_2 = 0;
        } else {
            v2_2 = v2_1.getTabText();
        }
        String v7_0;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_2);
        android.widget.TextView v5_0 = 0;
        android.widget.TextView v2_3 = kotlin.text.StringsKt.contains$default(v2_2, "群", 0, 2, 0);
        android.widget.TextView v4_1 = "群组";
        if (v2_3 == null) {
            v7_0 = "好友";
        } else {
            v7_0 = "群组";
        }
        boolean v8_18 = this.e;
        if (!v8_18) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v8_18 = 0;
        }
        boolean v8_20 = v8_18.layoutStartIndex.tvStartIndexRight;
        int v10_7 = new StringBuilder();
        v10_7.append("个");
        v10_7.append(v7_0);
        v10_7.append("开始发送");
        v8_20.setText(v10_7.toString());
        boolean v8_21 = this.e;
        if (!v8_21) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v8_21 = 0;
        }
        boolean v8_23 = v8_21.layoutComment.tvCommentTitle;
        int v10_10 = new StringBuilder();
        v10_10.append("设置");
        v10_10.append(v7_0);
        v10_10.append("群发留言消息");
        v8_23.setText(v10_10.toString());
        String v7_5 = this.e;
        if (v7_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_5 = 0;
        }
        String v7_7 = v7_5.layoutLabel.tvLabelContent;
        if (v2_3 == null) {
            v4_1 = "好友标签";
        }
        boolean v8_25 = new StringBuilder();
        v8_25.append("点击设置");
        v8_25.append(v4_1);
        v7_7.setHint(v8_25.toString());
        android.widget.TextView v4_21 = this.e;
        if (v4_21 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_21 = 0;
        }
        boolean v8_26;
        if (v2_3 == null) {
            v8_26 = 0;
        } else {
            v8_26 = 8;
        }
        String v11_13;
        v4_21.layoutComment.notGroup.setVisibility(v8_26);
        android.widget.TextView v4_26 = ((com.yunke.helper.ui.function.GroupGeneralTabSetting) this.B().j(p21));
        if (v4_26 == null) {
            v11_13 = 0;
        } else {
            v11_13 = v4_26.s();
        }
        boolean v8_0;
        int v10_13 = com.yunke.util.GsonUtils.a.d(v11_13);
        String v11_1 = new StringBuilder();
        v11_1.append("---it?.labelMap---");
        v11_1.append(v10_13);
        com.yunke.util.LogUtils.a.c(v11_1.toString());
        if (v4_26 == null) {
            v8_0 = "left";
        } else {
            v8_0 = v4_26.u();
            if (!v8_0) {
            }
        }
        String v11_2;
        int v10_1 = this.g;
        if (v4_26 == null) {
            v11_2 = kotlin.collections.MapsKt.emptyMap();
        } else {
            v11_2 = v4_26.s();
            if (v11_2 == null) {
            }
        }
        v10_1.putAll(v11_2);
        com.yunke.helper.ui.function.FunctionUiHelper v12_1 = com.yunke.helper.ui.function.FunctionUiHelper.a;
        int v10_2 = this.z();
        String v11_3 = this.e;
        if (v11_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v11_3 = 0;
        }
        v12_1.n(v10_2, v8_0, v11_3.layoutLabel.tvLabelContent, this.g);
        boolean v8_1 = this.e;
        if (!v8_1) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v8_1 = 0;
        }
        int v10_3;
        boolean v8_3 = v8_1.layoutSmall.etSmall;
        if (v4_26 == null) {
            v10_3 = 0;
        } else {
            v10_3 = v4_26.r();
        }
        v8_3.setText(v10_3);
        boolean v8_4 = this.e;
        if (!v8_4) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v8_4 = 0;
        }
        int v10_4;
        boolean v8_6 = v8_4.layoutComment.etCommentMessage;
        if (v4_26 == null) {
            v10_4 = 0;
        } else {
            v10_4 = v4_26.n();
        }
        v8_6.setText(v10_4);
        boolean v8_7 = this.e;
        if (!v8_7) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v8_7 = 0;
        }
        String v11_8;
        boolean v8_9 = v8_7.layoutComment.tvNot;
        if (v4_26 == null) {
            v11_8 = 0;
        } else {
            String v11_6 = v4_26.n();
            if ((v11_6 == null) || (kotlin.text.StringsKt.contains$default(v11_6, "{备注}", 0, 2, 0) != 1)) {
            } else {
                v11_8 = 1;
            }
        }
        v8_9.setSelected(v11_8);
        boolean v8_10 = this.e;
        if (!v8_10) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v8_10 = 0;
        }
        android.widget.TextView v6_1;
        boolean v8_12 = v8_10.layoutComment.tvLoveNot;
        if (v4_26 == null) {
            v6_1 = 0;
        } else {
            String v11_9 = v4_26.n();
            if ((v11_9 == null) || (kotlin.text.StringsKt.contains$default(v11_9, "{特殊备注}", 0, 2, 0) != 1)) {
            } else {
                v6_1 = 1;
            }
        }
        v8_12.setSelected(v6_1);
        android.widget.TextView v6_2 = this.e;
        if (v6_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_2 = 0;
        }
        boolean v8_13;
        android.widget.TextView v6_4 = v6_2.layoutFirst.swFirstBtn;
        if (v4_26 == null) {
            v8_13 = 1;
        } else {
            v8_13 = v4_26.p();
        }
        v6_4.setChecked(v8_13);
        android.widget.TextView v6_6 = this.e;
        if (v6_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_6 = 0;
        }
        boolean v8_14;
        android.widget.TextView v6_8 = v6_6.layoutStartIndex.editStartIndexCount;
        if (v4_26 == null) {
            v8_14 = "1";
        } else {
            v8_14 = v4_26.w();
            if (!v8_14) {
            }
        }
        v6_8.setText(v8_14);
        android.widget.TextView v6_9 = this.e;
        if (v6_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_9 = 0;
        }
        boolean v8_15;
        android.widget.TextView v6_11 = v6_9.layoutTime.editTime;
        if (v4_26 == null) {
            v8_15 = "5";
        } else {
            v8_15 = v4_26.x();
            if (!v8_15) {
            }
        }
        v6_11.setText(v8_15);
        android.widget.TextView v6_12 = this.e;
        if (v6_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_12 = 0;
        }
        boolean v8_16;
        android.widget.TextView v6_14 = v6_12.layoutBottom.tvResume;
        if (v4_26 == null) {
            v8_16 = 0;
        } else {
            v8_16 = v4_26.v();
        }
        if ((!v8_16) || (v8_16.isEmpty())) {
            v5_0 = 8;
        }
        v6_14.setVisibility(v5_0);
        android.widget.TextView v5_1 = this.e;
        if (v5_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_1 = 0;
        }
        android.widget.TextView v4_2;
        android.widget.TextView v5_3 = v5_1.layoutBottom.tvBtn;
        if (v4_26 == null) {
            v4_2 = 0;
        } else {
            v4_2 = v4_26.v();
        }
        if ((v4_2 != null) && (!v4_2.isEmpty())) {
            android.widget.TextView v4_4 = 2131233005;
        } else {
            v4_4 = 2131232962;
        }
        android.widget.TextView v4_7;
        v5_3.setBackgroundResource(v4_4);
        String v1_1 = this.B().e(p21);
        android.widget.TextView v4_6 = this.getActivity();
        if (!(v4_6 instanceof com.yunke.helper.ui.function.FunctionActivity)) {
            v4_7 = 0;
        } else {
            v4_7 = ((com.yunke.helper.ui.function.FunctionActivity) v4_6);
        }
        if (v4_7 != null) {
            android.widget.TextView v6_15;
            android.widget.TextView v5_5 = "";
            if (v1_1 == null) {
                v6_15 = "";
            } else {
                v6_15 = v1_1.getTopText();
                if (v6_15 == null) {
                }
            }
            if (v1_1 != null) {
                String v7_1 = v1_1.getTopTextHint();
                if (v7_1 != null) {
                    v5_5 = v7_1;
                }
            }
            v4_7.M(v6_15, v5_5);
        }
        android.widget.TextView v4_8 = this.e;
        if (v4_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_8 = 0;
        }
        android.widget.TextView v13_3 = v4_8.layoutLabel.tvLeftTop;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_3, "binding.layoutLabel.tvLeftTop");
        android.widget.TextView v4_11 = this.e;
        if (v4_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_11 = 0;
        }
        android.widget.TextView v14 = v4_11.layoutLabel.tvLeftBottom;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14, "binding.layoutLabel.tvLeftBottom");
        android.widget.TextView v4_14 = this.e;
        if (v4_14 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_14 = 0;
        }
        android.widget.TextView v15 = v4_14.layoutLabel.tvCenterTop;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v15, "binding.layoutLabel.tvCenterTop");
        android.widget.TextView v4_17 = this.e;
        if (v4_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_17 = 0;
        }
        android.widget.TextView v4_19 = v4_17.layoutLabel.tvCenterBottom;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_19, "binding.layoutLabel.tvCenterBottom");
        android.widget.TextView v5_7 = this.e;
        if (v5_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_7 = 0;
        }
        android.widget.TextView v5_9 = v5_7.layoutLabel.tvRightTop;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_9, "binding.layoutLabel.tvRightTop");
        android.widget.TextView v6_17 = this.e;
        if (v6_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_17 = 0;
        }
        android.widget.TextView v6_19 = v6_17.layoutLabel.tvRightBottom;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_19, "binding.layoutLabel.tvRightBottom");
        v12_1.w(v13_3, v14, v15, v4_19, v5_9, v6_19, (v2_3 ^ 1));
        android.widget.TextView v2_5 = this.e;
        if (v2_5 != null) {
            v3 = v2_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v3.layoutTab.tvTabCount.setText(this.x(v1_1));
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.FragmentSendCollectedBinding p(com.yunke.helper.ui.function.fragment.FunctionSendCollectedFragment p0)
    {
        return p0.e;
    }

    public static final synthetic String q(com.yunke.helper.ui.function.fragment.FunctionSendCollectedFragment p0)
    {
        return p0.h;
    }

    public static final synthetic java.util.List r(com.yunke.helper.ui.function.fragment.FunctionSendCollectedFragment p0)
    {
        return p0.y();
    }

    public static final synthetic java.util.Map s(com.yunke.helper.ui.function.fragment.FunctionSendCollectedFragment p0)
    {
        return p0.g;
    }

    public static final synthetic com.yunke.helper.ui.function.viewModel.TabViewModels t(com.yunke.helper.ui.function.fragment.FunctionSendCollectedFragment p0)
    {
        return p0.B();
    }

    public static final synthetic void u(com.yunke.helper.ui.function.fragment.FunctionSendCollectedFragment p0, com.yunke.repository.model.HomeFunctionItem p1)
    {
        p0.C(p1);
        return;
    }

    public static final synthetic void v(com.yunke.helper.ui.function.fragment.FunctionSendCollectedFragment p0, String p1)
    {
        p0.h = p1;
        return;
    }

    public static final synthetic void w(com.yunke.helper.ui.function.fragment.FunctionSendCollectedFragment p0, String p1)
    {
        p0.H(p1);
        return;
    }

    private final java.util.List y()
    {
        return ((java.util.List) this.j.getValue());
    }

    private final java.util.Map z()
    {
        return ((java.util.Map) this.k.getValue());
    }

    public final void D()
    {
        this.B().d().observe(this, new com.yunke.helper.ui.function.fragment.FunctionSendCollectedFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionSendCollectedFragment$initLiveData$1(this)));
        this.B().h().observe(this, new com.yunke.helper.ui.function.fragment.FunctionSendCollectedFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionSendCollectedFragment$initLiveData$2(this)));
        this.B().g().observe(this, new com.yunke.helper.ui.function.fragment.FunctionSendCollectedFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionSendCollectedFragment$initLiveData$3(this)));
        return;
    }

    public final void F(String p2, String p3, boolean p4, String p5, String p6, String p7, String p8, boolean p9)
    {
        String v2_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "message");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "startIndex");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "time");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "labelSelected");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "label");
        com.yunke.common.net.entity.OperationCacheEntity v0_3 = new com.yunke.common.net.entity.OperationCacheEntity();
        v0_3.setKey(p2);
        v0_3.setMessage(p3);
        v0_3.setFirstPhoto(p4);
        v0_3.setAddStartIndex(p5);
        v0_3.setIntervalTime(p6);
        v0_3.setLabelType(p7);
        v0_3.setSplit(p8);
        if (!p9) {
            v2_1 = "key_collection_send_group_cache_setting";
        } else {
            v2_1 = "key_collection_to_friend_cache";
        }
        com.yunke.common.utils.b0.s(v2_1, new com.google.gson.Gson().toJson(v0_3));
        return;
    }

    public final void G()
    {
        String v3_0;
        String v0_4 = this.B().e(this.h);
        androidx.fragment.app.FragmentActivity v2 = this.requireActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "requireActivity()");
        if (v0_4 == null) {
            v3_0 = "";
        } else {
            v3_0 = v0_4.getTabText();
            if (v3_0 == null) {
            }
        }
        String v0_1;
        if (v0_4 == null) {
            v0_1 = 0;
        } else {
            v0_1 = Integer.valueOf(v0_4.getId());
        }
        com.yunke.helper.ui.web.OperationVideoWebActivity.g.a(v2, v3_0, String.valueOf(v0_1));
        return;
    }

    public void k()
    {
        com.yunke.util.LogUtils.a.c("----onActivityVideoButtonClick---startVideoActivity");
        this.G();
        return;
    }

    public void n()
    {
        this.B().k(this.getArguments());
        this.D();
        com.yunke.helper.ui.function.FunctionUiHelper v0_5 = this.e;
        android.widget.EditText v1_0 = 0;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.layoutTab.clCenter.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_20 = this.e;
        if (v0_20 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_20 = 0;
        }
        v0_20.layoutTab.clLeft.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_23 = this.e;
        if (v0_23 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_23 = 0;
        }
        v0_23.layoutTab.clRight.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_26 = this.e;
        if (v0_26 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_26 = 0;
        }
        v0_26.layoutStartIndex.tvStartIndexSetting.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_29 = this.e;
        if (v0_29 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_29 = 0;
        }
        v0_29.layoutTime.tvTimeSetting.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_32 = this.e;
        if (v0_32 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_32 = 0;
        }
        v0_32.layoutBottom.clVideo.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_35 = this.e;
        if (v0_35 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_35 = 0;
        }
        v0_35.layoutLabel.clLabelLeft.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_38 = this.e;
        if (v0_38 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_38 = 0;
        }
        v0_38.layoutLabel.clLabelCenter.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_41 = this.e;
        if (v0_41 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_41 = 0;
        }
        v0_41.layoutLabel.clLabelRight.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_44 = this.e;
        if (v0_44 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_44 = 0;
        }
        v0_44.layoutLabel.tvLabelContent.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_47 = this.e;
        if (v0_47 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_47 = 0;
        }
        v0_47.layoutBottom.tvBtn.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_50 = this.e;
        if (v0_50 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_50 = 0;
        }
        v0_50.layoutComment.tvNoteHint.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_53 = this.e;
        if (v0_53 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_53 = 0;
        }
        v0_53.layoutBottom.tvResume.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_1 = this.e;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.layoutBottom.tvBtn.setText("启动微信开始发送");
        com.yunke.helper.ui.function.FunctionUiHelper v0_4 = this.e;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.layoutFirst.tvFirstTitle.setText("先发送收藏");
        com.yunke.helper.ui.function.FunctionUiHelper v0_8 = this.e;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        v0_8.layoutComment.tvNot.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_12 = this.e;
        if (v0_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_12 = 0;
        }
        v0_12.layoutComment.tvLoveNot.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_15 = this.e;
        if (v0_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_15 = 0;
        }
        v0_15.layoutComment.etCommentMessage.addTextChangedListener(new com.yunke.helper.ui.function.fragment.FunctionSendCollectedFragment$initData$1(this));
        com.yunke.helper.ui.function.FunctionUiHelper v0_19 = com.yunke.helper.ui.function.FunctionUiHelper.a;
        com.yunke.helper.ui.databinding.FragmentSendCollectedBinding v3_4 = this.e;
        if (v3_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_4 = 0;
        }
        com.yunke.helper.ui.databinding.FragmentSendCollectedBinding v3_6 = v3_4.layoutComment.etCommentMessage;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_6, "binding.layoutComment.etCommentMessage");
        v0_19.r(v3_6);
        com.yunke.helper.ui.databinding.FragmentSendCollectedBinding v3_7 = this.e;
        if (v3_7 != null) {
            v1_0 = v3_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        android.widget.EditText v1_2 = v1_0.layoutSmall.etSmall;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "binding.layoutSmall.etSmall");
        v0_19.r(v1_2);
        return;
    }

    public android.view.View o()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_2 = com.yunke.helper.ui.databinding.FragmentSendCollectedBinding.inflate(android.view.LayoutInflater.from(this.requireContext()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.from(requireContext()))");
        this.e = v0_2;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_3 = v0_2.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "binding.root");
        return v0_3;
    }

    public void onClick(android.view.View p22)
    {
        String v2_10;
        String v1_0 = 0;
        if (p22 == null) {
            v2_10 = 0;
        } else {
            v2_10 = Integer.valueOf(p22.getId());
        }
        boolean v3_4 = this.e;
        if (!v3_4) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_4 = 0;
        }
        boolean v3_19 = v3_4.layoutTab.clLeft.getId();
        String v5_0 = "left";
        if ((v2_10 == null) || (v2_10.intValue() != v3_19)) {
            boolean v3_38 = this.e;
            if (!v3_38) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_38 = 0;
            }
            boolean v3_50 = v3_38.layoutTab.clCenter.getId();
            if ((v2_10 == null) || (v2_10.intValue() != v3_50)) {
                boolean v3_72 = this.e;
                if (!v3_72) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v3_72 = 0;
                }
                boolean v3_85 = v3_72.layoutTab.clRight.getId();
                if ((v2_10 == null) || (v2_10.intValue() != v3_85)) {
                    boolean v3_92 = this.e;
                    if (!v3_92) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v3_92 = 0;
                    }
                    boolean v3_97 = v3_92.layoutStartIndex.tvStartIndexSetting.getId();
                    if ((v2_10 == null) || (v2_10.intValue() != v3_97)) {
                        boolean v3_100 = this.e;
                        if (!v3_100) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v3_100 = 0;
                        }
                        boolean v3_103 = v3_100.layoutTime.tvTimeSetting.getId();
                        if ((v2_10 == null) || (v2_10.intValue() != v3_103)) {
                            boolean v3_0 = this.e;
                            if (!v3_0) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v3_0 = 0;
                            }
                            boolean v3_3 = v3_0.layoutBottom.clVideo.getId();
                            if ((v2_10 == null) || (v2_10.intValue() != v3_3)) {
                                boolean v3_5 = this.e;
                                if (!v3_5) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v3_5 = 0;
                                }
                                boolean v3_8 = v3_5.layoutComment.tvNot.getId();
                                String v10_0 = 0;
                                if ((v2_10 == null) || (v2_10.intValue() != v3_8)) {
                                    boolean v3_10 = this.e;
                                    if (!v3_10) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v3_10 = 0;
                                    }
                                    boolean v3_14 = v3_10.layoutComment.tvLoveNot.getId();
                                    if ((v2_10 == null) || (v2_10.intValue() != v3_14)) {
                                        boolean v3_27 = this.e;
                                        if (!v3_27) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            v3_27 = 0;
                                        }
                                        boolean v3_30 = v3_27.layoutLabel.clLabelLeft.getId();
                                        if ((v2_10 == null) || (v2_10.intValue() != v3_30)) {
                                            boolean v3_31 = this.e;
                                            if (!v3_31) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v3_31 = 0;
                                            }
                                            boolean v3_34 = v3_31.layoutLabel.clLabelCenter.getId();
                                            if ((v2_10 == null) || (v2_10.intValue() != v3_34)) {
                                                boolean v3_35 = this.e;
                                                if (!v3_35) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    v3_35 = 0;
                                                }
                                                boolean v3_39 = v3_35.layoutLabel.clLabelRight.getId();
                                                if ((v2_10 == null) || (v2_10.intValue() != v3_39)) {
                                                    boolean v3_49 = this.e;
                                                    if (!v3_49) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                        v3_49 = 0;
                                                    }
                                                    boolean v3_53 = v3_49.layoutLabel.tvLabelContent.getId();
                                                    String v6_5 = "0";
                                                    if ((v2_10 == null) || (v2_10.intValue() != v3_53)) {
                                                        boolean v3_73 = this.e;
                                                        if (!v3_73) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            v3_73 = 0;
                                                        }
                                                        boolean v3_76 = v3_73.layoutComment.tvNoteHint.getId();
                                                        if ((v2_10 == null) || (v2_10.intValue() != v3_76)) {
                                                            boolean v3_78 = this.e;
                                                            if (!v3_78) {
                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                v3_78 = 0;
                                                            }
                                                            boolean v3_81 = v3_78.layoutBottom.tvBtn.getId();
                                                            if ((v2_10 == null) || (v2_10.intValue() != v3_81)) {
                                                                boolean v3_98 = this.e;
                                                                if (v3_98) {
                                                                    v1_0 = v3_98;
                                                                } else {
                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                }
                                                                String v1_27 = v1_0.layoutBottom.tvResume.getId();
                                                                if ((v2_10 != null) && ((v2_10.intValue() == v1_27) && (com.yunke.helper.f0.a()))) {
                                                                    if (com.yunke.common.utils.b0.n()) {
                                                                        String v2_60 = this.requireActivity();
                                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_60, "requireActivity()");
                                                                        if (com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.i(v2_60)) {
                                                                            String v1_33 = new com.lxj.xpopup.XPopup$Builder(this.requireContext());
                                                                            android.content.Context v9_3 = this.requireContext();
                                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_3, "requireContext()");
                                                                            v1_33.r(new com.yunke.helper.dialog.AiDefaultDialog(v9_3, "继续执行上一次任务", "将从上一次中断处继续执行，任务的设置条件和发送内容均使用上一次", "取消", "确定").a0(new com.yunke.helper.ui.function.fragment.FunctionSendCollectedFragment$onClick$3(this))).P();
                                                                        }
                                                                    } else {
                                                                        new com.yunke.helper.r0(this.requireActivity()).show();
                                                                        return;
                                                                    }
                                                                }
                                                            } else {
                                                                if (com.yunke.helper.f0.a()) {
                                                                    if (com.yunke.common.utils.b0.n()) {
                                                                        boolean v3_83 = this.requireActivity();
                                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_83, "requireActivity()");
                                                                        if (com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.i(v3_83)) {
                                                                            String v2_18 = this.e;
                                                                            if (v2_18 == null) {
                                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                                v2_18 = 0;
                                                                            }
                                                                            String v12_1 = v2_18.layoutSmall.etSmall.getText().toString();
                                                                            String v2_22 = this.e;
                                                                            if (v2_22 == null) {
                                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                                v2_22 = 0;
                                                                            }
                                                                            String v2_26 = v2_22.layoutComment.etCommentMessage.getText().toString();
                                                                            boolean v3_87 = (v2_26.length() - 1);
                                                                            String v7_5 = 0;
                                                                            android.content.Context v8_4 = 0;
                                                                            while (v7_5 <= v3_87) {
                                                                                androidx.fragment.app.FragmentActivity v11_8;
                                                                                if (v8_4 != null) {
                                                                                    v11_8 = v3_87;
                                                                                } else {
                                                                                    v11_8 = v7_5;
                                                                                }
                                                                                androidx.fragment.app.FragmentActivity v11_11;
                                                                                if (kotlin.jvm.internal.Intrinsics.compare(v2_26.charAt(v11_8), 32) > 0) {
                                                                                    v11_11 = 0;
                                                                                } else {
                                                                                    v11_11 = 1;
                                                                                }
                                                                                if (v8_4 != null) {
                                                                                    if (v11_11 == null) {
                                                                                        break;
                                                                                    }
                                                                                    v3_87--;
                                                                                } else {
                                                                                    if (v11_11 != null) {
                                                                                        v7_5++;
                                                                                    } else {
                                                                                        v8_4 = 1;
                                                                                    }
                                                                                    return;
                                                                                }
                                                                            }
                                                                            String v16_1 = v2_26.subSequence(v7_5, (v3_87 + 1)).toString();
                                                                            String v2_28 = this.e;
                                                                            if (v2_28 == null) {
                                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                                v2_28 = 0;
                                                                            }
                                                                            String v2_35;
                                                                            String v2_34 = kotlin.text.StringsKt.toIntOrNull(v2_28.layoutStartIndex.editStartIndexCount.getText().toString());
                                                                            if (v2_34 == null) {
                                                                                v2_35 = 0;
                                                                            } else {
                                                                                v2_35 = v2_34.intValue();
                                                                            }
                                                                            String v14_1;
                                                                            if (v2_35 <= null) {
                                                                                v14_1 = 0;
                                                                            } else {
                                                                                v14_1 = (v2_35 - 1);
                                                                            }
                                                                            String v2_37 = this.e;
                                                                            if (v2_37 == null) {
                                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                                v2_37 = 0;
                                                                            }
                                                                            String v15_1;
                                                                            String v2_42 = kotlin.text.StringsKt.toIntOrNull(v2_37.layoutTime.editTime.getText().toString());
                                                                            if (v2_42 == null) {
                                                                                v15_1 = 0;
                                                                            } else {
                                                                                v15_1 = v2_42.intValue();
                                                                            }
                                                                            String v2_44 = com.yunke.helper.ui.function.FunctionUiHelper.a;
                                                                            boolean v3_89 = this.e;
                                                                            if (!v3_89) {
                                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                                v3_89 = 0;
                                                                            }
                                                                            boolean v3_91 = v3_89.layoutLabel.clLabelCenter;
                                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_91, "binding.layoutLabel.clLabelCenter");
                                                                            android.content.Context v8_6 = this.e;
                                                                            if (v8_6 == null) {
                                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                                v8_6 = 0;
                                                                            }
                                                                            android.content.Context v8_8 = v8_6.layoutLabel.clLabelRight;
                                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_8, "binding.layoutLabel.clLabelRight");
                                                                            boolean v3_93 = v2_44.i(v3_91, v8_8);
                                                                            android.content.Context v8_9 = this.e;
                                                                            if (v8_9 == null) {
                                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                                v8_9 = 0;
                                                                            }
                                                                            android.content.Context v8_11 = v8_9.layoutLabel.clLabelCenter;
                                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_11, "binding.layoutLabel.clLabelCenter");
                                                                            String v7_8 = this.e;
                                                                            if (v7_8 == null) {
                                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                                v7_8 = 0;
                                                                            }
                                                                            String v2_47;
                                                                            String v7_10 = v7_8.layoutLabel.clLabelRight;
                                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_10, "binding.layoutLabel.clLabelRight");
                                                                            String v2_45 = v2_44.j(v8_11, v7_10);
                                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual("0", v3_93)) {
                                                                                v2_47 = ((String) this.g.get(v2_45));
                                                                            } else {
                                                                                v2_47 = "";
                                                                            }
                                                                            String v13_2 = v2_47;
                                                                            String v2_48 = this.e;
                                                                            if (v2_48 == null) {
                                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                                v2_48 = 0;
                                                                            }
                                                                            boolean v18 = v2_48.layoutFirst.swFirstBtn.m();
                                                                            if ((kotlin.jvm.internal.Intrinsics.areEqual("0", v3_93)) || (!android.text.TextUtils.isEmpty(v13_2))) {
                                                                                android.content.Context v8_12;
                                                                                String v2_54 = this.B().e(this.h);
                                                                                if (v2_54 == null) {
                                                                                    v8_12 = 0;
                                                                                } else {
                                                                                    String v2_55 = v2_54.getTabText();
                                                                                    if ((v2_55 == null) || (kotlin.text.StringsKt.contains$default(v2_55, "好友", 0, 2, 0) != 1)) {
                                                                                    } else {
                                                                                        v8_12 = 1;
                                                                                    }
                                                                                }
                                                                                String v6_7 = v3_93;
                                                                                this.F(v12_1, v16_1, v18, String.valueOf(v14_1), String.valueOf(v15_1), v6_7, String.valueOf(v13_2), v8_12);
                                                                                if (v8_12 == null) {
                                                                                    com.yunke.helper.task.m4.X2(this.requireActivity(), v12_1, v13_2, v6_7, v15_1, v16_1, v14_1, v18, 0, 0);
                                                                                    return;
                                                                                } else {
                                                                                    com.yunke.helper.task.m4.V2(this.requireActivity(), v12_1, v13_2, v14_1, v6_7, v15_1, v16_1, v18, 0, 0);
                                                                                    return;
                                                                                }
                                                                            } else {
                                                                                com.yunke.common.util.a.b(this.requireContext(), "请设置标签内容");
                                                                                return;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        new com.yunke.helper.r0(this.requireActivity()).show();
                                                                        return;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            boolean v3_77 = this.requireContext();
                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_77, "requireContext()");
                                                            String v5_14 = this.e;
                                                            if (v5_14 != null) {
                                                                v1_0 = v5_14;
                                                            } else {
                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            }
                                                            String v1_19 = v1_0.layoutComment.tvNoteHint;
                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_19, "binding.layoutComment.tvNoteHint");
                                                            com.yunke.helper.ui.function.FunctionUiHelper.a.v(v3_77, v1_19);
                                                            return;
                                                        }
                                                    } else {
                                                        String v2_12 = new android.content.Intent();
                                                        boolean v3_56 = this.B().i().getValue();
                                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_56);
                                                        if (kotlin.text.StringsKt.contains$default(((com.yunke.repository.model.TabItem) v3_56).getTabText(), "群", 0, 2, 0)) {
                                                            v6_5 = "1";
                                                        }
                                                        v2_12.putExtra("type", v6_5);
                                                        boolean v3_61 = this.e;
                                                        if (!v3_61) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            v3_61 = 0;
                                                        }
                                                        boolean v3_64 = v3_61.layoutLabel.tvLabelContent.getText();
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_64, "binding.layoutLabel.tvLabelContent.text");
                                                        if (v3_64.length() > 0) {
                                                            String v5_13 = this.e;
                                                            if (v5_13 != null) {
                                                                v1_0 = v5_13;
                                                            } else {
                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            }
                                                            v2_12.putStringArrayListExtra("data", new java.util.ArrayList(kotlin.text.StringsKt.split$default(v1_0.layoutLabel.tvLabelContent.getText().toString(), new String[] {","}), 0, 0, 6, 0)));
                                                        }
                                                        v2_12.putExtra("key", "key_wechat_friend_label");
                                                        v2_12.putExtra("function", 1);
                                                        v2_12.setClass(this.requireActivity(), com.yunke.helper.ui.materialHome.newTask.NewTaskWechatLabelActivity);
                                                        String v1_17 = com.demon.corektx.ActivityResultApiKt.getActivityResult(this);
                                                        if (v1_17 != null) {
                                                            v1_17.c(v2_12, 0, new com.yunke.helper.ui.function.fragment.FunctionSendCollectedFragment$onClick$$inlined$forActivityResult$default$1(this));
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    String v2_8 = com.yunke.util.LogUtils.a;
                                                    v2_8.c("----click--label---");
                                                    boolean v3_41 = p22.getId();
                                                    android.content.Context v8_0 = this.e;
                                                    if (v8_0 == null) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                        v8_0 = 0;
                                                    }
                                                    if (v3_41 != v8_0.layoutLabel.clLabelLeft.getId()) {
                                                        String v5_3 = this.e;
                                                        if (v5_3 == null) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            v5_3 = 0;
                                                        }
                                                        if (v3_41 != v5_3.layoutLabel.clLabelCenter.getId()) {
                                                            String v5_7 = this.e;
                                                            if (v5_7 == null) {
                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                v5_7 = 0;
                                                            }
                                                            if (v3_41 != v5_7.layoutLabel.clLabelRight.getId()) {
                                                                return;
                                                            } else {
                                                                v5_0 = "right";
                                                            }
                                                        } else {
                                                            v5_0 = "center";
                                                        }
                                                    }
                                                    boolean v3_44 = com.yunke.util.GsonUtils.a.d(this.g);
                                                    String v6_3 = new StringBuilder();
                                                    v6_3.append("---labelMap==");
                                                    v6_3.append(v3_44);
                                                    v6_3.append("---selectedType--");
                                                    v6_3.append(v5_0);
                                                    v2_8.c(v6_3.toString());
                                                    boolean v3_48 = this.z();
                                                    String v6_4 = this.e;
                                                    if (v6_4 != null) {
                                                        v1_0 = v6_4;
                                                    } else {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    }
                                                    com.yunke.helper.ui.function.FunctionUiHelper.a.n(v3_48, v5_0, v1_0.layoutLabel.tvLabelContent, this.g);
                                                    return;
                                                }
                                            }
                                        }
                                        return;
                                    }
                                }
                                String v2_0 = p22.getId();
                                boolean v3_15 = this.e;
                                if (!v3_15) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v3_15 = 0;
                                }
                                if (v2_0 == v3_15.layoutComment.tvNot.getId()) {
                                    v10_0 = 1;
                                }
                                String v2_3;
                                String v2_1 = this.e;
                                if (v10_0 == null) {
                                    if (v2_1 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v2_1 = 0;
                                    }
                                    v2_3 = v2_1.layoutComment.tvNot;
                                } else {
                                    if (v2_1 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v2_1 = 0;
                                    }
                                    v2_3 = v2_1.layoutComment.tvLoveNot;
                                }
                                boolean v3_23;
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "if (isNot) binding.layou…nding.layoutComment.tvNot");
                                boolean v3_21 = this.e;
                                if (v10_0 == null) {
                                    if (!v3_21) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v3_21 = 0;
                                    }
                                    v3_23 = v3_21.layoutComment.tvLoveNot;
                                } else {
                                    if (!v3_21) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v3_21 = 0;
                                    }
                                    v3_23 = v3_21.layoutComment.tvNot;
                                }
                                String v5_2;
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_23, "if (isNot) binding.layou…g.layoutComment.tvLoveNot");
                                if (v10_0 == null) {
                                    v5_2 = "{特殊备注}";
                                } else {
                                    v5_2 = "{备注}";
                                }
                                if (!v2_3.isSelected()) {
                                    v3_23.setSelected(1);
                                    boolean v3_25 = this.e;
                                    if (v3_25) {
                                        v1_0 = v3_25;
                                    } else {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    }
                                    String v1_4 = v1_0.layoutComment.etCommentMessage;
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "binding.layoutComment.etCommentMessage");
                                    com.yunke.helper.ui.function.FunctionUiHelper.a.q(v1_4, v5_2);
                                    return;
                                } else {
                                    com.yunke.common.util.a.b(this.requireContext(), "备注类型只允许单个插入，可多次插入同一个类型");
                                    return;
                                }
                            } else {
                                this.G();
                                return;
                            }
                        } else {
                            boolean v3_104 = this.requireActivity();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_104, "requireActivity()");
                            String v5_17 = this.e;
                            if (v5_17 != null) {
                                v1_0 = v5_17;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            String v1_2 = v1_0.layoutTime.editTime;
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "binding.layoutTime.editTime");
                            com.yunke.helper.ui.function.FunctionUiHelper.a.t(v3_104, v1_2);
                            return;
                        }
                    } else {
                        boolean v3_99 = this.requireActivity();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_99, "requireActivity()");
                        String v5_16 = this.e;
                        if (v5_16 != null) {
                            v1_0 = v5_16;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        String v1_38 = v1_0.layoutStartIndex.editStartIndexCount;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_38, "binding.layoutStartIndex.editStartIndexCount");
                        com.yunke.helper.ui.function.FunctionUiHelper.a.t(v3_99, v1_38);
                        return;
                    }
                } else {
                    this.E("right");
                    return;
                }
            } else {
                this.E("center");
                return;
            }
        } else {
            this.E("left");
            return;
        }
    }

    public final String x(com.yunke.repository.model.TabItem p6)
    {
        String v0_2;
        if (!com.yunke.helper.o0.e()) {
            StringBuilder v2_5 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_5, "requireContext()");
            String v3_0 = com.yunke.common.utils.b0.d();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "getCurrentWechatId()");
            String v0_1 = com.yunke.util.FunctionalFrequencyUtil.a.p(v2_5, v3_0);
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append(v0_1);
            v2_1.append(" 条");
            v0_2 = v2_1.toString();
        } else {
            v0_2 = "无限制";
        }
        String v6_1 = this.B().b(p6);
        StringBuilder v2_4 = new StringBuilder();
        v2_4.append("今日可用 ");
        v2_4.append(v0_2);
        v2_4.append(" | 累计群发 ");
        v2_4.append(v6_1);
        v2_4.append(" 条");
        return v2_4.toString();
    }
}

package com.yunke.helper.ui.function.fragment;
public final class FunctionSendFriendCardFragment extends com.yunke.view.YunkeBaseFragment implements android.view.View$OnClickListener, com.yunke.helper.ui.function.ActivityButtonClickReceiver {
    public static final int l = 8;
    private com.yunke.helper.ui.databinding.FragmentSendFriendCardBinding e;
    private final kotlin.Lazy f;
    private final java.util.Map g;
    private String h;
    private final kotlin.Lazy i;
    private final kotlin.Lazy j;
    private final kotlin.Lazy k;

    static FunctionSendFriendCardFragment()
    {
        return;
    }

    public FunctionSendFriendCardFragment()
    {
        kotlin.Lazy v0_7 = new com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment$special$$inlined$viewModels$default$1(this);
        this.f = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.function.viewModel.TabViewModels), new com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment$special$$inlined$viewModels$default$2(v0_7), new com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment$special$$inlined$viewModels$default$3(v0_7, this));
        this.g = new java.util.LinkedHashMap();
        this.h = "";
        this.i = kotlin.LazyKt.lazy(new com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment$tabUIItems$2(this));
        this.j = kotlin.LazyKt.lazy(new com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment$labelLeftList$2(this));
        this.k = kotlin.LazyKt.lazy(new com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment$labelViewMap$2(this));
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
                v3_4 = "key_card_send_group_cache_setting";
            } else {
                v3_4 = "key_card_to_friend_cache";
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
                if (v4_7 == null) {
                    v4_9 = 0;
                } else {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_7, "addStartIndex");
                    String v4_8 = kotlin.text.StringsKt.toIntOrNull(v4_7);
                    if (v4_8 == null) {
                    } else {
                        v4_9 = v4_8.intValue();
                    }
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

    private final void E(String p27)
    {
        com.yunke.helper.ui.function.viewModel.TabViewModels v2_1 = com.yunke.util.LogUtils.a;
        String v3_11 = this.B().h().getValue();
        StringBuilder v4_0 = new StringBuilder();
        v4_0.append("--viewModel.tab.value--");
        v4_0.append(v3_11);
        v4_0.append("----tab--");
        v4_0.append(p27);
        v2_1.c(v4_0.toString());
        String v3_8 = ((com.yunke.helper.ui.function.GroupGeneralTabSetting) this.B().j(this.h));
        StringBuilder v4_6 = this.B();
        String v5_3 = this.h;
        androidx.constraintlayout.widget.ConstraintLayout v7_0 = this.e;
        java.util.List v9 = 0;
        if (v7_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_0 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v7_2 = v7_0.layoutLabel.clLabelCenter;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_2, "binding.layoutLabel.clLabelCenter");
        androidx.constraintlayout.widget.ConstraintLayout v10_1 = this.e;
        if (v10_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v10_1 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v10_3 = v10_1.layoutLabel.clLabelRight;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_3, "binding.layoutLabel.clLabelRight");
        String v18 = com.yunke.helper.ui.function.FunctionUiHelper.a.j(v7_2, v10_3);
        java.util.Map v19 = kotlin.collections.MapsKt.toMutableMap(this.g);
        android.text.Editable v6_2 = this.e;
        if (v6_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_2 = 0;
        }
        String v13 = v6_2.layoutSmall.etSmall.getText().toString();
        android.text.Editable v6_6 = this.e;
        if (v6_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_6 = 0;
        }
        String v14 = v6_6.layoutComment.etCommentMessage.getText().toString();
        android.text.Editable v6_10 = this.e;
        if (v6_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_10 = 0;
        }
        boolean v15 = v6_10.layoutFirst.swFirst.m();
        android.text.Editable v6_13 = this.e;
        if (v6_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_13 = 0;
        }
        String v16 = v6_13.layoutStartIndex.editStartIndexCount.getText().toString();
        android.text.Editable v6_17 = this.e;
        if (v6_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_17 = 0;
        }
        String v17 = v6_17.layoutTime.editTime.getText().toString();
        if (v3_8 != null) {
            v9 = v3_8.v();
        }
        v4_6.l(v5_3, new com.yunke.helper.ui.function.GroupGeneralTabSetting(v13, v14, v15, v16, v17, v18, v19, 0, 0, 0, v9, 896, 0));
        this.g.clear();
        String v3_2 = com.yunke.util.GsonUtils.a.d(this.B().j(this.h));
        StringBuilder v4_4 = new StringBuilder();
        v4_4.append("---保存后的----");
        v4_4.append(v3_2);
        v2_1.c(v4_4.toString());
        this.B().m(p27);
        return;
    }

    private final void H(String p21)
    {
        android.widget.TextView v2_2;
        com.yunke.repository.model.FunctionUiModelKt.updateUIState(this.A(), p21);
        android.widget.TextView v2_1 = ((com.yunke.repository.model.TabItem) this.B().i().getValue());
        com.yunke.helper.ui.databinding.FragmentSendFriendCardBinding v3 = 0;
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
        String v10_5 = new StringBuilder();
        v10_5.append("个");
        v10_5.append(v7_0);
        v10_5.append("开始发送");
        v8_20.setText(v10_5.toString());
        boolean v8_21 = this.e;
        if (!v8_21) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v8_21 = 0;
        }
        boolean v8_23 = v8_21.layoutComment.tvCommentTitle;
        String v10_8 = new StringBuilder();
        v10_8.append("设置");
        v10_8.append(v7_0);
        v10_8.append("留言信息");
        v8_23.setText(v10_8.toString());
        String v7_4 = this.e;
        if (v7_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_4 = 0;
        }
        String v7_6 = v7_4.layoutLabel.tvLabelContent;
        if (v2_3 == null) {
            v4_1 = "好友标签";
        }
        boolean v8_25 = new StringBuilder();
        v8_25.append("点击设置");
        v8_25.append(v4_1);
        v7_6.setHint(v8_25.toString());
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
        int v11_12;
        v4_21.layoutComment.notGroup.setVisibility(v8_26);
        android.widget.TextView v4_26 = ((com.yunke.helper.ui.function.GroupGeneralTabSetting) this.B().j(p21));
        if (v4_26 == null) {
            v11_12 = 0;
        } else {
            v11_12 = v4_26.s();
        }
        boolean v8_0;
        String v10_11 = com.yunke.util.GsonUtils.a.d(v11_12);
        int v11_1 = new StringBuilder();
        v11_1.append("---it?.labelMap---");
        v11_1.append(v10_11);
        com.yunke.util.LogUtils.a.c(v11_1.toString());
        if (v4_26 == null) {
            v8_0 = "left";
        } else {
            v8_0 = v4_26.u();
            if (!v8_0) {
            }
        }
        int v11_2;
        String v10_1 = this.g;
        if (v4_26 == null) {
            v11_2 = kotlin.collections.MapsKt.emptyMap();
        } else {
            v11_2 = v4_26.s();
            if (v11_2 == 0) {
            }
        }
        v10_1.putAll(v11_2);
        com.yunke.helper.ui.function.FunctionUiHelper v12_1 = com.yunke.helper.ui.function.FunctionUiHelper.a;
        String v10_2 = this.z();
        int v11_3 = this.e;
        if (v11_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v11_3 = 0;
        }
        v12_1.n(v10_2, v8_0, v11_3.layoutLabel.tvLabelContent, this.g);
        boolean v8_1 = this.e;
        if (!v8_1) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v8_1 = 0;
        }
        int v11_6;
        boolean v8_3 = v8_1.layoutSmall.etSmall;
        String v10_3 = "";
        if (v4_26 == null) {
            v11_6 = "";
        } else {
            v11_6 = v4_26.r();
            if (v11_6 == 0) {
            }
        }
        v8_3.setText(v11_6);
        boolean v8_4 = this.e;
        if (!v8_4) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v8_4 = 0;
        }
        int v11_7;
        boolean v8_6 = v8_4.layoutComment.etCommentMessage;
        if (v4_26 == null) {
            v11_7 = 0;
        } else {
            v11_7 = v4_26.n();
        }
        v8_6.setText(v11_7);
        boolean v8_7 = this.e;
        if (!v8_7) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v8_7 = 0;
        }
        android.widget.TextView v13_3;
        boolean v8_9 = v8_7.layoutComment.tvNot;
        if (v4_26 == null) {
            v13_3 = 0;
        } else {
            android.widget.TextView v13_1 = v4_26.n();
            if ((v13_1 == null) || (kotlin.text.StringsKt.contains$default(v13_1, "{备注}", 0, 2, 0) != 1)) {
            } else {
                v13_3 = 1;
            }
        }
        v8_9.setSelected(v13_3);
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
            android.widget.TextView v13_4 = v4_26.n();
            if ((v13_4 == null) || (kotlin.text.StringsKt.contains$default(v13_4, "{特殊备注}", 0, 2, 0) != 1)) {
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
        android.widget.TextView v6_4 = v6_2.layoutFirst.swFirst;
        if (v4_26 == null) {
            v8_13 = 0;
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
            android.widget.TextView v5_5;
            if (v1_1 == null) {
                v5_5 = "";
            } else {
                v5_5 = v1_1.getTopText();
                if (v5_5 == null) {
                }
            }
            if (v1_1 != null) {
                android.widget.TextView v6_15 = v1_1.getTopTextHint();
                if (v6_15 != null) {
                    v10_3 = v6_15;
                }
            }
            v4_7.M(v5_5, v10_3);
        }
        android.widget.TextView v4_8 = this.e;
        if (v4_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_8 = 0;
        }
        android.widget.TextView v13_5 = v4_8.layoutLabel.tvLeftTop;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_5, "binding.layoutLabel.tvLeftTop");
        android.widget.TextView v4_11 = this.e;
        if (v4_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_11 = 0;
        }
        android.widget.TextView v14_2 = v4_11.layoutLabel.tvLeftBottom;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_2, "binding.layoutLabel.tvLeftBottom");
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
        v12_1.w(v13_5, v14_2, v15, v4_19, v5_9, v6_19, (v2_3 ^ 1));
        android.widget.TextView v2_5 = this.e;
        if (v2_5 != null) {
            v3 = v2_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v3.layoutTab.tvTabCount.setText(this.x(v1_1));
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.FragmentSendFriendCardBinding p(com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment p0)
    {
        return p0.e;
    }

    public static final synthetic String q(com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment p0)
    {
        return p0.h;
    }

    public static final synthetic java.util.List r(com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment p0)
    {
        return p0.y();
    }

    public static final synthetic java.util.Map s(com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment p0)
    {
        return p0.g;
    }

    public static final synthetic com.yunke.helper.ui.function.viewModel.TabViewModels t(com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment p0)
    {
        return p0.B();
    }

    public static final synthetic void u(com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment p0, com.yunke.repository.model.HomeFunctionItem p1)
    {
        p0.C(p1);
        return;
    }

    public static final synthetic void v(com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment p0, String p1)
    {
        p0.h = p1;
        return;
    }

    public static final synthetic void w(com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment p0, String p1)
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
        this.B().d().observe(this, new com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment$initLiveData$1(this)));
        this.B().h().observe(this, new com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment$initLiveData$2(this)));
        this.B().g().observe(this, new com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment$initLiveData$3(this)));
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
            v2_1 = "key_card_send_group_cache_setting";
        } else {
            v2_1 = "key_card_to_friend_cache";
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
        com.yunke.helper.ui.function.FunctionUiHelper v0_23 = this.e;
        if (v0_23 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_23 = 0;
        }
        v0_23.layoutTab.clLeft.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_35 = this.e;
        if (v0_35 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_35 = 0;
        }
        v0_35.layoutTab.clRight.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_38 = this.e;
        if (v0_38 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_38 = 0;
        }
        v0_38.layoutStartIndex.tvStartIndexSetting.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_41 = this.e;
        if (v0_41 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_41 = 0;
        }
        v0_41.layoutTime.tvTimeSetting.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_44 = this.e;
        if (v0_44 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_44 = 0;
        }
        v0_44.layoutBottom.clVideo.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_47 = this.e;
        if (v0_47 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_47 = 0;
        }
        v0_47.layoutLabel.clLabelLeft.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_50 = this.e;
        if (v0_50 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_50 = 0;
        }
        v0_50.layoutLabel.clLabelCenter.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_53 = this.e;
        if (v0_53 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_53 = 0;
        }
        v0_53.layoutLabel.clLabelRight.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_56 = this.e;
        if (v0_56 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_56 = 0;
        }
        v0_56.layoutLabel.tvLabelContent.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_59 = this.e;
        if (v0_59 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_59 = 0;
        }
        v0_59.layoutBottom.tvBtn.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_62 = this.e;
        if (v0_62 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_62 = 0;
        }
        v0_62.layoutComment.tvNoteHint.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_65 = this.e;
        if (v0_65 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_65 = 0;
        }
        v0_65.layoutBottom.tvBtn.setText("启动微信开始发送");
        com.yunke.helper.ui.function.FunctionUiHelper v0_1 = this.e;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.layoutFirst.tvFirstTitle.setText("先发送名片");
        com.yunke.helper.ui.function.FunctionUiHelper v0_4 = this.e;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.layoutSmall.tvSmallEditTitle.setText("设置名片名称");
        com.yunke.helper.ui.function.FunctionUiHelper v0_8 = this.e;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        v0_8.layoutSmall.etSmall.setHint("支持填写好友备注、好友微信号、备注必须唯一，不能和其他微信备注重复");
        com.yunke.helper.ui.function.FunctionUiHelper v0_12 = this.e;
        if (v0_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_12 = 0;
        }
        v0_12.layoutFirst.tvFirstHint.setVisibility(0);
        com.yunke.helper.ui.function.FunctionUiHelper v0_16 = this.e;
        if (v0_16 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_16 = 0;
        }
        v0_16.layoutFirst.tvFirstHint.setText("名片名称支持填写好友备注名(必须保证唯一性)、微信号。如果搜索到多个符合条件的名片，默认群发第一个。");
        com.yunke.helper.ui.function.FunctionUiHelper v0_19 = this.e;
        if (v0_19 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_19 = 0;
        }
        v0_19.layoutComment.tvNot.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_22 = this.e;
        if (v0_22 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_22 = 0;
        }
        v0_22.layoutComment.tvLoveNot.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_26 = this.e;
        if (v0_26 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_26 = 0;
        }
        v0_26.layoutBottom.tvResume.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_29 = this.e;
        if (v0_29 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_29 = 0;
        }
        v0_29.layoutComment.etCommentMessage.addTextChangedListener(new com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment$initData$1(this));
        com.yunke.helper.ui.function.FunctionUiHelper v0_32 = com.yunke.helper.ui.function.FunctionUiHelper.a;
        com.yunke.helper.ui.databinding.FragmentSendFriendCardBinding v3_7 = this.e;
        if (v3_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_7 = 0;
        }
        com.yunke.helper.ui.databinding.FragmentSendFriendCardBinding v3_9 = v3_7.layoutComment.etCommentMessage;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_9, "binding.layoutComment.etCommentMessage");
        v0_32.r(v3_9);
        com.yunke.helper.ui.databinding.FragmentSendFriendCardBinding v3_10 = this.e;
        if (v3_10 != null) {
            v1_0 = v3_10;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        android.widget.EditText v1_2 = v1_0.layoutSmall.etSmall;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "binding.layoutSmall.etSmall");
        v0_32.r(v1_2);
        return;
    }

    public android.view.View o()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_2 = com.yunke.helper.ui.databinding.FragmentSendFriendCardBinding.inflate(android.view.LayoutInflater.from(this.requireContext()));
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
        androidx.fragment.app.FragmentActivity v1_0 = 0;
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
                boolean v3_87 = v3_72.layoutTab.clRight.getId();
                if ((v2_10 == null) || (v2_10.intValue() != v3_87)) {
                    boolean v3_92 = this.e;
                    if (!v3_92) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v3_92 = 0;
                    }
                    boolean v3_99 = v3_92.layoutStartIndex.tvStartIndexSetting.getId();
                    if ((v2_10 == null) || (v2_10.intValue() != v3_99)) {
                        boolean v3_103 = this.e;
                        if (!v3_103) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v3_103 = 0;
                        }
                        boolean v3_106 = v3_103.layoutTime.tvTimeSetting.getId();
                        if ((v2_10 == null) || (v2_10.intValue() != v3_106)) {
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
                                android.content.Context v9_1 = 0;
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
                                                                boolean v3_101 = this.e;
                                                                if (v3_101) {
                                                                    v1_0 = v3_101;
                                                                } else {
                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                }
                                                                androidx.fragment.app.FragmentActivity v1_32 = v1_0.layoutBottom.tvResume.getId();
                                                                if ((v2_10 != null) && ((v2_10.intValue() == v1_32) && (com.yunke.helper.f0.a()))) {
                                                                    if (com.yunke.common.utils.b0.n()) {
                                                                        String v2_65 = this.requireActivity();
                                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_65, "requireActivity()");
                                                                        if (com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.i(v2_65)) {
                                                                            androidx.fragment.app.FragmentActivity v1_38 = new com.lxj.xpopup.XPopup$Builder(this.requireContext());
                                                                            android.content.Context v9_3 = this.requireContext();
                                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_3, "requireContext()");
                                                                            v1_38.r(new com.yunke.helper.dialog.AiDefaultDialog(v9_3, "继续执行上一次任务", "将从上一次中断处继续执行，任务的设置条件和发送内容均使用上一次", "取消", "确定").a0(new com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment$onClick$3(this))).P();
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
                                                                            String v2_22 = v2_18.layoutSmall.etSmall.getText().toString();
                                                                            boolean v3_86 = (v2_22.length() - 1);
                                                                            String v7_5 = 0;
                                                                            String v8_4 = 0;
                                                                            while (v7_5 <= v3_86) {
                                                                                androidx.fragment.app.FragmentActivity v12_1;
                                                                                if (v8_4 != null) {
                                                                                    v12_1 = v3_86;
                                                                                } else {
                                                                                    v12_1 = v7_5;
                                                                                }
                                                                                androidx.fragment.app.FragmentActivity v12_4;
                                                                                if (kotlin.jvm.internal.Intrinsics.compare(v2_22.charAt(v12_1), 32) > 0) {
                                                                                    v12_4 = 0;
                                                                                } else {
                                                                                    v12_4 = 1;
                                                                                }
                                                                                if (v8_4 != null) {
                                                                                    if (v12_4 == null) {
                                                                                        break;
                                                                                    }
                                                                                    v3_86--;
                                                                                } else {
                                                                                    if (v12_4 != null) {
                                                                                        v7_5++;
                                                                                    } else {
                                                                                        v8_4 = 1;
                                                                                    }
                                                                                    return;
                                                                                }
                                                                            }
                                                                            String v13_1 = v2_22.subSequence(v7_5, (v3_86 + 1)).toString();
                                                                            if (v13_1.length() != 0) {
                                                                                String v2_25 = this.e;
                                                                                if (v2_25 == null) {
                                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                                    v2_25 = 0;
                                                                                }
                                                                                String v2_29 = v2_25.layoutComment.etCommentMessage.getText().toString();
                                                                                boolean v3_90 = (v2_29.length() - 1);
                                                                                String v7_7 = 0;
                                                                                String v8_5 = 0;
                                                                                while (v7_7 <= v3_90) {
                                                                                    androidx.fragment.app.FragmentActivity v12_5;
                                                                                    if (v8_5 != null) {
                                                                                        v12_5 = v3_90;
                                                                                    } else {
                                                                                        v12_5 = v7_7;
                                                                                    }
                                                                                    androidx.fragment.app.FragmentActivity v12_8;
                                                                                    if (kotlin.jvm.internal.Intrinsics.compare(v2_29.charAt(v12_5), 32) > 0) {
                                                                                        v12_8 = 0;
                                                                                    } else {
                                                                                        v12_8 = 1;
                                                                                    }
                                                                                    if (v8_5 != null) {
                                                                                        if (v12_8 == null) {
                                                                                            break;
                                                                                        }
                                                                                        v3_90--;
                                                                                    } else {
                                                                                        if (v12_8 != null) {
                                                                                            v7_7++;
                                                                                        } else {
                                                                                            v8_5 = 1;
                                                                                        }
                                                                                        return;
                                                                                    }
                                                                                }
                                                                                android.content.Context v17_0 = v2_29.subSequence(v7_7, (v3_90 + 1)).toString();
                                                                                String v2_32 = this.e;
                                                                                if (v2_32 == null) {
                                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                                    v2_32 = 0;
                                                                                }
                                                                                String v2_38;
                                                                                String v2_37 = kotlin.text.StringsKt.toIntOrNull(v2_32.layoutStartIndex.editStartIndexCount.getText().toString());
                                                                                if (v2_37 == null) {
                                                                                    v2_38 = 0;
                                                                                } else {
                                                                                    v2_38 = v2_37.intValue();
                                                                                }
                                                                                String v15_1;
                                                                                if (v2_38 <= null) {
                                                                                    v15_1 = 0;
                                                                                } else {
                                                                                    v15_1 = (v2_38 - 1);
                                                                                }
                                                                                String v2_40 = this.e;
                                                                                if (v2_40 == null) {
                                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                                    v2_40 = 0;
                                                                                }
                                                                                String v16_1;
                                                                                String v2_45 = kotlin.text.StringsKt.toIntOrNull(v2_40.layoutTime.editTime.getText().toString());
                                                                                if (v2_45 == null) {
                                                                                    v16_1 = 0;
                                                                                } else {
                                                                                    v16_1 = v2_45.intValue();
                                                                                }
                                                                                String v2_47 = com.yunke.helper.ui.function.FunctionUiHelper.a;
                                                                                boolean v3_93 = this.e;
                                                                                if (!v3_93) {
                                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                                    v3_93 = 0;
                                                                                }
                                                                                boolean v3_95 = v3_93.layoutLabel.clLabelCenter;
                                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_95, "binding.layoutLabel.clLabelCenter");
                                                                                String v8_7 = this.e;
                                                                                if (v8_7 == null) {
                                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                                    v8_7 = 0;
                                                                                }
                                                                                String v8_9 = v8_7.layoutLabel.clLabelRight;
                                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_9, "binding.layoutLabel.clLabelRight");
                                                                                boolean v3_96 = v2_47.i(v3_95, v8_9);
                                                                                String v8_10 = this.e;
                                                                                if (v8_10 == null) {
                                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                                    v8_10 = 0;
                                                                                }
                                                                                String v8_12 = v8_10.layoutLabel.clLabelCenter;
                                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_12, "binding.layoutLabel.clLabelCenter");
                                                                                String v7_9 = this.e;
                                                                                if (v7_9 == null) {
                                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                                    v7_9 = 0;
                                                                                }
                                                                                String v2_50;
                                                                                String v7_11 = v7_9.layoutLabel.clLabelRight;
                                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_11, "binding.layoutLabel.clLabelRight");
                                                                                String v2_48 = v2_47.j(v8_12, v7_11);
                                                                                if (!kotlin.jvm.internal.Intrinsics.areEqual("0", v3_96)) {
                                                                                    v2_50 = ((String) this.g.get(v2_48));
                                                                                } else {
                                                                                    v2_50 = "";
                                                                                }
                                                                                String v14_1 = v2_50;
                                                                                String v2_51 = this.e;
                                                                                if (v2_51 == null) {
                                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                                    v2_51 = 0;
                                                                                }
                                                                                boolean v19 = v2_51.layoutFirst.swFirst.m();
                                                                                if ((kotlin.jvm.internal.Intrinsics.areEqual("0", v3_96)) || (!android.text.TextUtils.isEmpty(v14_1))) {
                                                                                    String v8_14;
                                                                                    String v2_57 = this.B().e(this.h);
                                                                                    if (v2_57 == null) {
                                                                                        v8_14 = 0;
                                                                                    } else {
                                                                                        String v2_58 = v2_57.getTabText();
                                                                                        if ((v2_58 == null) || (kotlin.text.StringsKt.contains$default(v2_58, "好友", 0, 2, 0) != 1)) {
                                                                                        } else {
                                                                                            v8_14 = 1;
                                                                                        }
                                                                                    }
                                                                                    String v6_7 = v3_96;
                                                                                    this.F(v13_1, v17_0, v19, String.valueOf(v15_1), String.valueOf(v16_1), v6_7, String.valueOf(v14_1), v8_14);
                                                                                    if (v8_14 == null) {
                                                                                        if (com.yunke.helper.task.m4.J2(this.requireActivity(), v13_1, v14_1, v6_7, v16_1, v17_0, v15_1, v19, 0)) {
                                                                                            this.requireActivity().finish();
                                                                                            return;
                                                                                        }
                                                                                    } else {
                                                                                        if (com.yunke.helper.task.m4.H2(this.requireActivity(), v13_1, v14_1, v15_1, v6_7, v16_1, v17_0, v19, 0)) {
                                                                                            this.requireActivity().finish();
                                                                                            return;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    com.yunke.common.util.a.b(this.requireContext(), "请设置标签内容");
                                                                                    return;
                                                                                }
                                                                            } else {
                                                                                com.yunke.common.util.a.b(this.requireContext(), "请填写名片名称");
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
                                                            androidx.fragment.app.FragmentActivity v1_19 = v1_0.layoutComment.tvNoteHint;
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
                                                        androidx.fragment.app.FragmentActivity v1_17 = com.demon.corektx.ActivityResultApiKt.getActivityResult(this);
                                                        if (v1_17 != null) {
                                                            v1_17.c(v2_12, 0, new com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment$onClick$$inlined$forActivityResult$default$1(this));
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    String v2_8 = com.yunke.util.LogUtils.a;
                                                    v2_8.c("----click--label---");
                                                    boolean v3_41 = p22.getId();
                                                    String v8_0 = this.e;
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
                                    v9_1 = 1;
                                }
                                String v2_3;
                                String v2_1 = this.e;
                                if (v9_1 == null) {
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
                                if (v9_1 == null) {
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
                                if (v9_1 == null) {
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
                                    androidx.fragment.app.FragmentActivity v1_4 = v1_0.layoutComment.etCommentMessage;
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
                            boolean v3_107 = this.requireActivity();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_107, "requireActivity()");
                            String v5_17 = this.e;
                            if (v5_17 != null) {
                                v1_0 = v5_17;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            androidx.fragment.app.FragmentActivity v1_2 = v1_0.layoutTime.editTime;
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "binding.layoutTime.editTime");
                            com.yunke.helper.ui.function.FunctionUiHelper.a.t(v3_107, v1_2);
                            return;
                        }
                    } else {
                        boolean v3_102 = this.requireActivity();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_102, "requireActivity()");
                        String v5_16 = this.e;
                        if (v5_16 != null) {
                            v1_0 = v5_16;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        androidx.fragment.app.FragmentActivity v1_43 = v1_0.layoutStartIndex.editStartIndexCount;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_43, "binding.layoutStartIndex.editStartIndexCount");
                        com.yunke.helper.ui.function.FunctionUiHelper.a.t(v3_102, v1_43);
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

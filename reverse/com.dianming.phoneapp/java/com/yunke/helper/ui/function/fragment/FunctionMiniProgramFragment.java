package com.yunke.helper.ui.function.fragment;
public final class FunctionMiniProgramFragment extends com.yunke.view.YunkeBaseFragment implements android.view.View$OnClickListener, com.yunke.helper.ui.function.ActivityButtonClickReceiver {
    public static final int l = 8;
    private com.yunke.helper.ui.databinding.FragmentMiniProgramBinding e;
    private final kotlin.Lazy f;
    private final java.util.Map g;
    private String h;
    private final kotlin.Lazy i;
    private final kotlin.Lazy j;
    private final kotlin.Lazy k;

    static FunctionMiniProgramFragment()
    {
        return;
    }

    public FunctionMiniProgramFragment()
    {
        kotlin.Lazy v0_7 = new com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment$special$$inlined$viewModels$default$1(this);
        this.f = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.function.viewModel.TabViewModels), new com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment$special$$inlined$viewModels$default$2(v0_7), new com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment$special$$inlined$viewModels$default$3(v0_7, this));
        this.g = new java.util.LinkedHashMap();
        this.h = "";
        this.i = kotlin.LazyKt.lazy(new com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment$tabUIItems$2(this));
        this.j = kotlin.LazyKt.lazy(new com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment$labelLeftList$2(this));
        this.k = kotlin.LazyKt.lazy(new com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment$labelViewMap$2(this));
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
                v3_4 = "key_mini_send_group_cache_setting";
            } else {
                v3_4 = "key_mini_send_friend_cache_setting";
            }
            String v4_1 = com.yunke.helper.ui.function.FunctionUiHelper.a;
            com.yunke.common.net.entity.OperationCacheEntity v3_5 = v4_1.g(v3_4);
            if (v3_5 != null) {
                com.yunke.helper.ui.function.viewModel.TabViewModels v5_1 = this.B();
                String v6_2 = v4_1.h(String.valueOf(v2));
                String v7_0 = v3_5.getLabelType();
                String v9 = "0";
                if (v7_0 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_0, "operationCacheEntity.labelType?:\"0\"");
                } else {
                    v7_0 = "0";
                }
                String v16 = v4_1.h(v7_0);
                String v7_1 = v3_5.getLabelType();
                if (v7_1 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "operationCacheEntity.labelType?:\"0\"");
                    v9 = v7_1;
                } else {
                }
                java.util.HashMap v17 = kotlin.collections.MapsKt.hashMapOf(new kotlin.Pair[] {kotlin.TuplesKt.to(v4_1.h(v9), v3_5.getSplit())}));
                String v4_5 = v3_5.getMessage();
                if (v4_5 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_5, "operationCacheEntity.message?:\"\"");
                } else {
                    v4_5 = "";
                }
                String v12 = v4_5;
                String v4_8;
                String v4_6 = v3_5.getAddStartIndex();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_6, "operationCacheEntity.addStartIndex");
                String v4_7 = kotlin.text.StringsKt.toIntOrNull(v4_6);
                if (v4_7 == null) {
                    v4_8 = 0;
                } else {
                    v4_8 = v4_7.intValue();
                }
                String v14 = String.valueOf((v4_8 + 1));
                String v4_10 = v3_5.getIntervalTime();
                if (v4_10 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_10, "operationCacheEntity.intervalTime?:\"5\"");
                } else {
                    v4_10 = "5";
                }
                v5_1.l(v6_2, new com.yunke.helper.ui.function.GroupGeneralTabSetting(0, v12, 0, v14, v4_10, v16, v17, 0, 0, 0, v3_5.getmSendList(), 901, 0));
            }
            v2++;
        }
        return;
    }

    private final void E(String p28)
    {
        com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment v0 = this;
        com.yunke.helper.ui.function.viewModel.TabViewModels v2_1 = com.yunke.util.LogUtils.a;
        String v3_7 = this.B().h().getValue();
        StringBuilder v4_0 = new StringBuilder();
        v4_0.append("--viewModel.tab.value--");
        v4_0.append(v3_7);
        v4_0.append("----tab--");
        v4_0.append(p28);
        v2_1.c(v4_0.toString());
        String v3_4 = com.yunke.util.GsonUtils.a;
        StringBuilder v4_7 = v3_4.d(this.g);
        String v5_4 = new StringBuilder();
        v5_4.append("---labelMap--");
        v5_4.append(v4_7);
        v2_1.c(v5_4.toString());
        StringBuilder v4_11 = ((com.yunke.helper.ui.function.GroupGeneralTabSetting) this.B().j(this.h));
        String v5_6 = this.B();
        String v6_1 = this.h;
        androidx.constraintlayout.widget.ConstraintLayout v8_0 = this.e;
        java.util.List v10 = 0;
        if (v8_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v8_0 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v8_2 = v8_0.layoutLabel.clLabelCenter;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_2, "binding.layoutLabel.clLabelCenter");
        androidx.constraintlayout.widget.ConstraintLayout v11_1 = this.e;
        if (v11_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v11_1 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v11_3 = v11_1.layoutLabel.clLabelRight;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_3, "binding.layoutLabel.clLabelRight");
        String v19 = com.yunke.helper.ui.function.FunctionUiHelper.a.j(v8_2, v11_3);
        java.util.Map v20 = kotlin.collections.MapsKt.toMutableMap(this.g);
        android.text.Editable v7_2 = this.e;
        if (v7_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_2 = 0;
        }
        String v15 = v7_2.layoutComment.etBigMessage.getText().toString();
        android.text.Editable v7_6 = this.e;
        if (v7_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_6 = 0;
        }
        String v17 = v7_6.layoutStartIndex.editStartIndexCount.getText().toString();
        android.text.Editable v7_10 = this.e;
        if (v7_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_10 = 0;
        }
        String v18 = v7_10.layoutTime.editTime.getText().toString();
        if (v4_11 != null) {
            v10 = v4_11.v();
        }
        v5_6.l(v6_1, new com.yunke.helper.ui.function.GroupGeneralTabSetting(0, v15, 0, v17, v18, v19, v20, 0, 0, 0, v10, 901, 0));
        this.g.clear();
        String v3_0 = v3_4.d(v0.B().j(v0.h));
        StringBuilder v4_5 = new StringBuilder();
        v4_5.append("---保存后的----");
        v4_5.append(v3_0);
        v2_1.c(v4_5.toString());
        this.B().m(p28);
        return;
    }

    private final void H(String p19)
    {
        android.widget.TextView v2_2;
        com.yunke.repository.model.FunctionUiModelKt.updateUIState(this.A(), p19);
        android.widget.TextView v2_1 = ((com.yunke.repository.model.TabItem) this.B().i().getValue());
        com.yunke.helper.ui.databinding.FragmentMiniProgramBinding v3 = 0;
        if (v2_1 == null) {
            v2_2 = 0;
        } else {
            v2_2 = v2_1.getTabText();
        }
        String v5_19;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_2);
        String v6_0 = 0;
        android.widget.TextView v2_3 = kotlin.text.StringsKt.contains$default(v2_2, "群", 0, 2, 0);
        android.widget.TextView v4_14 = "群组";
        if (v2_3 == null) {
            v5_19 = "好友";
        } else {
            v5_19 = "群组";
        }
        String v7_8 = this.e;
        if (v7_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_8 = 0;
        }
        String v7_10 = v7_8.layoutStartIndex.tvStartIndexRight;
        android.widget.TextView v9_5 = new StringBuilder();
        v9_5.append("个");
        v9_5.append(v5_19);
        v9_5.append("开始发送");
        v7_10.setText(v9_5.toString());
        String v7_11 = this.e;
        if (v7_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_11 = 0;
        }
        String v7_13 = v7_11.layoutComment.tvBigEditTitle;
        android.widget.TextView v9_8 = new StringBuilder();
        v9_8.append("设置");
        v9_8.append(v5_19);
        v9_8.append("群发留言消息");
        v7_13.setText(v9_8.toString());
        String v5_23 = this.e;
        if (v5_23 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_23 = 0;
        }
        String v5_25 = v5_23.layoutLabel.tvLabelContent;
        if (v2_3 == null) {
            v4_14 = "好友标签";
        }
        android.widget.TextView v9_10;
        String v7_15 = new StringBuilder();
        v7_15.append("点击设置");
        v7_15.append(v4_14);
        v5_25.setHint(v7_15.toString());
        android.widget.TextView v4_29 = ((com.yunke.helper.ui.function.GroupGeneralTabSetting) this.B().j(p19));
        if (v4_29 == null) {
            v9_10 = 0;
        } else {
            v9_10 = v4_29.s();
        }
        String v5_0;
        String v7_17 = com.yunke.util.GsonUtils.a.d(v9_10);
        android.widget.TextView v9_12 = new StringBuilder();
        v9_12.append("---it?.labelMap---");
        v9_12.append(v7_17);
        com.yunke.util.LogUtils.a.c(v9_12.toString());
        if (v4_29 == null) {
            v5_0 = "left";
        } else {
            v5_0 = v4_29.u();
            if (v5_0 == null) {
            }
        }
        android.widget.TextView v9_0;
        String v7_0 = this.g;
        if (v4_29 == null) {
            v9_0 = kotlin.collections.MapsKt.emptyMap();
        } else {
            v9_0 = v4_29.s();
            if (v9_0 == null) {
            }
        }
        v7_0.putAll(v9_0);
        com.yunke.helper.ui.function.FunctionUiHelper v10_0 = com.yunke.helper.ui.function.FunctionUiHelper.a;
        String v7_1 = this.z();
        android.widget.TextView v9_1 = this.e;
        if (v9_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v9_1 = 0;
        }
        v10_0.n(v7_1, v5_0, v9_1.layoutLabel.tvLabelContent, this.g);
        String v5_1 = this.e;
        if (v5_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_1 = 0;
        }
        String v7_2;
        String v5_3 = v5_1.layoutComment.etBigMessage;
        if (v4_29 == null) {
            v7_2 = 0;
        } else {
            v7_2 = v4_29.n();
        }
        v5_3.setText(v7_2);
        String v5_4 = this.e;
        if (v5_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_4 = 0;
        }
        String v7_3;
        String v5_6 = v5_4.layoutStartIndex.editStartIndexCount;
        if (v4_29 == null) {
            v7_3 = "1";
        } else {
            v7_3 = v4_29.w();
            if (v7_3 == null) {
            }
        }
        v5_6.setText(v7_3);
        String v5_7 = this.e;
        if (v5_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_7 = 0;
        }
        String v7_4;
        String v5_9 = v5_7.layoutTime.editTime;
        if (v4_29 == null) {
            v7_4 = "5";
        } else {
            v7_4 = v4_29.x();
            if (v7_4 == null) {
            }
        }
        v5_9.setText(v7_4);
        String v5_10 = this.e;
        if (v5_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_10 = 0;
        }
        String v7_5;
        String v5_12 = v5_10.layoutBottom.tvResume;
        if (v4_29 == null) {
            v7_5 = 0;
        } else {
            v7_5 = v4_29.v();
        }
        if ((v7_5 == null) || (v7_5.isEmpty())) {
            v6_0 = 8;
        }
        v5_12.setVisibility(v6_0);
        String v5_13 = this.e;
        if (v5_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_13 = 0;
        }
        android.widget.TextView v4_0;
        String v5_15 = v5_13.layoutBottom.tvBtn;
        if (v4_29 == null) {
            v4_0 = 0;
        } else {
            v4_0 = v4_29.v();
        }
        if ((v4_0 != null) && (!v4_0.isEmpty())) {
            android.widget.TextView v4_3 = 2131233005;
        } else {
            v4_3 = 2131232962;
        }
        android.widget.TextView v4_6;
        v5_15.setBackgroundResource(v4_3);
        String v1_1 = this.B().e(p19);
        android.widget.TextView v4_5 = this.getActivity();
        if (!(v4_5 instanceof com.yunke.helper.ui.function.FunctionActivity)) {
            v4_6 = 0;
        } else {
            v4_6 = ((com.yunke.helper.ui.function.FunctionActivity) v4_5);
        }
        if (v4_6 != null) {
            String v6_1;
            String v5_18 = "";
            if (v1_1 == null) {
                v6_1 = "";
            } else {
                v6_1 = v1_1.getTopText();
                if (v6_1 == null) {
                }
            }
            if (v1_1 != null) {
                String v7_7 = v1_1.getTopTextHint();
                if (v7_7 != null) {
                    v5_18 = v7_7;
                }
            }
            v4_6.M(v6_1, v5_18);
        }
        android.widget.TextView v4_7 = this.e;
        if (v4_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_7 = 0;
        }
        android.widget.TextView v11_1 = v4_7.layoutLabel.tvLeftTop;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_1, "binding.layoutLabel.tvLeftTop");
        android.widget.TextView v4_10 = this.e;
        if (v4_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_10 = 0;
        }
        android.widget.TextView v12 = v4_10.layoutLabel.tvLeftBottom;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12, "binding.layoutLabel.tvLeftBottom");
        android.widget.TextView v4_13 = this.e;
        if (v4_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_13 = 0;
        }
        android.widget.TextView v13 = v4_13.layoutLabel.tvCenterTop;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13, "binding.layoutLabel.tvCenterTop");
        android.widget.TextView v4_17 = this.e;
        if (v4_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_17 = 0;
        }
        android.widget.TextView v14 = v4_17.layoutLabel.tvCenterBottom;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14, "binding.layoutLabel.tvCenterBottom");
        android.widget.TextView v4_20 = this.e;
        if (v4_20 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_20 = 0;
        }
        android.widget.TextView v15 = v4_20.layoutLabel.tvRightTop;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v15, "binding.layoutLabel.tvRightTop");
        android.widget.TextView v4_23 = this.e;
        if (v4_23 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_23 = 0;
        }
        android.widget.TextView v4_25 = v4_23.layoutLabel.tvRightBottom;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_25, "binding.layoutLabel.tvRightBottom");
        v10_0.w(v11_1, v12, v13, v14, v15, v4_25, (v2_3 ^ 1));
        android.widget.TextView v2_4 = this.e;
        if (v2_4 != null) {
            v3 = v2_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v3.layoutTab.tvTabCount.setText(this.x(v1_1));
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.FragmentMiniProgramBinding p(com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment p0)
    {
        return p0.e;
    }

    public static final synthetic String q(com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment p0)
    {
        return p0.h;
    }

    public static final synthetic java.util.List r(com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment p0)
    {
        return p0.y();
    }

    public static final synthetic java.util.Map s(com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment p0)
    {
        return p0.g;
    }

    public static final synthetic com.yunke.helper.ui.function.viewModel.TabViewModels t(com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment p0)
    {
        return p0.B();
    }

    public static final synthetic void u(com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment p0, com.yunke.repository.model.HomeFunctionItem p1)
    {
        p0.C(p1);
        return;
    }

    public static final synthetic void v(com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment p0, String p1)
    {
        p0.h = p1;
        return;
    }

    public static final synthetic void w(com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment p0, String p1)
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
        this.B().d().observe(this, new com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment$initLiveData$1(this)));
        this.B().h().observe(this, new com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment$initLiveData$2(this)));
        this.B().g().observe(this, new com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment$initLiveData$3(this)));
        return;
    }

    public final void F(String p2, String p3, String p4, String p5, String p6, boolean p7)
    {
        String v2_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "message");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "startIndex");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "time");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "labelSelected");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "label");
        com.yunke.common.net.entity.OperationCacheEntity v0_2 = new com.yunke.common.net.entity.OperationCacheEntity();
        v0_2.setMessage(p2);
        v0_2.setAddStartIndex(p3);
        v0_2.setIntervalTime(p4);
        v0_2.setLabelType(p5);
        v0_2.setSplit(p6);
        if (!p7) {
            v2_1 = "key_mini_send_group_cache_setting";
        } else {
            v2_1 = "key_mini_send_friend_cache_setting";
        }
        com.yunke.common.utils.b0.s(v2_1, new com.google.gson.Gson().toJson(v0_2));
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
        com.yunke.helper.ui.function.FunctionUiHelper v0_8 = this.e;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        v0_8.layoutTab.clLeft.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_11 = this.e;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        v0_11.layoutTab.clRight.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_14 = this.e;
        if (v0_14 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_14 = 0;
        }
        v0_14.layoutStartIndex.tvStartIndexSetting.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_17 = this.e;
        if (v0_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_17 = 0;
        }
        v0_17.layoutTime.tvTimeSetting.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_20 = this.e;
        if (v0_20 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_20 = 0;
        }
        v0_20.layoutBottom.clVideo.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_23 = this.e;
        if (v0_23 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_23 = 0;
        }
        v0_23.layoutLabel.clLabelLeft.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_26 = this.e;
        if (v0_26 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_26 = 0;
        }
        v0_26.layoutLabel.clLabelCenter.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_29 = this.e;
        if (v0_29 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_29 = 0;
        }
        v0_29.layoutLabel.clLabelRight.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_32 = this.e;
        if (v0_32 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_32 = 0;
        }
        v0_32.layoutLabel.tvLabelContent.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_35 = this.e;
        if (v0_35 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_35 = 0;
        }
        v0_35.layoutBottom.tvBtn.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_38 = this.e;
        if (v0_38 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_38 = 0;
        }
        v0_38.layoutBottom.tvResume.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_41 = this.e;
        if (v0_41 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_41 = 0;
        }
        v0_41.layoutBottom.tvBtn.setText("启动微信开始发送");
        com.yunke.helper.ui.function.FunctionUiHelper v0_1 = this.e;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.layoutComment.etBigMessage.setHint("填写消息内容、支持文本、表情、链接");
        com.yunke.helper.ui.databinding.FragmentMiniProgramBinding v3_1 = this.e;
        if (v3_1 != null) {
            v1_0 = v3_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        android.widget.EditText v1_2 = v1_0.layoutComment.etBigMessage;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "binding.layoutComment.etBigMessage");
        com.yunke.helper.ui.function.FunctionUiHelper.a.r(v1_2);
        return;
    }

    public android.view.View o()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_2 = com.yunke.helper.ui.databinding.FragmentMiniProgramBinding.inflate(android.view.LayoutInflater.from(this.requireContext()));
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

    public void onClick(android.view.View p14)
    {
        String v1_1;
        String v0_0 = 0;
        if (p14 == null) {
            v1_1 = 0;
        } else {
            v1_1 = Integer.valueOf(p14.getId());
        }
        com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment v2_2 = this.e;
        if (v2_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_2 = 0;
        }
        com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment v2_19 = v2_2.layoutTab.clLeft.getId();
        androidx.constraintlayout.widget.ConstraintLayout v4_0 = "left";
        if ((v1_1 == null) || (v1_1.intValue() != v2_19)) {
            com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment v2_40 = this.e;
            if (v2_40 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_40 = 0;
            }
            com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment v2_45 = v2_40.layoutTab.clCenter.getId();
            if ((v1_1 == null) || (v1_1.intValue() != v2_45)) {
                com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment v2_46 = this.e;
                if (v2_46 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_46 = 0;
                }
                com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment v2_49 = v2_46.layoutTab.clRight.getId();
                if ((v1_1 == null) || (v1_1.intValue() != v2_49)) {
                    com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment v2_52 = this.e;
                    if (v2_52 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_52 = 0;
                    }
                    com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment v2_55 = v2_52.layoutStartIndex.tvStartIndexSetting.getId();
                    if ((v1_1 == null) || (v1_1.intValue() != v2_55)) {
                        com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment v2_58 = this.e;
                        if (v2_58 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v2_58 = 0;
                        }
                        com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment v2_61 = v2_58.layoutTime.tvTimeSetting.getId();
                        if ((v1_1 == null) || (v1_1.intValue() != v2_61)) {
                            com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment v2_1 = this.e;
                            if (v2_1 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v2_1 = 0;
                            }
                            com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment v2_5 = v2_1.layoutBottom.clVideo.getId();
                            if ((v1_1 == null) || (v1_1.intValue() != v2_5)) {
                                com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment v2_7 = this.e;
                                if (v2_7 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v2_7 = 0;
                                }
                                com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment v2_10 = v2_7.layoutLabel.clLabelLeft.getId();
                                if ((v1_1 == null) || (v1_1.intValue() != v2_10)) {
                                    com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment v2_12 = this.e;
                                    if (v2_12 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v2_12 = 0;
                                    }
                                    com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment v2_15 = v2_12.layoutLabel.clLabelCenter.getId();
                                    if ((v1_1 == null) || (v1_1.intValue() != v2_15)) {
                                        com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment v2_16 = this.e;
                                        if (v2_16 == null) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            v2_16 = 0;
                                        }
                                        com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment v2_20 = v2_16.layoutLabel.clLabelRight.getId();
                                        if ((v1_1 == null) || (v1_1.intValue() != v2_20)) {
                                            androidx.fragment.app.FragmentActivity v14_7 = this.e;
                                            if (v14_7 == null) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v14_7 = 0;
                                            }
                                            androidx.fragment.app.FragmentActivity v14_10 = v14_7.layoutLabel.tvLabelContent.getId();
                                            com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment v2_39 = "0";
                                            int v5_2 = 0;
                                            if ((v1_1 == null) || (v1_1.intValue() != v14_10)) {
                                                androidx.fragment.app.FragmentActivity v14_13 = this.e;
                                                if (v14_13 == null) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    v14_13 = 0;
                                                }
                                                androidx.fragment.app.FragmentActivity v14_16 = v14_13.layoutBottom.tvBtn.getId();
                                                if ((v1_1 == null) || (v1_1.intValue() != v14_16)) {
                                                    androidx.fragment.app.FragmentActivity v14_42 = this.e;
                                                    if (v14_42 != null) {
                                                        v0_0 = v14_42;
                                                    } else {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    }
                                                    androidx.fragment.app.FragmentActivity v14_45 = v0_0.layoutBottom.tvResume.getId();
                                                    if ((v1_1 != null) && ((v1_1.intValue() == v14_45) && (com.yunke.helper.f0.a()))) {
                                                        if (com.yunke.common.utils.b0.n()) {
                                                            String v0_23 = this.requireActivity();
                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_23, "requireActivity()");
                                                            if (com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.i(v0_23)) {
                                                                androidx.fragment.app.FragmentActivity v14_51 = new com.lxj.xpopup.XPopup$Builder(this.requireContext());
                                                                androidx.constraintlayout.widget.ConstraintLayout v4_8 = this.requireContext();
                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_8, "requireContext()");
                                                                v14_51.r(new com.yunke.helper.dialog.AiDefaultDialog(v4_8, "继续执行上一次任务", "将从上一次中断处继续执行，任务的设置条件和发送内容均使用上一次", "取消", "确定").a0(new com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment$onClick$3(this))).P();
                                                            }
                                                        } else {
                                                            new com.yunke.helper.r0(this.requireActivity()).show();
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    if (com.yunke.helper.f0.a()) {
                                                        if (com.yunke.common.utils.b0.n()) {
                                                            String v1_21 = this.requireActivity();
                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_21, "requireActivity()");
                                                            if (com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.i(v1_21)) {
                                                                androidx.fragment.app.FragmentActivity v14_21 = this.e;
                                                                if (v14_21 == null) {
                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                    v14_21 = 0;
                                                                }
                                                                androidx.fragment.app.FragmentActivity v14_25 = v14_21.layoutComment.etBigMessage.getText().toString();
                                                                String v1_23 = (v14_25.length() - 1);
                                                                androidx.fragment.app.FragmentActivity v6_5 = 0;
                                                                android.content.Context v7_2 = 0;
                                                                while (v6_5 <= v1_23) {
                                                                    boolean v8_5;
                                                                    if (v7_2 != null) {
                                                                        v8_5 = v1_23;
                                                                    } else {
                                                                        v8_5 = v6_5;
                                                                    }
                                                                    boolean v8_8;
                                                                    if (kotlin.jvm.internal.Intrinsics.compare(v14_25.charAt(v8_5), 32) > 0) {
                                                                        v8_8 = 0;
                                                                    } else {
                                                                        v8_8 = 1;
                                                                    }
                                                                    if (v7_2 != null) {
                                                                        if (!v8_8) {
                                                                            break;
                                                                        }
                                                                        v1_23--;
                                                                    } else {
                                                                        if (v8_8) {
                                                                            v6_5++;
                                                                        } else {
                                                                            v7_2 = 1;
                                                                        }
                                                                        return;
                                                                    }
                                                                }
                                                                android.content.Context v7_3 = v14_25.subSequence(v6_5, (v1_23 + 1)).toString();
                                                                androidx.fragment.app.FragmentActivity v14_27 = this.e;
                                                                if (v14_27 == null) {
                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                    v14_27 = 0;
                                                                }
                                                                androidx.fragment.app.FragmentActivity v14_33;
                                                                androidx.fragment.app.FragmentActivity v14_32 = kotlin.text.StringsKt.toIntOrNull(v14_27.layoutStartIndex.editStartIndexCount.getText().toString());
                                                                if (v14_32 == null) {
                                                                    v14_33 = 0;
                                                                } else {
                                                                    v14_33 = v14_32.intValue();
                                                                }
                                                                androidx.fragment.app.FragmentActivity v14_34;
                                                                if (v14_33 <= null) {
                                                                    v14_34 = 0;
                                                                } else {
                                                                    v14_34 = (v14_33 - 1);
                                                                }
                                                                String v1_25 = this.e;
                                                                if (v1_25 == null) {
                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                    v1_25 = 0;
                                                                }
                                                                String v1_30 = kotlin.text.StringsKt.toIntOrNull(v1_25.layoutTime.editTime.getText().toString());
                                                                if (v1_30 != null) {
                                                                    v5_2 = v1_30.intValue();
                                                                }
                                                                String v1_31 = com.yunke.helper.ui.function.FunctionUiHelper.a;
                                                                androidx.constraintlayout.widget.ConstraintLayout v4_2 = this.e;
                                                                if (v4_2 == null) {
                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                    v4_2 = 0;
                                                                }
                                                                androidx.constraintlayout.widget.ConstraintLayout v4_4 = v4_2.layoutLabel.clLabelCenter;
                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "binding.layoutLabel.clLabelCenter");
                                                                boolean v8_9 = this.e;
                                                                if (!v8_9) {
                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                    v8_9 = 0;
                                                                }
                                                                boolean v8_11 = v8_9.layoutLabel.clLabelRight;
                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_11, "binding.layoutLabel.clLabelRight");
                                                                String v10_1 = v1_31.i(v4_4, v8_11);
                                                                androidx.constraintlayout.widget.ConstraintLayout v4_5 = this.e;
                                                                if (v4_5 == null) {
                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                    v4_5 = 0;
                                                                }
                                                                androidx.constraintlayout.widget.ConstraintLayout v4_7 = v4_5.layoutLabel.clLabelCenter;
                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_7, "binding.layoutLabel.clLabelCenter");
                                                                androidx.fragment.app.FragmentActivity v6_7 = this.e;
                                                                if (v6_7 != null) {
                                                                    v0_0 = v6_7;
                                                                } else {
                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                }
                                                                String v0_19;
                                                                String v0_16 = v0_0.layoutLabel.clLabelRight;
                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_16, "binding.layoutLabel.clLabelRight");
                                                                String v0_17 = v1_31.j(v4_7, v0_16);
                                                                String v3_0 = "";
                                                                if (!kotlin.jvm.internal.Intrinsics.areEqual("0", v10_1)) {
                                                                    v0_19 = ((String) this.g.get(v0_17));
                                                                } else {
                                                                    v0_19 = "";
                                                                }
                                                                if ((kotlin.jvm.internal.Intrinsics.areEqual("0", v10_1)) || (!android.text.TextUtils.isEmpty(v0_19))) {
                                                                    String v1_38 = this.B().e(this.h);
                                                                    if (v1_38 != null) {
                                                                        String v1_39 = v1_38.getTabText();
                                                                        if (v1_39 != null) {
                                                                            v3_0 = v1_39;
                                                                        }
                                                                    }
                                                                    int v12_0 = kotlin.jvm.internal.Intrinsics.areEqual(v3_0, "好友");
                                                                    this.F(v7_3, String.valueOf(v14_34), String.valueOf(v5_2), v10_1, String.valueOf(v0_19), v12_0);
                                                                    if (v12_0 == 0) {
                                                                        if (com.yunke.helper.task.m4.u4(this.requireActivity(), v7_3, v14_34, v0_19, v10_1, v5_2, 0)) {
                                                                            this.requireActivity().finish();
                                                                            return;
                                                                        }
                                                                    } else {
                                                                        if (com.yunke.helper.task.m4.D3(this.requireActivity(), v7_3, v14_34, v0_19, v10_1, v5_2, 0)) {
                                                                            this.requireActivity().finish();
                                                                            return;
                                                                        }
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
                                                androidx.fragment.app.FragmentActivity v14_12 = new android.content.Intent();
                                                String v1_5 = this.B().i().getValue();
                                                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_5);
                                                if (kotlin.text.StringsKt.contains$default(((com.yunke.repository.model.TabItem) v1_5).getTabText(), "群", 0, 2, 0)) {
                                                    v2_39 = "1";
                                                }
                                                v14_12.putExtra("type", v2_39);
                                                String v1_10 = this.e;
                                                if (v1_10 == null) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    v1_10 = 0;
                                                }
                                                String v1_13 = v1_10.layoutLabel.tvLabelContent.getText();
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_13, "binding.layoutLabel.tvLabelContent.text");
                                                if (v1_13.length() > 0) {
                                                    com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment v2_42 = this.e;
                                                    if (v2_42 != null) {
                                                        v0_0 = v2_42;
                                                    } else {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    }
                                                    v14_12.putStringArrayListExtra("data", new java.util.ArrayList(kotlin.text.StringsKt.split$default(v0_0.layoutLabel.tvLabelContent.getText().toString(), new String[] {","}), 0, 0, 6, 0)));
                                                }
                                                v14_12.putExtra("key", "key_wechat_friend_label");
                                                v14_12.putExtra("function", 1);
                                                v14_12.setClass(this.requireActivity(), com.yunke.helper.ui.materialHome.newTask.NewTaskWechatLabelActivity);
                                                String v0_14 = com.demon.corektx.ActivityResultApiKt.getActivityResult(this);
                                                if (v0_14 != null) {
                                                    v0_14.c(v14_12, 0, new com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment$onClick$$inlined$forActivityResult$default$1(this));
                                                    return;
                                                }
                                            }
                                        } else {
                                            String v1_0 = com.yunke.util.LogUtils.a;
                                            v1_0.c("----click--label---");
                                            androidx.fragment.app.FragmentActivity v14_1 = p14.getId();
                                            com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment v2_22 = this.e;
                                            if (v2_22 == null) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v2_22 = 0;
                                            }
                                            if (v14_1 != v2_22.layoutLabel.clLabelLeft.getId()) {
                                                com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment v2_26 = this.e;
                                                if (v2_26 == null) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    v2_26 = 0;
                                                }
                                                if (v14_1 != v2_26.layoutLabel.clLabelCenter.getId()) {
                                                    com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment v2_30 = this.e;
                                                    if (v2_30 == null) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                        v2_30 = 0;
                                                    }
                                                    if (v14_1 != v2_30.layoutLabel.clLabelRight.getId()) {
                                                        return;
                                                    } else {
                                                        v4_0 = "right";
                                                    }
                                                } else {
                                                    v4_0 = "center";
                                                }
                                            }
                                            androidx.fragment.app.FragmentActivity v14_3 = com.yunke.util.GsonUtils.a.d(this.g);
                                            com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment v2_36 = new StringBuilder();
                                            v2_36.append("---labelMap==");
                                            v2_36.append(v14_3);
                                            v2_36.append("---selectedType--");
                                            v2_36.append(v4_0);
                                            v1_0.c(v2_36.toString());
                                            String v1_2 = this.z();
                                            com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment v2_37 = this.e;
                                            if (v2_37 != null) {
                                                v0_0 = v2_37;
                                            } else {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            }
                                            com.yunke.helper.ui.function.FunctionUiHelper.a.n(v1_2, v4_0, v0_0.layoutLabel.tvLabelContent, this.g);
                                            return;
                                        }
                                    }
                                }
                                return;
                            } else {
                                this.G();
                                return;
                            }
                        } else {
                            String v1_42 = this.requireActivity();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_42, "requireActivity()");
                            com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment v2_62 = this.e;
                            if (v2_62 != null) {
                                v0_0 = v2_62;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            String v0_2 = v0_0.layoutTime.editTime;
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "binding.layoutTime.editTime");
                            com.yunke.helper.ui.function.FunctionUiHelper.a.t(v1_42, v0_2);
                            return;
                        }
                    } else {
                        String v1_41 = this.requireActivity();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_41, "requireActivity()");
                        com.yunke.helper.ui.function.fragment.FunctionMiniProgramFragment v2_56 = this.e;
                        if (v2_56 != null) {
                            v0_0 = v2_56;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        String v0_31 = v0_0.layoutStartIndex.editStartIndexCount;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_31, "binding.layoutStartIndex.editStartIndexCount");
                        com.yunke.helper.ui.function.FunctionUiHelper.a.t(v1_41, v0_31);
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

    public final String x(com.yunke.repository.model.TabItem p3)
    {
        String v3_2 = this.B().b(p3);
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("今日可用无限制 | 累计转发 ");
        v0_2.append(v3_2);
        v0_2.append(" 次");
        return v0_2.toString();
    }
}

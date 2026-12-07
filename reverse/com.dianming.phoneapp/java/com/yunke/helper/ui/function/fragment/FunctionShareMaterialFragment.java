package com.yunke.helper.ui.function.fragment;
public final class FunctionShareMaterialFragment extends com.yunke.view.YunkeBaseFragment implements android.view.View$OnClickListener, com.yunke.helper.ui.function.ActivityButtonClickReceiver {
    public static final int j = 8;
    private com.yunke.helper.ui.databinding.FragmentShareMaterialBinding e;
    private final kotlin.Lazy f;
    private final java.util.Map g;
    private String h;
    private final kotlin.Lazy i;

    static FunctionShareMaterialFragment()
    {
        return;
    }

    public FunctionShareMaterialFragment()
    {
        kotlin.Lazy v0_7 = new com.yunke.helper.ui.function.fragment.FunctionShareMaterialFragment$special$$inlined$viewModels$default$1(this);
        this.f = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.function.viewModel.TabViewModels), new com.yunke.helper.ui.function.fragment.FunctionShareMaterialFragment$special$$inlined$viewModels$default$2(v0_7), new com.yunke.helper.ui.function.fragment.FunctionShareMaterialFragment$special$$inlined$viewModels$default$3(v0_7, this));
        this.g = new java.util.LinkedHashMap();
        this.h = "";
        this.i = kotlin.LazyKt.lazy(new com.yunke.helper.ui.function.fragment.FunctionShareMaterialFragment$tabUIItems$2(this));
        return;
    }

    private final void A(String p8)
    {
        com.yunke.repository.model.FunctionUiModelKt.updateUIState(this.v(), p8);
        android.widget.TextView v0_4 = this.e;
        com.yunke.helper.ui.databinding.FragmentShareMaterialBinding v2 = 0;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        android.widget.TextView v0_11 = v0_4.clComment;
        String v3_0 = this.e;
        if (v3_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_0 = 0;
        }
        String v3_4;
        String v4_0 = 8;
        if (!v3_0.layoutFirst.swFirst.m()) {
            v3_4 = 8;
        } else {
            v3_4 = 0;
        }
        v0_11.setVisibility(v3_4);
        android.widget.TextView v0_3 = ((com.yunke.helper.ui.function.GroupGeneralTabSetting) this.w().j(p8));
        String v3_5 = this.e;
        if (v3_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_5 = 0;
        }
        int v6_0;
        String v3_7 = v3_5.layoutFirst.swFirst;
        if (v0_3 == null) {
            v6_0 = 1;
        } else {
            v6_0 = v0_3.p();
        }
        v3_7.setChecked(v6_0);
        String v3_8 = this.e;
        if (v3_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_8 = 0;
        }
        int v6_1;
        String v3_10 = v3_8.layoutComment.etBigMessage;
        if (v0_3 == null) {
            v6_1 = 0;
        } else {
            v6_1 = v0_3.n();
        }
        v3_10.setText(v6_1);
        String v3_11 = this.e;
        if (v3_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_11 = 0;
        }
        if ((v0_3 == null) || (v0_3.p())) {
            v4_0 = 0;
        }
        android.widget.TextView v0_8;
        v3_11.clComment.setVisibility(v4_0);
        String v8_1 = this.w().e(p8);
        android.widget.TextView v0_7 = this.getActivity();
        if (!(v0_7 instanceof com.yunke.helper.ui.function.FunctionActivity)) {
            v0_8 = 0;
        } else {
            v0_8 = ((com.yunke.helper.ui.function.FunctionActivity) v0_7);
        }
        if (v0_8 != null) {
            String v4_1;
            String v3_14 = "";
            if (v8_1 == null) {
                v4_1 = "";
            } else {
                v4_1 = v8_1.getTopText();
                if (v4_1 == null) {
                }
            }
            if (v8_1 != null) {
                String v5_1 = v8_1.getTopTextHint();
                if (v5_1 != null) {
                    v3_14 = v5_1;
                }
            }
            v0_8.M(v4_1, v3_14);
        }
        android.widget.TextView v0_9 = this.e;
        if (v0_9 != null) {
            v2 = v0_9;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2.layoutTab.tvTabCount.setText(this.u(v8_1));
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.FragmentShareMaterialBinding p(com.yunke.helper.ui.function.fragment.FunctionShareMaterialFragment p0)
    {
        return p0.e;
    }

    public static final synthetic String q(com.yunke.helper.ui.function.fragment.FunctionShareMaterialFragment p0)
    {
        return p0.h;
    }

    public static final synthetic com.yunke.helper.ui.function.viewModel.TabViewModels r(com.yunke.helper.ui.function.fragment.FunctionShareMaterialFragment p0)
    {
        return p0.w();
    }

    public static final synthetic void s(com.yunke.helper.ui.function.fragment.FunctionShareMaterialFragment p0, String p1)
    {
        p0.h = p1;
        return;
    }

    public static final synthetic void t(com.yunke.helper.ui.function.fragment.FunctionShareMaterialFragment p0, String p1)
    {
        p0.A(p1);
        return;
    }

    private final java.util.List v()
    {
        return ((java.util.List) this.i.getValue());
    }

    private final com.yunke.helper.ui.function.viewModel.TabViewModels w()
    {
        return ((com.yunke.helper.ui.function.viewModel.TabViewModels) this.f.getValue());
    }

    private final void y(String p24)
    {
        com.yunke.helper.ui.function.fragment.FunctionShareMaterialFragment v0 = this;
        com.yunke.helper.ui.function.viewModel.TabViewModels v2_0 = com.yunke.util.LogUtils.a;
        String v3_6 = this.w().h().getValue();
        StringBuilder v4_0 = new StringBuilder();
        v4_0.append("--viewModel.tab.value--");
        v4_0.append(v3_6);
        v4_0.append("----tab--");
        v4_0.append(p24);
        v2_0.c(v4_0.toString());
        String v3_2 = com.yunke.util.GsonUtils.a;
        StringBuilder v4_2 = v3_2.d(this.g);
        String v5_2 = new StringBuilder();
        v5_2.append("---labelMap--");
        v5_2.append(v4_2);
        v2_0.c(v5_2.toString());
        StringBuilder v4_4 = this.w();
        String v5_3 = this.h;
        android.text.Editable v6_1 = this.e;
        com.yunke.helper.ui.databinding.FragmentShareMaterialBinding v7 = 0;
        if (v6_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_1 = 0;
        }
        boolean v12 = v6_1.layoutFirst.swFirst.m();
        android.text.Editable v6_4 = this.e;
        if (v6_4 != null) {
            v7 = v6_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v4_4.l(v5_3, new com.yunke.helper.ui.function.GroupGeneralTabSetting(0, v7.layoutComment.etBigMessage.getText().toString(), v12, 0, 0, 0, 0, 0, 0, 0, 0, 2041, 0));
        this.g.clear();
        String v3_5 = v3_2.d(v0.w().j(v0.h));
        StringBuilder v4_9 = new StringBuilder();
        v4_9.append("---保存后的----");
        v4_9.append(v3_5);
        v2_0.c(v4_9.toString());
        this.w().m(p24);
        return;
    }

    public void k()
    {
        com.yunke.util.LogUtils.a.c("----onActivityVideoButtonClick---startVideoActivity");
        this.z();
        return;
    }

    public void n()
    {
        this.w().k(this.getArguments());
        this.x();
        com.yunke.helper.ui.function.FunctionUiHelper v0_1 = this.e;
        android.widget.EditText v1_1 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.layoutTab.clCenter.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_4 = this.e;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.layoutTab.clLeft.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_7 = this.e;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.layoutTab.clRight.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_10 = this.e;
        if (v0_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        v0_10.layoutBottom.clVideo.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_13 = this.e;
        if (v0_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_13 = 0;
        }
        v0_13.layoutBottom.tvBtn.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_16 = this.e;
        if (v0_16 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_16 = 0;
        }
        v0_16.layoutBottom.tvBtn.setText("启动微信开始发送");
        com.yunke.helper.ui.function.FunctionUiHelper v0_19 = this.e;
        if (v0_19 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_19 = 0;
        }
        v0_19.layoutComment.etBigMessage.setHint("转发的内容下方添加评论内容");
        com.yunke.helper.ui.function.FunctionUiHelper v0_22 = this.e;
        if (v0_22 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_22 = 0;
        }
        v0_22.layoutComment.tvBigEditTitle.setText("设置文字内容");
        com.yunke.helper.ui.function.FunctionUiHelper v0_25 = this.e;
        if (v0_25 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_25 = 0;
        }
        v0_25.layoutFirst.tvFirstTitle.setText("智能发送");
        com.yunke.helper.ui.function.FunctionUiHelper v0_28 = this.e;
        if (v0_28 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_28 = 0;
        }
        v0_28.layoutFirst.tvFirstHint.setText("关闭智能发送只支持转发");
        com.yunke.helper.ui.function.FunctionUiHelper v0_31 = this.e;
        if (v0_31 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_31 = 0;
        }
        v0_31.layoutFirst.swFirst.u(new com.yunke.helper.ui.function.fragment.FunctionShareMaterialFragment$initData$1(this));
        com.yunke.helper.ui.databinding.FragmentShareMaterialBinding v3_7 = this.e;
        if (v3_7 != null) {
            v1_1 = v3_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        android.widget.EditText v1_3 = v1_1.layoutComment.etBigMessage;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "binding.layoutComment.etBigMessage");
        com.yunke.helper.ui.function.FunctionUiHelper.a.r(v1_3);
        return;
    }

    public android.view.View o()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_2 = com.yunke.helper.ui.databinding.FragmentShareMaterialBinding.inflate(android.view.LayoutInflater.from(this.requireContext()));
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

    public void onClick(android.view.View p8)
    {
        android.text.Editable v8_12;
        android.text.Editable v0_0 = 0;
        if (p8 == null) {
            v8_12 = 0;
        } else {
            v8_12 = Integer.valueOf(p8.getId());
        }
        int v1_3 = this.e;
        if (v1_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_3 = 0;
        }
        int v1_13 = v1_3.layoutTab.clLeft.getId();
        if ((v8_12 == null) || (v8_12.intValue() != v1_13)) {
            int v1_14 = this.e;
            if (v1_14 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_14 = 0;
            }
            int v1_17 = v1_14.layoutTab.clCenter.getId();
            if ((v8_12 == null) || (v8_12.intValue() != v1_17)) {
                int v1_18 = this.e;
                if (v1_18 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_18 = 0;
                }
                int v1_21 = v1_18.layoutTab.clRight.getId();
                if ((v8_12 == null) || (v8_12.intValue() != v1_21)) {
                    int v1_22 = this.e;
                    if (v1_22 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_22 = 0;
                    }
                    int v1_25 = v1_22.layoutBottom.clVideo.getId();
                    if ((v8_12 == null) || (v8_12.intValue() != v1_25)) {
                        int v1_26 = this.e;
                        if (v1_26 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_26 = 0;
                        }
                        int v1_29 = v1_26.layoutBottom.tvBtn.getId();
                        if ((v8_12 != null) && ((v8_12.intValue() == v1_29) && (com.yunke.helper.f0.a()))) {
                            if (com.yunke.common.utils.b0.n()) {
                                int v1_30 = this.requireActivity();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_30, "requireActivity()");
                                if (com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.i(v1_30)) {
                                    android.text.Editable v8_22 = this.e;
                                    if (v8_22 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v8_22 = 0;
                                    }
                                    android.text.Editable v8_1 = v8_22.layoutFirst.swFirst.m();
                                    int v1_1 = this.w().e(this.h);
                                    String v3_1 = "";
                                    if (v1_1 != 0) {
                                        int v1_2 = v1_1.getTabText();
                                        if ((v1_2 != 0) && (kotlin.text.StringsKt.contains$default(v1_2, "图片", 0, 2, 0) == 1)) {
                                            if (!com.yunke.helper.task.m4.O4(this.requireActivity())) {
                                                return;
                                            } else {
                                                int v1_12 = (v8_1 ^ 1);
                                                if (v8_1 != null) {
                                                    android.text.Editable v8_6 = this.e;
                                                    if (v8_6 != null) {
                                                        v0_0 = v8_6;
                                                    } else {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    }
                                                    v3_1 = v0_0.layoutComment.etBigMessage.getText().toString();
                                                }
                                                com.yunke.helper.task.data.y0.B0(v1_12, v3_1);
                                                return;
                                            }
                                        }
                                    }
                                    if (com.yunke.helper.task.m4.P4(this.requireActivity())) {
                                        int v1_8 = (v8_1 ^ 1);
                                        if (v8_1 != null) {
                                            android.text.Editable v8_2 = this.e;
                                            if (v8_2 != null) {
                                                v0_0 = v8_2;
                                            } else {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            }
                                            v3_1 = v0_0.layoutComment.etBigMessage.getText().toString();
                                        }
                                        com.yunke.helper.task.data.y0.B0(v1_8, v3_1);
                                    }
                                }
                            } else {
                                new com.yunke.helper.r0(this.requireActivity()).show();
                                return;
                            }
                        }
                        return;
                    } else {
                        this.z();
                        return;
                    }
                } else {
                    this.y("right");
                    return;
                }
            } else {
                this.y("center");
                return;
            }
        } else {
            this.y("left");
            return;
        }
    }

    public final String u(com.yunke.repository.model.TabItem p3)
    {
        String v3_2 = this.w().b(p3);
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("今日可用无限制 | 累计转发 ");
        v0_2.append(v3_2);
        v0_2.append(" 次");
        return v0_2.toString();
    }

    public final void x()
    {
        this.w().d().observe(this, new com.yunke.helper.ui.function.fragment.FunctionShareMaterialFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionShareMaterialFragment$initLiveData$1(this)));
        this.w().h().observe(this, new com.yunke.helper.ui.function.fragment.FunctionShareMaterialFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionShareMaterialFragment$initLiveData$2(this)));
        this.w().g().observe(this, new com.yunke.helper.ui.function.fragment.FunctionShareMaterialFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionShareMaterialFragment$initLiveData$3(this)));
        return;
    }

    public final void z()
    {
        String v3_0;
        String v0_4 = this.w().e(this.h);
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
}

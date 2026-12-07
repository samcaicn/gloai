package com.yunke.helper.ui.function.fragment;
public final class FunctionEmptyViewFragment extends com.yunke.view.YunkeBaseFragment implements android.view.View$OnClickListener, com.yunke.helper.ui.function.ActivityButtonClickReceiver {
    public static final int g = 8;
    private com.yunke.helper.ui.databinding.FragmentEmpryViewBinding e;
    private final kotlin.Lazy f;

    static FunctionEmptyViewFragment()
    {
        return;
    }

    public FunctionEmptyViewFragment()
    {
        kotlin.Lazy v0_2 = new com.yunke.helper.ui.function.fragment.FunctionEmptyViewFragment$special$$inlined$viewModels$default$1(this);
        this.f = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel), new com.yunke.helper.ui.function.fragment.FunctionEmptyViewFragment$special$$inlined$viewModels$default$2(v0_2), new com.yunke.helper.ui.function.fragment.FunctionEmptyViewFragment$special$$inlined$viewModels$default$3(v0_2, this));
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.FragmentEmpryViewBinding q(com.yunke.helper.ui.function.fragment.FunctionEmptyViewFragment p0)
    {
        return p0.e;
    }

    public static final synthetic com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel r(com.yunke.helper.ui.function.fragment.FunctionEmptyViewFragment p0)
    {
        return p0.t();
    }

    private final com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel t()
    {
        return ((com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel) this.f.getValue());
    }

    public void k()
    {
        com.yunke.util.LogUtils.a.c("----onActivityVideoButtonClick---startVideoActivity");
        this.v();
        return;
    }

    public void n()
    {
        this.t().s(this.getArguments());
        this.u();
        androidx.compose.ui.platform.ComposeView v0_1 = this.e;
        androidx.compose.runtime.internal.ComposableLambda v1_0 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.layoutBottom.clVideo.setOnClickListener(this);
        androidx.compose.ui.platform.ComposeView v0_4 = this.e;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.layoutBottom.tvBtn.setOnClickListener(this);
        androidx.compose.ui.platform.ComposeView v0_7 = this.e;
        if (v0_7 != null) {
            v1_0 = v0_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.composeInputView.setContent(androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-1539306677, 1, new com.yunke.helper.ui.function.fragment.FunctionEmptyViewFragment$initData$1(this)));
        return;
    }

    public android.view.View o()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_2 = com.yunke.helper.ui.databinding.FragmentEmpryViewBinding.inflate(android.view.LayoutInflater.from(this.requireActivity()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.from(requireActivity()))");
        this.e = v0_2;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_3 = v0_2.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "binding.root");
        return v0_3;
    }

    public void onClick(android.view.View p5)
    {
        androidx.fragment.app.FragmentActivity v5_3;
        int v0_0 = 0;
        if (p5 == null) {
            v5_3 = 0;
        } else {
            v5_3 = Integer.valueOf(p5.getId());
        }
        int v1_0 = this.e;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        int v1_3 = v1_0.layoutBottom.clVideo.getId();
        if ((v5_3 == null) || (v5_3.intValue() != v1_3)) {
            int v1_4 = this.e;
            if (v1_4 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_4 = 0;
            }
            int v1_7 = v1_4.layoutBottom.tvBtn.getId();
            if ((v5_3 != null) && ((v5_3.intValue() == v1_7) && (com.yunke.helper.f0.a()))) {
                if (com.yunke.common.utils.b0.n()) {
                    int v1_8 = this.requireActivity();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_8, "requireActivity()");
                    if (com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.i(v1_8)) {
                        androidx.fragment.app.FragmentActivity v5_13;
                        androidx.fragment.app.FragmentActivity v5_12 = kotlin.text.StringsKt.toIntOrNull(this.t().g());
                        if (v5_12 == null) {
                            v5_13 = 0;
                        } else {
                            v5_13 = v5_12.intValue();
                        }
                        if (v5_13 > null) {
                            androidx.fragment.app.FragmentActivity v5_17 = ((com.yunke.repository.model.TabItem) this.t().q().getValue());
                            if (v5_17 != null) {
                                v0_0 = Integer.valueOf(v5_17.getId());
                            }
                            if ((v0_0 == 0) || (v0_0.intValue() != 21)) {
                                if ((v0_0 != 0) && ((v0_0.intValue() == 68) && (com.yunke.helper.task.m4.L2(this.requireActivity())))) {
                                    this.requireActivity().finish();
                                }
                            } else {
                                if (com.yunke.helper.task.m4.R2(this.requireActivity())) {
                                    this.requireActivity().finish();
                                    return;
                                }
                            }
                        } else {
                            com.yunke.common.util.a.b(this.requireContext(), "请设置执行数量");
                            return;
                        }
                    }
                } else {
                    new com.yunke.helper.r0(this.requireActivity()).show();
                    return;
                }
            }
            return;
        } else {
            this.v();
            return;
        }
    }

    public final void p(androidx.compose.runtime.Composer p4, int p5)
    {
        androidx.compose.runtime.ScopeUpdateScope v4_1 = p4.startRestartGroup(1270330822);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1270330822, p5, -1, "com.yunke.helper.ui.function.fragment.FunctionEmptyViewFragment.ComposeInputSection (FunctionEmptyViewFragment.kt:122)");
        }
        com.yunke.helper.compose.components.FunctionOperationPromptKt.FunctionOperationPrompt(this.t().f(), v4_1, 0);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v4_2 = v4_1.endRestartGroup();
        if (v4_2 != null) {
            v4_2.updateScope(new com.yunke.helper.ui.function.fragment.FunctionEmptyViewFragment$ComposeInputSection$1(this, p5));
            return;
        } else {
            return;
        }
    }

    public final String s(int p2)
    {
        if (p2 == 21) {
            return "启动微信开始清理";
        } else {
            if (p2 == 68) {
                return "启动微信开始转发";
            } else {
                return "";
            }
        }
    }

    public final void u()
    {
        this.t().H(1);
        this.t().p().observe(this, new com.yunke.helper.ui.function.fragment.FunctionEmptyViewFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionEmptyViewFragment$initLiveData$1(this)));
        this.t().q().observe(this, new com.yunke.helper.ui.function.fragment.FunctionEmptyViewFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionEmptyViewFragment$initLiveData$2(this)));
        return;
    }

    public final void v()
    {
        String v3_1;
        String v0_6 = ((com.yunke.repository.model.TabItem) this.t().q().getValue());
        androidx.fragment.app.FragmentActivity v2 = this.requireActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "requireActivity()");
        if (v0_6 == null) {
            v3_1 = "";
        } else {
            v3_1 = v0_6.getTabText();
            if (v3_1 == null) {
            }
        }
        String v0_1;
        if (v0_6 == null) {
            v0_1 = 0;
        } else {
            v0_1 = Integer.valueOf(v0_6.getId());
        }
        com.yunke.helper.ui.web.OperationVideoWebActivity.g.a(v2, v3_1, String.valueOf(v0_1));
        return;
    }
}

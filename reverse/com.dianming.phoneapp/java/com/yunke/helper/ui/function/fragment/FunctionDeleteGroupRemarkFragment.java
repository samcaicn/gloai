package com.yunke.helper.ui.function.fragment;
public final class FunctionDeleteGroupRemarkFragment extends com.yunke.view.YunkeBaseFragment implements android.view.View$OnClickListener, com.yunke.helper.ui.function.ActivityButtonClickReceiver {
    public static final int g = 8;
    private com.yunke.helper.ui.databinding.FragmentSettingGroupRemarkBinding e;
    private final kotlin.Lazy f;

    static FunctionDeleteGroupRemarkFragment()
    {
        return;
    }

    public FunctionDeleteGroupRemarkFragment()
    {
        kotlin.Lazy v0_2 = new com.yunke.helper.ui.function.fragment.FunctionDeleteGroupRemarkFragment$special$$inlined$viewModels$default$1(this);
        this.f = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel), new com.yunke.helper.ui.function.fragment.FunctionDeleteGroupRemarkFragment$special$$inlined$viewModels$default$2(v0_2), new com.yunke.helper.ui.function.fragment.FunctionDeleteGroupRemarkFragment$special$$inlined$viewModels$default$3(v0_2, this));
        return;
    }

    public static final synthetic com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel q(com.yunke.helper.ui.function.fragment.FunctionDeleteGroupRemarkFragment p0)
    {
        return p0.r();
    }

    private final com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel r()
    {
        return ((com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel) this.f.getValue());
    }

    public void k()
    {
        com.yunke.util.LogUtils.a.c("----onActivityVideoButtonClick---startVideoActivity");
        this.t();
        return;
    }

    public void n()
    {
        this.r().s(this.getArguments());
        this.s();
        android.widget.TextView v0_1 = this.e;
        String v1_1 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.composeInputView.setContent(androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-1160566773, 1, new com.yunke.helper.ui.function.fragment.FunctionDeleteGroupRemarkFragment$initData$1(this)));
        android.widget.TextView v0_3 = this.e;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.layoutBottom.clVideo.setOnClickListener(this);
        android.widget.TextView v0_6 = this.e;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.layoutBottom.tvBtn.setOnClickListener(this);
        android.widget.TextView v0_9 = this.e;
        if (v0_9 != null) {
            v1_1 = v0_9;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_1.layoutBottom.tvBtn.setText("启动微信开始删除");
        return;
    }

    public android.view.View o()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_2 = com.yunke.helper.ui.databinding.FragmentSettingGroupRemarkBinding.inflate(android.view.LayoutInflater.from(this.requireActivity()));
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

    public void onClick(android.view.View p13)
    {
        androidx.fragment.app.FragmentActivity v13_10;
        String v0_0 = 0;
        if (p13 == null) {
            v13_10 = 0;
        } else {
            v13_10 = Integer.valueOf(p13.getId());
        }
        androidx.fragment.app.FragmentActivity v1_1 = this.e;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        androidx.fragment.app.FragmentActivity v1_4 = v1_1.layoutBottom.clVideo.getId();
        if ((v13_10 == null) || (v13_10.intValue() != v1_4)) {
            androidx.fragment.app.FragmentActivity v1_5 = this.e;
            if (v1_5 != null) {
                v0_0 = v1_5;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            String v0_9 = v0_0.layoutBottom.tvBtn.getId();
            if ((v13_10 != null) && ((v13_10.intValue() == v0_9) && (com.yunke.helper.f0.a()))) {
                if (com.yunke.common.utils.b0.n()) {
                    String v0_10 = this.requireActivity();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "requireActivity()");
                    if (com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.i(v0_10)) {
                        int v5;
                        androidx.fragment.app.FragmentActivity v13_19 = kotlin.text.StringsKt.toIntOrNull(this.r().g());
                        String v0_11 = 0;
                        if (v13_19 == null) {
                            v5 = 0;
                        } else {
                            v5 = v13_19.intValue();
                        }
                        if (v5 > 0) {
                            androidx.fragment.app.FragmentActivity v13_24 = ((String) this.r().k().get(Integer.valueOf(this.r().n())));
                            if (v13_24 == null) {
                                v13_24 = "";
                            }
                            int v6_1 = v13_24;
                            if ((this.r().n() <= 0) || (v6_1.length() != 0)) {
                                androidx.fragment.app.FragmentActivity v13_31;
                                androidx.fragment.app.FragmentActivity v13_30 = kotlin.text.StringsKt.toIntOrNull(this.r().h());
                                if (v13_30 == null) {
                                    v13_31 = 0;
                                } else {
                                    v13_31 = v13_30.intValue();
                                }
                                if (v13_31 > null) {
                                    v0_11 = (v13_31 - 1);
                                }
                                androidx.fragment.app.FragmentActivity v13_3;
                                int v4 = v0_11;
                                androidx.fragment.app.FragmentActivity v13_2 = kotlin.text.StringsKt.toIntOrNull(this.r().i());
                                if (v13_2 == null) {
                                    v13_3 = 5;
                                } else {
                                    v13_3 = v13_2.intValue();
                                }
                                if (com.yunke.helper.task.m4.i3(this.requireActivity(), String.valueOf(this.r().n()), kotlin.text.StringsKt.split$default(v6_1, new String[] {","}), 0, 0, 6, 0), v4, v5, 1, v13_3, 0)) {
                                    this.requireActivity().finish();
                                }
                            } else {
                                com.yunke.common.util.a.b(this.requireContext(), "请设置标签内容");
                                return;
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
            this.t();
            return;
        }
    }

    public final void p(androidx.compose.runtime.Composer p12, int p13)
    {
        androidx.compose.runtime.Composer v7 = p12.startRestartGroup(592739462);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(592739462, p13, -1, "com.yunke.helper.ui.function.fragment.FunctionDeleteGroupRemarkFragment.ComposeInputSection (FunctionDeleteGroupRemarkFragment.kt:66)");
        }
        v7.startReplaceableGroup(-483455358);
        androidx.compose.runtime.ScopeUpdateScope v12_1 = androidx.compose.ui.Modifier.Companion;
        com.yunke.helper.ui.function.fragment.FunctionDeleteGroupRemarkFragment$ComposeInputSection$2 v0_6 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), v7, 0);
        v7.startReplaceableGroup(-1323940314);
        String v1_14 = ((androidx.compose.ui.unit.Density) v7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        String v3_9 = ((androidx.compose.ui.unit.LayoutDirection) v7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        String v4_10 = ((androidx.compose.ui.platform.ViewConfiguration) v7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        com.yunke.helper.ui.function.fragment.FunctionDeleteGroupRemarkFragment$ComposeInputSection$1$5 v5_7 = androidx.compose.ui.node.ComposeUiNode.Companion;
        int v6_1 = v5_7.getConstructor();
        int v8_3 = androidx.compose.ui.layout.LayoutKt.materializerOf(v12_1);
        if (v7.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v7.startReusableNode();
        if (!v7.getInserting()) {
            v7.useNode();
        } else {
            v7.createNode(v6_1);
        }
        v7.disableReusing();
        int v6_2 = androidx.compose.runtime.Updater.constructor-impl(v7);
        androidx.compose.runtime.Updater.set-impl(v6_2, v0_6, v5_7.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v6_2, v1_14, v5_7.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v6_2, v3_9, v5_7.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v6_2, v4_10, v5_7.getSetViewConfiguration());
        v7.enableReusing();
        v8_3.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v7)), v7, Integer.valueOf(0));
        v7.startReplaceableGroup(2058660585);
        com.yunke.helper.compose.components.FunctionOnlyTabKt.FunctionOnlyTab("可用数量", this.r().r(), 0, v7, 6, 4);
        com.yunke.helper.ui.function.fragment.FunctionDeleteGroupRemarkFragment$ComposeInputSection$2 v0_14 = com.yunke.helper.compose.theme.AppDimensions.a;
        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v12_1, v0_14.Se()), v7, 6);
        String v1_21 = this.r().n();
        String v2_1 = new com.yunke.helper.ui.function.fragment.FunctionDeleteGroupRemarkFragment$ComposeInputSection$1$1(this);
        String v3_3 = ((String) this.r().k().get(Integer.valueOf(this.r().n())));
        if (v3_3 == null) {
            v3_3 = "";
        }
        com.yunke.helper.compose.components.FunctionLabelKt.FunctionLabel(v1_21, v2_1, v3_3, new com.yunke.helper.ui.function.fragment.FunctionDeleteGroupRemarkFragment$ComposeInputSection$1$2(this), 1, 0, v7, 24576, 32);
        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v12_1, v0_14.Se()), v7, 6);
        com.yunke.helper.compose.components.FunctionStartIndexKt.FunctionStartIndex(0, 0, "个群组开始删除", this.r().h(), new com.yunke.helper.ui.function.fragment.FunctionDeleteGroupRemarkFragment$ComposeInputSection$1$3(this), 0, v7, 384, 35);
        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v12_1, v0_14.Se()), v7, 6);
        com.yunke.helper.compose.components.FunctionStartIndexKt.FunctionStartIndex("本次执行数量", "本次执行", "个结束", this.r().g(), new com.yunke.helper.ui.function.fragment.FunctionDeleteGroupRemarkFragment$ComposeInputSection$1$4(this), 0, v7, 438, 32);
        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v12_1, v0_14.Se()), v7, 6);
        com.yunke.helper.compose.components.FunctionStartIndexKt.FunctionStartIndex("设置间隔时间", "每批次间隔", "秒", this.r().i(), new com.yunke.helper.ui.function.fragment.FunctionDeleteGroupRemarkFragment$ComposeInputSection$1$5(this), 0, v7, 438, 32);
        v7.endReplaceableGroup();
        v7.endNode();
        v7.endReplaceableGroup();
        v7.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v12_5 = v7.endRestartGroup();
        if (v12_5 != null) {
            v12_5.updateScope(new com.yunke.helper.ui.function.fragment.FunctionDeleteGroupRemarkFragment$ComposeInputSection$2(this, p13));
            return;
        } else {
            return;
        }
    }

    public final void s()
    {
        this.r().p().observe(this, new com.yunke.helper.ui.function.fragment.FunctionDeleteGroupRemarkFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionDeleteGroupRemarkFragment$initLiveData$1(this)));
        this.r().q().observe(this, new com.yunke.helper.ui.function.fragment.FunctionDeleteGroupRemarkFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionDeleteGroupRemarkFragment$initLiveData$2(this)));
        return;
    }

    public final void t()
    {
        String v3_1;
        String v0_6 = ((com.yunke.repository.model.TabItem) this.r().q().getValue());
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

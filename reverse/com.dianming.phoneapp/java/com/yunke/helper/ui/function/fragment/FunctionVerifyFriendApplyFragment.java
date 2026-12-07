package com.yunke.helper.ui.function.fragment;
public final class FunctionVerifyFriendApplyFragment extends com.yunke.view.YunkeBaseFragment implements android.view.View$OnClickListener, com.yunke.helper.ui.function.ActivityButtonClickReceiver {
    public static final int g = 8;
    private com.yunke.helper.ui.databinding.FragmentSettingGroupRemarkBinding e;
    private final kotlin.Lazy f;

    static FunctionVerifyFriendApplyFragment()
    {
        return;
    }

    public FunctionVerifyFriendApplyFragment()
    {
        kotlin.Lazy v0_2 = new com.yunke.helper.ui.function.fragment.FunctionVerifyFriendApplyFragment$special$$inlined$viewModels$default$1(this);
        this.f = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel), new com.yunke.helper.ui.function.fragment.FunctionVerifyFriendApplyFragment$special$$inlined$viewModels$default$2(v0_2), new com.yunke.helper.ui.function.fragment.FunctionVerifyFriendApplyFragment$special$$inlined$viewModels$default$3(v0_2, this));
        return;
    }

    public static final synthetic com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel q(com.yunke.helper.ui.function.fragment.FunctionVerifyFriendApplyFragment p0)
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
        v0_1.composeInputView.setContent(androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(1897139627, 1, new com.yunke.helper.ui.function.fragment.FunctionVerifyFriendApplyFragment$initData$1(this)));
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
        v1_1.layoutBottom.tvBtn.setText("启动微信开始添加");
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

    public void onClick(android.view.View p8)
    {
        androidx.fragment.app.FragmentActivity v8_1;
        androidx.fragment.app.FragmentActivity v0_0 = 0;
        if (p8 == null) {
            v8_1 = 0;
        } else {
            v8_1 = Integer.valueOf(p8.getId());
        }
        String v1_0 = this.e;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        String v1_3 = v1_0.layoutBottom.clVideo.getId();
        if ((v8_1 == null) || (v8_1.intValue() != v1_3)) {
            String v1_4 = this.e;
            if (v1_4 != null) {
                v0_0 = v1_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            androidx.fragment.app.FragmentActivity v0_3 = v0_0.layoutBottom.tvBtn.getId();
            if ((v8_1 != null) && ((v8_1.intValue() == v0_3) && (com.yunke.helper.f0.a()))) {
                if (com.yunke.common.utils.b0.n()) {
                    androidx.fragment.app.FragmentActivity v0_4 = this.requireActivity();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "requireActivity()");
                    if (com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.i(v0_4)) {
                        androidx.fragment.app.FragmentActivity v8_11;
                        androidx.fragment.app.FragmentActivity v8_10 = kotlin.text.StringsKt.toIntOrNull(this.r().g());
                        if (v8_10 == null) {
                            v8_11 = 0;
                        } else {
                            v8_11 = v8_10.intValue();
                        }
                        int v5 = v8_11;
                        if (v5 > 0) {
                            if (com.yunke.helper.task.m4.B2(this.requireActivity(), this.r().l(), this.r().m(), this.r().b(), this.r().e(), v5, this.r().c())) {
                                this.requireActivity().finish();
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

    public final void p(androidx.compose.runtime.Composer p11, int p12)
    {
        androidx.compose.runtime.Composer v6_6 = p11.startRestartGroup(-644521434);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-644521434, p12, -1, "com.yunke.helper.ui.function.fragment.FunctionVerifyFriendApplyFragment.ComposeInputSection (FunctionVerifyFriendApplyFragment.kt:64)");
        }
        v6_6.startReplaceableGroup(-483455358);
        androidx.compose.runtime.ScopeUpdateScope v11_1 = androidx.compose.ui.Modifier.Companion;
        com.yunke.helper.ui.function.fragment.FunctionVerifyFriendApplyFragment$ComposeInputSection$2 v0_4 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), v6_6, 0);
        v6_6.startReplaceableGroup(-1323940314);
        String v1_23 = ((androidx.compose.ui.unit.Density) v6_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        String v3_10 = ((androidx.compose.ui.unit.LayoutDirection) v6_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        String v4_13 = ((androidx.compose.ui.platform.ViewConfiguration) v6_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        com.yunke.helper.ui.function.fragment.FunctionVerifyFriendApplyFragment$ComposeInputSection$1$6 v5_5 = androidx.compose.ui.node.ComposeUiNode.Companion;
        androidx.compose.runtime.Composer v7_3 = v5_5.getConstructor();
        int v8_2 = androidx.compose.ui.layout.LayoutKt.materializerOf(v11_1);
        if (v6_6.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v6_6.startReusableNode();
        if (!v6_6.getInserting()) {
            v6_6.useNode();
        } else {
            v6_6.createNode(v7_3);
        }
        v6_6.disableReusing();
        androidx.compose.runtime.Composer v7_4 = androidx.compose.runtime.Updater.constructor-impl(v6_6);
        androidx.compose.runtime.Updater.set-impl(v7_4, v0_4, v5_5.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v7_4, v1_23, v5_5.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v7_4, v3_10, v5_5.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v7_4, v4_13, v5_5.getSetViewConfiguration());
        v6_6.enableReusing();
        v8_2.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v6_6)), v6_6, Integer.valueOf(0));
        v6_6.startReplaceableGroup(2058660585);
        String v4_14 = v6_6;
        com.yunke.helper.compose.components.FunctionOnlyTabKt.FunctionOnlyTab("可用数量", this.r().r(), 0, v4_14, 6, 4);
        androidx.compose.runtime.Composer v6_8 = v4_14;
        com.yunke.helper.ui.function.fragment.FunctionVerifyFriendApplyFragment$ComposeInputSection$2 v0_14 = com.yunke.helper.compose.theme.AppDimensions.a;
        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v11_1, v0_14.Se()), v6_8, 6);
        com.yunke.helper.compose.components.FunctionSmallEditKt.FunctionSmallEdit("添加备注", "在昵称前添加备注信息，支持文本、表情、链接", this.r().m(), new com.yunke.helper.ui.function.fragment.FunctionVerifyFriendApplyFragment$ComposeInputSection$1$1(this), 0, v6_8, 54, 16);
        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v11_1, v0_14.Se()), v6_8, 6);
        com.yunke.helper.compose.components.FunctionSmallEditKt.FunctionSmallEdit("添加标签", "为好友添加对应标签", this.r().b(), new com.yunke.helper.ui.function.fragment.FunctionVerifyFriendApplyFragment$ComposeInputSection$1$2(this), 0, v6_8, 54, 16);
        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v11_1, v0_14.Se()), v6_8, 6);
        com.yunke.helper.compose.components.FunctionSmallEditKt.FunctionSmallEdit("设置验证消息", "推荐填写，提升客户体验友好度", this.r().l(), new com.yunke.helper.ui.function.fragment.FunctionVerifyFriendApplyFragment$ComposeInputSection$1$3(this), 0, v6_8, 54, 16);
        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v11_1, v0_14.Se()), v6_8, 6);
        com.yunke.helper.ui.function.fragment.FunctionVerifyFriendApplyFragment$ComposeInputSection$1$6 v5_1 = v6_8;
        com.yunke.helper.compose.components.FunctionFirstKt.FunctionFirst(this.r().e(), "加我为好友时需要验证", new com.yunke.helper.ui.function.fragment.FunctionVerifyFriendApplyFragment$ComposeInputSection$1$4(this), 0, v5_1, 48, 8);
        androidx.compose.runtime.Composer v6_1 = v5_1;
        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v11_1, v0_14.Se()), v6_1, 6);
        com.yunke.helper.ui.function.fragment.FunctionVerifyFriendApplyFragment$ComposeInputSection$1$6 v5_2 = v6_1;
        com.yunke.helper.compose.components.FunctionFirstKt.FunctionFirst(this.r().c(), "验证顺序由远到近", new com.yunke.helper.ui.function.fragment.FunctionVerifyFriendApplyFragment$ComposeInputSection$1$5(this), 0, v5_2, 48, 8);
        androidx.compose.runtime.Composer v6_3 = v5_2;
        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v11_1, v0_14.Se()), v6_3, 6);
        androidx.compose.runtime.Composer v7_2 = v6_3;
        com.yunke.helper.compose.components.FunctionStartIndexKt.FunctionStartIndex("本次通过数量", "本次通过", "个结束", this.r().g(), new com.yunke.helper.ui.function.fragment.FunctionVerifyFriendApplyFragment$ComposeInputSection$1$6(this), 0, v7_2, 438, 32);
        androidx.compose.runtime.Composer v6_5 = v7_2;
        v6_5.endReplaceableGroup();
        v6_5.endNode();
        v6_5.endReplaceableGroup();
        v6_5.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v11_5 = v6_5.endRestartGroup();
        if (v11_5 != null) {
            v11_5.updateScope(new com.yunke.helper.ui.function.fragment.FunctionVerifyFriendApplyFragment$ComposeInputSection$2(this, p12));
            return;
        } else {
            return;
        }
    }

    public final void s()
    {
        this.r().H(1);
        this.r().p().observe(this, new com.yunke.helper.ui.function.fragment.FunctionVerifyFriendApplyFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionVerifyFriendApplyFragment$initLiveData$1(this)));
        this.r().q().observe(this, new com.yunke.helper.ui.function.fragment.FunctionVerifyFriendApplyFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionVerifyFriendApplyFragment$initLiveData$2(this)));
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

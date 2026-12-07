package com.yunke.helper.ui.function.fragment;
public final class FunctionInviteFriendIntoGroupFragment extends com.yunke.view.YunkeBaseFragment implements android.view.View$OnClickListener, com.yunke.helper.ui.function.ActivityButtonClickReceiver {
    public static final int g = 8;
    private com.yunke.helper.ui.databinding.FragmentSettingGroupRemarkBinding e;
    private final kotlin.Lazy f;

    static FunctionInviteFriendIntoGroupFragment()
    {
        return;
    }

    public FunctionInviteFriendIntoGroupFragment()
    {
        kotlin.Lazy v0_2 = new com.yunke.helper.ui.function.fragment.FunctionInviteFriendIntoGroupFragment$special$$inlined$viewModels$default$1(this);
        this.f = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel), new com.yunke.helper.ui.function.fragment.FunctionInviteFriendIntoGroupFragment$special$$inlined$viewModels$default$2(v0_2), new com.yunke.helper.ui.function.fragment.FunctionInviteFriendIntoGroupFragment$special$$inlined$viewModels$default$3(v0_2, this));
        return;
    }

    public static final synthetic com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel q(com.yunke.helper.ui.function.fragment.FunctionInviteFriendIntoGroupFragment p0)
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
        v0_1.composeInputView.setContent(androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(2102842123, 1, new com.yunke.helper.ui.function.fragment.FunctionInviteFriendIntoGroupFragment$initData$1(this)));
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
        v1_1.layoutBottom.tvBtn.setText("启动微信开始发送");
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

    public void onClick(android.view.View p5)
    {
        android.content.Context v5_1;
        String v0_0 = 0;
        if (p5 == null) {
            v5_1 = 0;
        } else {
            v5_1 = Integer.valueOf(p5.getId());
        }
        String v1_0 = this.e;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        String v1_3 = v1_0.layoutBottom.clVideo.getId();
        if ((v5_1 == null) || (v5_1.intValue() != v1_3)) {
            String v1_4 = this.e;
            if (v1_4 != null) {
                v0_0 = v1_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            String v0_3 = v0_0.layoutBottom.tvBtn.getId();
            if ((v5_1 != null) && ((v5_1.intValue() == v0_3) && (com.yunke.helper.f0.a()))) {
                if (com.yunke.common.utils.b0.n()) {
                    String v0_4 = this.requireActivity();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "requireActivity()");
                    if (com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.i(v0_4)) {
                        android.content.Context v5_11 = ((String) this.r().k().get(Integer.valueOf(this.r().n())));
                        if (v5_11 == null) {
                            v5_11 = "";
                        }
                        if ((this.r().n() <= 0) || (v5_11.length() != 0)) {
                            kotlin.text.StringsKt.toIntOrNull(this.r().h());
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
            return;
        } else {
            this.t();
            return;
        }
    }

    public final void p(androidx.compose.runtime.Composer p12, int p13)
    {
        androidx.compose.runtime.Composer v7 = p12.startRestartGroup(-2044363642);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-2044363642, p13, -1, "com.yunke.helper.ui.function.fragment.FunctionInviteFriendIntoGroupFragment.ComposeInputSection (FunctionInviteFriendIntoGroupFragment.kt:71)");
        }
        v7.startReplaceableGroup(-483455358);
        androidx.compose.runtime.ScopeUpdateScope v12_1 = androidx.compose.ui.Modifier.Companion;
        com.yunke.helper.ui.function.fragment.FunctionInviteFriendIntoGroupFragment$ComposeInputSection$2 v0_6 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), v7, 0);
        v7.startReplaceableGroup(-1323940314);
        String v1_6 = ((androidx.compose.ui.unit.Density) v7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        String v3_7 = ((androidx.compose.ui.unit.LayoutDirection) v7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        String v4_8 = ((androidx.compose.ui.platform.ViewConfiguration) v7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        com.yunke.helper.ui.function.fragment.FunctionInviteFriendIntoGroupFragment$ComposeInputSection$1$3 v5_3 = androidx.compose.ui.node.ComposeUiNode.Companion;
        int v6_1 = v5_3.getConstructor();
        int v8_2 = androidx.compose.ui.layout.LayoutKt.materializerOf(v12_1);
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
        androidx.compose.runtime.Updater.set-impl(v6_2, v0_6, v5_3.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v6_2, v1_6, v5_3.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v6_2, v3_7, v5_3.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v6_2, v4_8, v5_3.getSetViewConfiguration());
        v7.enableReusing();
        v8_2.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v7)), v7, Integer.valueOf(0));
        v7.startReplaceableGroup(2058660585);
        com.yunke.helper.compose.components.FunctionOnlyTabKt.FunctionOnlyTab("可用数量", this.r().r(), 0, v7, 6, 4);
        com.yunke.helper.ui.function.fragment.FunctionInviteFriendIntoGroupFragment$ComposeInputSection$2 v0_14 = com.yunke.helper.compose.theme.AppDimensions.a;
        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v12_1, v0_14.Se()), v7, 6);
        String v1_13 = this.r().n();
        String v2_1 = new com.yunke.helper.ui.function.fragment.FunctionInviteFriendIntoGroupFragment$ComposeInputSection$1$1(this);
        String v3_3 = ((String) this.r().k().get(Integer.valueOf(this.r().n())));
        if (v3_3 == null) {
            v3_3 = "";
        }
        com.yunke.helper.compose.components.FunctionLabelKt.FunctionLabel(v1_13, v2_1, v3_3, new com.yunke.helper.ui.function.fragment.FunctionInviteFriendIntoGroupFragment$ComposeInputSection$1$2(this), 1, 0, v7, 24576, 32);
        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v12_1, v0_14.Se()), v7, 6);
        com.yunke.helper.compose.components.FunctionStartIndexKt.FunctionStartIndex("拉人起点", "从第", "个好友开始邀请", this.r().h(), new com.yunke.helper.ui.function.fragment.FunctionInviteFriendIntoGroupFragment$ComposeInputSection$1$3(this), 0, v7, 438, 32);
        v7.endReplaceableGroup();
        v7.endNode();
        v7.endReplaceableGroup();
        v7.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v12_5 = v7.endRestartGroup();
        if (v12_5 != null) {
            v12_5.updateScope(new com.yunke.helper.ui.function.fragment.FunctionInviteFriendIntoGroupFragment$ComposeInputSection$2(this, p13));
            return;
        } else {
            return;
        }
    }

    public final void s()
    {
        this.r().p().observe(this, new com.yunke.helper.ui.function.fragment.FunctionInviteFriendIntoGroupFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionInviteFriendIntoGroupFragment$initLiveData$1(this)));
        this.r().q().observe(this, new com.yunke.helper.ui.function.fragment.FunctionInviteFriendIntoGroupFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionInviteFriendIntoGroupFragment$initLiveData$2(this)));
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

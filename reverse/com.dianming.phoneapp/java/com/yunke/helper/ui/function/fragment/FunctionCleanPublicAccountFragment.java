package com.yunke.helper.ui.function.fragment;
public final class FunctionCleanPublicAccountFragment extends com.yunke.view.YunkeBaseFragment implements android.view.View$OnClickListener, com.yunke.helper.ui.function.ActivityButtonClickReceiver {
    public static final int g = 8;
    private com.yunke.helper.ui.databinding.FragmentSettingGroupRemarkBinding e;
    private final kotlin.Lazy f;

    static FunctionCleanPublicAccountFragment()
    {
        return;
    }

    public FunctionCleanPublicAccountFragment()
    {
        kotlin.Lazy v0_2 = new com.yunke.helper.ui.function.fragment.FunctionCleanPublicAccountFragment$special$$inlined$viewModels$default$1(this);
        this.f = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel), new com.yunke.helper.ui.function.fragment.FunctionCleanPublicAccountFragment$special$$inlined$viewModels$default$2(v0_2), new com.yunke.helper.ui.function.fragment.FunctionCleanPublicAccountFragment$special$$inlined$viewModels$default$3(v0_2, this));
        return;
    }

    public static final synthetic com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel q(com.yunke.helper.ui.function.fragment.FunctionCleanPublicAccountFragment p0)
    {
        return p0.s();
    }

    private final java.util.ArrayList r(String p10)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.HashSet v1_1 = new java.util.HashSet();
        java.util.Iterator v2_1 = new String[0];
        String[] v10_3 = ((String[]) kotlin.text.StringsKt.split$default(p10, new String[] {","}), 0, 0, 6, 0).toArray(v2_1));
        java.util.Iterator v2_3 = com.yunke.common.utils.b0.h("key_wechat_friend_label", "");
        new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(v2_3)) {
            java.util.Iterator v2_4 = new com.google.gson.Gson().fromJson(v2_3, new com.yunke.helper.ui.function.fragment.FunctionCleanPublicAccountFragment$getPeople$1().getType());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "Gson().fromJson(labelStr…abelEntity?>?>() {}.type)");
            java.util.Iterator v2_7 = ((java.util.ArrayList) v2_4).iterator();
            while (v2_7.hasNext()) {
                java.util.Set v3_9 = ((com.yunke.helper.task.data.LabelEntity) v2_7.next());
                if (kotlin.collections.ArraysKt.contains(v10_3, v3_9.getLabelName())) {
                    java.util.Set v3_10 = v3_9.getLabelFriends();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_10, "labelEntity.labelFriends");
                    v1_1.addAll(v3_10);
                }
            }
            v0_1.addAll(v1_1);
        }
        return v0_1;
    }

    private final com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel s()
    {
        return ((com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel) this.f.getValue());
    }

    private final void t()
    {
        Integer v1_3 = com.yunke.common.utils.b0.h("key_card_send_friend", "");
        if (android.text.TextUtils.isEmpty(v1_3)) {
            return;
        } else {
            Integer v1_1 = com.yunke.util.GsonUtils.a.a(v1_3, com.yunke.common.net.entity.OperationCacheEntity);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1, "null cannot be cast to non-null type com.yunke.common.net.entity.OperationCacheEntity");
            Integer v1_2 = ((com.yunke.common.net.entity.OperationCacheEntity) v1_1);
            com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel v2_1 = this.s();
            String v3_0 = v1_2.getMessage();
            if (v3_0 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "it.message ?: \"\"");
            } else {
                v3_0 = "";
            }
            com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel v2_4;
            v2_1.L(v3_0);
            com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel v2_2 = v1_2.getLabelType();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "it.labelType");
            com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel v2_3 = kotlin.text.StringsKt.toIntOrNull(v2_2);
            String v3_2 = 0;
            if (v2_3 == null) {
                v2_4 = 0;
            } else {
                v2_4 = v2_3.intValue();
            }
            this.s().M(v2_4);
            Integer v4_2 = this.s();
            String v5_0 = v1_2.getSplit();
            if (v5_0 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_0, "it.split ?: \"\"");
            } else {
                v5_0 = "";
            }
            v4_2.J(v2_4, v5_0);
            com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel v2_5 = this.s();
            Integer v4_3 = v1_2.getAddStartIndex();
            if (v4_3 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "it.addStartIndex ?: \"\"");
            } else {
                v4_3 = "";
            }
            Integer v4_4 = kotlin.text.StringsKt.toIntOrNull(v4_3);
            if (v4_4 != null) {
                v3_2 = v4_4.intValue();
            }
            v2_5.P(String.valueOf((v3_2 + 1)));
            com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel v2_7 = this.s();
            Integer v1_4 = v1_2.getIntervalTime();
            if (v1_4 == null) {
                v1_4 = kotlin.text.StringsKt.toIntOrNull("");
                if (v1_4 == null) {
                    v1_4 = Integer.valueOf(5);
                }
            }
            v2_7.Q(v1_4.toString());
            return;
        }
    }

    public void k()
    {
        com.yunke.util.LogUtils.a.c("----onActivityVideoButtonClick---startVideoActivity");
        this.w();
        return;
    }

    public void n()
    {
        this.s().s(this.getArguments());
        this.u();
        android.widget.TextView v0_1 = this.e;
        String v1_1 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.composeInputView.setContent(androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(2068715591, 1, new com.yunke.helper.ui.function.fragment.FunctionCleanPublicAccountFragment$initData$1(this)));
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
        v1_1.layoutBottom.tvBtn.setText("启动微信开始清理");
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
        java.util.List v0_0 = 0;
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
            if (v1_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_4 = 0;
            }
            String v1_7 = v1_4.layoutBottom.tvBtn.getId();
            if ((v8_1 != null) && ((v8_1.intValue() == v1_7) && (com.yunke.helper.f0.a()))) {
                if (com.yunke.common.utils.b0.n()) {
                    String v1_8 = this.requireActivity();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_8, "requireActivity()");
                    if (com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.i(v1_8)) {
                        androidx.fragment.app.FragmentActivity v8_8 = this.requireActivity();
                        if (this.s().m().length() != 0) {
                            v0_0 = kotlin.collections.CollectionsKt.toList(kotlin.text.StringsKt.split$default(this.s().m(), new String[] {","}), 0, 0, 6, 0));
                        }
                        if (com.yunke.helper.task.m4.T2(v8_8, v0_0)) {
                            this.requireActivity().finish();
                        }
                    }
                } else {
                    new com.yunke.helper.r0(this.requireActivity()).show();
                    return;
                }
            }
            return;
        } else {
            this.w();
            return;
        }
    }

    public final void p(androidx.compose.runtime.Composer p11, int p12)
    {
        androidx.compose.runtime.Composer v4_3 = p11.startRestartGroup(-926139902);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-926139902, p12, -1, "com.yunke.helper.ui.function.fragment.FunctionCleanPublicAccountFragment.ComposeInputSection (FunctionCleanPublicAccountFragment.kt:68)");
        }
        v4_3.startReplaceableGroup(-483455358);
        androidx.compose.runtime.ScopeUpdateScope v11_1 = androidx.compose.ui.Modifier.Companion;
        com.yunke.helper.ui.function.fragment.FunctionCleanPublicAccountFragment$ComposeInputSection$2 v0_5 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), v4_3, 0);
        v4_3.startReplaceableGroup(-1323940314);
        String v1_6 = ((androidx.compose.ui.unit.Density) v4_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        String v3_2 = ((androidx.compose.ui.unit.LayoutDirection) v4_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        int v5_3 = ((androidx.compose.ui.platform.ViewConfiguration) v4_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        androidx.compose.runtime.Composer v6_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
        int v7_1 = v6_0.getConstructor();
        int v8_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v11_1);
        if (v4_3.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v4_3.startReusableNode();
        if (!v4_3.getInserting()) {
            v4_3.useNode();
        } else {
            v4_3.createNode(v7_1);
        }
        v4_3.disableReusing();
        int v7_2 = androidx.compose.runtime.Updater.constructor-impl(v4_3);
        androidx.compose.runtime.Updater.set-impl(v7_2, v0_5, v6_0.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v7_2, v1_6, v6_0.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v7_2, v3_2, v6_0.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v7_2, v5_3, v6_0.getSetViewConfiguration());
        v4_3.enableReusing();
        v8_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v4_3)), v4_3, Integer.valueOf(0));
        v4_3.startReplaceableGroup(2058660585);
        com.yunke.helper.compose.components.FunctionOnlyTabKt.FunctionOnlyTab("可用数量", this.s().r(), 0, v4_3, 6, 4);
        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v11_1, com.yunke.helper.compose.theme.AppDimensions.a.Se()), v4_3, 6);
        androidx.compose.runtime.Composer v6_2 = v4_3;
        com.yunke.helper.compose.components.FunctionSmallEditKt.FunctionSmallEdit("屏蔽公众号", "选填，设置不需要清理的公众号名称，多个用中文\"，\"隔开", this.s().m(), new com.yunke.helper.ui.function.fragment.FunctionCleanPublicAccountFragment$ComposeInputSection$1$1(this), 0, v6_2, 54, 16);
        androidx.compose.runtime.Composer v4_2 = v6_2;
        v4_2.endReplaceableGroup();
        v4_2.endNode();
        v4_2.endReplaceableGroup();
        v4_2.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v11_3 = v4_2.endRestartGroup();
        if (v11_3 != null) {
            v11_3.updateScope(new com.yunke.helper.ui.function.fragment.FunctionCleanPublicAccountFragment$ComposeInputSection$2(this, p12));
            return;
        } else {
            return;
        }
    }

    public final void u()
    {
        this.s().p().observe(this, new com.yunke.helper.ui.function.fragment.FunctionCleanPublicAccountFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionCleanPublicAccountFragment$initLiveData$1(this)));
        this.s().q().observe(this, new com.yunke.helper.ui.function.fragment.FunctionCleanPublicAccountFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionCleanPublicAccountFragment$initLiveData$2(this)));
        return;
    }

    public final void v(String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "labelText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "startIndex");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "time");
        com.yunke.common.net.entity.OperationCacheEntity v0_4 = new com.yunke.common.net.entity.OperationCacheEntity();
        v0_4.setMessage(this.s().m());
        v0_4.setLabelType(String.valueOf(this.s().n()));
        v0_4.setSplit(p3);
        v0_4.setIntervalTime(p5);
        v0_4.setAddStartIndex(p4);
        com.yunke.common.utils.b0.s("key_card_send_friend", com.yunke.util.GsonUtils.a.d(v0_4));
        return;
    }

    public final void w()
    {
        String v3_1;
        String v0_6 = ((com.yunke.repository.model.TabItem) this.s().q().getValue());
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

package com.yunke.helper.ui.function.fragment;
public final class FunctionSettingGroupRemarkFragment extends com.yunke.view.YunkeBaseFragment implements android.view.View$OnClickListener, com.yunke.helper.ui.function.ActivityButtonClickReceiver {
    public static final int g = 8;
    private com.yunke.helper.ui.databinding.FragmentSettingGroupRemarkBinding e;
    private final kotlin.Lazy f;

    static FunctionSettingGroupRemarkFragment()
    {
        return;
    }

    public FunctionSettingGroupRemarkFragment()
    {
        kotlin.Lazy v0_2 = new com.yunke.helper.ui.function.fragment.FunctionSettingGroupRemarkFragment$special$$inlined$viewModels$default$1(this);
        this.f = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel), new com.yunke.helper.ui.function.fragment.FunctionSettingGroupRemarkFragment$special$$inlined$viewModels$default$2(v0_2), new com.yunke.helper.ui.function.fragment.FunctionSettingGroupRemarkFragment$special$$inlined$viewModels$default$3(v0_2, this));
        return;
    }

    public static final synthetic com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel q(com.yunke.helper.ui.function.fragment.FunctionSettingGroupRemarkFragment p0)
    {
        return p0.r();
    }

    private final com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel r()
    {
        return ((com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel) this.f.getValue());
    }

    private final void s()
    {
        java.util.List v1_8 = com.yunke.common.utils.b0.h("key_group_announcement_setting", "");
        int v3 = 0;
        if (!android.text.TextUtils.isEmpty(v1_8)) {
            java.util.List v1_1 = com.yunke.util.GsonUtils.a.a(v1_8, com.yunke.common.net.entity.OperationCacheEntity);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1, "null cannot be cast to non-null type com.yunke.common.net.entity.OperationCacheEntity");
            java.util.List v1_7 = ((com.yunke.common.net.entity.OperationCacheEntity) v1_1);
            com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel v2_1 = this.r();
            Integer v4_3 = v1_7.getMessage();
            if (v4_3 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "it.message ?: \"\"");
            } else {
                v4_3 = "";
            }
            com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel v2_4;
            v2_1.L(v4_3);
            com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel v2_2 = v1_7.getLabelType();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "it.labelType");
            com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel v2_3 = kotlin.text.StringsKt.toIntOrNull(v2_2);
            if (v2_3 == null) {
                v2_4 = 0;
            } else {
                v2_4 = v2_3.intValue();
            }
            this.r().M(v2_4);
            Integer v4_6 = this.r();
            String v5_1 = v1_7.getSplit();
            if (v5_1 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "it.split ?: \"\"");
            } else {
                v5_1 = "";
            }
            v4_6.J(v2_4, v5_1);
            com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel v2_5 = this.r();
            Integer v4_7 = v1_7.getAddCount();
            if (v4_7 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_7, "it.addCount ?: \"1\"");
            } else {
                v4_7 = "1";
            }
            v2_5.O(v4_7);
            com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel v2_7 = this.r();
            Integer v4_8 = v1_7.getAddStartIndex();
            if (v4_8 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_8, "it.addStartIndex?:\"\"");
            } else {
                v4_8 = "";
            }
            Integer v4_10;
            Integer v4_9 = kotlin.text.StringsKt.toIntOrNull(v4_8);
            if (v4_9 == null) {
                v4_10 = 0;
            } else {
                v4_10 = v4_9.intValue();
            }
            v2_7.P(String.valueOf((v4_10 + 1)));
            com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel v2_8 = this.r();
            Integer v4_13 = v1_7.getIntervalTime();
            if (v4_13 == null) {
                v4_13 = kotlin.text.StringsKt.toIntOrNull("");
                if (v4_13 == null) {
                    v4_13 = Integer.valueOf(5);
                }
            }
            v2_8.Q(v4_13.toString());
            this.r().N(v1_7.getmSendList());
        }
        int v0_8 = this.e;
        java.util.List v1_2 = 0;
        if (v0_8 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        if (this.r().o().isEmpty()) {
            v3 = 8;
        } else {
        }
        v0_8.layoutBottom.tvResume.setVisibility(v3);
        int v0_1 = this.e;
        if (v0_1 != 0) {
            v1_2 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        java.util.List v1_6;
        if (this.r().o().isEmpty()) {
            v1_6 = 2131232962;
        } else {
            v1_6 = 2131233005;
        }
        v1_2.layoutBottom.tvBtn.setBackgroundResource(v1_6);
        return;
    }

    private final void u(String p3, String p4, String p5, String p6)
    {
        com.yunke.common.net.entity.OperationCacheEntity v0_1 = new com.yunke.common.net.entity.OperationCacheEntity();
        v0_1.setMessage(this.r().m());
        v0_1.setLabelType(String.valueOf(this.r().n()));
        v0_1.setSplit(p3);
        v0_1.setAddCount(p4);
        v0_1.setAddStartIndex(p5);
        v0_1.setIntervalTime(p6);
        com.yunke.common.utils.b0.s("key_group_announcement_setting", com.yunke.util.GsonUtils.a.d(v0_1));
        return;
    }

    public void k()
    {
        com.yunke.util.LogUtils.a.c("----onActivityVideoButtonClick---startVideoActivity");
        this.v();
        return;
    }

    public void n()
    {
        this.r().s(this.getArguments());
        this.t();
        android.widget.TextView v0_1 = this.e;
        String v1_1 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.composeInputView.setContent(androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-792385825, 1, new com.yunke.helper.ui.function.fragment.FunctionSettingGroupRemarkFragment$initData$1(this)));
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
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.layoutBottom.tvResume.setOnClickListener(this);
        android.widget.TextView v0_12 = this.e;
        if (v0_12 != null) {
            v1_1 = v0_12;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_1.layoutBottom.tvBtn.setText("启动微信开始发送");
        this.s();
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

    public void onClick(android.view.View p14)
    {
        androidx.fragment.app.FragmentActivity v14_19;
        String v0_0 = 0;
        if (p14 == null) {
            v14_19 = 0;
        } else {
            v14_19 = Integer.valueOf(p14.getId());
        }
        androidx.fragment.app.FragmentActivity v1_0 = this.e;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        androidx.fragment.app.FragmentActivity v1_5 = v1_0.layoutBottom.clVideo.getId();
        if ((v14_19 == null) || (v14_19.intValue() != v1_5)) {
            androidx.fragment.app.FragmentActivity v1_9 = this.e;
            if (v1_9 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_9 = 0;
            }
            androidx.fragment.app.FragmentActivity v1_12 = v1_9.layoutBottom.tvBtn.getId();
            if ((v14_19 == null) || (v14_19.intValue() != v1_12)) {
                androidx.fragment.app.FragmentActivity v1_6 = this.e;
                if (v1_6 != null) {
                    v0_0 = v1_6;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                String v0_13 = v0_0.layoutBottom.tvResume.getId();
                if ((v14_19 != null) && ((v14_19.intValue() == v0_13) && (com.yunke.helper.f0.a()))) {
                    if (com.yunke.common.utils.b0.n()) {
                        String v0_14 = this.requireActivity();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_14, "requireActivity()");
                        if (com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.i(v0_14)) {
                            androidx.fragment.app.FragmentActivity v14_20 = new com.lxj.xpopup.XPopup$Builder(this.requireContext());
                            String v2_2 = this.requireContext();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "requireContext()");
                            v14_20.r(new com.yunke.helper.dialog.AiDefaultDialog(v2_2, "继续执行上一次任务", "将从上一次中断处继续执行，任务的设置条件和发送内容均使用上一次", "取消", "确定").a0(new com.yunke.helper.ui.function.fragment.FunctionSettingGroupRemarkFragment$onClick$1(this))).P();
                        }
                    } else {
                        new com.yunke.helper.r0(this.requireActivity()).show();
                        return;
                    }
                }
            } else {
                if (com.yunke.helper.f0.a()) {
                    if (com.yunke.common.utils.b0.n()) {
                        String v0_21 = this.requireActivity();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_21, "requireActivity()");
                        if (com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.i(v0_21)) {
                            if (this.r().m().length() != 0) {
                                String v6_1;
                                androidx.fragment.app.FragmentActivity v14_34 = kotlin.text.StringsKt.toIntOrNull(this.r().g());
                                String v0_1 = 0;
                                if (v14_34 == null) {
                                    v6_1 = 0;
                                } else {
                                    v6_1 = v14_34.intValue();
                                }
                                if (v6_1 > null) {
                                    androidx.fragment.app.FragmentActivity v14_39 = ((String) this.r().k().get(Integer.valueOf(this.r().n())));
                                    if (v14_39 == null) {
                                        v14_39 = "";
                                    }
                                    int v7_1 = v14_39;
                                    if ((this.r().n() <= 0) || (v7_1.length() != 0)) {
                                        androidx.fragment.app.FragmentActivity v14_1;
                                        androidx.fragment.app.FragmentActivity v14_45 = kotlin.text.StringsKt.toIntOrNull(this.r().h());
                                        if (v14_45 == null) {
                                            v14_1 = 0;
                                        } else {
                                            v14_1 = v14_45.intValue();
                                        }
                                        if (v14_1 > null) {
                                            v0_1 = (v14_1 - 1);
                                        }
                                        androidx.fragment.app.FragmentActivity v14_5;
                                        int v5_0 = v0_1;
                                        androidx.fragment.app.FragmentActivity v14_4 = kotlin.text.StringsKt.toIntOrNull(this.r().i());
                                        if (v14_4 == null) {
                                            v14_5 = 5;
                                        } else {
                                            v14_5 = v14_4.intValue();
                                        }
                                        this.u(v7_1, String.valueOf(v6_1), String.valueOf(v5_0), String.valueOf(v14_5));
                                        if (com.yunke.helper.task.m4.C3(this.requireActivity(), this.r().m(), String.valueOf(this.r().n()), kotlin.text.StringsKt.split$default(v7_1, new String[] {","}), 0, 0, 6, 0), v5_0, v6_1, 1, v14_5, 0)) {
                                            this.requireActivity().finish();
                                            return;
                                        }
                                    } else {
                                        com.yunke.common.util.a.b(this.requireContext(), "请设置标签内容");
                                        return;
                                    }
                                } else {
                                    com.yunke.common.util.a.b(this.requireContext(), "请设置执行数量");
                                    return;
                                }
                            } else {
                                com.yunke.common.util.a.b(this.requireContext(), "请设置群发公告");
                                return;
                            }
                        }
                    } else {
                        new com.yunke.helper.r0(this.requireActivity()).show();
                        return;
                    }
                }
            }
            return;
        } else {
            this.v();
            return;
        }
    }

    public final void p(androidx.compose.runtime.Composer p12, int p13)
    {
        androidx.compose.runtime.Composer v7_2 = p12.startRestartGroup(507725978);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(507725978, p13, -1, "com.yunke.helper.ui.function.fragment.FunctionSettingGroupRemarkFragment.ComposeInputSection (FunctionSettingGroupRemarkFragment.kt:75)");
        }
        v7_2.startReplaceableGroup(-483455358);
        androidx.compose.runtime.ScopeUpdateScope v12_1 = androidx.compose.ui.Modifier.Companion;
        com.yunke.helper.ui.function.fragment.FunctionSettingGroupRemarkFragment$ComposeInputSection$2 v0_4 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), v7_2, 0);
        v7_2.startReplaceableGroup(-1323940314);
        String v1_19 = ((androidx.compose.ui.unit.Density) v7_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        String v3_9 = ((androidx.compose.ui.unit.LayoutDirection) v7_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        String v4_12 = ((androidx.compose.ui.platform.ViewConfiguration) v7_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        com.yunke.helper.ui.function.fragment.FunctionSettingGroupRemarkFragment$ComposeInputSection$1$6 v5_8 = androidx.compose.ui.node.ComposeUiNode.Companion;
        int v6_2 = v5_8.getConstructor();
        int v8_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v12_1);
        if (v7_2.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v7_2.startReusableNode();
        if (!v7_2.getInserting()) {
            v7_2.useNode();
        } else {
            v7_2.createNode(v6_2);
        }
        v7_2.disableReusing();
        int v6_3 = androidx.compose.runtime.Updater.constructor-impl(v7_2);
        androidx.compose.runtime.Updater.set-impl(v6_3, v0_4, v5_8.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v6_3, v1_19, v5_8.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v6_3, v3_9, v5_8.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v6_3, v4_12, v5_8.getSetViewConfiguration());
        v7_2.enableReusing();
        v8_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v7_2)), v7_2, Integer.valueOf(0));
        v7_2.startReplaceableGroup(2058660585);
        com.yunke.helper.compose.components.FunctionOnlyTabKt.FunctionOnlyTab("可用数量", this.r().r(), 0, v7_2, 6, 4);
        com.yunke.helper.ui.function.fragment.FunctionSettingGroupRemarkFragment$ComposeInputSection$2 v0_14 = com.yunke.helper.compose.theme.AppDimensions.a;
        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v12_1, v0_14.Se()), v7_2, 6);
        int v6_0 = v7_2;
        com.yunke.helper.compose.components.FunctionSmallEditKt.FunctionSmallEdit("设置群公告", "在此设置群公告信息", this.r().m(), new com.yunke.helper.ui.function.fragment.FunctionSettingGroupRemarkFragment$ComposeInputSection$1$1(this), 0, v6_0, 54, 16);
        androidx.compose.runtime.Composer v7_1 = v6_0;
        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v12_1, v0_14.Se()), v7_1, 6);
        String v1_4 = this.r().n();
        String v2_2 = new com.yunke.helper.ui.function.fragment.FunctionSettingGroupRemarkFragment$ComposeInputSection$1$2(this);
        String v3_3 = ((String) this.r().k().get(Integer.valueOf(this.r().n())));
        if (v3_3 == null) {
            v3_3 = "";
        }
        com.yunke.helper.compose.components.FunctionLabelKt.FunctionLabel(v1_4, v2_2, v3_3, new com.yunke.helper.ui.function.fragment.FunctionSettingGroupRemarkFragment$ComposeInputSection$1$3(this), 1, 0, v7_1, 24576, 32);
        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v12_1, v0_14.Se()), v7_1, 6);
        com.yunke.helper.compose.components.FunctionStartIndexKt.FunctionStartIndex(0, 0, "个群组开始", this.r().h(), new com.yunke.helper.ui.function.fragment.FunctionSettingGroupRemarkFragment$ComposeInputSection$1$4(this), 0, v7_1, 384, 35);
        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v12_1, v0_14.Se()), v7_1, 6);
        com.yunke.helper.compose.components.FunctionStartIndexKt.FunctionStartIndex("本次执行数量", "本次执行", "个结束", this.r().g(), new com.yunke.helper.ui.function.fragment.FunctionSettingGroupRemarkFragment$ComposeInputSection$1$5(this), 0, v7_1, 438, 32);
        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v12_1, v0_14.Se()), v7_1, 6);
        com.yunke.helper.compose.components.FunctionStartIndexKt.FunctionStartIndex("设置间隔时间", "每批次间隔", "秒", this.r().i(), new com.yunke.helper.ui.function.fragment.FunctionSettingGroupRemarkFragment$ComposeInputSection$1$6(this), 0, v7_1, 438, 32);
        v7_1.endReplaceableGroup();
        v7_1.endNode();
        v7_1.endReplaceableGroup();
        v7_1.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v12_5 = v7_1.endRestartGroup();
        if (v12_5 != null) {
            v12_5.updateScope(new com.yunke.helper.ui.function.fragment.FunctionSettingGroupRemarkFragment$ComposeInputSection$2(this, p13));
            return;
        } else {
            return;
        }
    }

    public final void t()
    {
        this.r().p().observe(this, new com.yunke.helper.ui.function.fragment.FunctionSettingGroupRemarkFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionSettingGroupRemarkFragment$initLiveData$1(this)));
        this.r().q().observe(this, new com.yunke.helper.ui.function.fragment.FunctionSettingGroupRemarkFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionSettingGroupRemarkFragment$initLiveData$2(this)));
        return;
    }

    public final void v()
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

package com.yunke.helper.ui.function.fragment;
public final class FunctionSendChattingCardFragment extends com.yunke.view.YunkeBaseFragment implements android.view.View$OnClickListener, com.yunke.helper.ui.function.ActivityButtonClickReceiver {
    public static final int g = 8;
    private com.yunke.helper.ui.databinding.FragmentSettingGroupRemarkBinding e;
    private final kotlin.Lazy f;

    static FunctionSendChattingCardFragment()
    {
        return;
    }

    public FunctionSendChattingCardFragment()
    {
        kotlin.Lazy v0_2 = new com.yunke.helper.ui.function.fragment.FunctionSendChattingCardFragment$special$$inlined$viewModels$default$1(this);
        this.f = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel), new com.yunke.helper.ui.function.fragment.FunctionSendChattingCardFragment$special$$inlined$viewModels$default$2(v0_2), new com.yunke.helper.ui.function.fragment.FunctionSendChattingCardFragment$special$$inlined$viewModels$default$3(v0_2, this));
        return;
    }

    public static final synthetic java.util.ArrayList q(com.yunke.helper.ui.function.fragment.FunctionSendChattingCardFragment p0, String p1)
    {
        return p0.s(p1);
    }

    public static final synthetic com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel r(com.yunke.helper.ui.function.fragment.FunctionSendChattingCardFragment p0)
    {
        return p0.t();
    }

    private final java.util.ArrayList s(String p10)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.HashSet v1_1 = new java.util.HashSet();
        java.util.Iterator v2_1 = new String[0];
        String[] v10_3 = ((String[]) kotlin.text.StringsKt.split$default(p10, new String[] {","}), 0, 0, 6, 0).toArray(v2_1));
        java.util.Iterator v2_3 = com.yunke.common.utils.b0.h("key_wechat_friend_label", "");
        new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(v2_3)) {
            java.util.Iterator v2_4 = new com.google.gson.Gson().fromJson(v2_3, new com.yunke.helper.ui.function.fragment.FunctionSendChattingCardFragment$getPeople$1().getType());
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

    private final com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel t()
    {
        return ((com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel) this.f.getValue());
    }

    private final void u()
    {
        java.util.List v1_8 = com.yunke.common.utils.b0.h("key_card_send_friend", "");
        int v3 = 0;
        if (!android.text.TextUtils.isEmpty(v1_8)) {
            java.util.List v1_4 = com.yunke.util.GsonUtils.a.a(v1_8, com.yunke.common.net.entity.OperationCacheEntity);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_4, "null cannot be cast to non-null type com.yunke.common.net.entity.OperationCacheEntity");
            java.util.List v1_7 = ((com.yunke.common.net.entity.OperationCacheEntity) v1_4);
            com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel v2_1 = this.t();
            Integer v4_0 = v1_7.getMessage();
            if (v4_0 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_0, "it.message ?: \"\"");
            } else {
                v4_0 = "";
            }
            com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel v2_4;
            v2_1.L(v4_0);
            com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel v2_2 = v1_7.getLabelType();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "it.labelType");
            com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel v2_3 = kotlin.text.StringsKt.toIntOrNull(v2_2);
            if (v2_3 == null) {
                v2_4 = 0;
            } else {
                v2_4 = v2_3.intValue();
            }
            this.t().M(v2_4);
            Integer v4_3 = this.t();
            String v5_1 = v1_7.getSplit();
            if (v5_1 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "it.split ?: \"\"");
            } else {
                v5_1 = "";
            }
            v4_3.J(v2_4, v5_1);
            com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel v2_5 = this.t();
            Integer v4_4 = v1_7.getAddStartIndex();
            if (v4_4 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "it.addStartIndex?:\"\"");
            } else {
                v4_4 = "";
            }
            Integer v4_6;
            Integer v4_5 = kotlin.text.StringsKt.toIntOrNull(v4_4);
            if (v4_5 == null) {
                v4_6 = 0;
            } else {
                v4_6 = v4_5.intValue();
            }
            v2_5.P(String.valueOf((v4_6 + 1)));
            com.yunke.helper.ui.function.viewModel.FunctionOnlyViewModel v2_7 = this.t();
            Integer v4_9 = v1_7.getIntervalTime();
            if (v4_9 == null) {
                v4_9 = kotlin.text.StringsKt.toIntOrNull("");
                if (v4_9 == null) {
                    v4_9 = Integer.valueOf(5);
                }
            }
            v2_7.Q(v4_9.toString());
            this.t().N(v1_7.getmSendList());
        }
        int v0_8 = this.e;
        java.util.List v1_1 = 0;
        if (v0_8 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        if (this.t().o().isEmpty()) {
            v3 = 8;
        } else {
        }
        v0_8.layoutBottom.tvResume.setVisibility(v3);
        int v0_1 = this.e;
        if (v0_1 != 0) {
            v1_1 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        java.util.List v1_6;
        if (this.t().o().isEmpty()) {
            v1_6 = 2131232962;
        } else {
            v1_6 = 2131233005;
        }
        v1_1.layoutBottom.tvBtn.setBackgroundResource(v1_6);
        return;
    }

    public void k()
    {
        com.yunke.util.LogUtils.a.c("----onActivityVideoButtonClick---startVideoActivity");
        this.x();
        return;
    }

    public void n()
    {
        this.t().s(this.getArguments());
        this.v();
        android.widget.TextView v0_1 = this.e;
        String v1_1 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.composeInputView.setContent(androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-622986303, 1, new com.yunke.helper.ui.function.fragment.FunctionSendChattingCardFragment$initData$1(this)));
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
        this.u();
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

    public void onClick(android.view.View p10)
    {
        androidx.fragment.app.FragmentActivity v10_19;
        java.util.ArrayList v0_0 = 0;
        if (p10 == null) {
            v10_19 = 0;
        } else {
            v10_19 = Integer.valueOf(p10.getId());
        }
        androidx.fragment.app.FragmentActivity v1_2 = this.e;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        androidx.fragment.app.FragmentActivity v1_7 = v1_2.layoutBottom.clVideo.getId();
        if ((v10_19 == null) || (v10_19.intValue() != v1_7)) {
            androidx.fragment.app.FragmentActivity v1_10 = this.e;
            if (v1_10 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_10 = 0;
            }
            androidx.fragment.app.FragmentActivity v1_13 = v1_10.layoutBottom.tvBtn.getId();
            if ((v10_19 == null) || (v10_19.intValue() != v1_13)) {
                androidx.fragment.app.FragmentActivity v1_6 = this.e;
                if (v1_6 != null) {
                    v0_0 = v1_6;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                java.util.ArrayList v0_5 = v0_0.layoutBottom.tvResume.getId();
                if ((v10_19 != null) && ((v10_19.intValue() == v0_5) && (com.yunke.helper.f0.a()))) {
                    if (com.yunke.common.utils.b0.n()) {
                        java.util.ArrayList v0_6 = this.requireActivity();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "requireActivity()");
                        if (com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.i(v0_6)) {
                            androidx.fragment.app.FragmentActivity v10_15 = new com.lxj.xpopup.XPopup$Builder(this.requireContext());
                            String v2_3 = this.requireContext();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "requireContext()");
                            v10_15.r(new com.yunke.helper.dialog.AiDefaultDialog(v2_3, "继续执行上一次任务", "将从上一次中断处继续执行，任务的设置条件和发送内容均使用上一次", "取消", "确定").a0(new com.yunke.helper.ui.function.fragment.FunctionSendChattingCardFragment$onClick$1(this))).P();
                        }
                    } else {
                        new com.yunke.helper.r0(this.requireActivity()).show();
                        return;
                    }
                }
            } else {
                if (com.yunke.helper.f0.a()) {
                    if (com.yunke.common.utils.b0.n()) {
                        androidx.fragment.app.FragmentActivity v1_14 = this.requireActivity();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_14, "requireActivity()");
                        if (com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.i(v1_14)) {
                            androidx.fragment.app.FragmentActivity v10_28 = ((String) this.t().k().get(Integer.valueOf(this.t().n())));
                            if (v10_28 == null) {
                                v10_28 = "";
                            }
                            String v4_2 = v10_28;
                            if ((this.t().n() <= 0) || (v4_2.length() != 0)) {
                                androidx.fragment.app.FragmentActivity v10_35;
                                androidx.fragment.app.FragmentActivity v10_34 = kotlin.text.StringsKt.toIntOrNull(this.t().h());
                                androidx.fragment.app.FragmentActivity v1_18 = 0;
                                if (v10_34 == null) {
                                    v10_35 = 0;
                                } else {
                                    v10_35 = v10_34.intValue();
                                }
                                String v2_0 = 1;
                                if (v10_35 > null) {
                                    v1_18 = (v10_35 - 1);
                                }
                                androidx.fragment.app.FragmentActivity v10_39;
                                int v6_1 = v1_18;
                                androidx.fragment.app.FragmentActivity v10_38 = kotlin.text.StringsKt.toIntOrNull(this.t().i());
                                if (v10_38 == null) {
                                    v10_39 = 5;
                                } else {
                                    v10_39 = v10_38.intValue();
                                }
                                androidx.fragment.app.FragmentActivity v10_3;
                                int v3_0;
                                int v7 = v10_39;
                                this.w(v4_2, String.valueOf(v6_1), String.valueOf(v7));
                                androidx.fragment.app.FragmentActivity v10_2 = this.t().n();
                                if (v10_2 == null) {
                                    v2_0 = 2;
                                    v10_3 = 3;
                                    v3_0 = v2_0;
                                } else {
                                    if (v10_2 == 1) {
                                    } else {
                                        v10_3 = 3;
                                        v3_0 = 3;
                                    }
                                }
                                androidx.fragment.app.FragmentActivity v1_3 = this.requireActivity();
                                String v2_2 = this.t().m();
                                if (v3_0 == v10_3) {
                                    v0_0 = this.s(v4_2);
                                }
                                if (com.yunke.helper.task.m4.M2(v1_3, v2_2, v3_0, v4_2, v0_0, v6_1, v7, 0)) {
                                    this.requireActivity().finish();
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
            return;
        } else {
            this.x();
            return;
        }
    }

    public final void p(androidx.compose.runtime.Composer p12, int p13)
    {
        androidx.compose.runtime.Composer v7_2 = p12.startRestartGroup(-2028981508);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-2028981508, p13, -1, "com.yunke.helper.ui.function.fragment.FunctionSendChattingCardFragment.ComposeInputSection (FunctionSendChattingCardFragment.kt:82)");
        }
        v7_2.startReplaceableGroup(-483455358);
        androidx.compose.runtime.ScopeUpdateScope v12_1 = androidx.compose.ui.Modifier.Companion;
        com.yunke.helper.ui.function.fragment.FunctionSendChattingCardFragment$ComposeInputSection$2 v0_6 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), v7_2, 0);
        v7_2.startReplaceableGroup(-1323940314);
        String v1_15 = ((androidx.compose.ui.unit.Density) v7_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        String v3_8 = ((androidx.compose.ui.unit.LayoutDirection) v7_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        String v4_11 = ((androidx.compose.ui.platform.ViewConfiguration) v7_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        com.yunke.helper.ui.function.fragment.FunctionSendChattingCardFragment$ComposeInputSection$1$5 v5_6 = androidx.compose.ui.node.ComposeUiNode.Companion;
        int v6_2 = v5_6.getConstructor();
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
        androidx.compose.runtime.Updater.set-impl(v6_3, v0_6, v5_6.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v6_3, v1_15, v5_6.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v6_3, v3_8, v5_6.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v6_3, v4_11, v5_6.getSetViewConfiguration());
        v7_2.enableReusing();
        v8_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v7_2)), v7_2, Integer.valueOf(0));
        v7_2.startReplaceableGroup(2058660585);
        com.yunke.helper.compose.components.FunctionOnlyTabKt.FunctionOnlyTab("可用数量", this.t().r(), 0, v7_2, 6, 4);
        com.yunke.helper.ui.function.fragment.FunctionSendChattingCardFragment$ComposeInputSection$2 v0_14 = com.yunke.helper.compose.theme.AppDimensions.a;
        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v12_1, v0_14.Se()), v7_2, 6);
        int v6_0 = v7_2;
        com.yunke.helper.compose.components.FunctionSmallEditKt.FunctionSmallEdit("设置留言", "在此设置留言信息", this.t().m(), new com.yunke.helper.ui.function.fragment.FunctionSendChattingCardFragment$ComposeInputSection$1$1(this), 0, v6_0, 54, 16);
        androidx.compose.runtime.Composer v7_1 = v6_0;
        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v12_1, v0_14.Se()), v7_1, 6);
        String v1_4 = this.t().n();
        String v2_2 = new com.yunke.helper.ui.function.fragment.FunctionSendChattingCardFragment$ComposeInputSection$1$2(this);
        String v3_3 = ((String) this.t().k().get(Integer.valueOf(this.t().n())));
        if (v3_3 == null) {
            v3_3 = "";
        }
        com.yunke.helper.compose.components.FunctionLabelKt.FunctionLabel(v1_4, v2_2, v3_3, new com.yunke.helper.ui.function.fragment.FunctionSendChattingCardFragment$ComposeInputSection$1$3(this), 0, 0, v7_1, 24576, 32);
        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v12_1, v0_14.Se()), v7_1, 6);
        com.yunke.helper.compose.components.FunctionStartIndexKt.FunctionStartIndex(0, 0, "个好友开始发送", this.t().h(), new com.yunke.helper.ui.function.fragment.FunctionSendChattingCardFragment$ComposeInputSection$1$4(this), 0, v7_1, 384, 35);
        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v12_1, v0_14.Se()), v7_1, 6);
        com.yunke.helper.compose.components.FunctionStartIndexKt.FunctionStartIndex("设置间隔时间", "每批次间隔", "秒", this.t().i(), new com.yunke.helper.ui.function.fragment.FunctionSendChattingCardFragment$ComposeInputSection$1$5(this), 0, v7_1, 438, 32);
        v7_1.endReplaceableGroup();
        v7_1.endNode();
        v7_1.endReplaceableGroup();
        v7_1.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v12_5 = v7_1.endRestartGroup();
        if (v12_5 != null) {
            v12_5.updateScope(new com.yunke.helper.ui.function.fragment.FunctionSendChattingCardFragment$ComposeInputSection$2(this, p13));
            return;
        } else {
            return;
        }
    }

    public final void v()
    {
        this.t().p().observe(this, new com.yunke.helper.ui.function.fragment.FunctionSendChattingCardFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionSendChattingCardFragment$initLiveData$1(this)));
        this.t().q().observe(this, new com.yunke.helper.ui.function.fragment.FunctionSendChattingCardFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionSendChattingCardFragment$initLiveData$2(this)));
        return;
    }

    public final void w(String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "labelText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "startIndex");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "time");
        com.yunke.common.net.entity.OperationCacheEntity v0_4 = new com.yunke.common.net.entity.OperationCacheEntity();
        v0_4.setMessage(this.t().m());
        v0_4.setLabelType(String.valueOf(this.t().n()));
        v0_4.setSplit(p3);
        v0_4.setIntervalTime(p5);
        v0_4.setAddStartIndex(p4);
        com.yunke.common.utils.b0.s("key_card_send_friend", com.yunke.util.GsonUtils.a.d(v0_4));
        return;
    }

    public final void x()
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

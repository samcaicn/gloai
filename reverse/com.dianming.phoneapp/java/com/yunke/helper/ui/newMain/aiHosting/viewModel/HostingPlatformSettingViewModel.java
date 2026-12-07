package com.yunke.helper.ui.newMain.aiHosting.viewModel;
public final class HostingPlatformSettingViewModel extends androidx.lifecycle.ViewModel {
    public static final int g = 8;
    private final java.util.List a;
    private boolean b;
    private final kotlinx.coroutines.flow.MutableStateFlow c;
    private final kotlinx.coroutines.flow.StateFlow d;
    private final kotlinx.coroutines.channels.Channel e;
    private final kotlinx.coroutines.flow.Flow f;

    static HostingPlatformSettingViewModel()
    {
        return;
    }

    public HostingPlatformSettingViewModel()
    {
        this.a = new java.util.ArrayList();
        kotlinx.coroutines.flow.Flow v0_1 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState(0, 0, 0, 0, 0, 31, 0));
        this.c = v0_1;
        this.d = kotlinx.coroutines.flow.FlowKt.asStateFlow(v0_1);
        kotlinx.coroutines.flow.Flow v0_5 = kotlinx.coroutines.channels.ChannelKt.Channel$default(-2, 0, 0, 6, 0);
        this.e = v0_5;
        this.f = kotlinx.coroutines.flow.FlowKt.receiveAsFlow(v0_5);
        return;
    }

    public static final synthetic java.util.List a(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic kotlinx.coroutines.channels.Channel b(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingViewModel p0)
    {
        return p0.e;
    }

    private final com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState g(com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState p22, com.yunke.helper.ui.newMain.aiHosting.viewModel.ReceiveKind p23, boolean p24)
    {
        kotlin.NoWhenBranchMatchedException v0_5 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingViewModel$WhenMappings.b[p23.ordinal()];
        if (v0_5 == 1) {
            return com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState.r(p22, 0, 0, 0, 0, 0, 0, 0, 0, p24, 0, 0, 0, 0, 0, 0, 0, 65279, 0);
        } else {
            if (v0_5 == 2) {
                return com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState.r(p22, 0, 0, 0, 0, 0, 0, 0, 0, 0, p24, 0, 0, 0, 0, 0, 0, 65023, 0);
            } else {
                if (v0_5 == 3) {
                    return com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState.r(p22, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, p24, 0, 0, 0, 0, 0, 64511, 0);
                } else {
                    if (v0_5 == 4) {
                        return com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState.r(p22, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, p24, 0, 0, 0, 0, 63487, 0);
                    } else {
                        if (v0_5 != 5) {
                            throw new kotlin.NoWhenBranchMatchedException();
                        } else {
                            return com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState.r(p22, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, p24, 0, 0, 0, 61439, 0);
                        }
                    }
                }
            }
        }
    }

    private final boolean k(com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState p2, com.yunke.helper.ui.newMain.aiHosting.viewModel.ReceiveKind p3)
    {
        int v3_2 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingViewModel$WhenMappings.b[p3.ordinal()];
        if (v3_2 == 1) {
            return p2.H();
        } else {
            if (v3_2 == 2) {
                return p2.F();
            } else {
                if (v3_2 == 3) {
                    return p2.K();
                } else {
                    if (v3_2 == 4) {
                        return p2.I();
                    } else {
                        if (v3_2 != 5) {
                            throw new kotlin.NoWhenBranchMatchedException();
                        } else {
                            return p2.D();
                        }
                    }
                }
            }
        }
    }

    private final void u(kotlin.jvm.functions.Function1 p11)
    {
        kotlinx.coroutines.flow.MutableStateFlow v0 = this.c;
        do {
            boolean v1_0 = v0.getValue();
            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState v2_0 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState) v1_0);
            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState v3_2 = v2_0.i();
            if (v3_2 != null) {
                com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState v3_1 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState.g(v2_0, 0, 0, 0, 0, ((com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState) p11.invoke(v3_2)), 15, 0);
                if (v3_1 != null) {
                    v2_0 = v3_1;
                }
            }
        } while(!v0.compareAndSet(v1_0, v2_0));
        return;
    }

    public final void c(int p2)
    {
        this.u(new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingViewModel$adjustContextCount$1(p2));
        return;
    }

    public final void d(int p2)
    {
        this.u(new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingViewModel$adjustInterval$1(p2));
        return;
    }

    public final void e()
    {
        kotlinx.coroutines.flow.MutableStateFlow v0 = this.c;
        do {
            boolean v1_1 = v0.getValue();
        } while(!v0.compareAndSet(v1_1, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState.g(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState) v1_1), 0, 0, 0, 0, 0, 7, 0)));
        return;
    }

    public final void f()
    {
        com.yunke.repository.model.MsgReplyConfigsEntity v0_5 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState) this.c.getValue()).i();
        if (v0_5 != null) {
            java.util.List v1_4 = v0_5.T();
            if (v1_4 == null) {
                com.yunke.repository.model.MsgReplyConfigsEntity v0_1 = v0_5.S();
                java.util.List v1_1 = this.a.iterator();
                int v2_0 = 0;
                while (v1_1.hasNext()) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.MsgReplyConfigsEntity) v1_1.next()).getPlatform(), v0_1.getPlatform())) {
                        v2_0++;
                    }
                    if (v2_0 < 0) {
                        this.a.add(v0_1);
                    } else {
                        this.a.set(v2_0, v0_1);
                    }
                    this.e();
                    return;
                }
                v2_0 = -1;
            } else {
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingViewModel$confirmMsgReply$1$1(this, v1_4, 0), 3, 0);
                return;
            }
        } else {
            return;
        }
    }

    public final kotlinx.coroutines.flow.Flow h()
    {
        return this.f;
    }

    public final kotlinx.coroutines.flow.StateFlow i()
    {
        return this.d;
    }

    public final void j(String p12, String p13, String p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "platform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "occlusionStatus");
        if (!this.b) {
            this.b = 1;
            if (p13 != null) {
                java.util.List v2_0 = 0;
                if (kotlin.text.StringsKt.isBlank(p13)) {
                    p13 = 0;
                }
                if (p13 != null) {
                    try {
                        java.util.List v13_3 = kotlin.Result.constructor-impl(((java.util.List) new com.google.gson.Gson().fromJson(p13, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingViewModel$init$2$type$1().getType())));
                    } catch (boolean v0_6) {
                        v13_3 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_6));
                    }
                    if (!kotlin.Result.isFailure-impl(v13_3)) {
                        v2_0 = v13_3;
                    }
                    java.util.List v2_1 = ((java.util.List) v2_0);
                    if (v2_1 != null) {
                        this.a.addAll(v2_1);
                    }
                }
            }
            java.util.List v13_7 = this.c;
            do {
                boolean v0_9 = v13_7.getValue();
                java.util.List v2_3 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState) v0_9);
                String v12_1 = kotlin.text.StringsKt.split$default(p12, new String[] {","}), 0, 0, 6, 0);
                java.util.ArrayList v3_4 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v12_1, 10));
                String v12_2 = v12_1.iterator();
                if (!v12_2.hasNext()) {
                    String v12_4 = new java.util.ArrayList();
                    java.util.ArrayList v3_5 = v3_4.iterator();
                    while (v3_5.hasNext()) {
                        int v5_1 = v3_5.next();
                        if (((String) v5_1).length() > 0) {
                            v12_4.add(v5_1);
                        }
                    }
                    java.util.ArrayList v3_7 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v12_4, 10));
                    String v12_5 = v12_4.iterator();
                    while(true) {
                        int v5_0 = 0;
                        if (!v12_5.hasNext()) {
                            break;
                        }
                        boolean v4_1 = ((String) v12_5.next());
                        int v7_0 = com.yunke.helper.ui.newMain.aiHosting.model.HostingPlatformCatalog.a;
                        int v8_0 = v7_0.c(v4_1);
                        int v7_1 = v7_0.b(v4_1);
                        if ((kotlin.jvm.internal.Intrinsics.areEqual(v4_1, "wechat")) || (kotlin.jvm.internal.Intrinsics.areEqual(v4_1, "qw"))) {
                            v5_0 = 1;
                        }
                        v3_7.add(new com.yunke.helper.ui.newMain.aiHosting.model.HostingPlatformRowUiModel(v4_1, v8_0, v7_1, v5_0));
                    }
                } else {
                    v3_4.add(kotlin.text.StringsKt.trim(((String) v12_2.next())).toString());
                    while (v12_2.hasNext()) {
                    }
                }
            } while(!v13_7.compareAndSet(v0_9, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState.g(v2_3, v3_7, kotlin.jvm.internal.Intrinsics.areEqual(p14, "1"), com.yunke.common.utils.b0.b("key_motorola", 0), 0, 0, 24, 0)));
        }
        return;
    }

    public final void l(int p11, int p12)
    {
        kotlinx.coroutines.flow.MutableStateFlow v0 = this.c;
        do {
            boolean v1_0 = v0.getValue();
            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState v2_1 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState) v1_0);
            if ((p11 != p12) && ((p11 >= 0) && ((p11 < v2_1.k().size()) && ((p12 >= 0) && (p12 < v2_1.k().size()))))) {
                java.util.List v3_4 = kotlin.collections.CollectionsKt.toMutableList(v2_1.k());
                v3_4.add(p12, v3_4.remove(p11));
                v2_1 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState.g(v2_1, v3_4, 0, 0, 0, 0, 30, 0);
            }
        } while(!v0.compareAndSet(v1_0, v2_1));
        return;
    }

    public final void m(String p14)
    {
        boolean v0_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "platformType");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p14, "wechat")) {
            v0_1 = com.yunke.helper.autoTask.AiGetAppSettingUtil.a.C();
        } else {
            v0_1 = com.yunke.helper.autoTask.AiGetAppSettingUtil.a.E();
        }
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState v1_0 = com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState.q;
        String v2 = v1_0.b(p14);
        java.util.Iterator v3_1 = this.a.iterator();
        while (v3_1.hasNext()) {
            com.yunke.repository.model.MsgReplyConfigsEntity v4_1 = v3_1.next();
            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.MsgReplyConfigsEntity) v4_1).getPlatform(), v2)) {
            }
            com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState v10 = v1_0.a(p14, ((com.yunke.repository.model.MsgReplyConfigsEntity) v4_1), v0_1);
            kotlinx.coroutines.flow.MutableStateFlow v14_1 = this.c;
            do {
                boolean v0_3 = v14_1.getValue();
            } while(!v14_1.compareAndSet(v0_3, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState.g(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState) v0_3), 0, 0, 0, 1, v10, 7, 0)));
            return;
        }
        v4_1 = 0;
    }

    public final void n()
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingViewModel$save$1(this, ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState) this.c.getValue()), 0), 3, 0);
        return;
    }

    public final void o(int p2)
    {
        this.u(new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingViewModel$selectChatSplit$1(p2));
        return;
    }

    public final void p()
    {
        this.u(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingViewModel$toggleGroup$1.a);
        return;
    }

    public final void q(com.yunke.helper.ui.newMain.aiHosting.viewModel.GroupModeKind p24)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "kind");
        com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState v3 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState) this.c.getValue()).i();
        if (v3 != null) {
            com.yunke.helper.ui.newMain.aiHosting.viewModel.GroupModeKind v2_1;
            com.yunke.helper.ui.newMain.aiHosting.viewModel.GroupModeKind v2_4 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingViewModel$WhenMappings.a[p24.ordinal()];
            if (v2_4 == 1) {
                v2_1 = com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState.r(v3, 0, 0, 0, 0, (v3.u() ^ 1), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65519, 0);
            } else {
                if (v2_4 == 2) {
                    v2_1 = com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState.r(v3, 0, 0, 0, 0, 0, (v3.v() ^ 1), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65503, 0);
                } else {
                    if (v2_4 == 3) {
                        v2_1 = com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState.r(v3, 0, 0, 0, 0, 0, 0, (v3.x() ^ 1), 0, 0, 0, 0, 0, 0, 0, 0, 0, 65471, 0);
                    } else {
                        if (v2_4 != 4) {
                            throw new kotlin.NoWhenBranchMatchedException();
                        } else {
                            v2_1 = com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState.r(v3, 0, 0, 0, 0, 0, 0, 0, (v3.w() ^ 1), 0, 0, 0, 0, 0, 0, 0, 0, 65407, 0);
                        }
                    }
                }
            }
            com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState v4_0 = v2_1;
            if (v4_0.R()) {
                v4_0 = com.yunke.helper.ui.newMain.aiHosting.model.MsgReplyFormState.r(v4_0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65343, 0);
            }
            if ((p24 == com.yunke.helper.ui.newMain.aiHosting.viewModel.GroupModeKind.d) && ((!v3.w()) && (v4_0.w()))) {
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingViewModel$toggleGroupMode$1(this, 0), 3, 0);
            }
            this.u(new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingViewModel$toggleGroupMode$2(v4_0));
            return;
        } else {
            return;
        }
    }

    public final void r()
    {
        kotlinx.coroutines.flow.MutableStateFlow v0 = this.c;
        do {
            boolean v1_1 = v0.getValue();
            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState v2_2 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState) v1_1);
        } while(!v0.compareAndSet(v1_1, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState.g(v2_2, 0, (v2_2.j() ^ 1), 0, 0, 0, 29, 0)));
        return;
    }

    public final void s(com.yunke.helper.ui.newMain.aiHosting.viewModel.ReceiveKind p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "kind");
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingViewModel$toggleReceive$2 v0_6 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState) this.c.getValue()).i();
        if (v0_6 != null) {
            int v1_0 = this.k(v0_6, p11);
            if ((v0_6.M() != 1) || (v1_0 == 0)) {
                this.u(new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingViewModel$toggleReceive$2(this.g(v0_6, p11, (v1_0 ^ 1))));
                return;
            } else {
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingViewModel$toggleReceive$1(this, 0), 3, 0);
                return;
            }
        } else {
            return;
        }
    }

    public final void t()
    {
        this.u(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingViewModel$toggleSingle$1.a);
        return;
    }
}

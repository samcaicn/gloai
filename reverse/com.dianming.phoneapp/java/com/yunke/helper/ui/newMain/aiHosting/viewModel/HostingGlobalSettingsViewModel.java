package com.yunke.helper.ui.newMain.aiHosting.viewModel;
public final class HostingGlobalSettingsViewModel extends androidx.lifecycle.ViewModel {
    private static final com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel$Companion f = None;
    public static final int g = 0;
    private static final String h = "10000";
    private final com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository a;
    private final kotlinx.coroutines.flow.MutableStateFlow b;
    private final kotlinx.coroutines.flow.StateFlow c;
    private final kotlinx.coroutines.channels.Channel d;
    private final kotlinx.coroutines.flow.Flow e;

    static HostingGlobalSettingsViewModel()
    {
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel.f = new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel$Companion(0);
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel.g = 8;
        return;
    }

    public HostingGlobalSettingsViewModel()
    {
        void v0_1 = ;
v0_1.a = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository();
        kotlinx.coroutines.flow.Flow v1_1 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 8191, 0));
        v0_1.b = v1_1;
        v0_1.c = kotlinx.coroutines.flow.FlowKt.asStateFlow(v1_1);
        kotlinx.coroutines.flow.Flow v1_5 = kotlinx.coroutines.channels.ChannelKt.Channel$default(-2, 0, 0, 6, 0);
        v0_1.d = v1_5;
        v0_1.e = kotlinx.coroutines.flow.FlowKt.receiveAsFlow(v1_5);
        v0_1.o();
        return;
    }

    private final java.util.List E(java.util.List p15)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(p15, 10));
        java.util.Iterator v15_1 = p15.iterator();
        while (v15_1.hasNext()) {
            com.yunke.helper.ui.newMain.aiHosting.model.HostingTaskUiModel v1_2 = ((com.yunke.helper.ui.newMain.aiHosting.model.HostingTaskUiModel) v15_1.next());
            v0_1.add(new com.yunke.repository.model.GetEnterpriseHostingListModel(v1_2.g(), v1_2.h(), 0, v1_2.f(), 0, 0, 0, 1, 0, 372, 0));
        }
        return v0_1;
    }

    private final void F(String p7)
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel$toast$1(this, p7, 0), 3, 0);
        return;
    }

    public static final synthetic void a(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel p0, com.yunke.common.net.request.hosting.HostingV2ConfigEntity p1)
    {
        p0.h(p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository b(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic kotlinx.coroutines.channels.Channel c(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel p0)
    {
        return p0.d;
    }

    public static final synthetic kotlinx.coroutines.flow.MutableStateFlow d(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel p0)
    {
        return p0.b;
    }

    public static final synthetic void e(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel p0)
    {
        p0.p();
        return;
    }

    public static final synthetic void f(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel p0)
    {
        p0.q();
        return;
    }

    public static final synthetic void g(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel p0, String p1)
    {
        p0.F(p1);
        return;
    }

    private final void h(com.yunke.common.net.request.hosting.HostingV2ConfigEntity p20)
    {
        kotlinx.coroutines.flow.MutableStateFlow v1 = this.b;
        do {
            boolean v2_0 = v1.getValue();
            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState v3_1 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState) v2_0);
            int v4_0 = p20.getWorkEnd();
            if (kotlin.text.StringsKt.isBlank(v4_0)) {
                v4_0 = v3_1.A();
            }
            String v5_0 = p20.getRobotId();
            String v6 = p20.getRobotName();
            if (kotlin.text.StringsKt.isBlank(v6)) {
                v6 = 0;
            }
            if (v6 == null) {
                v6 = "未设置";
            }
            String v7_1 = p20.getWorkStart();
            if (kotlin.text.StringsKt.isBlank(v7_1)) {
                v7_1 = v3_1.B();
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(v4_0, "00:00")) {
                v4_0 = "次日00:00";
            }
        } while(!v1.compareAndSet(v2_0, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState.o(v3_1, 1, v5_0, v6, v7_1, v4_0, com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration.c.a(p20.getIdleTime()), this.x(p20), 0, 0, 0, 0, 0, 0, 8064, 0)));
        return;
    }

    private final void o()
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel$loadConfig$1(this, 0), 3, 0);
        return;
    }

    private final void p()
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel$loadMultiOpenGroups$1(this, 0), 3, 0);
        return;
    }

    private final void q()
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel$loadMultiOpenPlatforms$1(this, 0), 3, 0);
        return;
    }

    private final java.util.List x(com.yunke.common.net.request.hosting.HostingV2ConfigEntity p10)
    {
        java.util.Iterator v0_0 = p10.getHostingFuncs();
        if (v0_0 == null) {
            v0_0 = kotlin.collections.CollectionsKt.emptyList();
        }
        java.util.ArrayList v1_8 = new java.util.ArrayList();
        java.util.Iterator v0_4 = v0_0.iterator();
        while (v0_4.hasNext()) {
            java.util.ArrayList v2_2 = v0_4.next();
            if (!kotlin.text.StringsKt.isBlank(((com.yunke.repository.model.GetEnterpriseHostingListModel) v2_2).getId())) {
                v1_8.add(v2_2);
            }
        }
        java.util.Iterator v0_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v1_8, 10));
        java.util.ArrayList v1_0 = v1_8.iterator();
        while (v1_0.hasNext()) {
            Object v3_7 = ((com.yunke.repository.model.GetEnterpriseHostingListModel) v1_0.next());
            v0_2.add(new com.yunke.helper.ui.newMain.aiHosting.model.HostingTaskUiModel(v3_7.getId(), v3_7.getName(), v3_7.getIcon()));
        }
        java.util.List v10_1 = p10.getHostingFuncIds();
        if (v10_1 == null) {
            v10_1 = "";
        }
        java.util.List v10_3 = kotlin.text.StringsKt.split$default(v10_1, new String[] {","}), 0, 0, 6, 0);
        java.util.ArrayList v1_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v10_3, 10));
        java.util.List v10_4 = v10_3.iterator();
        while (v10_4.hasNext()) {
            v1_2.add(kotlin.text.StringsKt.trim(((String) v10_4.next())).toString());
        }
        java.util.List v10_6 = new java.util.ArrayList();
        java.util.ArrayList v1_3 = v1_2.iterator();
        while (v1_3.hasNext()) {
            Object v3_1 = v1_3.next();
            if (((String) v3_1).length() > 0) {
                v10_6.add(v3_1);
            }
        }
        if (!v10_6.isEmpty()) {
            java.util.ArrayList v2_5 = new java.util.LinkedHashMap(kotlin.ranges.RangesKt.coerceAtLeast(kotlin.collections.MapsKt.mapCapacity(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_2, 10)), 16));
            java.util.ArrayList v1_10 = v0_2.iterator();
            while (v1_10.hasNext()) {
                Object v3_0 = v1_10.next();
                v2_5.put(((com.yunke.helper.ui.newMain.aiHosting.model.HostingTaskUiModel) v3_0).g(), v3_0);
            }
            java.util.ArrayList v1_12 = new java.util.ArrayList();
            Object v3_20 = v10_6.iterator();
            while (v3_20.hasNext()) {
                boolean v4_2 = ((com.yunke.helper.ui.newMain.aiHosting.model.HostingTaskUiModel) v2_5.get(((String) v3_20.next())));
                if (v4_2) {
                    v1_12.add(v4_2);
                }
            }
            java.util.ArrayList v2_7 = new java.util.ArrayList();
            java.util.Iterator v0_3 = v0_2.iterator();
            while (v0_3.hasNext()) {
                Object v3_22 = v0_3.next();
                if (!kotlin.collections.CollectionsKt.toSet(v10_6).contains(((com.yunke.helper.ui.newMain.aiHosting.model.HostingTaskUiModel) v3_22).g())) {
                    v2_7.add(v3_22);
                }
            }
            return kotlin.collections.CollectionsKt.plus(v1_12, v2_7);
        } else {
            return v0_2;
        }
    }

    public final void A()
    {
        kotlinx.coroutines.flow.MutableStateFlow v1 = this.b;
        do {
            boolean v2_1 = v1.getValue();
        } while(!v1.compareAndSet(v2_1, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState.o(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState) v2_1), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 7167, 0)));
        this.p();
        return;
    }

    public final void B()
    {
        kotlinx.coroutines.flow.MutableStateFlow v1 = this.b;
        do {
            boolean v2_1 = v1.getValue();
        } while(!v1.compareAndSet(v2_1, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState.o(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState) v2_1), 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 7679, 0)));
        return;
    }

    public final void C()
    {
        if (!((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState) this.b.getValue()).q()) {
            kotlinx.coroutines.flow.MutableStateFlow v1_4 = this.b;
            do {
                boolean v2_0 = v1_4.getValue();
            } while(!v1_4.compareAndSet(v2_0, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState.o(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState) v2_0), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 4095, 0)));
        }
        return;
    }

    public final String D()
    {
        return com.yunke.util.GsonUtils.a.d(this.E(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState) this.b.getValue()).z()));
    }

    public final void G(String p33, com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenAccountUiModel p34)
    {
        String v1_0 = p33;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p33, "category");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p34, "account");
        int v3_5 = p34.k();
        if ((v3_5 == 1) || (v3_5 == 2)) {
            this.F("此账号获取异常，请更新账号数据后重试");
            return;
        } else {
            if (v3_5 == 3) {
                this.F("请更新账号数据");
                return;
            } else {
                if (v3_5 == 4) {
                    this.F("请先安装app");
                    return;
                } else {
                    if (!p34.n()) {
                        int v3_2 = p34.m();
                        int v9 = (v3_2 ^ 1);
                        kotlinx.coroutines.flow.MutableStateFlow v14 = this.b;
                        while(true) {
                            kotlinx.coroutines.CoroutineScope v15_0 = v14.getValue();
                            int v16_1 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState) v15_0);
                            com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenAccountUiModel v5_7 = v16_1.t();
                            int v7_1 = 10;
                            int v6_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v5_7, 10));
                            int v17_0 = v5_7.iterator();
                            if (!v17_0.hasNext()) {
                                if (!v14.compareAndSet(v15_0, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState.o(v16_1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v6_2, 0, 6143, 0))) {
                                    v1_0 = p33;
                                } else {
                                    kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel$toggleMultiOpenAccount$2(this, p34, v9, 0), 3, 0);
                                    return;
                                }
                            } else {
                                int v4_0;
                                int v25_0;
                                com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenGroupUiModel v18_0 = ((com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenGroupUiModel) v17_0.next());
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v18_0.h(), v1_0)) {
                                    break;
                                }
                                com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenAccountUiModel v5_12 = v18_0.g();
                                int v8_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v5_12, v7_1));
                                int v19_0 = v5_12.iterator();
                                while (v19_0.hasNext()) {
                                    int v4_1;
                                    int v25_1;
                                    String v1_3;
                                    com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenAccountUiModel v5_4 = ((com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenAccountUiModel) v19_0.next());
                                    if (v5_4.l() != p34.l()) {
                                        v4_1 = v6_2;
                                        v25_1 = v7_1;
                                        v1_3 = v8_1;
                                    } else {
                                        v25_1 = v7_1;
                                        v1_3 = v8_1;
                                        v4_1 = v6_2;
                                        v5_4 = com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenAccountUiModel.h(v5_4, 0, 0, 0, v9, 0, 0, 55, 0);
                                    }
                                    v1_3.add(v5_4);
                                    v8_1 = v1_3;
                                    v6_2 = v4_1;
                                    v7_1 = v25_1;
                                    String v1 = p33;
                                }
                                int v6_0;
                                v4_0 = v6_2;
                                v25_0 = v7_1;
                                String v1_1 = v8_1;
                                com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenAccountUiModel v5_1 = v18_0.j();
                                if (v3_2 != 0) {
                                    v6_0 = -1;
                                } else {
                                    v6_0 = 1;
                                }
                                v18_0 = com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenGroupUiModel.f(v18_0, 0, 0, (v5_1 + v6_0), v1_1, 3, 0);
                                v4_0.add(v18_0);
                                v1_0 = p33;
                                v6_2 = v4_0;
                                v7_1 = v25_0;
                                while (v17_0.hasNext()) {
                                }
                            }
                        }
                        v4_0 = v6_2;
                        v25_0 = v7_1;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public final void i()
    {
        com.yunke.common.utils.b0.p("KEY_GET_MORE_APP_INFO", 1);
        this.k();
        return;
    }

    public final boolean j(String p21, String p22)
    {
        String v5 = p21;
        String v6 = p22;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "start");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "end");
        if (com.yunke.helper.ui.newMain.aiHosting.model.WorkTimeOptions.a.c(p21, p22)) {
            int v1_0 = this.b;
            while(true) {
                int v2_0 = v1_0.getValue();
                com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel v0_3 = v1_0;
                if (v0_3.compareAndSet(v2_0, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState.o(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState) v2_0), 0, 0, 0, v5, v6, 0, 0, 0, 0, 0, 0, 0, 0, 7655, 0))) {
                    break;
                }
                v5 = p21;
                v6 = p22;
                v1_0 = v0_3;
            }
            return 1;
        } else {
            return 0;
        }
    }

    public final void k()
    {
        kotlinx.coroutines.flow.MutableStateFlow v1 = this.b;
        do {
            boolean v2_1 = v1.getValue();
        } while(!v1.compareAndSet(v2_1, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState.o(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState) v2_1), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, kotlin.collections.CollectionsKt.emptyList(), 0, 5119, 0)));
        this.q();
        return;
    }

    public final void l()
    {
        kotlinx.coroutines.flow.MutableStateFlow v1 = this.b;
        do {
            boolean v2_1 = v1.getValue();
        } while(!v1.compareAndSet(v2_1, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState.o(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState) v2_1), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 7679, 0)));
        return;
    }

    public final kotlinx.coroutines.flow.Flow m()
    {
        return this.e;
    }

    public final kotlinx.coroutines.flow.StateFlow n()
    {
        return this.c;
    }

    public final void r(int p22, int p23)
    {
        if (p22 != p23) {
            kotlinx.coroutines.flow.MutableStateFlow v3 = this.b;
            do {
                boolean v4_1 = v3.getValue();
                com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState v5_0 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState) v4_1);
                java.util.List v12 = kotlin.collections.CollectionsKt.toMutableList(v5_0.z());
                if ((p22 >= 0) && ((p22 < v12.size()) && ((p23 >= 0) && (p23 < v12.size())))) {
                    v12.add(p23, v12.remove(p22));
                    v5_0 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState.o(v5_0, 0, 0, 0, 0, 0, 0, v12, 0, 0, 0, 0, 0, 0, 8127, 0);
                }
            } while(!v3.compareAndSet(v4_1, v5_0));
        }
        return;
    }

    public final void s()
    {
        kotlinx.coroutines.flow.MutableStateFlow v1 = this.b;
        do {
            boolean v2_1 = v1.getValue();
        } while(!v1.compareAndSet(v2_1, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState.o(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState) v2_1), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0)));
        return;
    }

    public final void t()
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel$onAccountsCollected$1(this, 0), 3, 0);
        return;
    }

    public final void u(String p21, String p22)
    {
        String v3 = p21;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "robotId");
        String v4 = p22;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "robotName");
        if (!kotlin.text.StringsKt.isBlank(p22)) {
            kotlinx.coroutines.flow.MutableStateFlow v1_0 = this.b;
            while(true) {
                int v2_0 = v1_0.getValue();
                com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel v0_2 = v1_0;
                if (v0_2.compareAndSet(v2_0, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState.o(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState) v2_0), 0, v3, v4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 8185, 0))) {
                    break;
                }
                v3 = p21;
                v4 = p22;
                v1_0 = v0_2;
            }
        }
        return;
    }

    public final void v(String p21)
    {
        if ((p21 != null) && (!kotlin.text.StringsKt.isBlank(p21))) {
            kotlinx.coroutines.flow.MutableStateFlow v0_5;
            kotlinx.coroutines.flow.MutableStateFlow v0_2 = ((java.util.List) new com.google.gson.Gson().fromJson(p21, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel$onTasksChosen$chosen$1$1().getType()));
            if (v0_2 == null) {
                v0_2 = kotlin.collections.CollectionsKt.emptyList();
            }
            v0_5 = kotlin.Result.constructor-impl(v0_2);
            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel v1_0 = kotlin.collections.CollectionsKt.emptyList();
            if (kotlin.Result.isFailure-impl(v0_5)) {
                v0_5 = v1_0;
            }
            kotlinx.coroutines.flow.MutableStateFlow v0_6 = ((java.util.List) v0_5);
            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel v1_3 = new java.util.ArrayList();
            kotlinx.coroutines.flow.MutableStateFlow v0_7 = v0_6.iterator();
            while (v0_7.hasNext()) {
                boolean v2_8 = v0_7.next();
                if (!kotlin.text.StringsKt.isBlank(((com.yunke.repository.model.GetEnterpriseHostingListModel) v2_8).getId())) {
                    v1_3.add(v2_8);
                }
            }
            java.util.ArrayList v11_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v1_3, 10));
            kotlinx.coroutines.flow.MutableStateFlow v0_10 = v1_3.iterator();
            while (v0_10.hasNext()) {
                com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel v1_9 = ((com.yunke.repository.model.GetEnterpriseHostingListModel) v0_10.next());
                v11_1.add(new com.yunke.helper.ui.newMain.aiHosting.model.HostingTaskUiModel(v1_9.getId(), v1_9.getName(), v1_9.getIcon()));
            }
            kotlinx.coroutines.flow.MutableStateFlow v0_11 = this.b;
            do {
                boolean v2_3 = v0_11.getValue();
            } while(!v0_11.compareAndSet(v2_3, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState.o(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState) v2_3), 0, 0, 0, 0, 0, 0, v11_1, 0, 0, 0, 0, 0, 0, 8127, 0)));
        }
        return;
    }

    public final void w(String p21)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "taskId");
        kotlinx.coroutines.flow.MutableStateFlow v2 = this.b;
        do {
            boolean v3_1 = v2.getValue();
            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState v4_2 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState) v3_1);
            int v5_0 = v4_2.z();
            java.util.ArrayList v11_1 = new java.util.ArrayList();
            int v5_1 = v5_0.iterator();
            if (!v5_1.hasNext()) {
            } else {
                int v6_2 = v5_1.next();
                if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.ui.newMain.aiHosting.model.HostingTaskUiModel) v6_2).g(), p21)) {
                    v11_1.add(v6_2);
                    while (v5_1.hasNext()) {
                    }
                }
            }
        } while(!v2.compareAndSet(v3_1, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState.o(v4_2, 0, 0, 0, 0, 0, 0, v11_1, 0, 0, 0, 0, 0, 0, 8127, 0)));
        return;
    }

    public final void y()
    {
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState v1_2 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState) this.b.getValue());
        if (!v1_2.w()) {
            if (v1_2.r()) {
                if (!kotlin.text.StringsKt.isBlank(v1_2.v())) {
                    kotlinx.coroutines.flow.MutableStateFlow v2_2 = this.b;
                    do {
                        boolean v4_0 = v2_2.getValue();
                    } while(!v2_2.compareAndSet(v4_0, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState.o(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState) v4_0), 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 7935, 0)));
                    kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel$saveSettings$4(this, v1_2, 0), 3, 0);
                    return;
                } else {
                    kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel$saveSettings$2(this, 0), 3, 0);
                    return;
                }
            } else {
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel$saveSettings$1(this, 0), 3, 0);
                return;
            }
        } else {
            return;
        }
    }

    public final void z(com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration p21)
    {
        com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration v7 = p21;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "duration");
        kotlinx.coroutines.flow.MutableStateFlow v1_0 = this.b;
        while(true) {
            Object v4_3;
            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel v0_2;
            int v2_1 = v1_0.getValue();
            int v3_1 = v1_0;
            kotlinx.coroutines.flow.MutableStateFlow v1_1 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState) v2_1);
            if (v1_1.s() != v7) {
                Object v19 = v2_1;
                v0_2 = v3_1;
                v1_1 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsUiState.o(v1_1, 0, 0, 0, 0, 0, v7, 0, 0, 0, 0, 0, 0, 0, 8159, 0);
                v4_3 = v19;
            } else {
                v4_3 = v2_1;
                v0_2 = v3_1;
            }
            if (v0_2.compareAndSet(v4_3, v1_1)) {
                break;
            }
            v7 = p21;
            v1_0 = v0_2;
        }
        return;
    }
}

package com.yunke.helper.ui.newMain.aiHosting.viewModel;
public final class HostingTaskChooseViewModel extends androidx.lifecycle.ViewModel {
    private static final com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseViewModel$Companion i;
    public static final int j;
    private static final java.util.List k;
    private static final java.util.Map l;
    private final com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository a;
    private final kotlinx.coroutines.flow.MutableStateFlow b;
    private final kotlinx.coroutines.flow.StateFlow c;
    private final kotlinx.coroutines.channels.Channel d;
    private final kotlinx.coroutines.flow.Flow e;
    private final java.util.LinkedHashMap f;
    private java.util.List g;
    private boolean h;

    static HostingTaskChooseViewModel()
    {
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseViewModel.i = new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseViewModel$Companion(0);
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseViewModel.j = 8;
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseViewModel.k = kotlin.collections.CollectionsKt.listOf(new String[] {"wechat", "tiktok", "xhs"}));
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseViewModel.l = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("186", "key_auto_wechat_video_comment_setting"), kotlin.TuplesKt.to("187", "key_auto_tiktok_video_comment_setting"), kotlin.TuplesKt.to("188", "key_auto_xhs_video_comment_setting")}));
        return;
    }

    public HostingTaskChooseViewModel()
    {
        this.a = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository();
        java.util.List v0_11 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseUiState(0, 1, 0));
        this.b = v0_11;
        this.c = kotlinx.coroutines.flow.FlowKt.asStateFlow(v0_11);
        java.util.List v0_3 = kotlinx.coroutines.channels.ChannelKt.Channel$default(-2, 0, 0, 6, 0);
        this.d = v0_3;
        this.e = kotlinx.coroutines.flow.FlowKt.receiveAsFlow(v0_3);
        this.f = new java.util.LinkedHashMap();
        this.g = kotlin.collections.CollectionsKt.emptyList();
        return;
    }

    public static final synthetic void a(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseViewModel p0, java.util.List p1)
    {
        p0.d(p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository b(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic kotlinx.coroutines.channels.Channel c(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseViewModel p0)
    {
        return p0.d;
    }

    private final void d(java.util.List p15)
    {
        kotlinx.coroutines.flow.MutableStateFlow v0_0 = this.g;
        boolean v1_5 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_0, 10));
        kotlinx.coroutines.flow.MutableStateFlow v0_5 = v0_0.iterator();
        while (v0_5.hasNext()) {
            v1_5.add(((com.yunke.repository.model.GetEnterpriseHostingListModel) v0_5.next()).getId());
        }
        kotlinx.coroutines.flow.MutableStateFlow v0_1 = kotlin.collections.CollectionsKt.toSet(v1_5);
        boolean v1_2 = new java.util.ArrayList();
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseUiState v3_4 = this.g.iterator();
        while (v3_4.hasNext()) {
            java.util.Iterator v4_9 = ((com.yunke.repository.model.GetEnterpriseHostingListModel) v3_4.next());
            java.util.ArrayList v5_0 = p15.iterator();
            while (v5_0.hasNext()) {
                com.yunke.repository.model.GetEnterpriseHostingListModel v6_1 = v5_0.next();
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.GetEnterpriseHostingListModel) v6_1).getId(), v4_9.getId())) {
                }
                com.yunke.repository.model.GetEnterpriseHostingListModel v6_2 = ((com.yunke.repository.model.GetEnterpriseHostingListModel) v6_1);
                if (v6_2 != null) {
                    v6_2.setSelected(1);
                    v1_2.add(v6_2);
                }
                java.util.List v15_1 = p15.iterator();
                while (v15_1.hasNext()) {
                    com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseUiState v3_12 = ((com.yunke.repository.model.GetEnterpriseHostingListModel) v15_1.next());
                    if (!v0_1.contains(v3_12.getId())) {
                        v3_12.setSelected(0);
                        v1_2.add(v3_12);
                    }
                }
                java.util.List v15_3 = com.yunke.helper.autoTask.AiTaskAutoUtil.a.k(v1_2);
                this.f.clear();
                if (v15_3 != null) {
                    kotlinx.coroutines.flow.MutableStateFlow v0_3 = v15_3.iterator();
                    while (v0_3.hasNext()) {
                        boolean v1_8 = ((com.yunke.repository.model.GetEnterpriseHostingListModel) v0_3.next());
                        this.f.put(v1_8.getId(), v1_8);
                    }
                }
                kotlinx.coroutines.flow.MutableStateFlow v0_4 = this.b;
                do {
                    java.util.Iterator v4_2;
                    boolean v1_4 = v0_4.getValue();
                    com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseUiState v3_8 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseUiState) v1_4);
                    if (v15_3 != null) {
                        v4_2 = v15_3;
                    } else {
                        v4_2 = kotlin.collections.CollectionsKt.emptyList();
                    }
                    java.util.ArrayList v5_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v4_2, 10));
                    java.util.Iterator v4_3 = v4_2.iterator();
                    while (v4_3.hasNext()) {
                        com.yunke.repository.model.GetEnterpriseHostingListModel v6_6 = ((com.yunke.repository.model.GetEnterpriseHostingListModel) v4_3.next());
                        v5_2.add(new com.yunke.helper.ui.newMain.aiHosting.model.HostingTaskChooseUiModel(v6_6.getId(), v6_6.getName(), v6_6.getRemark(), v6_6.getIcon(), v6_6.getTaskType(), v6_6.isSelected()));
                    }
                } while(!v0_4.compareAndSet(v1_4, v3_8.b(v5_2)));
                return;
            }
            v6_1 = 0;
        }
    }

    private final void h()
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseViewModel$loadAll$1(this, 0), 3, 0);
        return;
    }

    public final kotlinx.coroutines.flow.Flow e()
    {
        return this.e;
    }

    public final kotlinx.coroutines.flow.StateFlow f()
    {
        return this.c;
    }

    public final void g(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "chosen");
        if (!this.h) {
            this.h = 1;
            this.g = p2;
            this.h();
            return;
        } else {
            return;
        }
    }

    public final void i()
    {
        java.util.Iterator v0_1 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseViewModel.k.iterator();
        while (v0_1.hasNext()) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseViewModel$prefetch$1$1(this, ((String) v0_1.next()), 0), 3, 0);
        }
        return;
    }

    public final java.util.List j()
    {
        java.util.ArrayList v0_5 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseUiState) this.b.getValue()).d();
        java.util.Iterator v1_2 = new java.util.ArrayList();
        java.util.ArrayList v0_6 = v0_5.iterator();
        while (v0_6.hasNext()) {
            com.yunke.repository.model.GetEnterpriseHostingListModel v2_7 = v0_6.next();
            if (((com.yunke.helper.ui.newMain.aiHosting.model.HostingTaskChooseUiModel) v2_7).m()) {
                v1_2.add(v2_7);
            }
        }
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        java.util.Iterator v1_0 = v1_2.iterator();
        while (v1_0.hasNext()) {
            com.yunke.repository.model.GetEnterpriseHostingListModel v2_6 = ((com.yunke.repository.model.GetEnterpriseHostingListModel) this.f.get(((com.yunke.helper.ui.newMain.aiHosting.model.HostingTaskChooseUiModel) v1_0.next()).j()));
            if (v2_6 != null) {
                v0_2.add(v2_6);
            }
        }
        return v0_2;
    }

    public final void k(String p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "id");
        kotlinx.coroutines.flow.MutableStateFlow v2_4 = ((com.yunke.repository.model.GetEnterpriseHostingListModel) this.f.get(p18));
        if (v2_4 != null) {
            if (!v2_4.isSelected()) {
                boolean v3_3 = ((String) com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseViewModel.l.get(v2_4.getTaskType()));
                if (v3_3) {
                    boolean v3_4 = com.yunke.common.utils.b0.h(v3_3, "");
                    if ((!v3_4) || (v3_4.length() == 0)) {
                        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseViewModel$toggle$1(this, 0), 3, 0);
                        return;
                    }
                }
            }
            v2_4.setSelected((v2_4.isSelected() ^ 1));
            kotlinx.coroutines.flow.MutableStateFlow v2_1 = this.b;
            do {
                boolean v3_8 = v2_1.getValue();
                com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseUiState v4_3 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingTaskChooseUiState) v3_8);
                int v5_0 = v4_3.d();
                int v6_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v5_0, 10));
                int v5_1 = v5_0.iterator();
                if (!v5_1.hasNext()) {
                } else {
                    com.yunke.helper.ui.newMain.aiHosting.model.HostingTaskChooseUiModel v8_1 = ((com.yunke.helper.ui.newMain.aiHosting.model.HostingTaskChooseUiModel) v5_1.next());
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v8_1.j(), p18)) {
                        v8_1 = com.yunke.helper.ui.newMain.aiHosting.model.HostingTaskChooseUiModel.h(v8_1, 0, 0, 0, 0, 0, (v8_1.m() ^ 1), 31, 0);
                    }
                    v6_1.add(v8_1);
                    while (v5_1.hasNext()) {
                    }
                }
            } while(!v2_1.compareAndSet(v3_8, v4_3.b(v6_1)));
        }
        return;
    }
}

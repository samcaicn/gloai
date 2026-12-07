package com.yunke.helper.ui.newMain.material.viewModel;
public final class MaterialEditViewModel extends androidx.lifecycle.ViewModel {
    private static final com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$Companion m = None;
    public static final int n = 0;
    public static final String o = "MaterialEditVM";
    public static final long p = 30000;
    public static final long q = 60000;
    public static final long r = 30000;
    public static final long s = 10000;
    public static final int t = 10;
    public static final int u = 600;
    public static final int v = 50;
    public static final int w = 10;
    public static final int x = 10;
    public static final int y = 5;
    private final com.yunke.helper.ui.newMain.material.repository.MaterialRepository a;
    private final kotlinx.coroutines.flow.MutableStateFlow b;
    private final kotlinx.coroutines.flow.StateFlow c;
    private final kotlinx.coroutines.channels.Channel d;
    private final kotlinx.coroutines.flow.Flow e;
    private final kotlinx.coroutines.channels.Channel f;
    private final kotlinx.coroutines.flow.Flow g;
    private boolean h;
    private int i;
    private java.util.List j;
    private kotlin.Triple k;
    private final kotlinx.coroutines.flow.StateFlow l;

    static MaterialEditViewModel()
    {
        com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel.m = new com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$Companion(0);
        com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel.n = 8;
        return;
    }

    public MaterialEditViewModel()
    {
        com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel v0_1 = ;
v0_1.a = new com.yunke.helper.ui.newMain.material.repository.MaterialRepository();
        kotlinx.coroutines.flow.StateFlow v1_1 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(new com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32767, 0));
        v0_1.b = v1_1;
        v0_1.c = kotlinx.coroutines.flow.FlowKt.asStateFlow(v1_1);
        kotlinx.coroutines.flow.Flow v5_1 = kotlinx.coroutines.channels.ChannelKt.Channel$default(-2, 0, 0, 6, 0);
        v0_1.d = v5_1;
        v0_1.e = kotlinx.coroutines.flow.FlowKt.receiveAsFlow(v5_1);
        kotlinx.coroutines.CoroutineScope v2_3 = kotlinx.coroutines.channels.ChannelKt.Channel$default(-2, 0, 0, 6, 0);
        v0_1.f = v2_3;
        v0_1.g = kotlinx.coroutines.flow.FlowKt.receiveAsFlow(v2_3);
        v0_1.j = kotlin.collections.CollectionsKt.emptyList();
        v0_1.l = kotlinx.coroutines.flow.FlowKt.stateIn(kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(new com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$special$$inlined$map$1(v1_1, v0_1)), androidx.lifecycle.ViewModelKt.getViewModelScope(v0_1), kotlinx.coroutines.flow.SharingStarted$Companion.WhileSubscribed$default(kotlinx.coroutines.flow.SharingStarted.Companion, 5000, 0, 2, 0), Boolean.FALSE);
        return;
    }

    private final java.util.List A()
    {
        java.util.ArrayList v0_7 = kotlin.text.StringsKt.lines(((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) this.b.getValue()).u());
        java.util.Iterator v1_0 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_7, 10));
        java.util.ArrayList v0_1 = v0_7.iterator();
        while (v0_1.hasNext()) {
            v1_0.add(kotlin.text.StringsKt.trim(((String) v0_1.next())).toString());
        }
        java.util.ArrayList v0_3 = new java.util.ArrayList();
        java.util.Iterator v1_1 = v1_0.iterator();
        while (v1_1.hasNext()) {
            Object v2_3 = v1_1.next();
            if (((String) v2_3).length() > 0) {
                v0_3.add(v2_3);
            }
        }
        return v0_3;
    }

    private final void H(String p8, com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState p9)
    {
        int v0_0 = p9.z();
        if (v0_0 != 0) {
            int v0_1 = v0_0.intValue();
            if ((v0_1 > 1) && (kotlin.text.StringsKt.isBlank(p9.r()))) {
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$resolveBackfilledGroupName$1(this, v0_1, p8, 0), 3, 0);
            }
        }
        return;
    }

    private final void O(com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState p24, java.util.List p25)
    {
        com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel v1 = this;
        if (!p24.y()) {
            String v2_2 = new java.util.ArrayList();
            java.util.ArrayList v3_1 = new java.util.ArrayList();
            kotlinx.coroutines.channels.Channel v0_0 = p24.w().iterator();
            kotlin.Pair v5_1 = 0;
            while (v0_0.hasNext()) {
                int v6_3 = (v5_1 + 1);
                String v7_5 = ((com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel) v0_0.next());
                kotlin.Pair v5_7 = com.yunke.helper.ui.newMain.material.model.MaterialUiModelsKt.toMsgEntity(v7_5, v5_1);
                java.io.File v10_2 = 0;
                if ((v7_5.p() == com.yunke.helper.ui.newMain.material.model.MaterialMsgType.c) || ((v7_5.m().length() <= 0) || (kotlin.text.StringsKt.startsWith$default(v7_5.m(), "http", 0, 2, 0)))) {
                    v3_1.add(kotlin.TuplesKt.to(v5_7, 0));
                } else {
                    kotlin.Pair v8_10 = android.net.Uri.parse(v7_5.m()).getPath();
                    if (v8_10 != null) {
                        v10_2 = new java.io.File(v8_10);
                    }
                    if (v10_2 != null) {
                        String v7_0;
                        if (v7_5.p() != com.yunke.helper.ui.newMain.material.model.MaterialMsgType.f) {
                            v7_0 = v10_2.getName();
                        } else {
                            v7_0 = v7_5.k();
                        }
                        v2_2.add(kotlin.TuplesKt.to(v10_2, v7_0));
                        v3_1.add(kotlin.TuplesKt.to(v5_7, v7_0));
                    } else {
                        this.d.trySend-JP2dKIU("素材文件已失效，请重新选择");
                        return;
                    }
                }
                v5_1 = v6_3;
            }
            kotlinx.coroutines.channels.Channel v0_2 = this.b;
            while(true) {
                com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState v4_1 = v0_2.getValue();
                if (v0_2.compareAndSet(v4_1, com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState.q(((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) v4_1), 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 32639, 0))) {
                    break;
                }
                v1 = this;
            }
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v1), 0, 0, new com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$submit$2(v1, v2_2, v3_1, p24, p25, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public static final synthetic kotlin.Triple a(com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel p0)
    {
        return p0.k;
    }

    public static final synthetic java.util.List b(com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel p0)
    {
        return p0.j;
    }

    public static final synthetic int c(com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel p0)
    {
        return p0.i;
    }

    public static final synthetic com.yunke.helper.ui.newMain.material.repository.MaterialRepository d(com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic kotlinx.coroutines.channels.Channel e(com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel p0)
    {
        return p0.f;
    }

    public static final synthetic kotlinx.coroutines.channels.Channel f(com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel p0)
    {
        return p0.d;
    }

    public static final synthetic kotlinx.coroutines.flow.MutableStateFlow g(com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel p0)
    {
        return p0.b;
    }

    public static final synthetic void h(com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel p0, String p1, com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState p2)
    {
        p0.H(p1, p2);
        return;
    }

    public static final synthetic void i(com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel p0, kotlin.Triple p1)
    {
        p0.k = p1;
        return;
    }

    public static final synthetic void j(com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel p0, java.util.List p1)
    {
        p0.j = p1;
        return;
    }

    public static final synthetic void k(com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel p0, boolean p1)
    {
        p0.h = p1;
        return;
    }

    public final void B()
    {
        int v1_1 = (this.i + 1);
        this.i = v1_1;
        int v2_1 = this.b;
        do {
            boolean v3_1 = v2_1.getValue();
            kotlinx.coroutines.CoroutineScope v4_0 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) v3_1);
            if (v4_0.t()) {
                v4_0 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState.q(v4_0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16383, 0);
            }
        } while(!v2_1.compareAndSet(v3_1, v4_0));
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$loadGroups$2(this, v1_1, 0), 3, 0);
        return;
    }

    public final void C(int p23, int p24)
    {
        kotlinx.coroutines.flow.MutableStateFlow v2 = this.b;
        do {
            boolean v3_0 = v2.getValue();
            com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState v4_0 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) v3_0);
            java.util.List v5_1 = (p23 + p24);
            if ((p23 >= 0) && ((p23 < v4_0.w().size()) && ((v5_1 >= null) && (v5_1 < v4_0.w().size())))) {
                int v6_5 = kotlin.collections.CollectionsKt.toMutableList(v4_0.w());
                v6_5.add(v5_1, v6_5.remove(p23));
                v4_0 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState.q(v4_0, v6_5, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32766, 0);
            }
        } while(!v2.compareAndSet(v3_0, v4_0));
        return;
    }

    public final void D(com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel p23)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "group");
        kotlinx.coroutines.flow.MutableStateFlow v2 = this.b;
        do {
            boolean v3_1 = v2.getValue();
            com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState v4_0 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) v3_1);
            boolean v5_0 = v4_0.z();
            int v6_0 = p23.g();
            if ((!v5_0) || ((v5_0.intValue() != v6_0) || (v4_0.B()))) {
                v4_0 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState.q(v4_0, 0, 0, 0, p23.h(), Integer.valueOf(p23.g()), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32231, 0);
            }
        } while(!v2.compareAndSet(v3_1, v4_0));
        return;
    }

    public final void E(String p23)
    {
        String v4 = p23;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "keywords");
        com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel v0_3 = kotlin.text.StringsKt.lines(p23);
        if ((v0_3 == null) || (!v0_3.isEmpty())) {
            com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel v0_1 = v0_3.iterator();
            while (v0_1.hasNext()) {
                if (((String) v0_1.next()).length() > 10) {
                    return;
                }
            }
        }
        int v1_4 = this.b;
        while(true) {
            Object v15_2;
            com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel v0_4;
            int v2_1 = v1_4.getValue();
            int v3_0 = v1_4;
            int v1_6 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) v2_1);
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_6.u(), v4)) {
                Object v21 = v2_1;
                v0_4 = v3_0;
                v1_6 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState.q(v1_6, 0, 0, v4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32763, 0);
                v15_2 = v21;
            } else {
                v15_2 = v2_1;
                v0_4 = v3_0;
            }
            if (v0_4.compareAndSet(v15_2, v1_6)) {
                break;
            }
            v4 = p23;
            v1_4 = v0_4;
        }
        return;
    }

    public final void F(String p23)
    {
        String v3 = p23;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "title");
        if (p23.length() <= 50) {
            kotlinx.coroutines.flow.MutableStateFlow v1_4 = this.b;
            while(true) {
                com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel v0_2;
                Object v15_2;
                int v2_0 = v1_4.getValue();
                int v4_0 = v1_4;
                kotlinx.coroutines.flow.MutableStateFlow v1_1 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) v2_0);
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_1.F(), v3)) {
                    Object v21 = v2_0;
                    v0_2 = v4_0;
                    v1_1 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState.q(v1_1, 0, v3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32765, 0);
                    v15_2 = v21;
                } else {
                    v15_2 = v2_0;
                    v0_2 = v4_0;
                }
                if (v0_2.compareAndSet(v15_2, v1_1)) {
                    break;
                }
                v3 = p23;
                v1_4 = v0_2;
            }
        }
        return;
    }

    public final void G(int p23)
    {
        kotlinx.coroutines.flow.MutableStateFlow v2 = this.b;
        do {
            boolean v3_0 = v2.getValue();
            com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState v4_0 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) v3_0);
            if ((p23 >= 0) && (p23 < v4_0.w().size())) {
                int v6_0 = v4_0.w();
                java.util.ArrayList v5_3 = new java.util.ArrayList();
                int v6_1 = v6_0.iterator();
                int v7_0 = 0;
                while (v6_1.hasNext()) {
                    int v8_2 = v6_1.next();
                    int v9_1 = (v7_0 + 1);
                    if (v7_0 < 0) {
                        kotlin.collections.CollectionsKt.throwIndexOverflow();
                    }
                    if (v7_0 != p23) {
                        v5_3.add(v8_2);
                    }
                    v7_0 = v9_1;
                }
                v4_0 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState.q(v4_0, v5_3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32766, 0);
            }
        } while(!v2.compareAndSet(v3_0, v4_0));
        return;
    }

    public final void I()
    {
        kotlinx.coroutines.channels.Channel v0_2 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) this.b.getValue());
        String v1_0 = this.A();
        StringBuilder v2_5 = new java.util.ArrayList();
        String v3_14 = v1_0.iterator();
        while (v3_14.hasNext()) {
            int v4_3 = v3_14.next();
            if (((String) v4_3).length() > 5) {
                v2_5.add(v4_3);
            }
        }
        if (!v0_2.w().isEmpty()) {
            if (kotlin.text.StringsKt.trim(v0_2.F()).toString().length() != 0) {
                if (!v1_0.isEmpty()) {
                    if ((v0_2.z() != null) || (v0_2.x() != null)) {
                        if (v1_0.size() <= 10) {
                            if (v2_5.isEmpty()) {
                                this.O(v0_2, v1_0);
                                return;
                            } else {
                                kotlinx.coroutines.channels.Channel v0_3 = this.d;
                                String v1_1 = kotlin.collections.CollectionsKt.joinToString$default(v2_5, "、", 0, 0, 0, 0, 0, 62, 0);
                                StringBuilder v2_1 = new StringBuilder();
                                v2_1.append("关键词超过5个字：");
                                v2_1.append(v1_1);
                                v0_3.trySend-JP2dKIU(v2_1.toString());
                                return;
                            }
                        } else {
                            kotlinx.coroutines.channels.Channel v0_4 = this.d;
                            String v1_3 = v1_0.size();
                            StringBuilder v2_4 = new StringBuilder();
                            v2_4.append("关键词最多10个，当前");
                            v2_4.append(v1_3);
                            v2_4.append("个");
                            v0_4.trySend-JP2dKIU(v2_4.toString());
                            return;
                        }
                    } else {
                        this.d.trySend-JP2dKIU("请选择所属分组");
                        return;
                    }
                } else {
                    this.d.trySend-JP2dKIU("请填写触发关键词");
                    return;
                }
            } else {
                this.d.trySend-JP2dKIU("请填写素材标题");
                return;
            }
        } else {
            this.d.trySend-JP2dKIU("请添加消息");
            return;
        }
    }

    public final void J()
    {
        kotlinx.coroutines.flow.MutableStateFlow v1 = this.b;
        do {
            boolean v2_1 = v1.getValue();
        } while(!v1.compareAndSet(v2_1, com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState.q(((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) v2_1), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 31231, 0)));
        return;
    }

    public final void K()
    {
        kotlinx.coroutines.flow.MutableStateFlow v1 = this.b;
        do {
            boolean v2_1 = v1.getValue();
            com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState v3_0 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) v2_1);
            if (!v3_0.B()) {
                v3_0 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState.q(v3_0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 32255, 0);
            }
        } while(!v1.compareAndSet(v2_1, v3_0));
        this.B();
        return;
    }

    public final void L()
    {
        kotlinx.coroutines.flow.MutableStateFlow v1 = this.b;
        do {
            boolean v2_1 = v1.getValue();
            com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState v3_0 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) v2_1);
            if (!v3_0.C()) {
                v3_0 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState.q(v3_0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 30719, 0);
            }
        } while(!v1.compareAndSet(v2_1, v3_0));
        return;
    }

    public final void M()
    {
        if (((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) this.b.getValue()).w().size() < 10) {
            kotlinx.coroutines.flow.MutableStateFlow v1_1 = this.b;
            do {
                boolean v2_0 = v1_1.getValue();
                com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState v3_1 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) v2_0);
                if (!v3_1.D()) {
                    v3_1 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState.q(v3_1, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 32511, 0);
                }
            } while(!v1_1.compareAndSet(v2_0, v3_1));
            return;
        } else {
            this.d.trySend-JP2dKIU("最多添加10条消息");
            return;
        }
    }

    public final void N()
    {
        kotlinx.coroutines.flow.MutableStateFlow v1 = this.b;
        do {
            boolean v2_1 = v1.getValue();
            com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState v3_0 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) v2_1);
            if (!v3_0.E()) {
                v3_0 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState.q(v3_0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 28671, 0);
            }
        } while(!v1.compareAndSet(v2_1, v3_0));
        return;
    }

    public final void l(com.yunke.helper.ui.newMain.material.model.MaterialMsgType p32, String p33, String p34, String p35)
    {
        com.yunke.helper.ui.newMain.material.model.MaterialMsgType v2 = p32;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "type");
        String v4 = p33;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p33, "mediaUrl");
        String v5 = p34;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p34, "fileName");
        String v6 = p35;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p35, "fileSize");
        kotlinx.coroutines.flow.MutableStateFlow v11 = this.b;
        while(true) {
            Object v12 = v11.getValue();
            com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState v13_1 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) v12);
            if (v13_1.w().size() < 10) {
                v13_1 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState.q(v13_1, kotlin.collections.CollectionsKt.plus(v13_1.w(), new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel(v2, 0, v4, v5, v6, 0, 0, 98, 0)), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32766, 0);
            }
            if (v11.compareAndSet(v12, v13_1)) {
                break;
            }
            v2 = p32;
            v4 = p33;
            v5 = p34;
            v6 = p35;
        }
        return;
    }

    public final void m(com.yunke.helper.ui.newMain.material.model.MaterialMsgType p32)
    {
        com.yunke.helper.ui.newMain.material.model.MaterialMsgType v2 = p32;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "type");
        kotlinx.coroutines.flow.MutableStateFlow v11 = this.b;
        while(true) {
            Object v12 = v11.getValue();
            com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState v13_0 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) v12);
            if (v13_0.w().size() < 10) {
                v13_0 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState.q(v13_0, kotlin.collections.CollectionsKt.plus(v13_0.w(), new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel(v2, 0, 0, 0, 0, 0, 0, 126, 0)), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32766, 0);
            }
            if (v11.compareAndSet(v12, v13_0)) {
                break;
            }
            v2 = p32;
        }
        return;
    }

    public final void n(String p32)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "text");
        String v3 = kotlin.text.StringsKt.trim(p32).toString();
        if (v3.length() != 0) {
            if (v3.length() <= 600) {
                kotlinx.coroutines.flow.MutableStateFlow v11 = this.b;
                do {
                    Object v12 = v11.getValue();
                    com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState v13_1 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) v12);
                    if (v13_1.w().size() < 10) {
                        v13_1 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState.q(v13_1, kotlin.collections.CollectionsKt.plus(v13_1.w(), new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel(com.yunke.helper.ui.newMain.material.model.MaterialMsgType.c, v3, 0, 0, 0, 0, 0, 124, 0)), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 30718, 0);
                    }
                } while(!v11.compareAndSet(v12, v13_1));
            }
            return;
        } else {
            return;
        }
    }

    public final void o(String p33, String p34)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p33, "mediaPath");
        String v8 = p34;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p34, "duration");
        kotlinx.coroutines.flow.MutableStateFlow v12 = this.b;
        while(true) {
            Object v13 = v12.getValue();
            com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState v14_1 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) v13);
            if (v14_1.w().size() < 10) {
                java.util.List v15_0 = v14_1.w();
                String v5 = android.net.Uri.fromFile(new java.io.File(p33)).toString();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5, "fromFile(File(mediaPath)).toString()");
                v14_1 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState.q(v14_1, kotlin.collections.CollectionsKt.plus(v15_0, new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel(com.yunke.helper.ui.newMain.material.model.MaterialMsgType.g, 0, v5, 0, 0, v8, 0, 90, 0)), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 28670, 0);
            }
            if (v12.compareAndSet(v13, v14_1)) {
                break;
            }
            v8 = p34;
        }
        return;
    }

    public final void p(String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "name");
        String v8_2 = kotlin.text.StringsKt.trim(p8).toString();
        if (v8_2.length() != 0) {
            if (!this.h) {
                this.h = 1;
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$createGroup$1(this, v8_2, 0), 3, 0);
                return;
            } else {
                return;
            }
        } else {
            return;
        }
    }

    public final void q()
    {
        kotlinx.coroutines.flow.MutableStateFlow v1 = this.b;
        do {
            boolean v2_1 = v1.getValue();
            com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState v3_0 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) v2_1);
            if (v3_0.A()) {
                v3_0 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState.q(v3_0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 31743, 0);
            }
        } while(!v1.compareAndSet(v2_1, v3_0));
        return;
    }

    public final void r()
    {
        kotlinx.coroutines.flow.MutableStateFlow v1 = this.b;
        do {
            boolean v2_1 = v1.getValue();
            com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState v3_0 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) v2_1);
            if (v3_0.B()) {
                v3_0 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState.q(v3_0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32255, 0);
            }
        } while(!v1.compareAndSet(v2_1, v3_0));
        return;
    }

    public final void s()
    {
        kotlinx.coroutines.flow.MutableStateFlow v1 = this.b;
        do {
            boolean v2_1 = v1.getValue();
            com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState v3_0 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) v2_1);
            if (v3_0.C()) {
                v3_0 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState.q(v3_0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 30719, 0);
            }
        } while(!v1.compareAndSet(v2_1, v3_0));
        return;
    }

    public final void t()
    {
        kotlinx.coroutines.flow.MutableStateFlow v1 = this.b;
        do {
            boolean v2_1 = v1.getValue();
            com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState v3_0 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) v2_1);
            if (v3_0.D()) {
                v3_0 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState.q(v3_0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32511, 0);
            }
        } while(!v1.compareAndSet(v2_1, v3_0));
        return;
    }

    public final void u()
    {
        kotlinx.coroutines.flow.MutableStateFlow v1 = this.b;
        do {
            boolean v2_1 = v1.getValue();
            com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState v3_0 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) v2_1);
            if (v3_0.E()) {
                v3_0 = com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState.q(v3_0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 28671, 0);
            }
        } while(!v1.compareAndSet(v2_1, v3_0));
        return;
    }

    public final kotlinx.coroutines.flow.Flow v()
    {
        return this.g;
    }

    public final kotlinx.coroutines.flow.Flow w()
    {
        return this.e;
    }

    public final kotlinx.coroutines.flow.StateFlow x()
    {
        return this.c;
    }

    public final void y(String p23)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "phraseryId");
        int v2_7 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) this.b.getValue());
        if ((!v2_7.v()) && (!kotlin.jvm.internal.Intrinsics.areEqual(v2_7.x(), p23))) {
            int v2_2 = this.b;
            do {
                boolean v3_0 = v2_2.getValue();
            } while(!v2_2.compareAndSet(v3_0, com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState.q(((com.yunke.helper.ui.newMain.material.viewModel.MaterialEditUiState) v3_0), 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 32703, 0)));
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel$initEditMode$2(this, p23, 0), 3, 0);
        }
        return;
    }

    public final kotlinx.coroutines.flow.StateFlow z()
    {
        return this.l;
    }
}

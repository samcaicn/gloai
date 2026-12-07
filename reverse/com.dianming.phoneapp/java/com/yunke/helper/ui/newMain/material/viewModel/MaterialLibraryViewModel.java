package com.yunke.helper.ui.newMain.material.viewModel;
public final class MaterialLibraryViewModel extends androidx.lifecycle.ViewModel {
    private static final com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$Companion q = None;
    public static final int r = 0;
    public static final String s = "MaterialLibraryVM";
    public static final int t = 12;
    public static final float u = 16192;
    private final com.yunke.helper.ui.newMain.material.repository.MaterialRepository a;
    private volatile boolean b;
    private final kotlinx.coroutines.flow.MutableStateFlow c;
    private final kotlinx.coroutines.flow.StateFlow d;
    private final kotlinx.coroutines.flow.MutableStateFlow e;
    private final kotlinx.coroutines.flow.StateFlow f;
    private final java.util.Map g;
    private final kotlinx.coroutines.flow.MutableStateFlow h;
    private final kotlin.Lazy i;
    private final java.util.Map j;
    private int k;
    private boolean l;
    private final kotlinx.coroutines.channels.Channel m;
    private final kotlinx.coroutines.flow.Flow n;
    private boolean o;
    private Integer p;

    static MaterialLibraryViewModel()
    {
        com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.q = new com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$Companion(0);
        com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.r = 8;
        return;
    }

    public MaterialLibraryViewModel()
    {
        void v0_1 = ;
v0_1.a = new com.yunke.helper.ui.newMain.material.repository.MaterialRepository();
        kotlinx.coroutines.flow.Flow v1_1 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(new com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16383, 0));
        v0_1.c = v1_1;
        v0_1.d = kotlinx.coroutines.flow.FlowKt.asStateFlow(v1_1);
        kotlinx.coroutines.flow.Flow v1_6 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(Integer.valueOf(0));
        v0_1.e = v1_6;
        v0_1.f = kotlinx.coroutines.flow.FlowKt.asStateFlow(v1_6);
        kotlinx.coroutines.flow.Flow v1_10 = java.util.Collections.synchronizedMap(new java.util.LinkedHashMap(16, 1061158912, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_10, "synchronizedMap(LinkedHa…FAULT_LOAD_FACTOR, true))");
        v0_1.g = v1_10;
        v0_1.h = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(kotlin.collections.SetsKt.emptySet());
        v0_1.i = kotlin.LazyKt.lazy(new com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$searchPagedList$2(v0_1));
        kotlinx.coroutines.flow.Flow v1_18 = java.util.Collections.synchronizedMap(new java.util.LinkedHashMap());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_18, "synchronizedMap(LinkedHashMap())");
        v0_1.j = v1_18;
        void v0_2 = v0_1.A();
        kotlinx.coroutines.flow.Flow v1_20 = kotlinx.coroutines.channels.ChannelKt.Channel$default(-2, 0, 0, 6, 0);
        v0_2.m = v1_20;
        v0_2.n = kotlinx.coroutines.flow.FlowKt.receiveAsFlow(v1_20);
        return;
    }

    private final void A()
    {
        boolean v1_5 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) this.c.getValue()).F();
        if (v1_5 != com.yunke.helper.ui.newMain.material.model.MaterialViewType.j) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$loadGroups$2(this, v1_5, this.k, 0), 3, 0);
            return;
        } else {
            int v2_0 = this.c;
            do {
                boolean v1_1 = v2_0.getValue();
                com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState v3_2 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) v1_1);
                if (!v3_2.s().isEmpty()) {
                    v3_2 = com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState.p(v3_2, 0, 0, kotlin.collections.CollectionsKt.emptyList(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16379, 0);
                }
            } while(!v2_0.compareAndSet(v1_1, v3_2));
            return;
        }
    }

    private final void C(kotlin.jvm.functions.Function1 p21)
    {
        this.k = (this.k + 1);
        boolean v2_1 = com.yunke.helper.ui.newMain.material.model.MaterialViewType.h;
        kotlinx.coroutines.flow.MutableStateFlow v1_1 = ((java.util.List) this.j.get(v2_1));
        if (v1_1 == null) {
            v1_1 = kotlin.collections.CollectionsKt.emptyList();
        }
        java.util.List v6_1 = ((java.util.List) p21.invoke(v1_1));
        this.j.put(v2_1, v6_1);
        if (((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) this.c.getValue()).F() == v2_1) {
            kotlinx.coroutines.flow.MutableStateFlow v1_9 = this.c;
            do {
                boolean v2_0 = v1_9.getValue();
                com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState v3_2 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) v2_0);
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_2.s(), v6_1)) {
                    v3_2 = com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState.p(v3_2, 0, 0, v6_1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16379, 0);
                }
            } while(!v1_9.compareAndSet(v2_0, v3_2));
        }
        return;
    }

    public static final synthetic kotlinx.coroutines.flow.MutableStateFlow a(com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel p0)
    {
        return p0.h;
    }

    public static final synthetic java.util.Map b(com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel p0)
    {
        return p0.j;
    }

    public static final synthetic int c(com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel p0)
    {
        return p0.k;
    }

    public static final synthetic com.yunke.helper.ui.newMain.material.repository.MaterialRepository d(com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic kotlinx.coroutines.channels.Channel e(com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel p0)
    {
        return p0.m;
    }

    public static final synthetic kotlinx.coroutines.flow.MutableStateFlow f(com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel p0)
    {
        return p0.c;
    }

    public static final synthetic void g(com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel p0)
    {
        p0.z();
        return;
    }

    public static final synthetic void h(com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel p0, kotlin.jvm.functions.Function1 p1)
    {
        p0.C(p1);
        return;
    }

    public static final synthetic void i(com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel p0, boolean p1)
    {
        p0.l = p1;
        return;
    }

    public static final synthetic void j(com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel p0, boolean p1)
    {
        p0.b = p1;
        return;
    }

    public static final synthetic void k(com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel p0, boolean p1)
    {
        p0.o = p1;
        return;
    }

    private final void l(com.yunke.helper.ui.newMain.material.model.MaterialViewType p21)
    {
        java.util.List v5_1 = ((java.util.List) this.j.get(p21));
        if (v5_1 == null) {
            this.A();
            return;
        } else {
            kotlinx.coroutines.flow.MutableStateFlow v1_1 = this.c;
            do {
                int v3_0 = v1_1.getValue();
            } while(!v1_1.compareAndSet(v3_0, com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState.p(((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) v3_0), 0, 0, v5_1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16379, 0)));
            return;
        }
    }

    private final kotlinx.coroutines.flow.Flow t(kotlin.Pair p14)
    {
        try {
            kotlinx.coroutines.flow.Flow v0_4 = ((kotlinx.coroutines.flow.Flow) this.g.get(p14));
        } catch (kotlinx.coroutines.flow.Flow v0_6) {
            throw v0_6;
        }
        if (v0_4 == null) {
            kotlinx.coroutines.flow.Flow v0_5 = kotlinx.coroutines.flow.FlowKt.combine(androidx.paging.CachedPagingDataKt.cachedIn(new androidx.paging.Pager(new androidx.paging.PagingConfig(10, 0, 0, 10, 0, 0, 50, 0), 0, new com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$getOrPutPager$1$rawFlow$1(this, ((Integer) p14.component2()), ((com.yunke.helper.ui.newMain.material.model.MaterialViewType) p14.component1())), 2, 0).getFlow(), androidx.lifecycle.ViewModelKt.getViewModelScope(this)), this.h, new com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$getOrPutPager$1$flow$1(0));
            this.g.put(p14, v0_5);
            while (this.g.size() > 12) {
                java.util.Map v14_4 = this.g;
                v14_4.remove(kotlin.collections.CollectionsKt.first(v14_4.keySet()));
            }
            return v0_5;
        } else {
            return v0_4;
        }
    }

    public static synthetic void w()
    {
        return;
    }

    private final void z()
    {
        this.k = (this.k + 1);
        this.j.remove(com.yunke.helper.ui.newMain.material.model.MaterialViewType.e);
        this.j.remove(com.yunke.helper.ui.newMain.material.model.MaterialViewType.i);
        return;
    }

    public final void B()
    {
        int v1 = this.k;
        int v2_0 = this.c;
        do {
            boolean v3_1 = v2_0.getValue();
            kotlinx.coroutines.CoroutineScope v4_0 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) v3_1);
            if (v4_0.u()) {
                v4_0 = com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState.p(v4_0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 14335, 0);
            }
        } while(!v2_0.compareAndSet(v3_1, v4_0));
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$loadManageGroups$2(this, v1, 0), 3, 0);
        return;
    }

    public final void D(int p23, int p24)
    {
        if (p23 != p24) {
            kotlinx.coroutines.flow.MutableStateFlow v3_1 = ((com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel) kotlin.collections.CollectionsKt.getOrNull(((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) this.c.getValue()).t(), p23));
            if (v3_1 != null) {
                this.p = Integer.valueOf(v3_1.g());
                kotlinx.coroutines.flow.MutableStateFlow v3_4 = this.c;
                do {
                    boolean v4_0 = v3_4.getValue();
                    com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState v5_1 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) v4_0);
                    int v6_1 = kotlin.collections.CollectionsKt.toMutableList(v5_1.t());
                    int v7_1 = ((com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel) kotlin.collections.CollectionsKt.getOrNull(v6_1, p23));
                    if (v7_1 != 0) {
                        v6_1.remove(p23);
                        v6_1.add(kotlin.ranges.RangesKt.coerceIn(p24, 0, v6_1.size()), v7_1);
                        v5_1 = com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState.p(v5_1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v6_1, 0, 0, 0, 15359, 0);
                    }
                } while(!v3_4.compareAndSet(v4_0, v5_1));
            }
        }
        return;
    }

    public final void E(boolean p12)
    {
        Integer v2 = this.p;
        this.p = 0;
        if (v2 != null) {
            if (p12 != null) {
                if (!this.o) {
                    kotlinx.coroutines.CoroutineScope v12_2 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) this.c.getValue()).t();
                    com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$onGroupDragEnd$1 v0_1 = v12_2.iterator();
                    com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel v1_0 = 0;
                    while (v0_1.hasNext()) {
                        if (((com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel) v0_1.next()).g() != v2.intValue()) {
                            v1_0++;
                        }
                        if ((v1_0 >= null) && (v12_2.size() >= 2)) {
                            int v4_1;
                            kotlinx.coroutines.CoroutineScope v12_5;
                            if (v1_0 != null) {
                                v12_5 = ((com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel) v12_2.get((v1_0 - 1))).g();
                                v4_1 = 2;
                            } else {
                                v12_5 = ((com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel) v12_2.get(1)).g();
                                v4_1 = 1;
                            }
                            int v3_5 = v12_5;
                            this.o = 1;
                            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$onGroupDragEnd$1(this, v2, v3_5, v4_1, 0), 3, 0);
                        }
                    }
                    v1_0 = -1;
                }
            } else {
                this.B();
                return;
            }
        }
        return;
    }

    public final void F(String p22)
    {
        String v3 = p22;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "query");
        com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState v1_0 = this.c;
        while(true) {
            Object v14_2;
            kotlinx.coroutines.flow.MutableStateFlow v0_2;
            int v2_1 = v1_0.getValue();
            int v4_1 = v1_0;
            com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState v1_1 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) v2_1);
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_1.x(), v3)) {
                if ((!kotlin.text.StringsKt.isBlank(v3)) || (v1_1.E() == null)) {
                    int v5_4 = 0;
                } else {
                    v5_4 = 1;
                }
                int v5_5;
                if (v5_4 == 0) {
                    v5_5 = v1_1.E();
                } else {
                    v5_5 = 0;
                }
                Object v20 = v2_1;
                v0_2 = v4_1;
                v1_1 = com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState.p(v1_1, 0, v3, 0, 0, 0, 0, v5_5, 0, 0, 0, 0, 0, 0, 0, 16317, 0);
                v14_2 = v20;
            } else {
                v14_2 = v2_1;
                v0_2 = v4_1;
            }
            if (v0_2.compareAndSet(v14_2, v1_1)) {
                break;
            }
            v3 = p22;
            v1_0 = v0_2;
        }
        return;
    }

    public final kotlinx.coroutines.flow.Flow G(com.yunke.helper.ui.newMain.material.model.MaterialViewType p2, Integer p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "viewType");
        return this.t(kotlin.TuplesKt.to(p2, p3));
    }

    public final void H(String p8, int p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "id");
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$recordUse$1(this, p8, p9, 0), 3, 0);
        return;
    }

    public final void I()
    {
        if (this.b) {
            boolean v0_5 = this.e;
            v0_5.setValue(Integer.valueOf((((Number) v0_5.getValue()).intValue() + 1)));
            if (!((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) this.c.getValue()).z()) {
                this.A();
                return;
            }
        }
        return;
    }

    public final void J(int p9, String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "name");
        String v10_2 = kotlin.text.StringsKt.trim(p10).toString();
        if (v10_2.length() != 0) {
            if (!this.o) {
                this.o = 1;
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$renameGroup$1(this, p9, v10_2, 0), 3, 0);
                return;
            } else {
                return;
            }
        } else {
            this.O(0);
            return;
        }
    }

    public final void K(Integer p22)
    {
        kotlinx.coroutines.flow.MutableStateFlow v2 = this.c;
        do {
            boolean v3_0 = v2.getValue();
            com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState v4_0 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) v3_0);
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v4_0.A(), p22)) || (v4_0.r())) {
                int v5_3;
                if (p22 != null) {
                    v5_3 = kotlin.collections.MapsKt.plus(v4_0.B(), kotlin.TuplesKt.to(v4_0.F(), p22));
                } else {
                    v5_3 = kotlin.collections.MapsKt.minus(v4_0.B(), v4_0.F());
                }
                v4_0 = com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState.p(v4_0, 0, 0, 0, v5_3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16327, 0);
            }
        } while(!v2.compareAndSet(v3_0, v4_0));
        return;
    }

    public final void L(com.yunke.helper.ui.newMain.material.model.MaterialViewType p22)
    {
        com.yunke.helper.ui.newMain.material.model.MaterialViewType v2 = p22;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "viewType");
        if (((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) this.c.getValue()).F() == p22) {
            return;
        } else {
            kotlinx.coroutines.flow.MutableStateFlow v1_0 = this.c;
            while(true) {
                int v3_0 = v1_0.getValue();
                void v0_1 = v1_0;
                if (v0_1.compareAndSet(v3_0, com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState.p(((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) v3_0), v2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16334, 0))) {
                    break;
                }
                v2 = p22;
                v1_0 = v0_1;
            }
            this.l(p22);
            return;
        }
    }

    public final void M()
    {
        kotlinx.coroutines.flow.MutableStateFlow v1 = this.c;
        do {
            boolean v2_1 = v1.getValue();
        } while(!v1.compareAndSet(v2_1, com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState.p(((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) v2_1), 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 15615, 0)));
        return;
    }

    public final void N()
    {
        kotlinx.coroutines.flow.MutableStateFlow v1 = this.c;
        do {
            boolean v2_1 = v1.getValue();
            com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState v3_0 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) v2_1);
            if (!v3_0.D()) {
                v3_0 = com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState.p(v3_0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 16127, 0);
            }
        } while(!v1.compareAndSet(v2_1, v3_0));
        this.B();
        return;
    }

    public final void O(Integer p21)
    {
        kotlinx.coroutines.flow.MutableStateFlow v1 = this.c;
        do {
            boolean v2_0 = v1.getValue();
            com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState v3_0 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) v2_0);
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_0.w(), p21)) {
                v3_0 = com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState.p(v3_0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, p21, 0, 12287, 0);
            }
        } while(!v1.compareAndSet(v2_0, v3_0));
        return;
    }

    public final void P()
    {
        String v9 = kotlin.text.StringsKt.trim(((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) this.c.getValue()).x()).toString();
        if (!kotlin.text.StringsKt.isBlank(v9)) {
            kotlinx.coroutines.flow.MutableStateFlow v1_2 = this.c;
            do {
                int v3_0 = v1_2.getValue();
                com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState v2_2 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) v3_0);
            } while(!v1_2.compareAndSet(v3_0, com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState.p(v2_2, 0, 0, 0, 0, 0, 0, v9, (v2_2.y() + 1), 0, 0, 0, 0, 0, 0, 16159, 0)));
        }
        return;
    }

    public final void Q(String p27)
    {
        String v7 = p27;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "id");
        kotlinx.coroutines.flow.MutableStateFlow v1_1 = this.c;
        while(true) {
            com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel v0_2;
            Object v15_2;
            com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState v3_4;
            int v2_1 = v1_1.getValue();
            int v8_2 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) v2_1);
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v8_2.q(), v7)) {
                v0_2 = v1_1;
                Object v25 = v2_1;
                v3_4 = com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState.p(v8_2, 0, 0, 0, 0, 0, v7, 0, 0, 0, 0, 0, 0, 0, 0, 16351, 0);
                v15_2 = v25;
            } else {
                v3_4 = com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState.p(v8_2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16351, 0);
                v0_2 = v1_1;
                v15_2 = v2_1;
            }
            if (v0_2.compareAndSet(v15_2, v3_4)) {
                break;
            }
            v7 = p27;
            v1_1 = v0_2;
        }
        return;
    }

    public final void R()
    {
        kotlinx.coroutines.flow.MutableStateFlow v1 = this.c;
        do {
            boolean v2_1 = v1.getValue();
            com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState v3_2 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) v2_1);
        } while(!v1.compareAndSet(v2_1, com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState.p(v3_2, 0, 0, 0, 0, (v3_2.r() ^ 1), 0, 0, 0, 0, 0, 0, 0, 0, 0, 16367, 0)));
        return;
    }

    public final void m()
    {
        kotlinx.coroutines.flow.MutableStateFlow v1 = this.c;
        do {
            boolean v2_1 = v1.getValue();
            com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState v3_0 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) v2_1);
            if (v3_0.v() != 0) {
                v3_0 = com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState.p(v3_0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 8191, 0);
            }
        } while(!v1.compareAndSet(v2_1, v3_0));
        return;
    }

    public final void n(String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "name");
        String v8_2 = kotlin.text.StringsKt.trim(p8).toString();
        if (v8_2.length() != 0) {
            if (!this.o) {
                this.o = 1;
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$createGroup$1(this, v8_2, 0), 3, 0);
                return;
            } else {
                return;
            }
        } else {
            return;
        }
    }

    public final void o(int p8)
    {
        if (!this.o) {
            this.o = 1;
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$deleteGroup$1(this, p8, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public final void p(String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "id");
        if (!this.l) {
            this.l = 1;
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$deleteMaterial$1(this, p8, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public final void q()
    {
        kotlinx.coroutines.flow.MutableStateFlow v1 = this.c;
        do {
            boolean v2_1 = v1.getValue();
            com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState v3_0 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) v2_1);
            if (v3_0.C()) {
                v3_0 = com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState.p(v3_0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 15871, 0);
            }
        } while(!v1.compareAndSet(v2_1, v3_0));
        return;
    }

    public final void r()
    {
        boolean v1_3 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) this.c.getValue()).D();
        kotlinx.coroutines.flow.MutableStateFlow v2 = this.c;
        do {
            boolean v3_1 = v2.getValue();
            com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState v4_1 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) v3_1);
            if ((v4_1.D()) || (v4_1.w() != null)) {
                v4_1 = com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState.p(v4_1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 12031, 0);
            }
        } while(!v2.compareAndSet(v3_1, v4_1));
        if (v1_3) {
            this.I();
        }
        return;
    }

    public final void s()
    {
        kotlinx.coroutines.flow.MutableStateFlow v1 = this.c;
        do {
            boolean v2_0 = v1.getValue();
            com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState v3_0 = ((com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState) v2_0);
            if ((v3_0.E() != null) || (!kotlin.text.StringsKt.isBlank(v3_0.x()))) {
                v3_0 = com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryUiState.p(v3_0, 0, "", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16317, 0);
            }
        } while(!v1.compareAndSet(v2_0, v3_0));
        return;
    }

    public final kotlinx.coroutines.flow.StateFlow u()
    {
        return this.f;
    }

    public final kotlinx.coroutines.flow.Flow v()
    {
        return ((kotlinx.coroutines.flow.Flow) this.i.getValue());
    }

    public final kotlinx.coroutines.flow.Flow x()
    {
        return this.n;
    }

    public final kotlinx.coroutines.flow.StateFlow y()
    {
        return this.d;
    }
}

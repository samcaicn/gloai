package com.yunke.helper.ui.newMain.viewModel;
public final class NewTaskViewModel extends androidx.lifecycle.ViewModel {
    public static final int j = 8;
    private final com.yunke.helper.ui.newMain.repository.TaskStatRepository a;
    private final kotlinx.coroutines.flow.MutableStateFlow b;
    private final kotlinx.coroutines.flow.StateFlow c;
    private com.yunke.common.net.entity.TaskStatListEntity d;
    private final java.util.Map e;
    private boolean f;
    private final kotlinx.coroutines.flow.MutableStateFlow g;
    private final kotlinx.coroutines.flow.StateFlow h;
    private final kotlinx.coroutines.flow.Flow i;

    static NewTaskViewModel()
    {
        return;
    }

    public NewTaskViewModel()
    {
        this.a = new com.yunke.helper.ui.newMain.repository.TaskStatRepository();
        kotlinx.coroutines.flow.Flow v0_1 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(new com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0));
        this.b = v0_1;
        kotlinx.coroutines.flow.Flow v0_3 = kotlinx.coroutines.flow.FlowKt.asStateFlow(v0_1);
        this.c = v0_3;
        this.e = new java.util.LinkedHashMap();
        kotlinx.coroutines.CoroutineScope v1_5 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(Integer.valueOf(0));
        this.g = v1_5;
        this.h = kotlinx.coroutines.flow.FlowKt.asStateFlow(v1_5);
        this.i = androidx.paging.CachedPagingDataKt.cachedIn(kotlinx.coroutines.flow.FlowKt.transformLatest(kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(new com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel$special$$inlined$map$1(v0_3)), new com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel$special$$inlined$flatMapLatest$1(0, this)), androidx.lifecycle.ViewModelKt.getViewModelScope(this));
        return;
    }

    public static final synthetic java.util.Map a(com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel p0)
    {
        return p0.e;
    }

    public static final synthetic com.yunke.common.net.entity.TaskStatListEntity b(com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel p0)
    {
        return p0.d;
    }

    public static final synthetic com.yunke.helper.ui.newMain.repository.TaskStatRepository c(com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic kotlinx.coroutines.flow.MutableStateFlow d(com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel p0)
    {
        return p0.b;
    }

    public static final synthetic void e(com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel p0, com.yunke.common.net.entity.TaskStatListEntity p1)
    {
        p0.d = p1;
        return;
    }

    private final void f(java.time.LocalDate p18)
    {
        java.time.YearMonth v1_0 = this.b;
        do {
            com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel v0_1;
            int v2_0 = v1_0.getValue();
            int v3_0 = ((com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState) v2_0);
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_0.s(), p18)) {
                java.time.YearMonth v10 = java.time.YearMonth.from(p18);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10, "from(date)");
                v0_1 = "from(date)";
                v3_0 = com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState.l(v3_0, 0, 0, 0, 0, 0, p18, v10, 0, 0, 0, 927, 0);
            } else {
                v0_1 = "from(date)";
            }
        } while(!v1_0.compareAndSet(v2_0, v3_0));
        java.time.YearMonth v1_1 = java.time.YearMonth.from(p18);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, v0_1);
        com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel.i(this, v1_1, 0, 2, 0);
        return;
    }

    private final void h(java.time.YearMonth p7, boolean p8)
    {
        if ((p8 != 0) || (!this.e.containsKey(p7))) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel$ensureCalendarMarks$1(this, p7, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    static synthetic void i(com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel p0, java.time.YearMonth p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.h(p1, p2);
        return;
    }

    private final void j()
    {
        com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel v0_0 = this;
        java.time.LocalDate v9 = java.time.LocalDate.now();
        if ((!this.f) && (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState) this.b.getValue()).s(), v9))) {
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9, "today");
            v0_0 = this.f(v9);
        }
        kotlinx.coroutines.flow.MutableStateFlow v15 = v0_0.b;
        do {
            com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel v0_1;
            int v2_0 = v15.getValue();
            com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState v1_4 = ((com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState) v2_0);
            if (kotlin.jvm.internal.Intrinsics.areEqual(v1_4.t(), v9)) {
                v0_1 = v2_0;
            } else {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9, "today");
                v0_1 = v2_0;
                v1_4 = com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState.l(v1_4, 0, 0, 0, 0, 0, 0, 0, v9, 0, 0, 895, 0);
            }
        } while(!v15.compareAndSet(v0_1, v1_4));
        return;
    }

    public static synthetic void l()
    {
        return;
    }

    public final void g(java.time.YearMonth p17)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "yearMonth");
        kotlinx.coroutines.flow.MutableStateFlow v14 = this.b;
        do {
            Object v15 = v14.getValue();
            int v1_1 = ((com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState) v15);
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_1.n(), p17)) {
                v1_1 = com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState.l(v1_1, 0, 0, 0, 0, 0, 0, p17, 0, 0, 0, 959, 0);
            }
        } while(!v14.compareAndSet(v15, v1_1));
        com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel.i(this, p17, 0, 2, 0);
        return;
    }

    public final kotlinx.coroutines.flow.Flow k()
    {
        return this.i;
    }

    public final kotlinx.coroutines.flow.StateFlow m()
    {
        return this.h;
    }

    public final kotlinx.coroutines.flow.StateFlow n()
    {
        return this.c;
    }

    public final void o()
    {
        this.j();
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel$load$1(this, 0), 3, 0);
        this.h(((com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState) this.b.getValue()).n(), 1);
        return;
    }

    public final void p()
    {
        kotlinx.coroutines.flow.MutableStateFlow v0 = this.g;
        do {
            boolean v1_1 = v0.getValue();
        } while(!v0.compareAndSet(v1_1, Integer.valueOf((((Number) v1_1).intValue() + 1))));
        return;
    }

    public final void q(java.time.LocalDate p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "date");
        this.f = 1;
        this.f(p2);
        return;
    }

    public final void r()
    {
        java.time.LocalDate v0 = java.time.LocalDate.now();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0, "now()");
        this.f(v0);
        return;
    }

    public final void s()
    {
        kotlinx.coroutines.flow.MutableStateFlow v0 = this.b;
        do {
            boolean v1_0 = v0.getValue();
            com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState v2_2 = ((com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState) v1_0);
        } while(!v0.compareAndSet(v1_0, com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState.l(v2_2, 0, 0, 0, 0, 0, 0, 0, 0, (v2_2.m() ^ 1), 0, 767, 0)));
        return;
    }
}

package com.yunke.helper.ui.newMain.viewModel;
public final class NewHomeViewModel extends androidx.lifecycle.ViewModel {
    public static final com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel$Companion j = None;
    public static final int k = 0;
    private static final String l = "NewHomeViewModel";
    private static final int m = 6;
    private final com.yunke.helper.ui.newMain.repository.FunctionSettingRepository a;
    private final com.yunke.helper.ui.newMain.repository.HomeSummaryRepository b;
    private final com.yunke.helper.ui.newMain.repository.HomeRecommendRepository c;
    private final com.yunke.helper.ui.newMain.material.repository.MaterialRepository d;
    private volatile boolean e;
    private final kotlinx.coroutines.flow.MutableStateFlow f;
    private final kotlinx.coroutines.flow.StateFlow g;
    private final kotlinx.coroutines.flow.MutableStateFlow h;
    private final kotlinx.coroutines.flow.Flow i;

    static NewHomeViewModel()
    {
        com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel.j = new com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel$Companion(0);
        com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel.k = 8;
        return;
    }

    public NewHomeViewModel()
    {
        this.a = new com.yunke.helper.ui.newMain.repository.FunctionSettingRepository();
        this.b = new com.yunke.helper.ui.newMain.repository.HomeSummaryRepository();
        this.c = new com.yunke.helper.ui.newMain.repository.HomeRecommendRepository();
        this.d = new com.yunke.helper.ui.newMain.material.repository.MaterialRepository();
        kotlinx.coroutines.flow.Flow v0_4 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(new com.yunke.helper.ui.newMain.model.HomeHeaderUiState(0, 0, 0, 0, 0, 0, 0, 127, 0));
        this.f = v0_4;
        this.g = kotlinx.coroutines.flow.FlowKt.asStateFlow(v0_4);
        kotlinx.coroutines.CoroutineScope v1_5 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(Integer.valueOf(0));
        this.h = v1_5;
        this.i = androidx.paging.CachedPagingDataKt.cachedIn(kotlinx.coroutines.flow.FlowKt.transformLatest(kotlinx.coroutines.flow.FlowKt.combine(kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(new com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel$special$$inlined$map$1(v0_4)), v1_5, new com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel$recommendPagedList$2(0)), new com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel$special$$inlined$flatMapLatest$1(0, this)), androidx.lifecycle.ViewModelKt.getViewModelScope(this));
        this.j();
        return;
    }

    public static final synthetic com.yunke.helper.ui.newMain.repository.FunctionSettingRepository a(com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.helper.ui.newMain.material.repository.MaterialRepository b(com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel p0)
    {
        return p0.d;
    }

    public static final synthetic com.yunke.helper.ui.newMain.repository.HomeRecommendRepository c(com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.helper.ui.newMain.repository.HomeSummaryRepository d(com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel p0)
    {
        return p0.b;
    }

    public static final synthetic kotlinx.coroutines.flow.MutableStateFlow e(com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel p0)
    {
        return p0.f;
    }

    public static final synthetic void f(com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel p0, boolean p1)
    {
        p0.e = p1;
        return;
    }

    public static synthetic void h()
    {
        return;
    }

    private final void k()
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel$loadSummary$1(this, 0), 3, 0);
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel$loadSummary$2(this, 0), 3, 0);
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel$loadSummary$3(this, 0), 3, 0);
        return;
    }

    public final kotlinx.coroutines.flow.Flow g()
    {
        return this.i;
    }

    public final kotlinx.coroutines.flow.StateFlow i()
    {
        return this.g;
    }

    public final void j()
    {
        this.k();
        this.m();
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel$load$1(this, 0), 3, 0);
        return;
    }

    public final void l(String p8, int p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "id");
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel$recordUse$1(this, p8, p9, 0), 3, 0);
        return;
    }

    public final void m()
    {
        if (this.e) {
            kotlinx.coroutines.flow.MutableStateFlow v0_1 = this.h;
            v0_1.setValue(Integer.valueOf((((Number) v0_1.getValue()).intValue() + 1)));
            return;
        } else {
            return;
        }
    }

    public final void n(com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "filter");
        if (((com.yunke.helper.ui.newMain.model.HomeHeaderUiState) this.f.getValue()).m() != p13) {
            kotlinx.coroutines.flow.MutableStateFlow v0_5 = this.f;
            while(true) {
                Object v1 = v0_5.getValue();
                if (v0_5.compareAndSet(v1, com.yunke.helper.ui.newMain.model.HomeHeaderUiState.i(((com.yunke.helper.ui.newMain.model.HomeHeaderUiState) v1), 0, 0, 0, 0, 0, 0, p13, 63, 0))) {
                    break;
                }
            }
        }
        return;
    }

    public final void o(int p13)
    {
        kotlinx.coroutines.flow.MutableStateFlow v0 = this.f;
        while(true) {
            int v5;
            Object v1 = v0.getValue();
            com.yunke.helper.ui.newMain.model.HomeHeaderUiState v2_0 = ((com.yunke.helper.ui.newMain.model.HomeHeaderUiState) v1);
            if (v2_0.o() != p13) {
                v5 = p13;
                v2_0 = com.yunke.helper.ui.newMain.model.HomeHeaderUiState.i(v2_0, 0, 0, p13, 0, 0, 0, 0, 123, 0);
            } else {
                v5 = p13;
            }
            if (v0.compareAndSet(v1, v2_0)) {
                break;
            }
            p13 = v5;
        }
        return;
    }

    public final void p(boolean p13)
    {
        kotlinx.coroutines.flow.MutableStateFlow v0 = this.f;
        while(true) {
            boolean v8;
            Object v1 = v0.getValue();
            com.yunke.helper.ui.newMain.model.HomeHeaderUiState v2_0 = ((com.yunke.helper.ui.newMain.model.HomeHeaderUiState) v1);
            if (v2_0.l() != p13) {
                v8 = p13;
                v2_0 = com.yunke.helper.ui.newMain.model.HomeHeaderUiState.i(v2_0, 0, 0, 0, 0, 0, p13, 0, 95, 0);
            } else {
                v8 = p13;
            }
            if (v0.compareAndSet(v1, v2_0)) {
                break;
            }
            p13 = v8;
        }
        return;
    }
}

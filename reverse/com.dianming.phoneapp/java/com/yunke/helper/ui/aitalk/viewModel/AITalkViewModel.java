package com.yunke.helper.ui.aitalk.viewModel;
public final class AITalkViewModel extends androidx.lifecycle.ViewModel {
    public static final com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$Companion f = None;
    public static final int g = 0;
    public static final int h = 10;
    public static final long i = 60000;
    public static final float j = 1050253722;
    private final com.yunke.helper.ui.aitalk.repository.AITalkRepository a;
    private final kotlinx.coroutines.flow.MutableStateFlow b;
    private final kotlinx.coroutines.flow.StateFlow c;
    private final kotlinx.coroutines.flow.Flow d;
    private final kotlinx.coroutines.flow.StateFlow e;

    static AITalkViewModel()
    {
        com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel.f = new com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$Companion(0);
        com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel.g = 8;
        return;
    }

    public AITalkViewModel(com.yunke.helper.ui.aitalk.repository.AITalkRepository p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "repository");
        this.a = p11;
        kotlinx.coroutines.flow.StateFlow v11_1 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(new com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$UiState(0, 0, 0, 7, 0));
        this.b = v11_1;
        this.c = kotlinx.coroutines.flow.FlowKt.asStateFlow(v11_1);
        this.d = androidx.paging.CachedPagingDataKt.cachedIn(new androidx.paging.Pager(new androidx.paging.PagingConfig(10, 0, 0, 10, 0, 0, 50, 0), 0, new com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$pagedList$1(this), 2, 0).getFlow(), androidx.lifecycle.ViewModelKt.getViewModelScope(this));
        this.e = kotlinx.coroutines.flow.FlowKt.stateIn(kotlinx.coroutines.flow.FlowKt.flow(new com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$refreshTick$1(0)), androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.flow.SharingStarted$Companion.WhileSubscribed$default(kotlinx.coroutines.flow.SharingStarted.Companion, 5000, 0, 2, 0), Integer.valueOf(0));
        return;
    }

    public static final synthetic com.yunke.helper.ui.aitalk.repository.AITalkRepository a(com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel p0)
    {
        return p0.a;
    }

    public final kotlinx.coroutines.flow.Flow b()
    {
        return this.d;
    }

    public final kotlinx.coroutines.flow.StateFlow c()
    {
        return this.e;
    }

    public final kotlinx.coroutines.flow.StateFlow d()
    {
        return this.c;
    }

    public final void e(com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$Intent p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "intent");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p9, com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$Intent$ToggleCollapse.a)) {
            if ((p9 instanceof com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$Intent$SetAlpha)) {
                kotlinx.coroutines.flow.MutableStateFlow v0_5 = this.b;
                do {
                    boolean v1_0 = v0_5.getValue();
                } while(!v0_5.compareAndSet(v1_0, com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$UiState.e(((com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$UiState) v1_0), 0, 0, kotlin.ranges.RangesKt.coerceIn(((com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$Intent$SetAlpha) p9).d(), 1050253722, 1065353216), 3, 0)));
            }
        } else {
            kotlinx.coroutines.flow.MutableStateFlow v0_2 = this.b;
            do {
                boolean v9_1 = v0_2.getValue();
                boolean v1_3 = ((com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$UiState) v9_1);
            } while(!v0_2.compareAndSet(v9_1, com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel$UiState.e(v1_3, (v1_3.h() ^ 1), 0, 0, 6, 0)));
        }
        return;
    }
}

package com.yunke.helper.ui.newMain.viewModel;
public final class CusListViewModel extends androidx.lifecycle.ViewModel {
    public static final com.yunke.helper.ui.newMain.viewModel.CusListViewModel$Companion i = None;
    public static final int j = 0;
    private static final String k = "CusListViewModel";
    private final com.yunke.helper.ui.newMain.model.CusListType a;
    private final com.yunke.helper.ui.newMain.repository.CusListRepository b;
    private volatile boolean c;
    private final kotlinx.coroutines.flow.MutableStateFlow d;
    private final kotlinx.coroutines.flow.StateFlow e;
    private final kotlinx.coroutines.flow.MutableStateFlow f;
    private final kotlinx.coroutines.flow.StateFlow g;
    private final kotlinx.coroutines.flow.Flow h;

    static CusListViewModel()
    {
        com.yunke.helper.ui.newMain.viewModel.CusListViewModel.i = new com.yunke.helper.ui.newMain.viewModel.CusListViewModel$Companion(0);
        com.yunke.helper.ui.newMain.viewModel.CusListViewModel.j = 8;
        return;
    }

    public CusListViewModel(com.yunke.helper.ui.newMain.model.CusListType p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "type");
        this.a = p8;
        this.b = new com.yunke.helper.ui.newMain.repository.CusListRepository();
        kotlinx.coroutines.flow.Flow v8_1 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(new com.yunke.helper.ui.newMain.viewModel.CusUiListState(0, 0, 0, 0, 15, 0));
        this.d = v8_1;
        this.e = kotlinx.coroutines.flow.FlowKt.asStateFlow(v8_1);
        kotlinx.coroutines.CoroutineScope v0_5 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(Integer.valueOf(0));
        this.f = v0_5;
        this.g = kotlinx.coroutines.flow.FlowKt.asStateFlow(v0_5);
        this.h = androidx.paging.CachedPagingDataKt.cachedIn(kotlinx.coroutines.flow.FlowKt.transformLatest(kotlinx.coroutines.flow.FlowKt.combine(kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(new com.yunke.helper.ui.newMain.viewModel.CusListViewModel$special$$inlined$map$1(v8_1)), kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(new com.yunke.helper.ui.newMain.viewModel.CusListViewModel$special$$inlined$map$2(v8_1)), v0_5, new com.yunke.helper.ui.newMain.viewModel.CusListViewModel$pagedList$3(0)), new com.yunke.helper.ui.newMain.viewModel.CusListViewModel$special$$inlined$flatMapLatest$1(0, this)), androidx.lifecycle.ViewModelKt.getViewModelScope(this));
        return;
    }

    public static final synthetic com.yunke.helper.ui.newMain.repository.CusListRepository a(com.yunke.helper.ui.newMain.viewModel.CusListViewModel p0)
    {
        return p0.b;
    }

    public static final synthetic kotlinx.coroutines.flow.MutableStateFlow b(com.yunke.helper.ui.newMain.viewModel.CusListViewModel p0)
    {
        return p0.d;
    }

    public static final synthetic void c(com.yunke.helper.ui.newMain.viewModel.CusListViewModel p0, boolean p1)
    {
        p0.c = p1;
        return;
    }

    public static synthetic void e()
    {
        return;
    }

    private final void i()
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.viewModel.CusListViewModel$loadAccounts$1(this, 0), 3, 0);
        return;
    }

    public final kotlinx.coroutines.flow.Flow d()
    {
        return this.h;
    }

    public final kotlinx.coroutines.flow.StateFlow f()
    {
        return this.g;
    }

    public final com.yunke.helper.ui.newMain.model.CusListType g()
    {
        return this.a;
    }

    public final kotlinx.coroutines.flow.StateFlow h()
    {
        return this.e;
    }

    public final void j()
    {
        this.i();
        if (this.c) {
            kotlinx.coroutines.flow.MutableStateFlow v0_1 = this.f;
            v0_1.setValue(Integer.valueOf((((Number) v0_1.getValue()).intValue() + 1)));
            return;
        } else {
            return;
        }
    }

    public final void k(com.yunke.helper.ui.newMain.model.NoReplyType p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "tabType");
        if (((com.yunke.helper.ui.newMain.viewModel.CusUiListState) this.d.getValue()).h() != p10) {
            kotlinx.coroutines.flow.MutableStateFlow v0_5 = this.d;
            while(true) {
                Object v1 = v0_5.getValue();
                if (v0_5.compareAndSet(v1, com.yunke.helper.ui.newMain.viewModel.CusUiListState.f(((com.yunke.helper.ui.newMain.viewModel.CusUiListState) v1), p10, 0, 0, 0, 14, 0))) {
                    break;
                }
            }
        }
        return;
    }

    public final void l(String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "wxId");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.ui.newMain.viewModel.CusUiListState) this.d.getValue()).i(), p10)) {
            kotlinx.coroutines.flow.MutableStateFlow v0_1 = this.d;
            while(true) {
                Object v1 = v0_1.getValue();
                if (v0_1.compareAndSet(v1, com.yunke.helper.ui.newMain.viewModel.CusUiListState.f(((com.yunke.helper.ui.newMain.viewModel.CusUiListState) v1), 0, 0, 0, p10, 7, 0))) {
                    break;
                }
            }
        }
        return;
    }
}

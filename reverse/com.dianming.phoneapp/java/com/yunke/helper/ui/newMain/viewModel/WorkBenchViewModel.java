package com.yunke.helper.ui.newMain.viewModel;
public final class WorkBenchViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int e = 8;
    private final com.yunke.helper.ui.newMain.repository.FunctionSettingRepository a;
    private final kotlinx.coroutines.flow.MutableStateFlow b;
    private final kotlinx.coroutines.flow.StateFlow c;
    private String d;

    static WorkBenchViewModel()
    {
        return;
    }

    public WorkBenchViewModel()
    {
        this.a = new com.yunke.helper.ui.newMain.repository.FunctionSettingRepository();
        kotlinx.coroutines.flow.StateFlow v0_4 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(kotlin.collections.CollectionsKt.emptyList());
        this.b = v0_4;
        this.c = kotlinx.coroutines.flow.FlowKt.asStateFlow(v0_4);
        this.f();
        return;
    }

    public static final synthetic String a(com.yunke.helper.ui.newMain.viewModel.WorkBenchViewModel p0)
    {
        return p0.d;
    }

    public static final synthetic com.yunke.helper.ui.newMain.repository.FunctionSettingRepository b(com.yunke.helper.ui.newMain.viewModel.WorkBenchViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic kotlinx.coroutines.flow.MutableStateFlow c(com.yunke.helper.ui.newMain.viewModel.WorkBenchViewModel p0)
    {
        return p0.b;
    }

    public static final synthetic void d(com.yunke.helper.ui.newMain.viewModel.WorkBenchViewModel p0, String p1)
    {
        p0.d = p1;
        return;
    }

    public final kotlinx.coroutines.flow.StateFlow e()
    {
        return this.c;
    }

    public final void f()
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.viewModel.WorkBenchViewModel$load$1(this, 0), 3, 0);
        return;
    }

    public final void g()
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.viewModel.WorkBenchViewModel$refresh$1(this, 0), 3, 0);
        return;
    }

    public final void h()
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.viewModel.WorkBenchViewModel$refreshFrequency$1(this, 0), 3, 0);
        return;
    }
}

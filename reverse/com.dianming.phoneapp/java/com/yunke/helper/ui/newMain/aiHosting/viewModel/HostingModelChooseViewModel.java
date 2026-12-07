package com.yunke.helper.ui.newMain.aiHosting.viewModel;
public final class HostingModelChooseViewModel extends androidx.lifecycle.ViewModel {
    public static final int e = 8;
    private final com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository a;
    private final kotlinx.coroutines.flow.MutableStateFlow b;
    private final kotlinx.coroutines.flow.StateFlow c;
    private boolean d;

    static HostingModelChooseViewModel()
    {
        return;
    }

    public HostingModelChooseViewModel()
    {
        this.a = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository();
        kotlinx.coroutines.flow.StateFlow v0_1 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseUiState(0, 0, 0, 7, 0));
        this.b = v0_1;
        this.c = kotlinx.coroutines.flow.FlowKt.asStateFlow(v0_1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository a(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic kotlinx.coroutines.flow.MutableStateFlow b(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseViewModel p0)
    {
        return p0.b;
    }

    private final void e(String p7)
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseViewModel$load$1(this, p7, 0), 3, 0);
        return;
    }

    public final kotlinx.coroutines.flow.StateFlow c()
    {
        return this.c;
    }

    public final void d(String p9, String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "robotType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "currentModelId");
        if (!this.d) {
            this.d = 1;
            kotlinx.coroutines.flow.MutableStateFlow v0_4 = this.b;
            while(true) {
                Object v1 = v0_4.getValue();
                if (v0_4.compareAndSet(v1, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseUiState.e(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseUiState) v1), 0, p10, 0, 5, 0))) {
                    break;
                }
            }
            this.e(p9);
            return;
        } else {
            return;
        }
    }

    public final void f(com.yunke.repository.model.GetEnterpriseAiListModel p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "model");
        kotlinx.coroutines.flow.MutableStateFlow v0_1 = this.b;
        do {
            boolean v1_1 = v0_1.getValue();
        } while(!v0_1.compareAndSet(v1_1, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseUiState.e(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingModelChooseUiState) v1_1), 0, p9.getId(), 0, 5, 0)));
        return;
    }
}

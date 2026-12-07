package com.yunke.helper.ui.materialHome.assistreply.viewModel;
public final class AssistReplySettingViewModel extends androidx.lifecycle.ViewModel {
    public static final int i = 8;
    private final com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository a;
    private final kotlinx.coroutines.flow.MutableStateFlow b;
    private final kotlinx.coroutines.flow.StateFlow c;
    private final kotlinx.coroutines.channels.Channel d;
    private final kotlinx.coroutines.flow.Flow e;
    private Integer f;
    private boolean g;
    private final kotlinx.coroutines.flow.StateFlow h;

    static AssistReplySettingViewModel()
    {
        return;
    }

    public AssistReplySettingViewModel()
    {
        this.a = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository();
        kotlinx.coroutines.flow.StateFlow v0_1 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(new com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingUiState(0, 0, 0, 0, 15, 0));
        this.b = v0_1;
        this.c = kotlinx.coroutines.flow.FlowKt.asStateFlow(v0_1);
        kotlinx.coroutines.flow.StateFlow v0_5 = kotlinx.coroutines.channels.ChannelKt.Channel$default(-2, 0, 0, 6, 0);
        this.d = v0_5;
        this.e = kotlinx.coroutines.flow.FlowKt.receiveAsFlow(v0_5);
        this.l();
        this.h = com.yunke.helper.assistreply.AssistOverlayCoordinator.a.q();
        return;
    }

    public static final synthetic com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository a(com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic kotlinx.coroutines.channels.Channel b(com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingViewModel p0)
    {
        return p0.d;
    }

    public static final synthetic kotlinx.coroutines.flow.MutableStateFlow c(com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingViewModel p0)
    {
        return p0.b;
    }

    public static final synthetic void d(com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingViewModel p0, boolean p1)
    {
        p0.g = p1;
        return;
    }

    public static final synthetic void e(com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingViewModel p0, Integer p1)
    {
        p0.f = p1;
        return;
    }

    private final void l()
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingViewModel$loadConfig$1(this, 0), 3, 0);
        return;
    }

    public static synthetic void o(com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingViewModel p0, String p1, String p2, String p3, String p4, int p5, Object p6)
    {
        if ((p5 & 8) != 0) {
            p4 = 0;
        }
        p0.n(p1, p2, p3, p4);
        return;
    }

    public final String f()
    {
        String v0_8 = ((com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingUiState) this.b.getValue()).i();
        if (kotlin.text.StringsKt.isBlank(v0_8)) {
            v0_8 = 0;
        }
        if (v0_8 != null) {
            String v0_4 = ((com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingUiState) this.b.getValue()).j();
            if (v0_4 != null) {
                return v0_4;
            }
        }
        return "";
    }

    public final String g()
    {
        return ((com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingUiState) this.b.getValue()).i();
    }

    public final String h()
    {
        String v0_1 = ((com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingUiState) this.b.getValue()).g();
        if (v0_1 == null) {
            String v0_4 = this.f;
            if (v0_4 == null) {
                v0_1 = 0;
            } else {
                v0_1 = v0_4.toString();
            }
            if (v0_1 == null) {
                v0_1 = "";
            }
        }
        return v0_1;
    }

    public final kotlinx.coroutines.flow.StateFlow i()
    {
        return this.h;
    }

    public final kotlinx.coroutines.flow.Flow j()
    {
        return this.e;
    }

    public final kotlinx.coroutines.flow.StateFlow k()
    {
        return this.c;
    }

    public final void m(int p2)
    {
        com.yunke.helper.assistreply.AssistOverlayCoordinator.a.C(p2);
        return;
    }

    public final void n(String p5, String p6, String p7, String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "robotId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "robotType");
        if ((!kotlin.text.StringsKt.isBlank(p5)) && (!kotlin.text.StringsKt.isBlank(p6))) {
            kotlinx.coroutines.flow.MutableStateFlow v0_2 = this.b;
            do {
                String v3_1;
                boolean v1_0 = v0_2.getValue();
                com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingUiState v2_1 = ((com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingUiState) v1_0);
                if (p8 != null) {
                    if (kotlin.text.StringsKt.isBlank(p8)) {
                        v3_1 = "暂无描述";
                    } else {
                        v3_1 = p8;
                    }
                } else {
                    v3_1 = v2_1.h();
                }
            } while(!v0_2.compareAndSet(v1_0, v2_1.e(p5, p6, v3_1, p7)));
        }
        return;
    }

    public final void p()
    {
        if (!this.g) {
            this.l();
            return;
        } else {
            return;
        }
    }
}

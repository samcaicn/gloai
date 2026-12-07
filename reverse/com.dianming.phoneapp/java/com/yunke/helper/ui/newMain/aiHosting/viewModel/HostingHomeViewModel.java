package com.yunke.helper.ui.newMain.aiHosting.viewModel;
public final class HostingHomeViewModel extends androidx.lifecycle.ViewModel {
    private static final com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel$Companion i = None;
    public static final int j = 0;
    private static final long k = 60000;
    private static final String l = "HostingHome";
    private final com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository a;
    private final kotlinx.coroutines.flow.MutableStateFlow b;
    private final kotlinx.coroutines.flow.StateFlow c;
    private final kotlinx.coroutines.flow.Flow d;
    private final kotlinx.coroutines.channels.Channel e;
    private final kotlinx.coroutines.flow.Flow f;
    private boolean g;
    private boolean h;

    static HostingHomeViewModel()
    {
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel.i = new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel$Companion(0);
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel.j = 8;
        return;
    }

    public HostingHomeViewModel()
    {
        this.a = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository();
        kotlinx.coroutines.flow.Flow v0_1 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(new com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState(0, 0, 0, 0, 0, 0, 0, 0, 255, 0));
        this.b = v0_1;
        this.c = kotlinx.coroutines.flow.FlowKt.asStateFlow(v0_1);
        this.y();
        this.d = androidx.paging.CachedPagingDataKt.cachedIn(new androidx.paging.Pager(new androidx.paging.PagingConfig(10, 0, 0, 10, 0, 0, 54, 0), 0, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel$logPagedList$1(this), 2, 0).getFlow(), androidx.lifecycle.ViewModelKt.getViewModelScope(this));
        kotlinx.coroutines.flow.Flow v0_7 = kotlinx.coroutines.channels.ChannelKt.Channel$default(-2, 0, 0, 6, 0);
        this.e = v0_7;
        this.f = kotlinx.coroutines.flow.FlowKt.receiveAsFlow(v0_7);
        return;
    }

    private final void B(boolean p4)
    {
        String v0_0 = this.x();
        v0_0.p(Boolean.valueOf(p4));
        v0_0.q(Boolean.valueOf(p4));
        if (p4 != null) {
            v0_0.j(System.currentTimeMillis());
        }
        com.yunke.common.utils.b0.s("key_custody_time", com.yunke.util.GsonUtils.a.d(v0_0));
        return;
    }

    public static final synthetic void a(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel p0, com.yunke.repository.model.GetChooseEnterpriseBodyModel p1)
    {
        p0.l(p1);
        return;
    }

    public static final synthetic void b(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel p0, com.yunke.repository.model.GetChooseEnterpriseBodyModel p1)
    {
        p0.m(p1);
        return;
    }

    public static final synthetic boolean c(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel p0)
    {
        return p0.h;
    }

    public static final synthetic com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository d(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic kotlinx.coroutines.channels.Channel e(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel p0)
    {
        return p0.e;
    }

    public static final synthetic kotlinx.coroutines.flow.MutableStateFlow f(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel p0)
    {
        return p0.b;
    }

    public static final synthetic void g(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel p0)
    {
        p0.t();
        return;
    }

    public static final synthetic void h(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel p0)
    {
        p0.w();
        return;
    }

    public static final synthetic com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity i(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel p0)
    {
        return p0.x();
    }

    public static final synthetic void j(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel p0, boolean p1)
    {
        p0.h = p1;
        return;
    }

    private final void k(com.yunke.repository.model.GetChooseEnterpriseBodyModel p14)
    {
        String v0_0 = this.x();
        v0_0.r(p14.getType());
        v0_0.j(System.currentTimeMillis());
        boolean v1_10 = Boolean.TRUE;
        v0_0.p(v1_10);
        v0_0.q(v1_10);
        v0_0.l(p14.getRobotId());
        v0_0.m(p14.getRobotName());
        v0_0.n(p14.getRobotType());
        com.yunke.common.utils.b0.s("key_custody_time", com.yunke.util.GsonUtils.a.d(v0_0));
        boolean v1_5 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "mContext");
        com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.l(v1_5);
        String v0_3 = this.b;
        do {
            boolean v1_7 = v0_3.getValue();
        } while(!v0_3.compareAndSet(v1_7, com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState.j(((com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState) v1_7), 0, Boolean.TRUE, 0, 0, 0, 0, 0, 0, 253, 0)));
        int v14_3;
        String v0_4 = p14.getRobotId();
        int v14_2 = kotlin.text.StringsKt.toIntOrNull(p14.getRobotType());
        if (v14_2 == 0) {
            v14_3 = 2;
        } else {
            v14_3 = v14_2.intValue();
        }
        this.s(v0_4, v14_3);
        return;
    }

    private final void l(com.yunke.repository.model.GetChooseEnterpriseBodyModel p13)
    {
        boolean v0_0 = this.x();
        if (p13 != null) {
            v0_0.r(p13.getType());
        }
        kotlinx.coroutines.flow.MutableStateFlow v13_9 = Boolean.FALSE;
        v0_0.p(v13_9);
        v0_0.q(v13_9);
        v0_0.j(System.currentTimeMillis());
        com.yunke.common.utils.b0.s("key_custody_time", com.yunke.util.GsonUtils.a.d(v0_0));
        com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.b(com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a, 0, 1, 0);
        com.yunke.helper.ui.windows.Windows.a.w("msg_deposit_ai");
        kotlinx.coroutines.flow.MutableStateFlow v13_5 = com.yunke.helper.script.Script.a;
        v13_5.x(0);
        v13_5.y(0);
        com.yunke.util.TaskAutoManager.a.v(0);
        kotlinx.coroutines.flow.MutableStateFlow v13_7 = this.b;
        do {
            boolean v0_5 = v13_7.getValue();
        } while(!v13_7.compareAndSet(v0_5, com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState.j(((com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState) v0_5), 0, Boolean.FALSE, 0, 0, 0, 0, 0, 0, 253, 0)));
        return;
    }

    private final void m(com.yunke.repository.model.GetChooseEnterpriseBodyModel p14)
    {
        int v0_0 = this.b;
        do {
            com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState v1_3 = v0_0.getValue();
        } while(!v0_0.compareAndSet(v1_3, com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState.j(((com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState) v1_3), 0, 0, 0, 0, p14.getRobotId(), p14.getRobotName(), p14.getRobotType(), 0, 143, 0)));
        com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState v1_5 = 2;
        if ((p14.getStatus() == 2) || (this.r())) {
            if (p14.getStatus() != 2) {
                this.k(p14);
                return;
            } else {
                this.l(p14);
                if (p14.getRobotId().length() > 0) {
                    int v0_6 = p14.getRobotId();
                    boolean v14_3 = kotlin.text.StringsKt.toIntOrNull(p14.getRobotType());
                    if (v14_3) {
                        v1_5 = v14_3.intValue();
                    }
                    this.s(v0_6, v1_5);
                }
                return;
            }
        } else {
            if (this.g) {
                if ((android.os.SystemClock.uptimeMillis() - com.yunke.helper.UiApp.PROCESS_START_UPTIME) >= 60000) {
                    kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel$applyWorkInfo$4(this, 0), 3, 0);
                    this.l(p14);
                    return;
                } else {
                    com.yunke.util.j.d("--forceStopWork--skip, app just restarted");
                    int v0_12 = this.b;
                    do {
                        boolean v14_5 = v0_12.getValue();
                    } while(!v0_12.compareAndSet(v14_5, com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState.j(((com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState) v14_5), 0, Boolean.TRUE, 0, 0, 0, 0, 0, 0, 253, 0)));
                }
            } else {
                com.yunke.util.j.d("--forceStopWork--skip, vipInfo not ready");
                int v0_13 = this.b;
                do {
                    boolean v14_8 = v0_13.getValue();
                } while(!v0_13.compareAndSet(v14_8, com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState.j(((com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState) v14_8), 0, Boolean.TRUE, 0, 0, 0, 0, 0, 0, 253, 0)));
            }
            return;
        }
    }

    private final boolean r()
    {
        if ((((com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState) this.b.getValue()).q() != com.yunke.helper.ui.newMain.aiHosting.model.HostingVipGate.b) || (!com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0()))) {
            return 0;
        } else {
            return 1;
        }
    }

    private final void s(String p8, int p9)
    {
        if (p8.length() != 0) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel$loadRobotConfig$1(this, p8, p9, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    private final void t()
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel$loadWorkInfo$1(this, 0), 3, 0);
        return;
    }

    private final void w()
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel$prefetchVideoCommentSettings$1(this, 0), 3, 0);
        return;
    }

    private final com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity x()
    {
        com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity v0_5 = com.yunke.common.utils.b0.h("key_custody_time", "");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "string");
        if (v0_5.length() <= 0) {
            return new com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity();
        } else {
            com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity v0_3 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) com.yunke.util.GsonUtils.a.a(v0_5, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity));
            if (v0_3 == null) {
                v0_3 = new com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity();
            }
            return v0_3;
        }
    }

    public final void A()
    {
        this.g = 1;
        return;
    }

    public final void n()
    {
        if (!((com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState) this.b.getValue()).p()) {
            com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm v0_7 = this.b;
            do {
                int v1_3 = v0_7.getValue();
            } while(!v0_7.compareAndSet(v1_3, com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState.j(((com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState) v1_3), 0, 0, 0, 0, 0, 0, 0, 1, 127, 0)));
            com.yunke.common.utils.b0.s("KEY_CUSTODY_CLOSED_TYPE", "true");
            this.B(0);
            com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.b(com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a, 0, 1, 0);
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel$closeHosting$2(this, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public final kotlinx.coroutines.flow.Flow o()
    {
        return this.d;
    }

    public final kotlinx.coroutines.flow.Flow p()
    {
        return this.f;
    }

    public final kotlinx.coroutines.flow.StateFlow q()
    {
        return this.c;
    }

    public final void u(String p14, String p15, String p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "robotId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "robotName");
        String v8 = p16;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "robotType");
        kotlinx.coroutines.flow.MutableStateFlow v0_3 = this.b;
        while(true) {
            Object v12 = v0_3.getValue();
            if (v0_3.compareAndSet(v12, com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState.j(((com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState) v12), 0, 0, 0, 0, p14, p15, v8, 0, 143, 0))) {
                break;
            }
            v8 = p16;
        }
        this.t();
        return;
    }

    public final void v()
    {
        if (!((com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState) this.b.getValue()).p()) {
            int v0_10 = this.b;
            do {
                android.app.Application v1_5 = v0_10.getValue();
            } while(!v0_10.compareAndSet(v1_5, com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState.j(((com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState) v1_5), 0, 0, 0, 0, 0, 0, 0, 1, 127, 0)));
            android.app.Application v1_1 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "mContext");
            com.yunke.util.TaskAutoManager.a.q(v1_1);
            com.yunke.common.utils.b0.s("KEY_CUSTODY_CLOSED_TYPE", "");
            this.h = 1;
            this.B(1);
            com.yunke.util.TaskGlobalTimesManager.a.l("key_start_time");
            android.app.Application v1_4 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "mContext");
            com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.n(v1_4, 0);
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel$openHosting$2(this, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public final void y()
    {
        com.yunke.util.LogUtils.a.c("------主页刷新-------");
        this.h = 0;
        com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.m();
        this.t();
        this.w();
        return;
    }

    public final void z(boolean p14)
    {
        kotlinx.coroutines.flow.MutableStateFlow v0 = this.b;
        do {
            com.yunke.helper.ui.newMain.aiHosting.model.HostingVipGate v3;
            boolean v1_0 = v0.getValue();
            if (!p14) {
                v3 = com.yunke.helper.ui.newMain.aiHosting.model.HostingVipGate.c;
            } else {
                v3 = com.yunke.helper.ui.newMain.aiHosting.model.HostingVipGate.b;
            }
        } while(!v0.compareAndSet(v1_0, com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState.j(((com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState) v1_0), v3, 0, 0, 0, 0, 0, 0, 0, 254, 0)));
        return;
    }
}

package com.yunke.helper.ui.newMain.frag;
final class NewHostingFragment$onCreateView$1$1$2$1 implements kotlinx.coroutines.flow.FlowCollector {
    final synthetic com.yunke.helper.ui.newMain.frag.NewHostingFragment a;

    NewHostingFragment$onCreateView$1$1$2$1(com.yunke.helper.ui.newMain.frag.NewHostingFragment p1)
    {
        this.a = p1;
        return;
    }

    public final Object a(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeEvent p3, kotlin.coroutines.Continuation p4)
    {
        if (!(p3 instanceof com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeEvent$Toast)) {
            if ((p3 instanceof com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeEvent$KickFirstRound)) {
                com.yunke.repository.model.GetEnterpriseBodyDetailsModel v3_5 = ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeEvent$KickFirstRound) p3).d();
                android.content.Context v0_0 = this.a.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_0, "requireContext()");
                com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.f(v3_5, v0_0, 0);
            }
        } else {
            com.yunke.common.util.a.b(this.a.requireContext(), ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeEvent$Toast) p3).d());
        }
        return kotlin.Unit.INSTANCE;
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.Continuation p2)
    {
        return this.a(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeEvent) p1), p2);
    }
}

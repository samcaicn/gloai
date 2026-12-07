package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingEmployeeChooseScreenKt$HostingEmployeeChooseScreen$1$1 implements kotlinx.coroutines.flow.FlowCollector {
    final synthetic kotlin.jvm.functions.Function1 a;
    final synthetic kotlin.jvm.functions.Function0 b;
    final synthetic kotlin.jvm.functions.Function4 c;

    HostingEmployeeChooseScreenKt$HostingEmployeeChooseScreen$1$1(kotlin.jvm.functions.Function1 p1, kotlin.jvm.functions.Function0 p2, kotlin.jvm.functions.Function4 p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final Object a(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseEvent p4, kotlin.coroutines.Continuation p5)
    {
        if (!(p4 instanceof com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseEvent$ShowToast)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p4, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseEvent$ShowModifyBlocked.a)) {
                if ((p4 instanceof com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseEvent$FinishWithResult)) {
                    this.c.invoke(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseEvent$FinishWithResult) p4).h(), ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseEvent$FinishWithResult) p4).i(), ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseEvent$FinishWithResult) p4).j(), ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseEvent$FinishWithResult) p4).g());
                }
            } else {
                this.b.invoke();
            }
        } else {
            this.a.invoke(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseEvent$ShowToast) p4).d());
        }
        return kotlin.Unit.INSTANCE;
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.Continuation p2)
    {
        return this.a(((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseEvent) p1), p2);
    }
}

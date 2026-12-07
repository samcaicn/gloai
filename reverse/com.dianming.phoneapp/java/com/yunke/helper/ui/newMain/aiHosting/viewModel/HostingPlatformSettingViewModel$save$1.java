package com.yunke.helper.ui.newMain.aiHosting.viewModel;
final class HostingPlatformSettingViewModel$save$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingViewModel b;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState c;

    HostingPlatformSettingViewModel$save$1(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingViewModel p1, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingUiState p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingViewModel$save$1(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingViewModel$save$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p14)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingEvent$FinishWithResult v1_0 = this.a;
        if (v1_0 == null) {
            String v5_5;
            kotlin.ResultKt.throwOnFailure(p14);
            Object v14_6 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingViewModel.b(this.b);
            String v3_1 = kotlin.collections.CollectionsKt.joinToString$default(this.c.k(), ",", 0, 0, 0, 0, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingViewModel$save$1$1.a, 30, 0);
            String vtmp6 = com.yunke.util.GsonUtils.a.d(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingViewModel.a(this.b));
            if (!this.c.j()) {
                v5_5 = "0";
            } else {
                v5_5 = "1";
            }
            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingEvent$FinishWithResult v1_1 = new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingEvent$FinishWithResult(v3_1, vtmp6, v5_5);
            this.a = 1;
            if (v14_6.send(v1_1, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p14);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}

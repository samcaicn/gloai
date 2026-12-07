package com.yunke.helper.ui.newMain.aiHosting.viewModel;
final class HostingAiReplyViewModel$save$4 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel b;
    final synthetic com.yunke.common.net.request.hosting.HostingV2ConfigEntity c;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState d;
    final synthetic int e;

    HostingAiReplyViewModel$save$4(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel p1, com.yunke.common.net.request.hosting.HostingV2ConfigEntity p2, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState p3, int p4, kotlin.coroutines.Continuation p5)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p7, kotlin.coroutines.Continuation p8)
    {
        return new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel$save$4(this.b, this.c, this.d, this.e, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel$save$4) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.common.net.request.hosting.HostingV2ConfigEntity v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p6);
            kotlin.Unit v6_5 = this.b;
            com.yunke.common.net.request.hosting.HostingV2ConfigEntity v1_1 = this.c;
            String v3_0 = this.d.y();
            int v4 = this.e;
            this.a = 1;
            if (com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel.f(v6_5, v1_1, v3_0, v4, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p6);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}

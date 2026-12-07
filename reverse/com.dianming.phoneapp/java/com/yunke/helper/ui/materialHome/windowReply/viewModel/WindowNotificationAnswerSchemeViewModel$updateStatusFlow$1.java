package com.yunke.helper.ui.materialHome.windowReply.viewModel;
final class WindowNotificationAnswerSchemeViewModel$updateStatusFlow$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;
    final synthetic String c;
    final synthetic int d;
    final synthetic boolean e;

    WindowNotificationAnswerSchemeViewModel$updateStatusFlow$1(String p1, int p2, boolean p3, kotlin.coroutines.Continuation p4)
    {
        this.c = p1;
        this.d = p2;
        this.e = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p5, kotlin.coroutines.Continuation p6)
    {
        com.yunke.helper.ui.materialHome.windowReply.viewModel.WindowNotificationAnswerSchemeViewModel$updateStatusFlow$1 v0_1 = new com.yunke.helper.ui.materialHome.windowReply.viewModel.WindowNotificationAnswerSchemeViewModel$updateStatusFlow$1(this.c, this.d, this.e, p6);
        v0_1.b = p5;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.channels.ProducerScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.channels.ProducerScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.materialHome.windowReply.viewModel.WindowNotificationAnswerSchemeViewModel$updateStatusFlow$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        retrofit2.Call v1_4 = this.a;
        if (v1_4 == null) {
            kotlin.ResultKt.throwOnFailure(p5);
            kotlin.Unit v5_6 = ((kotlinx.coroutines.channels.ProducerScope) this.b);
            v5_6.trySend-JP2dKIU(com.yunke.helper.ui.materialHome.windowReply.viewModel.WindowNotificationAnswerSchemeViewModel$UpdateStatusState$Loading.b);
            retrofit2.Call v1_6 = com.yunke.common.net.d.witchNewWxz().n0(new com.yunke.common.net.request.UpdateAutoReplyStatusBody().setId(this.c).setStatus(this.d).setUseDefault(this.e));
            v1_6.enqueue(new com.yunke.helper.ui.materialHome.windowReply.viewModel.WindowNotificationAnswerSchemeViewModel$updateStatusFlow$1$1(v5_6));
            com.yunke.helper.ui.materialHome.windowReply.viewModel.WindowNotificationAnswerSchemeViewModel$updateStatusFlow$1$2 v3_7 = new com.yunke.helper.ui.materialHome.windowReply.viewModel.WindowNotificationAnswerSchemeViewModel$updateStatusFlow$1$2(v1_6);
            this.a = 1;
            if (kotlinx.coroutines.channels.ProduceKt.awaitClose(v5_6, v3_7, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_4 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p5);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}

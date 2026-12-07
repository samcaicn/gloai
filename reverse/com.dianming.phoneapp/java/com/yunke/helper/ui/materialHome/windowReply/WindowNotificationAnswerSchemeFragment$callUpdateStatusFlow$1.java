package com.yunke.helper.ui.materialHome.windowReply;
final class WindowNotificationAnswerSchemeFragment$callUpdateStatusFlow$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic kotlin.jvm.functions.Function0 b;
    final synthetic kotlin.jvm.functions.Function0 c;
    final synthetic com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment d;

    WindowNotificationAnswerSchemeFragment$callUpdateStatusFlow$1(kotlin.jvm.functions.Function0 p1, kotlin.jvm.functions.Function0 p2, com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$callUpdateStatusFlow$1(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$callUpdateStatusFlow$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p7)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$callUpdateStatusFlow$1$1 v1_2 = this.a;
        if (v1_2 == null) {
            kotlin.ResultKt.throwOnFailure(p7);
            kotlin.Unit v7_7 = ((kotlinx.coroutines.flow.Flow) this.b.invoke());
            com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$callUpdateStatusFlow$1$1 v1_1 = new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$callUpdateStatusFlow$1$1(this.c, this.d, 0);
            this.a = 1;
            if (kotlinx.coroutines.flow.FlowKt.collectLatest(v7_7, v1_1, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p7);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}

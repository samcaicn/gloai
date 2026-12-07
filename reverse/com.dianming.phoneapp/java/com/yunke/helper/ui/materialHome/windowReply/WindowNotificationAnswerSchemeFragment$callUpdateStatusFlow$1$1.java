package com.yunke.helper.ui.materialHome.windowReply;
final class WindowNotificationAnswerSchemeFragment$callUpdateStatusFlow$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    synthetic Object b;
    final synthetic kotlin.jvm.functions.Function0 c;
    final synthetic com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment d;

    WindowNotificationAnswerSchemeFragment$callUpdateStatusFlow$1$1(kotlin.jvm.functions.Function0 p1, com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment p2, kotlin.coroutines.Continuation p3)
    {
        this.c = p1;
        this.d = p2;
        super(2, p3);
        return;
    }

    public final Object a(com.yunke.helper.ui.materialHome.windowReply.viewModel.WindowNotificationAnswerSchemeViewModel$UpdateStatusState p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$callUpdateStatusFlow$1$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$callUpdateStatusFlow$1$1 v0_1 = new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$callUpdateStatusFlow$1$1(this.c, this.d, p5);
        v0_1.b = p4;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.a(((com.yunke.helper.ui.materialHome.windowReply.viewModel.WindowNotificationAnswerSchemeViewModel$UpdateStatusState) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p2);
            kotlin.Unit v2_7 = ((com.yunke.helper.ui.materialHome.windowReply.viewModel.WindowNotificationAnswerSchemeViewModel$UpdateStatusState) this.b);
            if ((v2_7 instanceof com.yunke.helper.ui.materialHome.windowReply.viewModel.WindowNotificationAnswerSchemeViewModel$UpdateStatusState$Error)) {
                this.c.invoke();
                com.yunke.common.util.a.b(this.d.requireActivity(), ((com.yunke.helper.ui.materialHome.windowReply.viewModel.WindowNotificationAnswerSchemeViewModel$UpdateStatusState$Error) v2_7).d());
            }
            return kotlin.Unit.INSTANCE;
        }
    }
}

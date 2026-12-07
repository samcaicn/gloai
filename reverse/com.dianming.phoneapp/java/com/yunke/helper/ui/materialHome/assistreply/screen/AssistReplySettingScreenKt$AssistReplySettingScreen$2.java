package com.yunke.helper.ui.materialHome.assistreply.screen;
final class AssistReplySettingScreenKt$AssistReplySettingScreen$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingViewModel b;
    final synthetic kotlin.jvm.functions.Function1 c;

    AssistReplySettingScreenKt$AssistReplySettingScreen$2(com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingViewModel p1, kotlin.jvm.functions.Function1 p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AssistReplySettingScreen$2(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AssistReplySettingScreen$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AssistReplySettingScreen$2$1 v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p5);
            kotlin.Unit v5_6 = this.b.j();
            com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AssistReplySettingScreen$2$1 v1_0 = new com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AssistReplySettingScreen$2$1(this.c);
            this.a = 1;
            if (v5_6.collect(v1_0, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p5);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}

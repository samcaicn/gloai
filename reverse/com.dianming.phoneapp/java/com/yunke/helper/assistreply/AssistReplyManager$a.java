package com.yunke.helper.assistreply;
final class AssistReplyManager$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;

    AssistReplyManager$a(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        com.yunke.helper.assistreply.AssistReplyManager$a v0_1 = new com.yunke.helper.assistreply.AssistReplyManager$a(p3);
        v0_1.b = p2;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.assistreply.AssistReplyManager$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlinx.coroutines.flow.SharedFlow v1_2 = this.a;
        if (v1_2 == null) {
            kotlin.ResultKt.throwOnFailure(p5);
            kotlin.KotlinNothingValueException v5_7 = ((kotlinx.coroutines.CoroutineScope) this.b);
            kotlinx.coroutines.flow.SharedFlow v1_1 = com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate.y.a().F();
            com.yunke.helper.assistreply.AssistReplyManager$a$a v3_1 = new com.yunke.helper.assistreply.AssistReplyManager$a$a(v5_7);
            this.a = 1;
            if (v1_1.collect(v3_1, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_2 == 1) {
                kotlin.ResultKt.throwOnFailure(p5);
            } else {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        throw new kotlin.KotlinNothingValueException();
    }
}

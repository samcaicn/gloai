package com.yunke.helper.assistreply;
final class AssistReplyManager$d0 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    int b;
    int c;
    int d;

    AssistReplyManager$d0(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        return new com.yunke.helper.assistreply.AssistReplyManager$d0(p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.assistreply.AssistReplyManager$d0) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p8)
    {
        int v1_1;
        Object v8_1;
        Object v8_4;
        Object v4_1;
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_2 = this.d;
        if (v1_2 == 0) {
            kotlin.ResultKt.throwOnFailure(p8);
            v8_4 = 5;
            v1_1 = 0;
            if (v1_1 >= v8_4) {
                return kotlin.Unit.INSTANCE;
            } else {
                this.a = v8_4;
                this.b = v1_1;
                this.c = v1_1;
                this.d = 1;
                if (com.yunke.helper.assistreply.AssistReplyManager.r(com.yunke.helper.assistreply.AssistReplyManager.a, this) != v0_0) {
                    v4_1 = v8_4;
                    v8_1 = v1_1;
                    long v5_1 = com.yunke.helper.assistreply.AssistReplyManager.l();
                    if ((v5_1 == 0) || (com.yunke.helper.assistreply.AssistReplyManager.a.Y().contains(v5_1.p()))) {
                        if (v8_1 < 4) {
                            this.a = v4_1;
                            this.b = v1_1;
                            this.d = 2;
                            if (kotlinx.coroutines.DelayKt.delay(300, this) == v0_0) {
                            }
                        } else {
                            v8_4 = v4_1;
                            v1_1++;
                        }
                    } else {
                        return kotlin.Unit.INSTANCE;
                    }
                }
            }
        } else {
            if (v1_2 == 1) {
                int v1_0 = this.c;
                Object v4_0 = this.b;
                long v5_0 = this.a;
                kotlin.ResultKt.throwOnFailure(p8);
                v8_1 = v1_0;
                v1_1 = v4_0;
                v4_1 = v5_0;
            } else {
                if (v1_2 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v1_1 = this.b;
                    v4_1 = this.a;
                    kotlin.ResultKt.throwOnFailure(p8);
                }
            }
        }
        return v0_0;
    }
}

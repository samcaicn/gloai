package com.yunke.live.business.command;
final class LogcatEventsCommandHandler$onRemoteCommand$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    private synthetic Object L$0;
    int label;

    public LogcatEventsCommandHandler$onRemoteCommand$1(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.live.business.command.LogcatEventsCommandHandler$onRemoteCommand$1;
        this(p2);
        this.L$0 = p1;
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.command.LogcatEventsCommandHandler$onRemoteCommand$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        Object[] v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p4);
                this.label = 1;
                if (com.yunke.live.business.command.LogcatEventsCommandHandler.a(com.yunke.live.business.command.LogcatEventsCommandHandler.a, this) != v0_0) {
                    kotlin.l v3_5 = kotlin.Result.constructor-impl(kotlin.l.a);
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v3_2 = new IllegalStateException;
                    v3_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v3_2;
                } else {
                    kotlin.e.b(p4);
                }
            }
        } catch (kotlin.l v3_3) {
            v3_5 = kotlin.Result.constructor-impl(kotlin.e.a(v3_3));
        }
        kotlin.l v3_7 = kotlin.Result.exceptionOrNull-impl(v3_5);
        if (v3_7 != null) {
            Object[] v0_3 = new Object[0];
            timber.log.Timber.a.v("LogcatEventsCommandHandler").t(v3_7, "logcat events 流程异常", v0_3);
        }
        return kotlin.l.a;
    }
}

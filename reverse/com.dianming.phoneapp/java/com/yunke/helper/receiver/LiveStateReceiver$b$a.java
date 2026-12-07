package com.yunke.helper.receiver;
final class LiveStateReceiver$b$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.receiver.LiveStateReceiver b;

    LiveStateReceiver$b$a(com.yunke.helper.receiver.LiveStateReceiver p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.receiver.LiveStateReceiver$b$a(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.receiver.LiveStateReceiver$b$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p4);
            com.yunke.helper.task.TaskId.get().isDBTLive = 1;
            com.yunke.helper.receiver.LiveStateReceiver.a(this.b);
            com.yunke.util.TaskAutoManager.a.v(0);
            String v4_3 = com.yunke.helper.script.Script.a;
            if (!v4_3.o()) {
                if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
                    com.yunke.helper.task.m4.K1();
                    com.yunke.util.j.a("RPA状态变化", "关老脚本");
                }
            } else {
                com.yunke.helper.script.Script.s(v4_3, 0, 1, 0);
                com.yunke.util.j.a("RPA状态变化", "关新脚本");
            }
            return kotlin.Unit.INSTANCE;
        }
    }
}

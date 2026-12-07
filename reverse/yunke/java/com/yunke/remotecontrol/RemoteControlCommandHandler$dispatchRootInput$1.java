package com.yunke.remotecontrol;
final class RemoteControlCommandHandler$dispatchRootInput$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic j4.a $action;
    int label;

    public RemoteControlCommandHandler$dispatchRootInput$1(j4.a p1, kotlin.coroutines.c p2)
    {
        this.$action = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.remotecontrol.RemoteControlCommandHandler$dispatchRootInput$1(this.$action, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.remotecontrol.RemoteControlCommandHandler$dispatchRootInput$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v2_6 = new IllegalStateException;
            v2_6("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_6;
        } else {
            kotlin.e.b(p3);
            try {
                kotlin.l v2_2 = kotlin.Result.constructor-impl(this.$action.invoke());
            } catch (kotlin.l v2_3) {
                v2_2 = kotlin.Result.constructor-impl(kotlin.e.a(v2_3));
            }
            kotlin.l v2_5 = kotlin.Result.exceptionOrNull-impl(v2_2);
            if (v2_5 != null) {
                Object[] v0_3 = new Object[0];
                timber.log.Timber.a.v("RemoteControlCommandHandler").t(v2_5, "执行 root 远控输入失败", v0_3);
            }
            return kotlin.l.a;
        }
    }
}

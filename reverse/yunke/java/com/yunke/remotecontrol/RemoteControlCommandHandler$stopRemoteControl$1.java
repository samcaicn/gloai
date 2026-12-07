package com.yunke.remotecontrol;
final class RemoteControlCommandHandler$stopRemoteControl$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.base.YKAppContext $context;
    int label;

    public RemoteControlCommandHandler$stopRemoteControl$1(com.yunke.base.YKAppContext p1, kotlin.coroutines.c p2)
    {
        this.$context = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.remotecontrol.RemoteControlCommandHandler$stopRemoteControl$1(this.$context, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.remotecontrol.RemoteControlCommandHandler$stopRemoteControl$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        String v1_0 = kotlin.coroutines.intrinsics.a.e();
        Object[] v2_2 = this.label;
        if (v2_2 == null) {
            kotlin.e.b(p5);
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(1000, this) == v1_0) {
                return v1_0;
            }
        } else {
            if (v2_2 != 1) {
                kotlin.l v4_1 = new IllegalStateException;
                v4_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_1;
            } else {
                kotlin.e.b(p5);
            }
        }
        try {
            this.$context.stopService(new android.content.Intent(this.$context, com.yunke.remotecontrol.RemoteControlService));
            com.yunke.remotecontrol.c.a = 0;
            Object[] v2_3 = new Object[0];
            timber.log.Timber.a.v("RemoteControlCommandHandler").k("远程控制服务已停止，心跳监控已关闭", v2_3);
        } catch (kotlin.l v4_5) {
            Object[] v5_4 = new Object[0];
            timber.log.Timber.a.v("RemoteControlCommandHandler").t(v4_5, "停止服务时出现异常", v5_4);
        }
        return kotlin.l.a;
    }
}

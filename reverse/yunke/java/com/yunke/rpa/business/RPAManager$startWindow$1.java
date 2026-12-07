package com.yunke.rpa.business;
final class RPAManager$startWindow$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.live.model.LivePlatform $livePlatform;
    int label;

    public RPAManager$startWindow$1(com.yunke.api.live.model.LivePlatform p1, kotlin.coroutines.c p2)
    {
        this.$livePlatform = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.business.RPAManager$startWindow$1(this.$livePlatform, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.RPAManager$startWindow$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v2_5 = new IllegalStateException;
            v2_5("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_5;
        } else {
            kotlin.e.b(p3);
            timber.log.Timber$a v3_1 = com.yunke.base.YKAppContext.Companion.getContext();
            kotlin.l v2_2 = com.yunke.api.live.model.LivePlatformKt.getLivePlatformDisplayName(this.$livePlatform);
            e1.g v0_2 = new StringBuilder();
            v0_2.append("正在进行");
            v0_2.append(v2_2);
            v0_2.append("开播");
            kotlin.l v2_4 = v0_2.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v3_1, "context");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v2_4, "tag");
            if (com.yunke.rpa.windows.i.a == null) {
                e1.g v0_6 = v3_1.getApplicationContext();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_6, "null cannot be cast to non-null type android.app.Application");
                e1.g v0_8 = e1.g.a0(((android.app.Application) v0_6));
                v0_8.H(com.yunke.live.R$layout.window_task_execute_log);
                v0_8.S("task_execute_log");
                v0_8.L(48);
                v0_8.N(1);
                v0_8.Q(new com.yunke.rpa.windows.h(v2_4, v3_1));
                com.yunke.rpa.windows.i.a = v0_8;
            }
            try {
                kotlin.l v2_6 = com.yunke.rpa.windows.i.a;
            } catch (kotlin.l v2_7) {
                timber.log.Timber.a.s(v2_7);
                return kotlin.l.a;
            }
            if (v2_6 == null) {
                return kotlin.l.a;
            } else {
                v2_6.Y();
                return kotlin.l.a;
            }
        }
    }
}

package com.yunke.live.business.director.studio.engine.script;
final class LiveScriptTtsBridge$register$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.live.business.director.studio.engine.script.LiveScriptTtsBridge$a $controller;
    int label;

    public LiveScriptTtsBridge$register$1(com.yunke.live.business.director.studio.engine.script.LiveScriptTtsBridge$a p1, kotlin.coroutines.c p2)
    {
        this.$controller = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.live.business.director.studio.engine.script.LiveScriptTtsBridge$register$1(this.$controller, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.studio.engine.script.LiveScriptTtsBridge$register$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.live.business.director.studio.engine.script.LiveScriptTtsBridge$register$1$1 v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p5);
            String v5_3 = this.$controller.b();
            com.yunke.live.business.director.studio.engine.script.LiveScriptTtsBridge$register$1$1 v1_0 = new com.yunke.live.business.director.studio.engine.script.LiveScriptTtsBridge$register$1$1(0);
            this.label = 1;
            if (kotlinx.coroutines.flow.e.i(v5_3, v1_0, this) == v0) {
                return v0;
            }
        } else {
            if (v1_1 != 1) {
                kotlin.l v4_2 = new IllegalStateException;
                v4_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_2;
            } else {
                kotlin.e.b(p5);
            }
        }
        return kotlin.l.a;
    }
}

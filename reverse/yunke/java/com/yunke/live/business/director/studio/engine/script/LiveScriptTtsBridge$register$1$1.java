package com.yunke.live.business.director.studio.engine.script;
final class LiveScriptTtsBridge$register$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    synthetic Object L$0;
    int label;

    public LiveScriptTtsBridge$register$1$1(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.live.business.director.studio.engine.script.LiveScriptTtsBridge$register$1$1;
        this(p2);
        this.L$0 = p1;
        return this;
    }

    public final Object invoke(com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.studio.engine.script.LiveScriptTtsBridge$register$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v1_2 = new IllegalStateException;
            v1_2("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_2;
        } else {
            kotlin.e.b(p2);
            com.yunke.live.business.director.studio.engine.script.LiveScriptTtsBridge.a().setValue(((com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState) this.L$0));
            return kotlin.l.a;
        }
    }
}

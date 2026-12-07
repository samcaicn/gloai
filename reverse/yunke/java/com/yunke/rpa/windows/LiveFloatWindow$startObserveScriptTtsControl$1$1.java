package com.yunke.rpa.windows;
final class LiveFloatWindow$startObserveScriptTtsControl$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.live.databinding.FloatWindowBinding $binding;
    synthetic Object L$0;
    int label;

    public LiveFloatWindow$startObserveScriptTtsControl$1$1(com.yunke.live.databinding.FloatWindowBinding p1, kotlin.coroutines.c p2)
    {
        this.$binding = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        com.yunke.rpa.windows.LiveFloatWindow$startObserveScriptTtsControl$1$1 v0_1 = new com.yunke.rpa.windows.LiveFloatWindow$startObserveScriptTtsControl$1$1(this.$binding, p3);
        v0_1.L$0 = p2;
        return v0_1;
    }

    public final Object invoke(com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.windows.LiveFloatWindow$startObserveScriptTtsControl$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v1_3 = new IllegalStateException;
            v1_3("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_3;
        } else {
            kotlin.e.b(p2);
            com.yunke.rpa.windows.t0.m(this.$binding, ((com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState) this.L$0));
            return kotlin.l.a;
        }
    }
}

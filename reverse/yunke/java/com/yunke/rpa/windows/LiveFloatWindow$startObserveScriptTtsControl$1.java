package com.yunke.rpa.windows;
final class LiveFloatWindow$startObserveScriptTtsControl$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.live.databinding.FloatWindowBinding $binding;
    int label;

    public LiveFloatWindow$startObserveScriptTtsControl$1(com.yunke.live.databinding.FloatWindowBinding p1, kotlin.coroutines.c p2)
    {
        this.$binding = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.windows.LiveFloatWindow$startObserveScriptTtsControl$1(this.$binding, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.windows.LiveFloatWindow$startObserveScriptTtsControl$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.rpa.windows.LiveFloatWindow$startObserveScriptTtsControl$1$1 v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p6);
            String v6_3 = com.yunke.live.business.director.studio.engine.script.LiveScriptTtsBridge.a.b();
            com.yunke.rpa.windows.LiveFloatWindow$startObserveScriptTtsControl$1$1 v1_0 = new com.yunke.rpa.windows.LiveFloatWindow$startObserveScriptTtsControl$1$1(this.$binding, 0);
            this.label = 1;
            if (kotlinx.coroutines.flow.e.i(v6_3, v1_0, this) == v0) {
                return v0;
            }
        } else {
            if (v1_1 != 1) {
                kotlin.l v5_2 = new IllegalStateException;
                v5_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_2;
            } else {
                kotlin.e.b(p6);
            }
        }
        return kotlin.l.a;
    }
}

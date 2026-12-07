package com.yunke.helper.ui.wxWindows.scriptLibrary;
final class ScriptLibraryUtil$startTask$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function1 {
    int a;
    final synthetic java.util.List b;
    final synthetic int c;

    ScriptLibraryUtil$startTask$1(java.util.List p1, int p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(1, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil$startTask$1(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.Continuation) p1));
    }

    public final Object invoke(kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil$startTask$1) this.create(p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p5);
            String v1_0 = com.yunke.util.GsonUtils.a.d(this.b);
            int v3_0 = this.c;
            this.a = 1;
            IllegalStateException v5_1 = com.yunke.helper.script.ChatContentScript.a.k(v1_0, v3_0, this);
            if (v5_1 != v0_0) {
                return v5_1;
            } else {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p5);
                return p5;
            }
        }
    }
}

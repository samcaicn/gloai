package com.yunke.helper.ui.windows;
final class Windows$windowLastMessageWindow$1$1$onWindowShow$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    int b;
    int c;
    private synthetic Object d;
    final synthetic android.widget.TextView e;

    Windows$windowLastMessageWindow$1$1$onWindowShow$1(android.widget.TextView p1, kotlin.coroutines.Continuation p2)
    {
        this.e = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.helper.ui.windows.Windows$windowLastMessageWindow$1$1$onWindowShow$1 v0_1 = new com.yunke.helper.ui.windows.Windows$windowLastMessageWindow$1$1$onWindowShow$1(this.e, p4);
        v0_1.d = p3;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.windows.Windows$windowLastMessageWindow$1$1$onWindowShow$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p8)
    {
        int v1_3;
        kotlinx.coroutines.CoroutineScope v4_1;
        kotlin.Unit v8_1;
        java.util.List v3_1;
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_2 = this.c;
        if (v1_2 == 0) {
            kotlin.ResultKt.throwOnFailure(p8);
            v4_1 = ((kotlinx.coroutines.CoroutineScope) this.d);
            v8_1 = 0;
            v3_1 = kotlin.collections.CollectionsKt.listOf(new String[] {"", ".", "..", "..."}));
        } else {
            if (v1_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v1_3 = this.b;
                v3_1 = ((java.util.List) this.a);
                v4_1 = ((kotlinx.coroutines.CoroutineScope) this.d);
                kotlin.ResultKt.throwOnFailure(p8);
                v8_1 = v1_3;
            }
        }
        if (!kotlinx.coroutines.CoroutineScopeKt.isActive(v4_1)) {
            return kotlin.Unit.INSTANCE;
        } else {
            this.e.setText(((CharSequence) v3_1.get(v8_1)));
            v1_3 = ((v8_1 + 1) % v3_1.size());
            this.d = v4_1;
            this.a = v3_1;
            this.b = v1_3;
            this.c = 1;
            if (kotlinx.coroutines.DelayKt.delay(500, this) != v0_0) {
            } else {
                return v0_0;
            }
        }
    }
}

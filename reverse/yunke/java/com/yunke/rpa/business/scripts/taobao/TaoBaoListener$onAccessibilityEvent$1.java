package com.yunke.rpa.business.scripts.taobao;
final class TaoBaoListener$onAccessibilityEvent$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public TaoBaoListener$onAccessibilityEvent$1(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.rpa.business.scripts.taobao.TaoBaoListener$onAccessibilityEvent$1;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.taobao.TaoBaoListener$onAccessibilityEvent$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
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
            String v2_1 = new Object[0];
            timber.log.Timber.a.a("findMessage", v2_1);
            com.yunke.rpa.business.scripts.taobao.f.b();
            return kotlin.l.a;
        }
    }
}

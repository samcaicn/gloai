package com.yunke.home.data;
final class ALRepository$listModels$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.data.ALRepository this$0;

    public ALRepository$listModels$2(com.yunke.home.data.ALRepository p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.data.ALRepository$listModels$2(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.ALRepository$listModels$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        Object v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.model.response.Model v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p8);
            java.util.Iterator v8_5 = new com.yunke.home.data.ALRepository$listModels$2$1(this.this$0, 0);
            this.label = 1;
            p8 = com.android.sdk.net.coroutines.nonnull.DirectResultKt.executeApiCall$default(0, v8_5, this, 1, 0);
            if (p8 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                java.util.ArrayList v7_1 = new IllegalStateException;
                v7_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v7_1;
            } else {
                kotlin.e.b(p8);
            }
        }
        java.util.ArrayList v7_2 = new java.util.ArrayList;
        v7_2(kotlin.collections.p.t(((Iterable) p8), 10));
        java.util.Iterator v8_3 = ((Iterable) p8).iterator();
        while (v8_3.hasNext()) {
            String v2_2 = ((String) v8_3.next());
            v7_2.add(new com.yunke.home.model.response.Model(v2_2, v2_2, "llm", "", ""));
        }
        return v7_2;
    }
}

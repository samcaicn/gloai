package com.yunke.home.data;
final class InteractionRepository$addInteraction$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.live.model.InteractionAction $request;
    int label;
    final synthetic com.yunke.home.data.InteractionRepository this$0;

    public InteractionRepository$addInteraction$2(com.yunke.home.data.InteractionRepository p1, com.yunke.api.live.model.InteractionAction p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$request = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.data.InteractionRepository$addInteraction$2(this.this$0, this.$request, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.InteractionRepository$addInteraction$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.data.InteractionRepository v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p6);
            String v6_1 = new com.yunke.home.data.InteractionRepository$addInteraction$2$1(this.this$0, this.$request, 0);
            this.label = 1;
            IllegalStateException v5_1 = com.android.sdk.net.coroutines.nullable.DirectResultKt.executeApiCallNullable$default(0, v6_1, this, 1, 0);
            if (v5_1 != v0) {
                return v5_1;
            } else {
                return v0;
            }
        } else {
            if (v1_0 != 1) {
                IllegalStateException v5_2 = new IllegalStateException;
                v5_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_2;
            } else {
                kotlin.e.b(p6);
                return p6;
            }
        }
    }
}

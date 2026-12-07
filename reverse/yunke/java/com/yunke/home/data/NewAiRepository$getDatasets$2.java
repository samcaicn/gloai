package com.yunke.home.data;
final class NewAiRepository$getDatasets$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $limit;
    final synthetic int $offset;
    int label;
    final synthetic com.yunke.home.data.NewAiRepository this$0;

    public NewAiRepository$getDatasets$2(com.yunke.home.data.NewAiRepository p1, int p2, int p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$limit = p2;
        this.$offset = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.data.NewAiRepository$getDatasets$2(this.this$0, this.$limit, this.$offset, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.NewAiRepository$getDatasets$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        Object v0_0 = kotlin.coroutines.intrinsics.a.e();
        boolean v1_0 = this.label;
        if (!v1_0) {
            kotlin.e.b(p7);
            java.util.Iterator v7_1 = new com.yunke.home.data.NewAiRepository$getDatasets$2$1(this.this$0, this.$limit, this.$offset, 0);
            this.label = 1;
            p7 = com.android.sdk.net.coroutines.nonnull.DirectResultKt.executeApiCall$default(0, v7_1, this, 1, 0);
            if (p7 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                java.util.ArrayList v6_1 = new IllegalStateException;
                v6_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_1;
            } else {
                kotlin.e.b(p7);
            }
        }
        java.util.ArrayList v6_2 = new java.util.ArrayList;
        v6_2();
        java.util.Iterator v7_4 = ((Iterable) p7).iterator();
        while (v7_4.hasNext()) {
            Object v0_2 = v7_4.next();
            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.home.model.response.Dataset) v0_2).getSource(), "livem")) {
                v6_2.add(v0_2);
            }
        }
        return v6_2;
    }
}

package com.yunke.home.data;
final class HomeRepository$getReplayConfig$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.data.HomeRepository this$0;

    public HomeRepository$getReplayConfig$2(com.yunke.home.data.HomeRepository p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.data.HomeRepository$getReplayConfig$2(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.HomeRepository$getReplayConfig$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.data.HomeRepository v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p5);
            com.yunke.home.model.response.PageData v5_4 = new com.yunke.home.data.HomeRepository$getReplayConfig$2$list$1(this.this$0, 0);
            this.label = 1;
            p5 = com.android.sdk.net.coroutines.nullable.DirectResultKt.executeApiCallNullable$default(0, v5_4, this, 1, 0);
            if (p5 == v0) {
                return v0;
            }
        } else {
            if (v1_0 != 1) {
                java.util.List v4_1 = new IllegalStateException;
                v4_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_1;
            } else {
                kotlin.e.b(p5);
            }
        }
        if (((com.yunke.home.model.response.PageData) p5) != null) {
            java.util.List v4_2 = ((com.yunke.home.model.response.PageData) p5).getList();
            if ((v4_2 != null) && (!v4_2.isEmpty())) {
                return ((com.yunke.home.model.response.PageData) p5).getList();
            }
        }
        return kotlin.collections.o.j();
    }
}

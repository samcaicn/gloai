package com.yunke.home.data;
final class HomeRepository$getGroup$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    final synthetic String $source;
    int label;
    final synthetic com.yunke.home.data.HomeRepository this$0;

    public HomeRepository$getGroup$2$1(com.yunke.home.data.HomeRepository p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$source = p2;
        super(1, p3);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p3)
    {
        return new com.yunke.home.data.HomeRepository$getGroup$2$1(this.this$0, this.$source, p3);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.home.data.HomeRepository$getGroup$2$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p11);
            String v11_3 = com.yunke.home.data.HomeRepository.d(this.this$0);
            com.yunke.home.model.request.GetGroupRequest v3_0 = new com.yunke.home.model.request.GetGroupRequest(this.$source, 0, 0, 0, 14, 0);
            this.label = 1;
            IllegalStateException v10_1 = v11_3.m(v3_0, this);
            if (v10_1 != v0) {
                return v10_1;
            } else {
                return v0;
            }
        } else {
            if (v1 != 1) {
                IllegalStateException v10_2 = new IllegalStateException;
                v10_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v10_2;
            } else {
                kotlin.e.b(p11);
                return p11;
            }
        }
    }
}

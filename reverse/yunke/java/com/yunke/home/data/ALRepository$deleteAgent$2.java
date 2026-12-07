package com.yunke.home.data;
final class ALRepository$deleteAgent$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic long $employeeId;
    int label;
    final synthetic com.yunke.home.data.ALRepository this$0;

    public ALRepository$deleteAgent$2(com.yunke.home.data.ALRepository p1, long p2, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$employeeId = p2;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p4, kotlin.coroutines.c p5)
    {
        return new com.yunke.home.data.ALRepository$deleteAgent$2(this.this$0, this.$employeeId, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.ALRepository$deleteAgent$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.data.ALRepository v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p7);
            String v7_1 = new com.yunke.home.data.ALRepository$deleteAgent$2$1(this.this$0, this.$employeeId, 0);
            this.label = 1;
            if (com.android.sdk.net.coroutines.nullable.DirectResultKt.executeApiCallNullable$default(0, v7_1, this, 1, 0) == v0) {
                return v0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.Result v6_2 = new IllegalStateException;
                v6_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_2;
            } else {
                kotlin.e.b(p7);
            }
        }
        return kotlin.Result.box-impl(kotlin.Result.constructor-impl(kotlin.l.a));
    }
}

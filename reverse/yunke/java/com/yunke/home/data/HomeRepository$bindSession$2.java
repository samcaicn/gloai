package com.yunke.home.data;
final class HomeRepository$bindSession$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.data.HomeRepository this$0;

    public HomeRepository$bindSession$2(com.yunke.home.data.HomeRepository p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.data.HomeRepository$bindSession$2(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.HomeRepository$bindSession$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.data.HomeRepository v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p5);
                j2.a.a.a();
                j2.a v5_1 = new com.yunke.home.data.HomeRepository$bindSession$2$1(this.this$0, 0);
                this.label = 1;
                p5 = com.android.sdk.net.coroutines.nonnull.DirectResultKt.executeApiCall$default(0, v5_1, this, 1, 0);
                if (p5 == v0) {
                    return v0;
                }
            } else {
                if (v1_0 != 1) {
                    String v4_1 = new IllegalStateException;
                    v4_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v4_1;
                } else {
                    kotlin.e.b(p5);
                }
            }
        } catch (String v4_2) {
            j2.a.a.b();
            throw v4_2;
        }
        String v4_3 = ((com.yunke.base.model.account.SessionBindResponse) p5).getSessionId();
        j2.a.a.b();
        return v4_3;
    }
}

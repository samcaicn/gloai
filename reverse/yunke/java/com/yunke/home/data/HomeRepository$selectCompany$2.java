package com.yunke.home.data;
final class HomeRepository$selectCompany$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $companyCode;
    final synthetic String $ticket;
    int label;
    final synthetic com.yunke.home.data.HomeRepository this$0;

    public HomeRepository$selectCompany$2(com.yunke.home.data.HomeRepository p1, String p2, String p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$ticket = p2;
        this.$companyCode = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.data.HomeRepository$selectCompany$2(this.this$0, this.$ticket, this.$companyCode, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.HomeRepository$selectCompany$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.data.HomeRepository v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p7);
                j2.a.a.a();
                com.yunke.base.model.account.SmsLoginResponse v7_1 = new com.yunke.home.data.HomeRepository$selectCompany$2$1(this.this$0, this.$ticket, this.$companyCode, 0);
                this.label = 1;
                p7 = com.android.sdk.net.coroutines.nonnull.DirectResultKt.executeApiCall$default(0, v7_1, this, 1, 0);
                if (p7 == v0) {
                    return v0;
                }
            } else {
                if (v1_0 != 1) {
                    j2.a v6_1 = new IllegalStateException;
                    v6_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v6_1;
                } else {
                    kotlin.e.b(p7);
                }
            }
        } catch (j2.a v6_2) {
            j2.a.a.b();
            throw v6_2;
        }
        j2.a.a.b();
        return ((com.yunke.base.model.account.SmsLoginResponse) p7);
    }
}

package com.yunke.home.data;
final class HomeRepository$sendSmsCode$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    final synthetic String $phone;
    final synthetic String $scene;
    int label;
    final synthetic com.yunke.home.data.HomeRepository this$0;

    public HomeRepository$sendSmsCode$2$1(com.yunke.home.data.HomeRepository p1, String p2, String p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$phone = p2;
        this.$scene = p3;
        super(1, p4);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p4)
    {
        return new com.yunke.home.data.HomeRepository$sendSmsCode$2$1(this.this$0, this.$phone, this.$scene, p4);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.home.data.HomeRepository$sendSmsCode$2$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.base.model.account.SmsSendCodeRequest v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p6);
            String v6_3 = com.yunke.home.data.HomeRepository.d(this.this$0);
            com.yunke.base.model.account.SmsSendCodeRequest v1_0 = new com.yunke.base.model.account.SmsSendCodeRequest(this.$phone, this.$scene);
            this.label = 1;
            IllegalStateException v5_1 = v6_3.Q(v1_0, this);
            if (v5_1 != v0) {
                return v5_1;
            } else {
                return v0;
            }
        } else {
            if (v1_1 != 1) {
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

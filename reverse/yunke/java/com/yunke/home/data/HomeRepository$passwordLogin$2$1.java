package com.yunke.home.data;
final class HomeRepository$passwordLogin$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    final synthetic String $password;
    final synthetic String $phone;
    int label;
    final synthetic com.yunke.home.data.HomeRepository this$0;

    public HomeRepository$passwordLogin$2$1(com.yunke.home.data.HomeRepository p1, String p2, String p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$phone = p2;
        this.$password = p3;
        super(1, p4);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p4)
    {
        return new com.yunke.home.data.HomeRepository$passwordLogin$2$1(this.this$0, this.$phone, this.$password, p4);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.home.data.HomeRepository$passwordLogin$2$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.base.model.account.PasswordLoginRequest v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p8);
            String v8_3 = com.yunke.home.data.HomeRepository.d(this.this$0);
            com.yunke.base.model.account.PasswordLoginRequest v1_0 = new com.yunke.base.model.account.PasswordLoginRequest(this.$phone, this.$password, com.yunke.base.utils.j.a.d(), com.android.lib.base.utils.a.d());
            this.label = 1;
            IllegalStateException v7_1 = v8_3.e(v1_0, this);
            if (v7_1 != v0) {
                return v7_1;
            } else {
                return v0;
            }
        } else {
            if (v1_1 != 1) {
                IllegalStateException v7_2 = new IllegalStateException;
                v7_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v7_2;
            } else {
                kotlin.e.b(p8);
                return p8;
            }
        }
    }
}

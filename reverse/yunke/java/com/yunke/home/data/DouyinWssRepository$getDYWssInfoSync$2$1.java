package com.yunke.home.data;
final class DouyinWssRepository$getDYWssInfoSync$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    final synthetic String $realRoomCode;
    int label;
    final synthetic com.yunke.home.data.DouyinWssRepository this$0;

    public DouyinWssRepository$getDYWssInfoSync$2$1(com.yunke.home.data.DouyinWssRepository p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$realRoomCode = p2;
        super(1, p3);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p3)
    {
        return new com.yunke.home.data.DouyinWssRepository$getDYWssInfoSync$2$1(this.this$0, this.$realRoomCode, p3);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.home.data.DouyinWssRepository$getDYWssInfoSync$2$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p12)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p12);
            com.yunke.home.data.c v3 = com.yunke.home.data.DouyinWssRepository.a(this.this$0);
            String v4 = com.yunke.base.YKAppContext.Companion.getContext().getEnvironmentProvider().a().getWssUrl();
            String v7 = this.$realRoomCode;
            this.label = 1;
            IllegalStateException v11_1 = com.yunke.home.data.c$a.a(v3, v4, 0, 0, v7, this, 6, 0);
            if (v11_1 != v0) {
                return v11_1;
            } else {
                return v0;
            }
        } else {
            if (v1 != 1) {
                IllegalStateException v11_2 = new IllegalStateException;
                v11_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v11_2;
            } else {
                kotlin.e.b(p12);
                return p12;
            }
        }
    }
}

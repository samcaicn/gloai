package com.yunke.home.data;
final class DouyinWssRepository$getDYWssInfoSync$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $roomCode;
    int label;
    final synthetic com.yunke.home.data.DouyinWssRepository this$0;

    public DouyinWssRepository$getDYWssInfoSync$2(String p1, com.yunke.home.data.DouyinWssRepository p2, kotlin.coroutines.c p3)
    {
        this.$roomCode = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.data.DouyinWssRepository$getDYWssInfoSync$2(this.$roomCode, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.DouyinWssRepository$getDYWssInfoSync$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        Object v9 = kotlin.coroutines.intrinsics.a.e();
        Object v0_4 = this.label;
        if (v0_4 == null) {
            Object v0_1;
            kotlin.e.b(p11);
            if (!kotlin.text.t.F(this.$roomCode, "https://live.douyin.com", 0, 2, 0)) {
                v0_1 = this.$roomCode;
            } else {
                v0_1 = kotlin.text.StringsKt__StringsKt.Q0(kotlin.text.StringsKt__StringsKt.O0(this.$roomCode, "/", 0, 2, 0), "?", 0, 2, 0);
            }
            com.yunke.home.data.DouyinWssRepository$getDYWssInfoSync$2$1 v2_3 = new com.yunke.home.data.DouyinWssRepository$getDYWssInfoSync$2$1(this.this$0, v0_1, 0);
            this.label = 1;
            Object v0_6 = com.android.sdk.net.coroutines.nonnull.DirectResultKt.executeApiCallRetry$default(0, 0, 0, 0, v2_3, this, 15, 0);
            if (v0_6 != v9) {
                return v0_6;
            } else {
                return v9;
            }
        } else {
            if (v0_4 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.e.b(p11);
                return p11;
            }
        }
    }
}

package com.yunke.rpa.data;
final class HBXDataRepository$stopLiveStream$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $scriptId;
    int label;
    final synthetic com.yunke.rpa.data.b this$0;

    public HBXDataRepository$stopLiveStream$2(int p1, com.yunke.rpa.data.b p2, kotlin.coroutines.c p3)
    {
        this.$scriptId = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.rpa.data.HBXDataRepository$stopLiveStream$2(this.$scriptId, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.data.HBXDataRepository$stopLiveStream$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object[] v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p6);
                timber.log.Timber$a v6_1 = new com.yunke.rpa.data.HBXDataRepository$stopLiveStream$2$1(this.$scriptId, this.this$0, 0);
                this.label = 1;
                kotlin.l v5_1 = com.android.sdk.net.coroutines.nullable.DirectResultKt.executeApiCallNullable$default(0, v6_1, this, 1, 0);
                if (v5_1 != v0_0) {
                    return v5_1;
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v5_2 = new IllegalStateException;
                    v5_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_2;
                } else {
                    kotlin.e.b(p6);
                    return p6;
                }
            }
        } catch (kotlin.l v5_3) {
            Object[] v0_2 = new Object[0];
            timber.log.Timber.a.t(v5_3, "stopLiveStream", v0_2);
            return kotlin.l.a;
        }
    }
}

package com.yunke.home.data;
final class HomeLiveRepository$uploadEndTask$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $status;
    final synthetic String $taskId;
    int label;
    final synthetic com.yunke.home.data.HomeLiveRepository this$0;

    public HomeLiveRepository$uploadEndTask$2(com.yunke.home.data.HomeLiveRepository p1, String p2, int p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$taskId = p2;
        this.$status = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.data.HomeLiveRepository$uploadEndTask$2(this.this$0, this.$taskId, this.$status, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.HomeLiveRepository$uploadEndTask$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p10)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1_0 = this.label;
        if (v1_0 == 0) {
            int v6;
            kotlin.e.b(p10);
            int v10_5 = com.yunke.base.data.d.a.l();
            if (v10_5 == 0) {
                v6 = 0;
            } else {
                v6 = v10_5.getUserId();
            }
            if ((v6 != 0) && (v6.length() != 0)) {
                com.yunke.home.data.HomeLiveRepository$uploadEndTask$2$1 v3_1 = new com.yunke.home.data.HomeLiveRepository$uploadEndTask$2$1(this.this$0, this.$taskId, v6, this.$status, 0);
                this.label = 1;
                if (com.android.sdk.net.coroutines.nullable.DirectResultKt.executeApiCallNullable$default(0, v3_1, this, 1, 0) == v0) {
                    return v0;
                }
            } else {
                return kotlin.l.a;
            }
        } else {
            if (v1_0 != 1) {
                Object v9_3 = new IllegalStateException;
                v9_3("call to \'resume\' before \'invoke\' with coroutine");
                throw v9_3;
            } else {
                kotlin.e.b(p10);
            }
        }
        return kotlin.l.a;
    }
}

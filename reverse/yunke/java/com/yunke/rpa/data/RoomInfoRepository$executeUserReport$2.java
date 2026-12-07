package com.yunke.rpa.data;
final class RoomInfoRepository$executeUserReport$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $nickname;
    final synthetic String $taskId;
    private synthetic Object L$0;
    int label;
    final synthetic com.yunke.rpa.data.h this$0;

    public RoomInfoRepository$executeUserReport$2(com.yunke.rpa.data.h p1, String p2, String p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$taskId = p2;
        this.$nickname = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p4, kotlin.coroutines.c p5)
    {
        com.yunke.rpa.data.RoomInfoRepository$executeUserReport$2 v0_1 = new com.yunke.rpa.data.RoomInfoRepository$executeUserReport$2(this.this$0, this.$taskId, this.$nickname, p5);
        v0_1.L$0 = p4;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.flow.d) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.flow.d p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.data.RoomInfoRepository$executeUserReport$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p21)
    {
        kotlinx.coroutines.flow.d v0_9;
        Object v9 = kotlin.coroutines.intrinsics.a.e();
        kotlinx.coroutines.flow.d v0_6 = this.label;
        if (v0_6 == null) {
            int v17;
            kotlin.e.b(p21);
            kotlinx.coroutines.flow.d v13_1 = ((kotlinx.coroutines.flow.d) this.L$0);
            kotlinx.coroutines.flow.d v0_2 = com.yunke.base.data.d.a.l();
            if (v0_2 == null) {
                v17 = 0;
            } else {
                v17 = v0_2.getUserId();
            }
            if ((v17 != 0) && (v17.length() != 0)) {
                com.yunke.rpa.data.RoomInfoRepository$executeUserReport$2$2 v14_1 = new com.yunke.rpa.data.RoomInfoRepository$executeUserReport$2$2(this.this$0, this.$taskId, v17, this.$nickname, 0);
                this.L$0 = v13_1;
                this.label = 2;
                if (com.android.sdk.net.coroutines.nullable.DirectResultKt.executeApiCallRetryNullable$default(3, 10000, 0, com.yunke.rpa.data.RoomInfoRepository$executeUserReport$2$1.INSTANCE, v14_1, this, 4, 0) != v9) {
                    v0_9 = v13_1;
                    long v1_2 = d4.a.a(1);
                    this.L$0 = 0;
                    this.label = 3;
                    if (v0_9.emit(v1_2, this) == v9) {
                        return v9;
                    }
                }
            } else {
                kotlinx.coroutines.flow.d v0_11 = d4.a.a(0);
                this.label = 1;
                if (v13_1.emit(v0_11, this) != v9) {
                    return kotlin.l.a;
                }
            }
        } else {
            if (v0_6 == 1) {
                kotlin.e.b(p21);
                return kotlin.l.a;
            } else {
                if (v0_6 == 2) {
                    v0_9 = ((kotlinx.coroutines.flow.d) this.L$0);
                    kotlin.e.b(p21);
                } else {
                    if (v0_6 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.e.b(p21);
                    }
                }
            }
        }
        return kotlin.l.a;
    }
}

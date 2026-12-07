package com.yunke.live;
final class LiveServiceBridge$stopTask$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.live.model.LiveInfo $liveInfo;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    int label;
    final synthetic com.yunke.live.LiveServiceBridge this$0;

    public LiveServiceBridge$stopTask$1(com.yunke.api.live.model.LiveInfo p1, com.yunke.live.LiveServiceBridge p2, kotlin.coroutines.c p3)
    {
        this.$liveInfo = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.live.LiveServiceBridge$stopTask$1(this.$liveInfo, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.LiveServiceBridge$stopTask$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p10)
    {
        String v6_0;
        int v1_1;
        int v4;
        com.yunke.live.LiveServiceBridge v5_0;
        Object[] v0_0 = kotlin.coroutines.intrinsics.a.e();
        int v1_2 = this.label;
        if (v1_2 == 0) {
            kotlin.e.b(p10);
            v4 = 20;
            v6_0 = com.yunke.base.utils.JsonUtils.a.d(this.$liveInfo);
            v5_0 = this.this$0;
            v1_1 = 0;
        } else {
            if (v1_2 != 1) {
                kotlin.l v9_1 = new IllegalStateException;
                v9_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v9_1;
            } else {
                v1_1 = this.I$1;
                v4 = this.I$0;
                v5_0 = ((com.yunke.live.LiveServiceBridge) this.L$1);
                v6_0 = ((String) this.L$0);
                kotlin.e.b(p10);
                v1_1++;
            }
        }
        if (v1_1 >= v4) {
            Object v10_4 = timber.log.Timber.a.v("LiveServiceBridge");
            Object[] v0_2 = this.$liveInfo.getTaskInfo().getTaskId();
            kotlin.l v9_4 = new StringBuilder;
            v9_4();
            v9_4.append("stopTask 重试后直播进程仍不可用 taskId=");
            v9_4.append(v0_2);
            Object[] v0_3 = new Object[0];
            v10_4.r(v9_4.toString(), v0_3);
            return kotlin.l.a;
        } else {
            Object v10_5 = v5_0.c();
            if (v10_5 != null) {
                try {
                    v10_5.J(v6_0);
                    this = kotlin.l.a;
                    return this;
                } catch (Object v10_6) {
                    timber.log.Timber.a.s(v10_6);
                }
            }
            if (v1_1 >= 19) {
            } else {
                this.L$0 = v6_0;
                this.L$1 = v5_0;
                this.I$0 = v4;
                this.I$1 = v1_1;
                this.label = 1;
                if (kotlinx.coroutines.DelayKt.b(250, this) != v0_0) {
                } else {
                    return v0_0;
                }
            }
        }
    }
}

package com.yunke.live;
final class YKLiveService$stopTask$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.live.model.LiveInfo $liveInfo;
    int label;
    final synthetic com.yunke.live.YKLiveService this$0;

    public YKLiveService$stopTask$1(com.yunke.api.live.model.LiveInfo p1, com.yunke.live.YKLiveService p2, kotlin.coroutines.c p3)
    {
        this.$liveInfo = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.live.YKLiveService$stopTask$1(this.$liveInfo, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.YKLiveService$stopTask$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        long v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p6);
            com.yunke.live.business.guitask.TaskExecutor.Companion.getInstance().g();
            if (!this.$liveInfo.isAllowReportStartAndEnd()) {
                Object v6_5 = this.$liveInfo.getLiveTaskId();
                if (v6_5 == null) {
                    Object v6_11 = this.$liveInfo.getYunkeRoomId();
                    if ((v6_11 != null) && (v6_11.length() != 0)) {
                        Object v6_14 = com.yunke.live.YKLiveService.access$getLiveRepository(this.this$0);
                        String v1_6 = this.$liveInfo.getYunkeRoomId();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_6);
                        this.label = 3;
                        if (v6_14.e(v1_6, this) != v0_0) {
                            com.yunke.rpa.business.d.j(this.$liveInfo);
                            com.yunke.live.YKLiveService.access$notifyMainSaveStopLive(this.this$0, this.$liveInfo.getTaskInfo().getTaskId());
                            return kotlin.l.a;
                        }
                    }
                } else {
                    String v1_2 = com.yunke.live.YKLiveService.access$getLiveRepository(this.this$0);
                    this.label = 2;
                    if (v1_2.g(v6_5, 2, this) != v0_0) {
                    }
                }
            } else {
                Object v6_8 = com.yunke.live.YKLiveService.access$getLiveRepository(this.this$0);
                String v4_1 = this.$liveInfo.getLiveTaskId();
                if (v4_1 == null) {
                    v4_1 = "";
                }
                String v1_4 = new com.yunke.live.model.response.EndLive(v4_1);
                this.label = 1;
                if (v6_8.f(v1_4, this) != v0_0) {
                }
            }
        } else {
            if ((v1_0 == 1) || (v1_0 == 2)) {
                kotlin.e.b(p6);
            } else {
                if (v1_0 != 3) {
                    kotlin.l v5_1 = new IllegalStateException;
                    v5_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_1;
                } else {
                    kotlin.e.b(p6);
                    com.yunke.rpa.business.d.j(this.$liveInfo);
                    com.yunke.live.YKLiveService.access$notifyMainSaveStopLive(this.this$0, this.$liveInfo.getTaskInfo().getTaskId());
                    return kotlin.l.a;
                }
            }
        }
        return v0_0;
    }
}

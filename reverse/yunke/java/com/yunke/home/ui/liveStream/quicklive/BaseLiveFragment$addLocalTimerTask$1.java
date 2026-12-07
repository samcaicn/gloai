package com.yunke.home.ui.liveStream.quicklive;
final class BaseLiveFragment$addLocalTimerTask$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $coverUrl;
    final synthetic com.yunke.api.live.model.MixWindowParam $mixWindowParam;
    final synthetic long $startTime;
    final synthetic String $title;
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment this$0;

    public BaseLiveFragment$addLocalTimerTask$1(com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment p1, long p2, String p4, String p5, com.yunke.api.live.model.MixWindowParam p6, kotlin.coroutines.c p7)
    {
        this.this$0 = p1;
        this.$startTime = p2;
        this.$title = p4;
        this.$coverUrl = p5;
        this.$mixWindowParam = p6;
        super(2, p7);
        return;
    }

    public final kotlin.coroutines.c create(Object p9, kotlin.coroutines.c p10)
    {
        return new com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment$addLocalTimerTask$1(this.this$0, this.$startTime, this.$title, this.$coverUrl, this.$mixWindowParam, p10);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment$addLocalTimerTask$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p9)
    {
        com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment$addLocalTimerTask$1 v7;
        long v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.api.live.model.TaskInfo v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p9);
            com.yunke.api.live.model.TaskInfo v1_8 = this.this$0;
            String v2_2 = this.$startTime;
            long v4_3 = this.$title;
            String v5 = this.$coverUrl;
            long v6_0 = this.$mixWindowParam;
            this.label = 1;
            v7 = this;
            p9 = com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment.A(v1_8, v2_2, v4_3, v5, v6_0, this);
            if (p9 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v8_1 = new IllegalStateException;
                v8_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v8_1;
            } else {
                kotlin.e.b(p9);
                v7 = this;
            }
        }
        if (((com.yunke.api.live.model.LiveInfo) p9) != null) {
            kotlin.l v8_2 = v7.this$0;
            long v0_4 = com.yunke.base.YKAppContext.Companion.getContext().getLiveService().getLivingInfo();
            if (v0_4 != 0) {
                if ((((com.yunke.api.live.model.LiveInfo) p9).getTaskInfo().getStartTime() < v0_4.getTaskInfo().getStartTime()) || (((com.yunke.api.live.model.LiveInfo) p9).getTaskInfo().getStartTime() > v0_4.getTaskInfo().getEndTime())) {
                    if ((((com.yunke.api.live.model.LiveInfo) p9).getTaskInfo().getEndTime() >= v0_4.getTaskInfo().getStartTime()) && (((com.yunke.api.live.model.LiveInfo) p9).getTaskInfo().getEndTime() <= v0_4.getTaskInfo().getEndTime())) {
                        kotlin.l v8_5 = v8_2.requireContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_5, "requireContext(...)");
                        com.android.lib.base.utils.l.a.d(v8_5, "发布失败，和当前任务时间冲突");
                        return kotlin.l.a;
                    }
                } else {
                    kotlin.l v8_7 = v8_2.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_7, "requireContext(...)");
                    com.android.lib.base.utils.l.a.d(v8_7, "发布失败，和当前任务时间冲突");
                    return kotlin.l.a;
                }
            }
            v8_2.T().Q0(((com.yunke.api.live.model.LiveInfo) p9));
        }
        return kotlin.l.a;
    }
}

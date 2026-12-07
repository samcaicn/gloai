package com.yunke.home.data.checker;
final class AudioChecker$processChecker$flow$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.live.model.TaskInfo $taskInfo;
    private synthetic Object L$0;
    int label;
    final synthetic com.yunke.home.data.checker.AudioChecker this$0;

    public AudioChecker$processChecker$flow$1(com.yunke.home.data.checker.AudioChecker p1, com.yunke.api.live.model.TaskInfo p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$taskInfo = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        com.yunke.home.data.checker.AudioChecker$processChecker$flow$1 v0_1 = new com.yunke.home.data.checker.AudioChecker$processChecker$flow$1(this.this$0, this.$taskInfo, p4);
        v0_1.L$0 = p3;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.flow.d) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.flow.d p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.checker.AudioChecker$processChecker$flow$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        kotlinx.coroutines.flow.d v1_1;
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        kotlinx.coroutines.flow.d v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.e.b(p6);
            v1_1 = ((kotlinx.coroutines.flow.d) this.L$0);
            com.yunke.home.model.vo.LiveCheckVO v6_1 = this.this$0;
            String v4_0 = this.$taskInfo;
            this.L$0 = v1_1;
            this.label = 1;
            p6 = com.yunke.home.data.checker.AudioChecker.i(v6_1, v4_0, v1_1, this);
            if (p6 != v0) {
                if (((Boolean) p6).booleanValue()) {
                    com.yunke.home.model.vo.LiveCheckVO v6_5 = com.yunke.home.model.vo.LiveCheckVO.Companion.success(this.this$0.c(), "直播音频准备就绪");
                    this.L$0 = 0;
                    this.label = 2;
                    if (v1_1.emit(v6_5, this) == v0) {
                        return v0;
                    }
                } else {
                    return kotlin.l.a;
                }
            }
        } else {
            if (v1_2 == 1) {
                v1_1 = ((kotlinx.coroutines.flow.d) this.L$0);
                kotlin.e.b(p6);
            } else {
                if (v1_2 != 2) {
                    kotlin.l v5_3 = new IllegalStateException;
                    v5_3("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_3;
                } else {
                    kotlin.e.b(p6);
                }
            }
        }
        return kotlin.l.a;
    }
}

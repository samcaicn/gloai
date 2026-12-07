package com.yunke.home.data.checker;
final class RoomEnvChecker$processChecker$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.data.checker.a $request;
    private synthetic Object L$0;
    int label;
    final synthetic com.yunke.home.data.checker.RoomEnvChecker this$0;

    public RoomEnvChecker$processChecker$2(com.yunke.home.data.checker.a p1, com.yunke.home.data.checker.RoomEnvChecker p2, kotlin.coroutines.c p3)
    {
        this.$request = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        com.yunke.home.data.checker.RoomEnvChecker$processChecker$2 v0_1 = new com.yunke.home.data.checker.RoomEnvChecker$processChecker$2(this.$request, this.this$0, p4);
        v0_1.L$0 = p3;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.flow.d) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.flow.d p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.checker.RoomEnvChecker$processChecker$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.base.YKAppContext v1_4 = this.label;
        if (v1_4 == null) {
            kotlin.e.b(p11);
            String v11_3 = ((kotlinx.coroutines.flow.d) this.L$0);
            if (this.$request.a().getTaskInfo().getRemainStopTime() >= 290000) {
                com.yunke.base.YKAppContext v1_7 = this.$request.a().getTaskInfo().getLiveUrl();
                if ((v1_7 != null) && (v1_7.length() != 0)) {
                    com.yunke.base.YKAppContext v3_2;
                    com.yunke.base.YKAppContext v1_12 = this.$request.a().getTaskInfo().getLiveUrl();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v1_12);
                    if (kotlin.text.s.l(v1_12) == null) {
                        v3_2 = 0;
                    } else {
                        v3_2 = d4.a.c(a3.a.a.b(this.$request.a().getTaskInfo().getLivePlatform()));
                    }
                    if (v3_2 == null) {
                        com.yunke.base.utils.m.d(com.yunke.base.YKAppContext.Companion.getContext(), v1_12);
                    } else {
                        com.yunke.base.utils.m.c(com.yunke.base.YKAppContext.Companion.getContext(), v3_2.intValue());
                    }
                }
                com.yunke.base.YKAppContext v1_16 = com.yunke.home.model.vo.LiveCheckVO.Companion.success(this.this$0.c(), "任务准备就绪");
                this.label = 2;
                if (v11_3.emit(v1_16, this) != v0) {
                    return kotlin.l.a;
                }
            } else {
                com.yunke.base.YKAppContext.Companion.getContext().getLiveService().stopTask(this.$request.a());
                com.yunke.base.YKAppContext v1_22 = com.yunke.home.model.vo.LiveCheckVO$Companion.error$default(com.yunke.home.model.vo.LiveCheckVO.Companion, this.this$0.c(), "任务剩余时间小于5分钟", 0, 4, 0);
                this.label = 1;
                if (v11_3.emit(v1_22, this) != v0) {
                    return kotlin.l.a;
                }
            }
            return v0;
        } else {
            if (v1_4 == 1) {
                kotlin.e.b(p11);
                return kotlin.l.a;
            } else {
                if (v1_4 != 2) {
                    kotlin.l v10_2 = new IllegalStateException;
                    v10_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v10_2;
                } else {
                    kotlin.e.b(p11);
                }
            }
        }
        return kotlin.l.a;
    }
}

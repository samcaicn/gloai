package com.yunke.live.interaction;
final class EnhancedUserActionReplyHandler$startLikeBroadcastScheduler$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    private synthetic Object L$0;
    int label;
    final synthetic com.yunke.live.interaction.EnhancedUserActionReplyHandler this$0;

    public EnhancedUserActionReplyHandler$startLikeBroadcastScheduler$1(com.yunke.live.interaction.EnhancedUserActionReplyHandler p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        com.yunke.live.interaction.EnhancedUserActionReplyHandler$startLikeBroadcastScheduler$1 v0_1 = new com.yunke.live.interaction.EnhancedUserActionReplyHandler$startLikeBroadcastScheduler$1(this.this$0, p3);
        v0_1.L$0 = p2;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.interaction.EnhancedUserActionReplyHandler$startLikeBroadcastScheduler$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        kotlinx.coroutines.m0 v1_0;
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        kotlinx.coroutines.m0 v1_2 = this.label;
        try {
            if (v1_2 == null) {
                kotlin.e.b(p11);
                v1_0 = ((kotlinx.coroutines.m0) this.L$0);
                if (!kotlinx.coroutines.n0.e(v1_0)) {
                    return kotlin.l.a;
                } else {
                    Object[] v7_0 = new Object[0];
                    timber.log.Timber.a.v("EnhancedUserActionReplyHandler").k("等待点赞信号", v7_0);
                    com.yunke.live.interaction.EnhancedUserActionReplyHandler v11_11 = com.yunke.live.interaction.EnhancedUserActionReplyHandler.e(this.this$0);
                    this.L$0 = v1_0;
                    this.label = 1;
                    if (v11_11.receive(this) != v0) {
                        timber.log.Timber$b v6_2 = kotlin.ranges.a.e(((long) com.yunke.live.interaction.EnhancedUserActionReplyHandler.d(this.this$0).b()), 1500);
                        com.yunke.live.interaction.EnhancedUserActionReplyHandler v11_17 = timber.log.Timber.a.v("EnhancedUserActionReplyHandler");
                        String v8_2 = new StringBuilder();
                        v8_2.append("触发点赞延时");
                        v8_2.append(v6_2);
                        v8_2.append(" ms 合并");
                        Object[] v9_2 = new Object[0];
                        v11_17.k(v8_2.toString(), v9_2);
                        timber.log.Timber$b v6_3 = kotlin.time.c.t(v6_2, kotlin.time.DurationUnit.MILLISECONDS);
                        this.L$0 = v1_0;
                        this.label = 2;
                        if (kotlinx.coroutines.DelayKt.c(v6_3, this) == v0) {
                        }
                    } else {
                    }
                }
            } else {
                if (v1_2 == 1) {
                    v1_0 = ((kotlinx.coroutines.m0) this.L$0);
                    kotlin.e.b(p11);
                } else {
                    if (v1_2 != 2) {
                        kotlin.l v10_1 = new IllegalStateException;
                        v10_1("call to \'resume\' before \'invoke\' with coroutine");
                        throw v10_1;
                    } else {
                        v1_0 = ((kotlinx.coroutines.m0) this.L$0);
                        kotlin.e.b(p11);
                        if (com.yunke.live.interaction.EnhancedUserActionReplyHandler.j(this.this$0).isEmpty()) {
                        } else {
                            com.yunke.live.interaction.EnhancedUserActionReplyHandler.p(this.this$0);
                        }
                    }
                }
            }
        } catch (kotlinx.coroutines.TimeoutCancellationException) {
            if (com.yunke.live.interaction.EnhancedUserActionReplyHandler.j(this.this$0).isEmpty()) {
            } else {
                com.yunke.live.interaction.EnhancedUserActionReplyHandler.p(this.this$0);
            }
        } catch (kotlinx.coroutines.TimeoutCancellationException) {
            return kotlin.l.a;
        } catch (com.yunke.live.interaction.EnhancedUserActionReplyHandler v11_20) {
            Object[] v7_1 = new Object[0];
            timber.log.Timber.a.v("EnhancedUserActionReplyHandler").f(v11_20, "Error in like broadcast scheduler", v7_1);
        }
        return v0;
    }
}

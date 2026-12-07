package com.yunke.remotecontrol;
final class HeartbeatManager$startHeartbeatCheckTask$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    private synthetic Object L$0;
    int label;

    public HeartbeatManager$startHeartbeatCheckTask$1(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.remotecontrol.HeartbeatManager$startHeartbeatCheckTask$1;
        this(p2);
        this.L$0 = p1;
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.remotecontrol.HeartbeatManager$startHeartbeatCheckTask$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p10)
    {
        kotlinx.coroutines.m0 v1_0;
        String v0_0 = kotlin.coroutines.intrinsics.a.e();
        kotlinx.coroutines.m0 v1_2 = this.label;
        try {
            if (v1_2 == null) {
                kotlin.e.b(p10);
                v1_0 = ((kotlinx.coroutines.m0) this.L$0);
                if ((com.yunke.remotecontrol.a.d) && (kotlinx.coroutines.n0.e(v1_0))) {
                    this.L$0 = v1_0;
                    this.label = 1;
                    if (kotlinx.coroutines.DelayKt.b(10000, this) == v0_0) {
                        return v0_0;
                    } else {
                        if (com.yunke.remotecontrol.a.d) {
                            long v5_1 = (System.currentTimeMillis() - com.yunke.remotecontrol.a.b.get());
                            if (v5_1 <= 90000) {
                            } else {
                                com.yunke.remotecontrol.a.a.b(v5_1);
                            }
                        }
                    }
                }
            } else {
                if (v1_2 != 1) {
                    timber.log.Timber$b v9_1 = new IllegalStateException;
                    v9_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v9_1;
                } else {
                    v1_0 = ((kotlinx.coroutines.m0) this.L$0);
                    kotlin.e.b(p10);
                }
            }
        } catch (java.util.concurrent.CancellationException) {
            com.yunke.remotecontrol.a v10_8 = new Object[0];
            timber.log.Timber.a.v("HeartbeatManager").a("心跳检测任务被取消", v10_8);
        } catch (com.yunke.remotecontrol.a v10_7) {
            Object[] v6 = new Object[0];
            timber.log.Timber.a.v("HeartbeatManager").f(v10_7, "心跳检测任务异常", v6);
        }
        return kotlin.l.a;
    }
}

package com.yunke.live.business.guitask;
final class GuiTaskServiceManager$waitForTaskResult$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic long $timeoutMs;
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    final synthetic com.yunke.live.business.guitask.GuiTaskServiceManager this$0;

    public GuiTaskServiceManager$waitForTaskResult$2(com.yunke.live.business.guitask.GuiTaskServiceManager p1, long p2, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$timeoutMs = p2;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p4, kotlin.coroutines.c p5)
    {
        return new com.yunke.live.business.guitask.GuiTaskServiceManager$waitForTaskResult$2(this.this$0, this.$timeoutMs, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.guitask.GuiTaskServiceManager$waitForTaskResult$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p14)
    {
        int v9_2;
        String v1_3;
        long v7;
        Object[] v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_2 = this.label;
        try {
            if (v1_2 == null) {
                kotlin.e.b(p14);
                boolean v14_4 = this.this$0.t();
                if (!v14_4) {
                    v7 = System.currentTimeMillis();
                    if ((System.currentTimeMillis() - v7) >= this.$timeoutMs) {
                        boolean v14_9 = timber.log.Timber.a.v("GuiTaskServiceManager");
                        Object[] v0_2 = this.$timeoutMs;
                        String v13_5 = new StringBuilder;
                        v13_5();
                        v13_5.append("waitForTaskResult timeout after ");
                        v13_5.append(v0_2);
                        v13_5.append("ms");
                        Object[] v0_4 = new Object[0];
                        v14_9.r(v13_5.toString(), v0_4);
                        return 0;
                    } else {
                        v9_2 = com.yunke.live.business.guitask.GuiTaskServiceManager.e(this.this$0);
                        v1_3 = this.this$0;
                        this.L$0 = v9_2;
                        this.L$1 = v1_3;
                        this.J$0 = v7;
                        this.label = 1;
                        if (v9_2.lock(0, this) != v0_0) {
                            try {
                                if (com.yunke.live.business.guitask.GuiTaskServiceManager.d(v1_3) == null) {
                                    v9_2.unlock(0);
                                    boolean v14_14 = this.this$0.u();
                                    if (v14_14) {
                                        boolean v14_15 = v14_14.getStatus();
                                        String v1_4 = v14_15.hashCode();
                                        if (v1_4 == -1166336595) {
                                            if (!v14_15.equals("STOPPED")) {
                                                this.L$0 = 0;
                                                this.L$1 = 0;
                                                this.J$0 = v7;
                                                this.label = 2;
                                                if (kotlinx.coroutines.DelayKt.b(500, this) == v0_0) {
                                                }
                                            }
                                        } else {
                                            if (v1_4 == 66247144) {
                                                if (!v14_15.equals("ERROR")) {
                                                } else {
                                                }
                                            } else {
                                                if (v1_4 == 1383663147) {
                                                    if (!v14_15.equals("COMPLETED")) {
                                                    }
                                                } else {
                                                }
                                            }
                                        }
                                        boolean v14_20 = this.this$0.t();
                                        if (v14_20) {
                                            return v14_20;
                                        }
                                    }
                                } else {
                                    String v13_1 = com.yunke.live.business.guitask.GuiTaskServiceManager.d(v1_3);
                                    com.yunke.live.business.guitask.GuiTaskServiceManager.l(v1_3, 0);
                                    v9_2.unlock(0);
                                    return v13_1;
                                }
                            } catch (String v13_2) {
                                v9_2.unlock(0);
                                throw v13_2;
                            }
                        }
                    }
                } else {
                    return v14_4;
                }
            } else {
                if (v1_2 == 1) {
                    v7 = this.J$0;
                    v1_3 = ((com.yunke.live.business.guitask.GuiTaskServiceManager) this.L$1);
                    v9_2 = ((kotlinx.coroutines.sync.a) this.L$0);
                    kotlin.e.b(p14);
                } else {
                    if (v1_2 != 2) {
                        String v13_4 = new IllegalStateException;
                        v13_4("call to \'resume\' before \'invoke\' with coroutine");
                        throw v13_4;
                    } else {
                        v7 = this.J$0;
                        kotlin.e.b(p14);
                    }
                }
            }
        } catch (String v13_3) {
            Object[] v0_1 = new Object[0];
            timber.log.Timber.a.v("GuiTaskServiceManager").t(v13_3, "waitForTaskResult error", v0_1);
            return 0;
        }
        return v0_0;
    }
}

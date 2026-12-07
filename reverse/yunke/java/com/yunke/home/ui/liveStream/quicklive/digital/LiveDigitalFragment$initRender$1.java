package com.yunke.home.ui.liveStream.quicklive.digital;
final class LiveDigitalFragment$initRender$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int I$0;
    int I$1;
    int I$2;
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment this$0;

    public LiveDigitalFragment$initRender$1(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$initRender$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$initRender$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        int v11_2;
        Object[] v1_3;
        int v6_0;
        String v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object[] v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p11);
            int v11_3 = com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.v0(this.this$0);
            if ((v11_3 == 0) || (v11_3.isRunning() != 1)) {
                int v11_6 = com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.v0(this.this$0);
                if (v11_6 != 0) {
                    v11_6.release();
                }
                com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.L0(this.this$0, 0);
                this.label = 1;
                if (kotlinx.coroutines.DelayKt.b(100, this) != v0_0) {
                    com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.L0(this.this$0, new com.lansosdk.box.LSOLayerRender(com.yunke.base.YKAppContext.Companion.getContext(), this.this$0.c1(), this.this$0.b1()));
                    v1_3 = 3;
                    v11_2 = 0;
                    v6_0 = 0;
                    while ((v11_2 == 0) && (v6_0 < v1_3)) {
                        int v11_20 = com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.v0(this.this$0);
                        if ((v11_20 == 0) || (v11_20.start() != 1)) {
                            v11_2 = 0;
                        } else {
                            v11_2 = 1;
                        }
                        if (v11_2 == 0) {
                            v6_0++;
                            String v8_1 = new StringBuilder();
                            v8_1.append("LayerRender start failed, attempt ");
                            v8_1.append(v6_0);
                            Object[] v9_1 = new Object[0];
                            timber.log.Timber.a.r(v8_1.toString(), v9_1);
                            if (v6_0 < v1_3) {
                                this.I$0 = v11_2;
                                this.I$1 = v6_0;
                                this.I$2 = v1_3;
                                this.label = 2;
                                if (kotlinx.coroutines.DelayKt.b(500, this) == v0_0) {
                                }
                            }
                        }
                    }
                    if (v11_2 != 0) {
                        com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.B0(this.this$0);
                        com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.g0(this.this$0);
                        com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.k0(this.this$0);
                        return kotlin.l.a;
                    } else {
                        String v0_3 = new StringBuilder();
                        v0_3.append("LayerRender start failed after ");
                        v0_3.append(v1_3);
                        v0_3.append(" attempts");
                        Object[] v1_5 = new Object[0];
                        timber.log.Timber.a.d(v0_3.toString(), v1_5);
                        int v11_17 = com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.v0(this.this$0);
                        if (v11_17 != 0) {
                            v11_17.release();
                        }
                        com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.L0(this.this$0, 0);
                        return kotlin.l.a;
                    }
                }
            } else {
                String v0_1 = new Object[0];
                timber.log.Timber.a.a("LayerRender is already running, skip init", v0_1);
                return kotlin.l.a;
            }
        } else {
            if (v1_0 == 1) {
                kotlin.e.b(p11);
            } else {
                if (v1_0 != 2) {
                    kotlin.l v10_3 = new IllegalStateException;
                    v10_3("call to \'resume\' before \'invoke\' with coroutine");
                    throw v10_3;
                } else {
                    v1_3 = this.I$2;
                    v6_0 = this.I$1;
                    Object v7_5 = this.I$0;
                    kotlin.e.b(p11);
                    v11_2 = v7_5;
                }
            }
        }
        return v0_0;
    }
}

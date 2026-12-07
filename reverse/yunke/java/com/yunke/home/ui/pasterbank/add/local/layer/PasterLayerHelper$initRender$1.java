package com.yunke.home.ui.pasterbank.add.local.layer;
final class PasterLayerHelper$initRender$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int I$0;
    int I$1;
    int I$2;
    int label;
    final synthetic com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper this$0;

    public PasterLayerHelper$initRender$1(com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public static synthetic void a(int p0)
    {
        com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper$initRender$1.invokeSuspend$lambda$1(p0);
        return;
    }

    private static final void invokeSuspend$lambda$1(int p3)
    {
        timber.log.Timber$b v0_1 = timber.log.Timber.a.v("PasterLayerHelper");
        Object[] v1_4 = new StringBuilder();
        v1_4.append("onLanSongSDKError:");
        v1_4.append(p3);
        Object[] v1_2 = new Object[0];
        v0_1.d(v1_4.toString(), v1_2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper$initRender$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper$initRender$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p15)
    {
        Object[] v1_12;
        int v10_0;
        int v15_3;
        String v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object[] v1_7 = this.label;
        if (v1_7 == null) {
            kotlin.e.b(p15);
            int v15_5 = this.this$0.v();
            if ((v15_5 == 0) || (v15_5.isRunning() != 1)) {
                int v15_15 = this.this$0.v();
                if (v15_15 == 0) {
                    this.this$0.G(0);
                    this.this$0.G(new com.lansosdk.box.LSOLayerRender(com.yunke.base.YKAppContext.Companion.getContext(), this.this$0.w(), this.this$0.u()));
                    int v15_21 = this.this$0.v();
                    if (v15_21 != 0) {
                        v15_21.setOnLanSongSDKErrorListener(new com.yunke.home.ui.pasterbank.add.local.layer.q());
                    }
                    v1_12 = 3;
                    v15_3 = 0;
                    v10_0 = 0;
                    while ((v15_3 == 0) && (v10_0 < v1_12)) {
                        int v15_1 = this.this$0.v();
                        if ((v15_1 == 0) || (v15_1.start() != 1)) {
                            v15_3 = 0;
                        } else {
                            v15_3 = 1;
                        }
                        if (v15_3 != 0) {
                            Object[] v13_0 = new Object[0];
                            timber.log.Timber.a.v("PasterLayerHelper").r("LayerRender start success", v13_0);
                        } else {
                            Object v11_3 = timber.log.Timber.a.v("PasterLayerHelper");
                            v10_0++;
                            String v12_2 = new StringBuilder();
                            v12_2.append("LayerRender start failed, attempt ");
                            v12_2.append(v10_0);
                            Object[] v13_2 = new Object[0];
                            v11_3.r(v12_2.toString(), v13_2);
                            if (v10_0 < v1_12) {
                                this.I$0 = v15_3;
                                this.I$1 = v10_0;
                                this.I$2 = v1_12;
                                this.label = 2;
                                if (kotlinx.coroutines.DelayKt.b(500, this) == v0_0) {
                                    return v0_0;
                                }
                            }
                        }
                    }
                    if (v15_3 != 0) {
                        this.label = 3;
                        if (kotlinx.coroutines.DelayKt.b(100, this) == v0_0) {
                            return v0_0;
                        }
                    } else {
                        int v15_24 = timber.log.Timber.a.v("PasterLayerHelper");
                        String v0_9 = new StringBuilder();
                        v0_9.append("LayerRender start failed after ");
                        v0_9.append(v1_12);
                        v0_9.append(" attempts");
                        Object[] v1_14 = new Object[0];
                        v15_24.r(v0_9.toString(), v1_14);
                        int v15_26 = this.this$0.v();
                        if (v15_26 != 0) {
                            v15_26.release();
                        }
                        this.this$0.G(0);
                        return kotlin.l.a;
                    }
                } else {
                    v15_15.release();
                    this.label = 1;
                    if (kotlinx.coroutines.DelayKt.b(100, this) != v0_0) {
                    }
                }
            } else {
                String v0_7 = new Object[0];
                timber.log.Timber.a.v("PasterLayerHelper").a("LayerRender is already running, skip init", v0_7);
                return kotlin.l.a;
            }
        } else {
            if (v1_7 == 1) {
                kotlin.e.b(p15);
            } else {
                if (v1_7 == 2) {
                    v1_12 = this.I$2;
                    v10_0 = this.I$1;
                    Object v11_8 = this.I$0;
                    kotlin.e.b(p15);
                    v15_3 = v11_8;
                } else {
                    if (v1_7 != 3) {
                        kotlin.l v14_1 = new IllegalStateException;
                        v14_1("call to \'resume\' before \'invoke\' with coroutine");
                        throw v14_1;
                    } else {
                        kotlin.e.b(p15);
                    }
                }
            }
        }
        Object[] v1_0 = new Object[0];
        timber.log.Timber.a.v("PasterLayerHelper").a("LayerRender started successfully", v1_0);
        com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper.h(this.this$0);
        if (com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper.i(this.this$0)) {
            int v15_12 = this.this$0;
            v15_12.l(((com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding) com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper.f(v15_12).getVb()).touchView.getWidth(), ((com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding) com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper.f(this.this$0).getVb()).touchView.getHeight());
        }
        com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper.d(this.this$0);
        return kotlin.l.a;
    }
}

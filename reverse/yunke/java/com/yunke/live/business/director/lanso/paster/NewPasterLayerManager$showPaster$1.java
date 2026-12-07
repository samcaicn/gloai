package com.yunke.live.business.director.lanso.paster;
final class NewPasterLayerManager$showPaster$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.live.model.LayerConfigScene $layerConfigScene;
    int I$0;
    int I$1;
    Object L$0;
    int label;
    final synthetic com.yunke.live.business.director.lanso.paster.NewPasterLayerManager this$0;

    public NewPasterLayerManager$showPaster$1(com.yunke.api.live.model.LayerConfigScene p1, com.yunke.live.business.director.lanso.paster.NewPasterLayerManager p2, kotlin.coroutines.c p3)
    {
        this.$layerConfigScene = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.live.business.director.lanso.paster.NewPasterLayerManager$showPaster$1(this.$layerConfigScene, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.lanso.paster.NewPasterLayerManager$showPaster$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p12)
    {
        long v5_1;
        java.util.Iterator v6_2;
        Object v1_6;
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        Object v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p12);
            java.util.List v12_2 = this.$layerConfigScene.getList().iterator();
            Object v1_0 = 0;
            while (v12_2.hasNext()) {
                if (!((com.yunke.api.live.model.LayerConfigInfo) v12_2.next()).isCamera()) {
                    v1_0++;
                } else {
                    v5_1 = v1_0;
                }
                java.util.List v12_5 = timber.log.Timber.a.v("NewPasterLayerManager");
                Object v1_4 = new StringBuilder();
                v1_4.append("showPaster: cameraIndex=");
                v1_4.append(v5_1);
                java.util.Iterator v6_1 = new Object[0];
                v12_5.a(v1_4.toString(), v6_1);
                com.yunke.live.business.director.lanso.paster.NewPasterLayerManager.f(this.this$0);
                v6_2 = this.$layerConfigScene.getList().iterator();
                v1_6 = 0;
                while (v6_2.hasNext()) {
                    java.util.List v12_12 = (v1_6 + 1);
                    long v7_1 = ((com.yunke.api.live.model.LayerConfigInfo) v6_2.next());
                    if ((!v7_1.isCamera()) && (v7_1.isVisible())) {
                        int v8_4;
                        if (!com.yunke.live.business.director.lanso.paster.NewPasterLayerManager.h(this.this$0)) {
                            if (v1_6 >= v5_1) {
                                v8_4 = 0;
                            } else {
                                v8_4 = 1;
                            }
                        } else {
                            v8_4 = v7_1.getForceInBackground();
                        }
                        com.yunke.live.business.director.lanso.paster.NewPasterLayerManager.d(this.this$0, v1_6, this.$layerConfigScene, v7_1, v8_4);
                        this.L$0 = v6_2;
                        this.I$0 = v5_1;
                        this.I$1 = v12_12;
                        this.label = 1;
                        if (kotlinx.coroutines.DelayKt.b(50, this) == v0) {
                            return v0;
                        }
                    }
                    v1_6 = v12_12;
                }
                this.L$0 = 0;
                this.label = 2;
                if (kotlinx.coroutines.DelayKt.b(1000, this) != v0) {
                    com.yunke.live.business.director.lanso.paster.NewPasterLayerManager.j(this.this$0);
                    return kotlin.l.a;
                }
                return v0;
            }
            v5_1 = -1;
        } else {
            if (v1_1 == 1) {
                v1_6 = this.I$1;
                v5_1 = this.I$0;
                v6_2 = ((java.util.Iterator) this.L$0);
                kotlin.e.b(p12);
            } else {
                if (v1_1 != 2) {
                    kotlin.l v11_3 = new IllegalStateException;
                    v11_3("call to \'resume\' before \'invoke\' with coroutine");
                    throw v11_3;
                } else {
                    kotlin.e.b(p12);
                }
            }
        }
        com.yunke.live.business.director.lanso.paster.NewPasterLayerManager.j(this.this$0);
        return kotlin.l.a;
    }
}

package com.yunke.live.business.director.lanso.paster;
final class NewPasterLayerManager$showRemote$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic java.util.List $layerConfigScenes;
    int I$0;
    int I$1;
    int label;
    final synthetic com.yunke.live.business.director.lanso.paster.NewPasterLayerManager this$0;

    public NewPasterLayerManager$showRemote$1(java.util.List p1, com.yunke.live.business.director.lanso.paster.NewPasterLayerManager p2, kotlin.coroutines.c p3)
    {
        this.$layerConfigScenes = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.live.business.director.lanso.paster.NewPasterLayerManager$showRemote$1(this.$layerConfigScenes, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.lanso.paster.NewPasterLayerManager$showRemote$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p10)
    {
        String v1_0;
        int v4;
        Object[] v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p10);
            v1_0 = this.$layerConfigScenes.size();
            v4 = 0;
        } else {
            if (v1_1 != 1) {
                kotlin.l v9_1 = new IllegalStateException;
                v9_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v9_1;
            } else {
                v1_0 = this.I$1;
                v4 = this.I$0;
                kotlin.e.b(p10);
                v4++;
            }
        }
        if (v4 >= v1_0) {
            Object[] v0_1 = new Object[0];
            timber.log.Timber.a.a("展示结束", v0_1);
            com.yunke.live.business.director.lanso.paster.NewPasterLayerManager.g(this.this$0);
            return kotlin.l.a;
        } else {
            Object v10_5 = ((com.yunke.api.live.model.LayerConfigScene) this.$layerConfigScenes.get(v4));
            if (v10_5.getDuration() == 0) {
            } else {
                com.yunke.live.business.director.lanso.paster.NewPasterLayerManager.i(this.this$0, v10_5);
                long v5_3 = (((long) v10_5.getDuration()) * 1000);
                this.I$0 = v4;
                this.I$1 = v1_0;
                this.label = 1;
                if (kotlinx.coroutines.DelayKt.b(v5_3, this) != v0_0) {
                } else {
                    return v0_0;
                }
            }
        }
    }
}

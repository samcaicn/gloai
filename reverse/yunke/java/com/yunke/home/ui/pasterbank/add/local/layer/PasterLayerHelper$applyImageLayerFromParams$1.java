package com.yunke.home.ui.pasterbank.add.local.layer;
final class PasterLayerHelper$applyImageLayerFromParams$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.ui.pasterbank.add.local.layer.LayerItem $layerItem;
    int label;
    final synthetic com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper this$0;

    public PasterLayerHelper$applyImageLayerFromParams$1(com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper p1, com.yunke.home.ui.pasterbank.add.local.layer.LayerItem p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$layerItem = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper$applyImageLayerFromParams$1(this.this$0, this.$layerItem, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper$applyImageLayerFromParams$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v1_1 = new IllegalStateException;
            v1_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_1;
        } else {
            kotlin.e.b(p2);
            com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper.f(this.this$0).P().add(this.$layerItem);
            com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper.f(this.this$0).P().I((com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper.f(this.this$0).P().getItemCount() - 1));
            com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper.f(this.this$0).P().notifyDataSetChanged();
            this.this$0.J();
            return kotlin.l.a;
        }
    }
}

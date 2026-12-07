package com.yunke.home.ui.pasterbank.add.local.layer;
final class PasterLayerHelper$applyImageLayerParams$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic boolean $isBackground;
    final synthetic com.yunke.home.ui.pasterbank.add.local.layer.LayerItem $layerItem;
    int label;
    final synthetic com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper this$0;

    public PasterLayerHelper$applyImageLayerParams$1(boolean p1, com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper p2, com.yunke.home.ui.pasterbank.add.local.layer.LayerItem p3, kotlin.coroutines.c p4)
    {
        this.$isBackground = p1;
        this.this$0 = p2;
        this.$layerItem = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper$applyImageLayerParams$1(this.$isBackground, this.this$0, this.$layerItem, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper$applyImageLayerParams$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v2_1 = new IllegalStateException;
            v2_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_1;
        } else {
            kotlin.e.b(p3);
            if (!this.$isBackground) {
                com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper.f(this.this$0).P().add(this.$layerItem);
            } else {
                com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper.f(this.this$0).P().e(0, this.$layerItem);
            }
            com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper.f(this.this$0).P().I((com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper.f(this.this$0).P().getItemCount() - 1));
            com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper.f(this.this$0).P().notifyDataSetChanged();
            this.this$0.J();
            return kotlin.l.a;
        }
    }
}

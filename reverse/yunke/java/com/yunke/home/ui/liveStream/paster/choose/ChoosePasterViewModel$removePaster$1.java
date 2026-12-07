package com.yunke.home.ui.liveStream.paster.choose;
final class ChoosePasterViewModel$removePaster$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.model.db.table.PasterLayerConfigEntity $paster;

    public ChoosePasterViewModel$removePaster$1(com.yunke.home.model.db.table.PasterLayerConfigEntity p1)
    {
        this.$paster = p1;
        super(1);
        return;
    }

    public final Boolean invoke(com.yunke.home.model.db.table.PasterLayerConfigEntity p3)
    {
        Boolean v2_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "it");
        if (p3.getId() != this.$paster.getId()) {
            v2_1 = 0;
        } else {
            v2_1 = 1;
        }
        return Boolean.valueOf(v2_1);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((com.yunke.home.model.db.table.PasterLayerConfigEntity) p1));
    }
}

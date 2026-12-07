package com.yunke.home.ui.liveStream.paster.chooseremote;
final class ChoosePasterViewModel$removePaster$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.model.vo.ChoosePasterLibraryVO $paster;

    public ChoosePasterViewModel$removePaster$1(com.yunke.home.model.vo.ChoosePasterLibraryVO p1)
    {
        this.$paster = p1;
        super(1);
        return;
    }

    public final Boolean invoke(com.yunke.home.model.vo.ChoosePasterLibraryVO p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        return Boolean.valueOf(kotlin.jvm.internal.Intrinsics.areEqual(p2.getData().getId(), this.$paster.getData().getId()));
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((com.yunke.home.model.vo.ChoosePasterLibraryVO) p1));
    }
}

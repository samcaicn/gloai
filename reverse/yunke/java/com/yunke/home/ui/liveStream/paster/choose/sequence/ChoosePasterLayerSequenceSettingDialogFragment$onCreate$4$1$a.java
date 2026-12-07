package com.yunke.home.ui.liveStream.paster.choose.sequence;
public final class ChoosePasterLayerSequenceSettingDialogFragment$onCreate$4$1$a implements java.util.Comparator {

    public ChoosePasterLayerSequenceSettingDialogFragment$onCreate$4$1$a()
    {
        return;
    }

    public final int compare(Object p1, Object p2)
    {
        return b4.a.a(Integer.valueOf(((com.yunke.home.model.db.table.PasterLayerConfigEntity) p1).getOrder()), Integer.valueOf(((com.yunke.home.model.db.table.PasterLayerConfigEntity) p2).getOrder()));
    }
}

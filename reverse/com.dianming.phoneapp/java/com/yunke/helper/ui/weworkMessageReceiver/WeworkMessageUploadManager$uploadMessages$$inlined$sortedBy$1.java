package com.yunke.helper.ui.weworkMessageReceiver;
public final class WeworkMessageUploadManager$uploadMessages$$inlined$sortedBy$1 implements java.util.Comparator {

    public WeworkMessageUploadManager$uploadMessages$$inlined$sortedBy$1()
    {
        return;
    }

    public final int compare(Object p5, Object p6)
    {
        long v2;
        int v5_5 = kotlin.text.StringsKt.toLongOrNull(((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) p5).getMsgCreateTime());
        long v0 = 0;
        if (v5_5 == 0) {
            v2 = 0;
        } else {
            v2 = v5_5.longValue();
        }
        int v5_2 = Long.valueOf(v2);
        Long v6_3 = kotlin.text.StringsKt.toLongOrNull(((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) p6).getMsgCreateTime());
        if (v6_3 != null) {
            v0 = v6_3.longValue();
        }
        return kotlin.comparisons.ComparisonsKt.compareValues(v5_2, Long.valueOf(v0));
    }
}

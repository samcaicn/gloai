package com.yunke.home.ui.interactionbank.detail.keyword;
public final class TiktokChooseLabelDialogFragment$initRv$1 extends androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup {
    public final synthetic com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelDialogFragment a;

    public TiktokChooseLabelDialogFragment$initRv$1(com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelDialogFragment p1)
    {
        this.a = p1;
        return;
    }

    public int getSpanSize(int p2)
    {
        int v1_3 = com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelDialogFragment.X(this.a);
        if (v1_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v1_3 = 0;
        }
        int v1_5 = v1_3.getItemViewType(p2);
        if ((v1_5 == 3) || (v1_5 == 4)) {
            return 1;
        } else {
            return 3;
        }
    }
}

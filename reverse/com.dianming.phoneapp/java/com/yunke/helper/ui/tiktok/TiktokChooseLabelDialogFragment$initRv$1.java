package com.yunke.helper.ui.tiktok;
public final class TiktokChooseLabelDialogFragment$initRv$1 extends androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup {
    final synthetic com.yunke.helper.ui.tiktok.TiktokChooseLabelDialogFragment a;

    TiktokChooseLabelDialogFragment$initRv$1(com.yunke.helper.ui.tiktok.TiktokChooseLabelDialogFragment p1)
    {
        this.a = p1;
        return;
    }

    public int getSpanSize(int p3)
    {
        int v0_1 = com.yunke.helper.ui.tiktok.TiktokChooseLabelDialogFragment.Y(this.a);
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_1 = 0;
        }
        int v3_2 = v0_1.getItemViewType(p3);
        if ((v3_2 == 3) || (v3_2 == 4)) {
            return 1;
        } else {
            return 3;
        }
    }
}

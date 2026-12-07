package com.yunke.helper.ui.newMain.aiHosting.components;
final class HintBubblePositionProvider implements androidx.compose.ui.window.PopupPositionProvider {
    private final int a;
    private final int b;

    public HintBubblePositionProvider(int p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public long calculatePosition-llwVHH4(androidx.compose.ui.unit.IntRect p4, long p5, androidx.compose.ui.unit.LayoutDirection p7, long p8)
    {
        long v4_4;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "anchorBounds");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "layoutDirection");
        int v2_1 = this.b;
        int v7_1 = kotlin.ranges.RangesKt.coerceIn((p4.getLeft() + (p4.getWidth() / 2)), this.b, kotlin.ranges.RangesKt.coerceAtLeast(((androidx.compose.ui.unit.IntSize.getWidth-impl(p5) - androidx.compose.ui.unit.IntSize.getWidth-impl(p8)) - v2_1), v2_1));
        if (((p4.getBottom() + this.a) + androidx.compose.ui.unit.IntSize.getHeight-impl(p8)) > androidx.compose.ui.unit.IntSize.getHeight-impl(p5)) {
            v4_4 = kotlin.ranges.RangesKt.coerceAtLeast(((p4.getTop() - this.a) - androidx.compose.ui.unit.IntSize.getHeight-impl(p8)), 0);
        } else {
            v4_4 = (p4.getBottom() + this.a);
        }
        return androidx.compose.ui.unit.IntOffsetKt.IntOffset(v7_1, v4_4);
    }
}

package com.yunke.helper.floating;
public final class PanelWindowHandle$DragScrollExclusion {
    public static final int c = 8;
    private final android.graphics.RectF a;
    private final kotlin.jvm.functions.Function2 b;

    static PanelWindowHandle$DragScrollExclusion()
    {
        return;
    }

    public PanelWindowHandle$DragScrollExclusion(android.graphics.RectF p2, kotlin.jvm.functions.Function2 p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "rect");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "canScrollTowards");
        this.a = p2;
        this.b = p3;
        return;
    }

    public final kotlin.jvm.functions.Function2 a()
    {
        return this.b;
    }

    public final android.graphics.RectF b()
    {
        return this.a;
    }
}

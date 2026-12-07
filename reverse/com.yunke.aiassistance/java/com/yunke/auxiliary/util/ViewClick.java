package com.yunke.auxiliary.util;
public final class ViewClick {
    public static final com.yunke.auxiliary.util.ViewClick INSTANCE;

    static ViewClick()
    {
        com.yunke.auxiliary.util.ViewClick.INSTANCE = new com.yunke.auxiliary.util.ViewClick();
        return;
    }

    private ViewClick()
    {
        return;
    }

    public static final void setOnClickListener(android.view.View p1, kotlin.jvm.functions.Function0 p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "tryBlock");
        if (p1 != null) {
            p1.setOnClickListener(((android.view.View$OnClickListener) new com.yunke.auxiliary.util.ViewClick$setOnClickListener$1(p2)));
        }
        return;
    }

    public static final void setOnTouchListener(android.view.View p1, kotlin.jvm.functions.Function0 p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "tryBlock");
        if (p1 != null) {
            p1.setOnTouchListener(((android.view.View$OnTouchListener) new com.yunke.auxiliary.util.ViewClick$setOnTouchListener$1(p2)));
        }
        return;
    }
}

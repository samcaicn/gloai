package com.yunke.module_auxiliary.util;
public final class ViewClick {
    public static final com.yunke.module_auxiliary.util.ViewClick INSTANCE;

    public static ViewClick()
    {
        com.yunke.module_auxiliary.util.ViewClick.INSTANCE = new com.yunke.module_auxiliary.util.ViewClick();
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
            p1.setOnClickListener(new com.yunke.module_auxiliary.util.ViewClick$setOnClickListener$1(p2));
        }
        return;
    }

    public static final void setOnTouchListener(android.view.View p1, kotlin.jvm.functions.Function0 p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "tryBlock");
        if (p1 != null) {
            p1.setOnTouchListener(new com.yunke.module_auxiliary.util.ViewClick$setOnTouchListener$1(p2));
        }
        return;
    }
}

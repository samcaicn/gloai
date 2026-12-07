package com.yunke.lib_common.tablayout;
public final class LTabLayout extends com.google.android.material.tabs.TabLayout {

    public LTabLayout(android.content.Context p2)
    {
        p2.getClass();
        this(p2, 0);
        return;
    }

    public LTabLayout(android.content.Context p2, android.util.AttributeSet p3)
    {
        p2.getClass();
        this(p2, p3, 0);
        return;
    }

    public LTabLayout(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        p1.getClass();
        super(p1, p2, p3);
        super.init();
        return;
    }

    private final void init()
    {
        android.view.ViewTreeObserver v0 = this.getViewTreeObserver();
        if (v0 != null) {
            v0.addOnGlobalLayoutListener(new com.yunke.lib_common.tablayout.OnGlobalLayoutListener(this));
        }
        return;
    }

    public final void cancelLongClickable()
    {
        android.view.ViewTreeObserver v0 = this.getViewTreeObserver();
        if (v0 != null) {
            v0.addOnGlobalLayoutListener(new com.yunke.lib_common.tablayout.OnGlobalLayoutListener(this));
        }
        return;
    }
}

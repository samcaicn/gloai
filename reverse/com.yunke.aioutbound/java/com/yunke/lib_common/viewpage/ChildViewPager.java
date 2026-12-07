package com.yunke.lib_common.viewpage;
public class ChildViewPager extends androidx.viewpager.widget.ViewPager {
    private boolean isAnimation;
    private boolean isScroll;

    public ChildViewPager(android.content.Context p2)
    {
        p2.getClass();
        this(p2, 0);
        return;
    }

    public ChildViewPager(android.content.Context p2, android.util.AttributeSet p3)
    {
        p2.getClass();
        this(p2, p3, 0);
        return;
    }

    public ChildViewPager(android.content.Context p2, android.util.AttributeSet p3, int p4)
    {
        p2.getClass();
        super(p2, p3);
        super.isAnimation = 1;
        super.init(p2, p3, p4);
        return;
    }

    private final void init(android.content.Context p3, android.util.AttributeSet p4, int p5)
    {
        boolean v3_2 = p3.obtainStyledAttributes(p4, com.yunke.lib_common.R$styleable.VariableViewPager, p5, 0);
        v3_2.getClass();
        this.isScroll = v3_2.getBoolean(com.yunke.lib_common.R$styleable.VariableViewPager_is_scroll, 0);
        this.isAnimation = v3_2.getBoolean(com.yunke.lib_common.R$styleable.VariableViewPager_is_animation, 1);
        return;
    }

    public boolean canScrollHorizontally(int p1)
    {
        return this.isScroll;
    }
}

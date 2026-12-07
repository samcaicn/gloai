package com.yunke.yunxiaozhi.widget;
public class CircleImageView extends androidx.appcompat.widget.AppCompatImageView {

    public CircleImageView(android.content.Context p1)
    {
        super(p1);
        super.initOutline();
        return;
    }

    public CircleImageView(android.content.Context p1, android.util.AttributeSet p2)
    {
        super(p1, p2);
        super.initOutline();
        return;
    }

    public CircleImageView(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        super(p1, p2, p3);
        super.initOutline();
        return;
    }

    private void initOutline()
    {
        this.setOutlineProvider(new com.yunke.yunxiaozhi.widget.CircleImageView$1(this));
        this.setClipToOutline(1);
        return;
    }
}

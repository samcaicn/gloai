package com.yunke.lib_common.view;
public final class IconFontTextView extends androidx.appcompat.widget.AppCompatTextView {

    public IconFontTextView(android.content.Context p2)
    {
        p2.getClass();
        this(p2, 0);
        return;
    }

    public IconFontTextView(android.content.Context p2, android.util.AttributeSet p3)
    {
        p2.getClass();
        this(p2, p3, 0);
        return;
    }

    public IconFontTextView(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        p1.getClass();
        super(p1, p2, p3);
        super.init(p1);
        return;
    }

    private final void init(android.content.Context p2)
    {
        this.setTypeface(android.graphics.Typeface.createFromAsset(p2.getAssets(), "fonts/iconfont.ttf"));
        return;
    }

    public final void setIconColor(int p1)
    {
        this.setTextColor(p1);
        return;
    }
}

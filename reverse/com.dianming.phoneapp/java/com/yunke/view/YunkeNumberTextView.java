package com.yunke.view;
public class YunkeNumberTextView extends androidx.appcompat.widget.AppCompatTextView {

    public YunkeNumberTextView(android.content.Context p1)
    {
        super(p1);
        super.a();
        return;
    }

    public YunkeNumberTextView(android.content.Context p1, android.util.AttributeSet p2)
    {
        super(p1, p2);
        super.a();
        return;
    }

    public YunkeNumberTextView(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        super(p1, p2, p3);
        super.a();
        return;
    }

    private void a()
    {
        this.setTypeface(android.graphics.Typeface.createFromAsset(this.getContext().getAssets(), "fonts/yunke_number_text.ttf"));
        return;
    }
}

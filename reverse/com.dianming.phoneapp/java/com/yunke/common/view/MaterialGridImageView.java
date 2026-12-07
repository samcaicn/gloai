package com.yunke.common.view;
public final class MaterialGridImageView extends android.widget.ImageView {

    public MaterialGridImageView(android.content.Context p1)
    {
        super(p1);
        return;
    }

    public MaterialGridImageView(android.content.Context p1, android.util.AttributeSet p2)
    {
        super(p1, p2);
        return;
    }

    protected void onDetachedFromWindow()
    {
        super.onDetachedFromWindow();
        this.setImageDrawable(0);
        return;
    }

    public boolean onTouchEvent(android.view.MotionEvent p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "event");
        android.graphics.drawable.Drawable v0_3 = p4.getAction();
        if (v0_3 == null) {
            android.graphics.drawable.Drawable v0_4 = this.getDrawable();
            if (v0_4 != null) {
                android.graphics.drawable.Drawable v0_5 = v0_4.mutate();
                if (v0_5 != null) {
                    v0_5.setColorFilter(-7829368, android.graphics.PorterDuff$Mode.MULTIPLY);
                }
            }
        } else {
            if ((v0_3 == 1) || (v0_3 == 3)) {
                android.graphics.drawable.Drawable v0_1 = this.getDrawable();
                if (v0_1 != null) {
                    android.graphics.drawable.Drawable v0_2 = v0_1.mutate();
                    if (v0_2 != null) {
                        v0_2.clearColorFilter();
                    }
                }
            }
        }
        return super.onTouchEvent(p4);
    }
}

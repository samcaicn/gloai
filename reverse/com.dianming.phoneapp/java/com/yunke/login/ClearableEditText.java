package com.yunke.login;
public class ClearableEditText extends androidx.appcompat.widget.AppCompatEditText {
    private static final int c = 0;
    private static final int d = 1;
    private static final int e = 2;
    private static final int f = 3;
    private android.graphics.drawable.Drawable a;
    android.widget.TextView b;

    public ClearableEditText(android.content.Context p1)
    {
        super(p1);
        super.a();
        return;
    }

    public ClearableEditText(android.content.Context p1, android.util.AttributeSet p2)
    {
        super(p1, p2);
        super.a();
        return;
    }

    public ClearableEditText(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        super(p1, p2, p3);
        super.a();
        return;
    }

    private void a()
    {
        this.a = this.getResources().getDrawable(com.yunke.login.R$mipmap.l1);
        return;
    }

    private void setClearIconVisible(boolean p5)
    {
        int v5_1;
        if (p5 == 0) {
            v5_1 = 0;
        } else {
            v5_1 = this.a;
        }
        this.setCompoundDrawablesWithIntrinsicBounds(this.getCompoundDrawables()[0], this.getCompoundDrawables()[1], v5_1, this.getCompoundDrawables()[3]);
        return;
    }

    protected void onFocusChanged(boolean p1, int p2, android.graphics.Rect p3)
    {
        int v1_2;
        super.onFocusChanged(p1, p2, p3);
        if ((p1 == 0) || (this.length() <= 0)) {
            v1_2 = 0;
        } else {
            v1_2 = 1;
        }
        this.setClearIconVisible(v1_2);
        return;
    }

    protected void onTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        int v1_2;
        super.onTextChanged(p1, p2, p3, p4);
        if ((!this.hasFocus()) || (p1.length() <= 0)) {
            v1_2 = 0;
        } else {
            v1_2 = 1;
        }
        this.setClearIconVisible(v1_2);
        return;
    }

    public boolean onTouchEvent(android.view.MotionEvent p5)
    {
        if (p5.getAction() == 1) {
            String v0_7 = this.getCompoundDrawables()[2];
            if ((v0_7 != null) && ((p5.getX() <= ((float) (this.getWidth() - this.getPaddingRight()))) && (p5.getX() >= ((float) ((this.getWidth() - this.getPaddingRight()) - v0_7.getBounds().width()))))) {
                this.setText("");
            }
        }
        return super.onTouchEvent(p5);
    }
}

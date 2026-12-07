package com.yunke.helper.ui.navigation;
public class AppBarUi extends android.widget.RelativeLayout implements com.yunke.helper.ui.navigation.AppBarInterface {
    private android.app.Activity a;
    private android.widget.TextView b;
    private android.widget.TextView c;
    private android.widget.TextView d;
    private android.widget.ImageView e;

    public AppBarUi(android.content.Context p2)
    {
        this(p2, 0);
        return;
    }

    public AppBarUi(android.content.Context p2, android.util.AttributeSet p3)
    {
        this(p2, p3, 0);
        return;
    }

    public AppBarUi(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        super(p1, p2, p3);
        super.b(p1, p2);
        return;
    }

    private void b(android.content.Context p3, android.util.AttributeSet p4)
    {
        android.view.LayoutInflater.from(p3).inflate(2131560469, this);
        this.e = ((android.widget.ImageView) this.findViewById(2131363558));
        this.c = ((android.widget.TextView) this.findViewById(2131365249));
        android.widget.ImageView v0_5 = ((android.widget.TextView) this.findViewById(2131365077));
        this.b = v0_5;
        v0_5.setText("--");
        this.c.setText("--");
        this.d = ((android.widget.TextView) this.findViewById(2131365248));
        android.content.res.TypedArray v3_1 = p3.obtainStyledAttributes(p4, com.yunke.helper.ui.R$styleable.NavigationBarUi);
        try {
            this.e.setImageDrawable(v3_1.getDrawable(0));
            v3_1.recycle();
            return;
        } catch (Throwable v4_3) {
            v3_1.recycle();
            throw v4_3;
        }
    }

    public void a(android.app.Activity p3, String p4, String p5, String p6)
    {
        this.a = p3;
        if ((!android.text.TextUtils.isEmpty(p4)) && ((!"无限制".equals(p4)) && (Integer.parseInt(p4) > 20000000))) {
            p4 = "无限制";
        }
        this.b.setText(p4);
        this.c.setText(p5);
        this.d.setText(p6);
        return;
    }
}

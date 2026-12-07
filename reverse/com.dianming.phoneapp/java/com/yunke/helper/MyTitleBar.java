package com.yunke.helper;
public class MyTitleBar extends android.widget.FrameLayout implements android.view.View$OnClickListener {
    private android.widget.RelativeLayout a;
    private final android.widget.TextView b;
    private android.app.Activity c;
    private android.widget.ImageView d;

    public MyTitleBar(android.content.Context p2)
    {
        this(p2, 0);
        return;
    }

    public MyTitleBar(android.content.Context p2, android.util.AttributeSet p3)
    {
        this(p2, p3, 0);
        return;
    }

    public MyTitleBar(android.content.Context p2, android.util.AttributeSet p3, int p4)
    {
        super(p2, p3, p4);
        android.view.LayoutInflater.from(p2).inflate(2131560487, super);
        android.widget.TextView v4_4 = ((android.widget.TextView) super.findViewById(2131366050));
        super.b = v4_4;
        super.findViewById(2131364360).setOnClickListener(super);
        super.findViewById(2131363612).setOnClickListener(super);
        android.content.res.TypedArray v2_1 = p2.obtainStyledAttributes(p3, com.yunke.helper.ui.R$styleable.MyTitleBar);
        try {
            v4_4.setText(v2_1.getString(1));
            v2_1.recycle();
            return;
        } catch (Throwable v3_3) {
            v2_1.recycle();
            throw v3_3;
        }
    }

    public void a(android.app.Activity p2, String p3)
    {
        this.b.setText(p3);
        this.c = p2;
        return;
    }

    public void onClick(android.view.View p2)
    {
        android.app.Activity v2_1 = p2.getId();
        if ((v2_1 != 2131364360) && (v2_1 != 2131363612)) {
            return;
        } else {
            ((android.app.Activity) this.getContext()).finish();
            return;
        }
    }
}

package com.yunke.view;
public class TitlebarUI extends android.widget.FrameLayout implements android.view.View$OnClickListener, com.yunke.view.k {
    private com.yunke.view.TitlebarUI$a a;
    private android.widget.TextView b;
    private android.widget.TextView c;
    private android.app.Activity d;
    private android.widget.RelativeLayout e;
    private android.widget.RelativeLayout f;
    private android.widget.ImageView g;
    private android.widget.ImageView h;

    public TitlebarUI(android.content.Context p2)
    {
        this(p2, 0);
        return;
    }

    public TitlebarUI(android.content.Context p2, android.util.AttributeSet p3)
    {
        this(p2, p3, 0);
        return;
    }

    public TitlebarUI(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        super(p1, p2, p3);
        super.c(p1);
        return;
    }

    private void c(android.content.Context p4)
    {
        android.view.LayoutInflater.from(p4).inflate(com.yunke.enterprise.R$layout.view_title_bar, this);
        this.f = ((android.widget.RelativeLayout) this.findViewById(com.yunke.enterprise.R$id.ui_RelativeLayout));
        android.view.View v4_10 = com.yunke.enterprise.R$id.iv_left;
        this.g = ((android.widget.ImageView) this.findViewById(v4_10));
        this.b = ((android.widget.TextView) this.findViewById(com.yunke.enterprise.R$id.tv_title));
        int v0_5 = com.yunke.enterprise.R$id.tv_right;
        this.c = ((android.widget.TextView) this.findViewById(v0_5));
        this.h = ((android.widget.ImageView) this.findViewById(com.yunke.enterprise.R$id.iv_right));
        int v1_5 = com.yunke.enterprise.R$id.rl_right_iv_container;
        this.e = ((android.widget.RelativeLayout) this.findViewById(v1_5));
        this.findViewById(v4_10).setOnClickListener(this);
        this.findViewById(com.yunke.enterprise.R$id.rl_left).setOnClickListener(this);
        this.findViewById(v0_5).setOnClickListener(this);
        this.findViewById(v1_5).setOnClickListener(this);
        return;
    }

    public void a(android.app.Activity p2, String p3)
    {
        this.b.setText(p3);
        this.d = p2;
        return;
    }

    public android.view.View b()
    {
        return this;
    }

    public void d()
    {
        this.f.setBackground(0);
        return;
    }

    public void e()
    {
        this.findViewById(com.yunke.enterprise.R$id.rl_left).setVisibility(8);
        return;
    }

    public String getTitleText()
    {
        return this.b.getText().toString();
    }

    public void onClick(android.view.View p3)
    {
        com.yunke.view.TitlebarUI$a v0_0 = p3.getId();
        if ((v0_0 != com.yunke.enterprise.R$id.rl_left) && (v0_0 != com.yunke.enterprise.R$id.iv_left)) {
            if ((v0_0 == com.yunke.enterprise.R$id.tv_right) || (v0_0 == com.yunke.enterprise.R$id.rl_right_iv_container)) {
                com.yunke.view.TitlebarUI$a v0_1 = this.a;
                if (v0_1 != null) {
                    v0_1.onTitleRightClick(p3);
                    return;
                }
            }
        } else {
            com.yunke.view.TitlebarUI$a v0_2 = this.a;
            if (v0_2 == null) {
                android.app.Activity v3_1 = this.d;
                if (v3_1 != null) {
                    v3_1.finish();
                }
            } else {
                v0_2.onTitleLeftClick(p3);
                return;
            }
        }
        return;
    }

    public void setBackground(int p2)
    {
        this.f.setBackgroundColor(p2);
        return;
    }

    public void setLeftIvResId(int p2)
    {
        this.g.setImageResource(p2);
        return;
    }

    public void setRightColor(int p2)
    {
        this.c.setTextColor(p2);
        return;
    }

    public void setRightIvResId(int p2)
    {
        this.h.setImageResource(p2);
        this.e.setVisibility(0);
        this.c.setVisibility(8);
        return;
    }

    public void setRightText(String p2)
    {
        this.c.setText(p2);
        this.c.setVisibility(0);
        this.e.setVisibility(8);
        return;
    }

    public void setTitleClickListener(com.yunke.view.TitlebarUI$a p1)
    {
        this.a = p1;
        return;
    }

    public void setTitleColor(int p2)
    {
        this.b.setTextColor(p2);
        return;
    }

    public void setTitleText(String p2)
    {
        this.b.setText(p2);
        return;
    }
}

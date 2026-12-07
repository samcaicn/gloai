package com.yunke.view;
public class TitlebarSearchUI extends android.widget.FrameLayout implements android.view.View$OnClickListener, com.yunke.view.k {
    private android.widget.EditText a;
    private android.app.Activity b;
    private com.yunke.view.TitlebarSearchUI$a c;

    public TitlebarSearchUI(android.content.Context p2)
    {
        this(p2, 0);
        return;
    }

    public TitlebarSearchUI(android.content.Context p2, android.util.AttributeSet p3)
    {
        this(p2, p3, 0);
        return;
    }

    public TitlebarSearchUI(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        super(p1, p2, p3);
        super.d(p1);
        return;
    }

    private void d(android.content.Context p2)
    {
        android.view.LayoutInflater.from(p2).inflate(com.yunke.enterprise.R$layout.ui_titlebar_search, this);
        this.a = ((android.widget.EditText) this.findViewById(com.yunke.enterprise.R$id.et_search));
        this.findViewById(com.yunke.enterprise.R$id.iv_left).setOnClickListener(this);
        this.findViewById(com.yunke.enterprise.R$id.tv_search).setOnClickListener(this);
        return;
    }

    public void a(android.app.Activity p1, String p2)
    {
        return;
    }

    public android.view.View b()
    {
        return this;
    }

    public void c(android.app.Activity p1)
    {
        this.b = p1;
        return;
    }

    public void e()
    {
        this.findViewById(com.yunke.enterprise.R$id.iv_left).setVisibility(8);
        return;
    }

    public void onClick(android.view.View p2)
    {
        com.yunke.view.TitlebarSearchUI$a v2_1 = p2.getId();
        if (v2_1 != com.yunke.enterprise.R$id.iv_left) {
            if (v2_1 == com.yunke.enterprise.R$id.tv_search) {
                com.yunke.view.TitlebarSearchUI$a v2_3 = this.c;
                if (v2_3 != null) {
                    v2_3.a(this.a.getText().toString().trim());
                }
            }
        } else {
            com.yunke.view.TitlebarSearchUI$a v2_2 = this.b;
            if (v2_2 != null) {
                v2_2.finish();
                return;
            }
        }
        return;
    }

    public void setSearchListener(com.yunke.view.TitlebarSearchUI$a p1)
    {
        this.c = p1;
        return;
    }

    public void setTitleClickListener(com.yunke.view.TitlebarUI$a p1)
    {
        return;
    }
}

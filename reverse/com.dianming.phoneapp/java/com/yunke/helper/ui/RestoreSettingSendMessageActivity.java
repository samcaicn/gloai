package com.yunke.helper.ui;
public class RestoreSettingSendMessageActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    private com.yunke.view.TitlebarUI a;
    private android.widget.TextView b;
    private android.widget.TextView c;
    private android.widget.TextView d;
    private android.widget.TextView e;
    private android.widget.EditText f;
    private android.widget.TextView g;
    private String h;

    public RestoreSettingSendMessageActivity()
    {
        return;
    }

    static bridge synthetic android.widget.EditText J(com.yunke.helper.ui.RestoreSettingSendMessageActivity p0)
    {
        return p0.f;
    }

    static bridge synthetic String K(com.yunke.helper.ui.RestoreSettingSendMessageActivity p0)
    {
        return p0.h;
    }

    static bridge synthetic void L(com.yunke.helper.ui.RestoreSettingSendMessageActivity p0, String p1)
    {
        p0.h = p1;
        return;
    }

    protected void initView()
    {
        retrofit2.Call v0_14 = ((com.yunke.view.TitlebarUI) this.findViewById(2131364893));
        this.a = v0_14;
        v0_14.a(this, "设置验证消息");
        this.f = ((android.widget.EditText) this.findViewById(2131363120));
        this.e = ((android.widget.TextView) this.findViewById(2131364822));
        this.d = ((android.widget.TextView) this.findViewById(2131364828));
        this.c = ((android.widget.TextView) this.findViewById(2131364835));
        this.b = ((android.widget.TextView) this.findViewById(2131364839));
        this.g = ((android.widget.TextView) this.findViewById(2131365816));
        this.e.setOnClickListener(this);
        this.d.setOnClickListener(this);
        this.c.setOnClickListener(this);
        this.b.setOnClickListener(this);
        this.g.setOnClickListener(this);
        com.yunke.common.net.d.with().T0(new com.yunke.common.net.request.GetFriendSetBody().setSelected("")).enqueue(new com.yunke.helper.ui.RestoreSettingSendMessageActivity$2(this));
        return;
    }

    public void onClick(android.view.View p3)
    {
        switch (p3.getId()) {
            case 2131364822:
            case 2131364828:
            case 2131364835:
            case 2131364839:
                this.f.setText(((android.widget.TextView) p3).getText().toString());
                return;
            case 2131365816:
                retrofit2.Call v3_4 = new java.util.ArrayList();
                if (!android.text.TextUtils.isEmpty(this.f.getText().toString().trim())) {
                    com.yunke.helper.ui.RestoreSettingSendMessageActivity$1 v0_4 = new com.yunke.common.net.request.AddFriendSetBody();
                    String v1_0 = this.h;
                    if (v1_0 != null) {
                        v0_4.setId(v1_0);
                    }
                    v0_4.setType("3");
                    v0_4.setContent(this.f.getText().toString());
                    v3_4.add(v0_4);
                }
                com.yunke.common.net.d.with().A(v3_4).enqueue(new com.yunke.helper.ui.RestoreSettingSendMessageActivity$1(this));
                this.finish();
                return;
            default:
                return;
        }
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        return 2131558651;
    }
}

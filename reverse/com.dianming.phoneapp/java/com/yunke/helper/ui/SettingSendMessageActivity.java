package com.yunke.helper.ui;
public class SettingSendMessageActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    private android.widget.RadioGroup a;
    private android.widget.RadioButton b;
    private android.widget.RadioButton c;
    private android.widget.RadioButton d;
    private com.yunke.view.TitlebarUI e;
    private android.widget.TextView f;
    private android.widget.TextView g;
    private android.widget.TextView h;
    private android.widget.TextView i;
    private android.widget.TextView j;
    private android.widget.EditText k;
    private int l;
    private String m;
    private final java.util.List n;
    private String o;

    public SettingSendMessageActivity()
    {
        this.l = 0;
        this.m = "不限性别";
        this.n = new java.util.ArrayList();
        return;
    }

    static bridge synthetic android.widget.EditText J(com.yunke.helper.ui.SettingSendMessageActivity p0)
    {
        return p0.k;
    }

    static bridge synthetic java.util.List K(com.yunke.helper.ui.SettingSendMessageActivity p0)
    {
        return p0.n;
    }

    static bridge synthetic String L(com.yunke.helper.ui.SettingSendMessageActivity p0)
    {
        return p0.m;
    }

    static bridge synthetic int M(com.yunke.helper.ui.SettingSendMessageActivity p0)
    {
        return p0.l;
    }

    static bridge synthetic void N(com.yunke.helper.ui.SettingSendMessageActivity p0, String p1)
    {
        p0.m = p1;
        return;
    }

    static bridge synthetic void O(com.yunke.helper.ui.SettingSendMessageActivity p0, int p1)
    {
        p0.l = p1;
        return;
    }

    static bridge synthetic void P(com.yunke.helper.ui.SettingSendMessageActivity p0, String p1)
    {
        p0.o = p1;
        return;
    }

    protected void initView()
    {
        android.widget.RadioGroup v0_14 = ((com.yunke.view.TitlebarUI) this.findViewById(2131364893));
        this.e = v0_14;
        v0_14.a(this, "设置验证消息");
        this.f = ((android.widget.TextView) this.findViewById(2131365816));
        this.a = ((android.widget.RadioGroup) this.findViewById(2131364296));
        this.b = ((android.widget.RadioButton) this.findViewById(2131364292));
        this.c = ((android.widget.RadioButton) this.findViewById(2131364293));
        this.d = ((android.widget.RadioButton) this.findViewById(2131364294));
        this.g = ((android.widget.TextView) this.findViewById(2131364823));
        this.h = ((android.widget.TextView) this.findViewById(2131364828));
        this.i = ((android.widget.TextView) this.findViewById(2131364835));
        this.j = ((android.widget.TextView) this.findViewById(2131364839));
        this.k = ((android.widget.EditText) this.findViewById(2131363120));
        this.f.setOnClickListener(this);
        this.b.setOnClickListener(this);
        this.c.setOnClickListener(this);
        this.d.setOnClickListener(this);
        this.g.setOnClickListener(this);
        this.h.setOnClickListener(this);
        this.i.setOnClickListener(this);
        this.j.setOnClickListener(this);
        this.b.setChecked(1);
        com.yunke.common.net.d.with().T0(new com.yunke.common.net.request.GetFriendSetBody().setSelected("")).enqueue(new com.yunke.helper.ui.SettingSendMessageActivity$2(this));
        this.a.setOnCheckedChangeListener(new com.yunke.helper.ui.SettingSendMessageActivity$3(this));
        return;
    }

    public void onClick(android.view.View p4)
    {
        switch (p4.getId()) {
            case 2131364823:
            case 2131364828:
            case 2131364835:
            case 2131364839:
                this.k.setText(((android.widget.TextView) p4).getText().toString());
                return;
            case 2131365816:
                retrofit2.Call v4_2 = new java.util.ArrayList();
                if (!android.text.TextUtils.isEmpty(this.k.getText().toString().trim())) {
                    com.yunke.helper.ui.SettingSendMessageActivity$1 v0_4 = new com.yunke.common.net.request.AddFriendSetBody();
                    String v1_0 = this.o;
                    if (v1_0 != null) {
                        v0_4.setId(v1_0);
                    }
                    v0_4.setType("1");
                    v0_4.setContent(this.k.getText().toString());
                    v4_2.add(v0_4);
                }
                if (!android.text.TextUtils.isEmpty(this.m)) {
                    com.yunke.helper.ui.SettingSendMessageActivity$1 v0_8 = new com.yunke.common.net.request.AddFriendSetBody();
                    v0_8.setContent(this.m);
                    v0_8.setType("2");
                    v0_8.setId(((String) this.n.get(this.l)));
                    v4_2.add(v0_8);
                }
                com.yunke.common.net.d.with().A(v4_2).enqueue(new com.yunke.helper.ui.SettingSendMessageActivity$1(this));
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
        return 2131558662;
    }
}

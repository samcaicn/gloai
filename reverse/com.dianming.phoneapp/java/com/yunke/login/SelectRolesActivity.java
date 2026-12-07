package com.yunke.login;
public class SelectRolesActivity extends com.yunke.view.YunkeBaseActivity {
    android.widget.TextView a;
    android.widget.Button b;
    android.widget.Button c;
    android.widget.CheckBox d;
    android.widget.LinearLayout e;
    android.widget.RelativeLayout f;

    public SelectRolesActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.login.SelectRolesActivity p0, android.view.View p1)
    {
        p0.S();
        return;
    }

    public static synthetic void K(com.yunke.login.SelectRolesActivity p0, android.view.View p1)
    {
        p0.Q();
        return;
    }

    public static synthetic void L(com.yunke.login.SelectRolesActivity p0, android.view.View p1)
    {
        p0.R();
        return;
    }

    public static synthetic void M(com.yunke.login.SelectRolesActivity p0, android.view.View p1)
    {
        p0.P();
        return;
    }

    public static synthetic void N(com.yunke.login.SelectRolesActivity p0, android.view.View p1)
    {
        p0.T();
        return;
    }

    public static android.content.Intent O(android.content.Context p2, String p3)
    {
        android.content.Intent v0_1 = new android.content.Intent(p2, com.yunke.login.SelectRolesActivity);
        String v2_2 = new StringBuilder();
        v2_2.append(p3);
        v2_2.append("");
        v0_1.putExtra("yzmCode", v2_2.toString());
        return v0_1;
    }

    private void U()
    {
        int v0_7 = ((androidx.appcompat.widget.Toolbar) this.findViewById(com.yunke.login.R$id.toolbar));
        v0_7.findViewById(com.yunke.login.R$id.class_member).setVisibility(4);
        this.a.setText("");
        this.setSupportActionBar(v0_7);
        this.getSupportActionBar().setDisplayShowTitleEnabled(0);
        this.getSupportActionBar().setHomeAsUpIndicator(com.yunke.login.R$mipmap.icon_back);
        this.getSupportActionBar().setDisplayHomeAsUpEnabled(1);
        com.yunke.login.m1.f(this, this.getResources().getColor(com.yunke.login.R$color.bottom_menu), 1);
        return;
    }

    void P()
    {
        this.f.setVisibility(8);
        this.d.setChecked((this.d.isChecked() ^ 1));
        return;
    }

    void Q()
    {
        com.yunke.common.module.web.WebActivity.N(this, com.yunke.login.l0.B().providePrivacy());
        return;
    }

    void R()
    {
        com.yunke.common.module.web.WebActivity.N(this, com.yunke.login.l0.B().provideUserAgreement());
        return;
    }

    void S()
    {
        if (this.d.isChecked()) {
            com.yunke.common.utils.b0.v("1");
            this.b.setCompoundDrawablesWithIntrinsicBounds(this.getResources().getDrawable(com.yunke.login.R$mipmap.w7), 0, this.getResources().getDrawable(com.yunke.login.R$mipmap.d2), 0);
            this.c.setCompoundDrawablesWithIntrinsicBounds(this.getResources().getDrawable(com.yunke.login.R$mipmap.w6), 0, 0, 0);
            this.startActivity(com.yunke.login.EnterpriseRegisterActivity.V(this, this.getIntent().getStringExtra("yzmCode")));
            return;
        } else {
            this.f.setVisibility(0);
            return;
        }
    }

    void T()
    {
        if (this.d.isChecked()) {
            com.yunke.common.utils.b0.v("2");
            this.c.setCompoundDrawablesWithIntrinsicBounds(this.getResources().getDrawable(com.yunke.login.R$mipmap.w6), 0, this.getResources().getDrawable(com.yunke.login.R$mipmap.d2), 0);
            this.b.setCompoundDrawablesWithIntrinsicBounds(this.getResources().getDrawable(com.yunke.login.R$mipmap.w7), 0, 0, 0);
            this.startActivity(com.yunke.login.SaleRegisterActivity.X(this, this.getIntent().getStringExtra("yzmCode")));
            return;
        } else {
            this.f.setVisibility(0);
            return;
        }
    }

    protected void initView()
    {
        android.widget.LinearLayout v0_12 = com.yunke.login.l0.B().provideLoginLogo();
        if (v0_12 != null) {
            ((android.widget.ImageView) this.findViewById(com.yunke.login.R$id.iv_login_logo)).setImageDrawable(v0_12);
        }
        this.a = ((android.widget.TextView) this.findViewById(com.yunke.login.R$id.toolbar_title));
        android.widget.LinearLayout v0_11 = com.yunke.login.R$id.registered_enterprise;
        this.b = ((android.widget.Button) this.findViewById(v0_11));
        com.yunke.login.l1 v1_10 = com.yunke.login.R$id.registered_sale;
        this.c = ((android.widget.Button) this.findViewById(v1_10));
        this.e = ((android.widget.LinearLayout) this.findViewById(com.yunke.login.R$id.ll_box));
        android.widget.Button v2_10 = ((android.widget.CheckBox) this.findViewById(com.yunke.login.R$id.checkbox));
        this.d = v2_10;
        v2_10.setChecked(1);
        android.widget.Button v2_13 = ((android.widget.RelativeLayout) this.findViewById(com.yunke.login.R$id.rl_remind));
        this.f = v2_13;
        v2_13.setVisibility(8);
        this.U();
        if (com.yunke.common.utils.b0.g() != null) {
            if (!com.yunke.common.utils.b0.g().equals("1")) {
                if (com.yunke.common.utils.b0.g().equals("2")) {
                    this.b.setCompoundDrawablesWithIntrinsicBounds(this.getResources().getDrawable(com.yunke.login.R$mipmap.w7), 0, 0, 0);
                    this.c.setCompoundDrawablesWithIntrinsicBounds(this.getResources().getDrawable(com.yunke.login.R$mipmap.w6), 0, this.getResources().getDrawable(com.yunke.login.R$mipmap.d2), 0);
                }
            } else {
                this.b.setCompoundDrawablesWithIntrinsicBounds(this.getResources().getDrawable(com.yunke.login.R$mipmap.w7), 0, this.getResources().getDrawable(com.yunke.login.R$mipmap.d2), 0);
                this.c.setCompoundDrawablesWithIntrinsicBounds(this.getResources().getDrawable(com.yunke.login.R$mipmap.w6), 0, 0, 0);
            }
        } else {
            this.b.setCompoundDrawablesWithIntrinsicBounds(this.getResources().getDrawable(com.yunke.login.R$mipmap.w7), 0, 0, 0);
            this.c.setCompoundDrawablesWithIntrinsicBounds(this.getResources().getDrawable(com.yunke.login.R$mipmap.w6), 0, 0, 0);
        }
        this.findViewById(v0_11).setOnClickListener(new com.yunke.login.h1(this));
        this.findViewById(v1_10).setOnClickListener(new com.yunke.login.i1(this));
        this.findViewById(com.yunke.login.R$id.xieyi).setOnClickListener(new com.yunke.login.j1(this));
        this.findViewById(com.yunke.login.R$id.tv_privacy).setOnClickListener(new com.yunke.login.k1(this));
        this.e.setOnClickListener(new com.yunke.login.l1(this));
        return;
    }

    public boolean onKeyDown(int p2, android.view.KeyEvent p3)
    {
        if ((p2 != 4) || (p3.getAction() != 0)) {
            return super.onKeyDown(p2, p3);
        } else {
            com.yunke.common.utils.b0.v(0);
            this.finish();
            return 1;
        }
    }

    public boolean onOptionsItemSelected(android.view.MenuItem p3)
    {
        if (p3.getItemId() != 16908332) {
            return super.onOptionsItemSelected(p3);
        } else {
            this.finish();
            com.yunke.common.utils.b0.v(0);
            return 1;
        }
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        return com.yunke.login.R$layout.activity_select_roles;
    }
}

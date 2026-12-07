package com.yunke.login;
public class EnterpriseRegisterActivity extends com.yunke.view.YunkeBaseActivity {
    android.widget.TextView a;
    android.widget.LinearLayout b;
    android.widget.LinearLayout c;
    com.yunke.login.ClearableEditText d;
    com.yunke.login.ClearableEditText e;
    android.widget.TextView f;
    android.widget.TextView g;
    android.widget.TextView h;
    android.widget.TextView i;
    android.widget.EditText j;
    android.widget.CheckBox k;
    android.widget.ImageView l;
    android.widget.TextView m;
    android.widget.TextView n;
    android.widget.EditText o;
    android.widget.CheckBox p;
    android.widget.ImageView q;
    android.widget.Button r;
    android.widget.Button s;
    android.widget.CheckBox t;
    android.widget.LinearLayout u;
    android.widget.RelativeLayout v;
    private CharSequence w;
    private CharSequence x;

    public EnterpriseRegisterActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.login.EnterpriseRegisterActivity p0, android.view.View p1)
    {
        p0.j0();
        return;
    }

    public static synthetic void K(com.yunke.login.EnterpriseRegisterActivity p0, android.view.View p1)
    {
        p0.k0();
        return;
    }

    public static synthetic void L(com.yunke.login.EnterpriseRegisterActivity p0, android.view.View p1)
    {
        p0.i0();
        return;
    }

    public static synthetic void M(com.yunke.login.EnterpriseRegisterActivity p0, android.view.View p1)
    {
        p0.f0();
        return;
    }

    public static synthetic void N(com.yunke.login.EnterpriseRegisterActivity p0, android.view.View p1)
    {
        p0.d0();
        return;
    }

    public static synthetic void O(com.yunke.login.EnterpriseRegisterActivity p0, android.view.View p1)
    {
        p0.Z();
        return;
    }

    public static synthetic void P(com.yunke.login.EnterpriseRegisterActivity p0, android.view.View p1)
    {
        p0.g0();
        return;
    }

    public static synthetic void Q(com.yunke.login.EnterpriseRegisterActivity p0, android.view.View p1)
    {
        p0.e0();
        return;
    }

    public static synthetic void R(com.yunke.login.EnterpriseRegisterActivity p0, android.view.View p1)
    {
        p0.h0();
        return;
    }

    static bridge synthetic void S(com.yunke.login.EnterpriseRegisterActivity p0, CharSequence p1)
    {
        p0.w = p1;
        return;
    }

    static bridge synthetic void T(com.yunke.login.EnterpriseRegisterActivity p0, CharSequence p1)
    {
        p0.x = p1;
        return;
    }

    public static android.content.Intent V(android.content.Context p2, String p3)
    {
        android.content.Intent v0_1 = new android.content.Intent(p2, com.yunke.login.EnterpriseRegisterActivity);
        String v2_2 = new StringBuilder();
        v2_2.append(p3);
        v2_2.append("");
        v0_1.putExtra("enyzmCode", v2_2.toString());
        return v0_1;
    }

    private void a0(String p9, String p10, String p11, String p12, String p13)
    {
        try {
            retrofit2.Call v9_1 = com.yunke.login.q.d(p9);
        } catch (Exception) {
            v9_1 = 0;
        }
        com.yunke.common.net.d.C().j(com.yunke.login.l0.B().provideLoginType(), new com.yunke.common.net.request.AppRegRequest(v9_1, com.yunke.common.utils.b0.j(), "leader", p11, p12, 0, p13)).enqueue(new com.yunke.login.EnterpriseRegisterActivity$a(this));
        return;
    }

    private void l0()
    {
        int v0_7 = ((androidx.appcompat.widget.Toolbar) this.findViewById(com.yunke.login.R$id.toolbar));
        v0_7.findViewById(com.yunke.login.R$id.class_member).setVisibility(4);
        this.a.setText("企业注册");
        this.setSupportActionBar(v0_7);
        this.getSupportActionBar().setDisplayShowTitleEnabled(0);
        this.getSupportActionBar().setHomeAsUpIndicator(com.yunke.login.R$mipmap.icon_back);
        this.getSupportActionBar().setDisplayHomeAsUpEnabled(1);
        com.yunke.login.m1.f(this, this.getResources().getColor(com.yunke.login.R$color.bottom_menu), 1);
        return;
    }

    void U()
    {
        this.e.addTextChangedListener(new com.yunke.login.EnterpriseRegisterActivity$b(this));
        this.d.addTextChangedListener(new com.yunke.login.EnterpriseRegisterActivity$c(this));
        this.o.addTextChangedListener(new com.yunke.login.EnterpriseRegisterActivity$d(this));
        this.j.addTextChangedListener(new com.yunke.login.EnterpriseRegisterActivity$e(this));
        return;
    }

    public void W()
    {
        com.yunke.login.CodeLoginActivity.U(this);
        return;
    }

    public void X()
    {
        this.m.setVisibility(0);
        this.n.setVisibility(0);
        this.l.setVisibility(8);
        this.q.setVisibility(8);
        int v1_1 = com.yunke.login.R$drawable.et_underline_error;
        this.o.setBackgroundResource(v1_1);
        this.j.setBackgroundResource(v1_1);
        com.yunke.common.utils.t.e("密码输入不一致，请重新输入");
        return;
    }

    public void Y(com.yunke.common.net.entity.APPUser p2)
    {
        android.widget.Toast.makeText(this, "注册成功", 0).show();
        com.yunke.login.l0.B().loginOk(this);
        return;
    }

    void Z()
    {
        this.v.setVisibility(8);
        this.t.setChecked((this.t.isChecked() ^ 1));
        return;
    }

    public void b0(boolean p2)
    {
        android.widget.ImageView v2_8;
        this.k.setChecked(p2);
        int v0_2 = this.j;
        if (p2 == null) {
            v2_8 = android.text.method.PasswordTransformationMethod.getInstance();
        } else {
            v2_8 = android.text.method.HideReturnsTransformationMethod.getInstance();
        }
        v0_2.setTransformationMethod(v2_8);
        if ((!this.j.getText().toString().equals("")) && (this.j.getText().toString() != null)) {
            return;
        } else {
            this.l.setVisibility(8);
            return;
        }
    }

    public void c0(boolean p2)
    {
        android.widget.ImageView v2_8;
        this.p.setChecked(p2);
        int v0_2 = this.o;
        if (p2 == null) {
            v2_8 = android.text.method.PasswordTransformationMethod.getInstance();
        } else {
            v2_8 = android.text.method.HideReturnsTransformationMethod.getInstance();
        }
        v0_2.setTransformationMethod(v2_8);
        if ((!this.o.getText().toString().equals("")) && (this.o.getText().toString() != null)) {
            return;
        } else {
            this.q.setVisibility(8);
            return;
        }
    }

    void d0()
    {
        com.yunke.common.module.web.WebActivity.N(this, com.yunke.login.l0.B().providePrivacy());
        return;
    }

    void e0()
    {
        com.yunke.common.module.web.WebActivity.N(this, com.yunke.login.l0.B().provideUserAgreement());
        return;
    }

    void f0()
    {
        this.j.setText("");
        this.l.setVisibility(8);
        return;
    }

    void g0()
    {
        this.o.setText("");
        this.q.setVisibility(8);
        return;
    }

    void h0()
    {
        if (!this.k.isChecked()) {
            this.b0(0);
            return;
        } else {
            this.b0(1);
            return;
        }
    }

    void i0()
    {
        if (!this.p.isChecked()) {
            this.c0(0);
            return;
        } else {
            this.c0(1);
            return;
        }
    }

    protected void initView()
    {
        this.a = ((android.widget.TextView) this.findViewById(com.yunke.login.R$id.toolbar_title));
        this.b = ((android.widget.LinearLayout) this.findViewById(com.yunke.login.R$id.enterprise_one));
        this.c = ((android.widget.LinearLayout) this.findViewById(com.yunke.login.R$id.enterprise_two));
        this.d = ((com.yunke.login.ClearableEditText) this.findViewById(com.yunke.login.R$id.enterprise_edit_company));
        this.e = ((com.yunke.login.ClearableEditText) this.findViewById(com.yunke.login.R$id.enterprise_edit_name));
        this.f = ((android.widget.TextView) this.findViewById(com.yunke.login.R$id.enterprise_error_cpm));
        this.g = ((android.widget.TextView) this.findViewById(com.yunke.login.R$id.enterprise_error_name));
        this.h = ((android.widget.TextView) this.findViewById(com.yunke.login.R$id.enterprise_title));
        this.i = ((android.widget.TextView) this.findViewById(com.yunke.login.R$id.enterprise_title_but));
        this.j = ((android.widget.EditText) this.findViewById(com.yunke.login.R$id.enterprise_edit_pass));
        android.widget.LinearLayout v0_36 = com.yunke.login.R$id.enterprise_isshow;
        this.k = ((android.widget.CheckBox) this.findViewById(v0_36));
        com.yunke.login.a0 v1_16 = com.yunke.login.R$id.enterprise_error_pass_image;
        this.l = ((android.widget.ImageView) this.findViewById(v1_16));
        this.m = ((android.widget.TextView) this.findViewById(com.yunke.login.R$id.enterprise_error));
        this.n = ((android.widget.TextView) this.findViewById(com.yunke.login.R$id.enterprise_error_again));
        this.o = ((android.widget.EditText) this.findViewById(com.yunke.login.R$id.enterprise_edit_pass_again));
        int v2_11 = com.yunke.login.R$id.enterprise_isshow_again;
        this.p = ((android.widget.CheckBox) this.findViewById(v2_11));
        com.yunke.login.u v3_4 = com.yunke.login.R$id.enterprise_error_pass_image_again;
        this.q = ((android.widget.ImageView) this.findViewById(v3_4));
        int v4_2 = com.yunke.login.R$id.enterprise_login;
        this.r = ((android.widget.Button) this.findViewById(v4_2));
        com.yunke.login.t v5_5 = com.yunke.login.R$id.enterprise_next_login;
        this.s = ((android.widget.Button) this.findViewById(v5_5));
        this.u = ((android.widget.LinearLayout) this.findViewById(com.yunke.login.R$id.ll_box));
        this.t = ((android.widget.CheckBox) this.findViewById(com.yunke.login.R$id.checkbox));
        this.v = ((android.widget.RelativeLayout) this.findViewById(com.yunke.login.R$id.rl_remind));
        this.t.setChecked(1);
        this.v.setVisibility(8);
        this.l0();
        this.U();
        this.findViewById(v5_5).setOnClickListener(new com.yunke.login.s(this));
        this.findViewById(v1_16).setOnClickListener(new com.yunke.login.t(this));
        this.findViewById(v3_4).setOnClickListener(new com.yunke.login.u(this));
        this.findViewById(v0_36).setOnClickListener(new com.yunke.login.v(this));
        this.findViewById(v2_11).setOnClickListener(new com.yunke.login.w(this));
        this.findViewById(v4_2).setOnClickListener(new com.yunke.login.x(this));
        this.findViewById(com.yunke.login.R$id.xieyi).setOnClickListener(new com.yunke.login.y(this));
        this.findViewById(com.yunke.login.R$id.tv_privacy).setOnClickListener(new com.yunke.login.z(this));
        this.u.setOnClickListener(new com.yunke.login.a0(this));
        return;
    }

    void j0()
    {
        if (this.t.isChecked()) {
            if (!this.j.getText().toString().equals(this.o.getText().toString())) {
                this.X();
                return;
            } else {
                if (com.yunke.common.utils.g.k(this.j.getText().toString())) {
                    if (com.yunke.common.utils.g.k(this.o.getText().toString())) {
                        void v1_1 = com.yunke.login.R$drawable.et_underline_selector;
                        this.j.setBackgroundResource(v1_1);
                        this.o.setBackgroundResource(v1_1);
                        this.a0(this.j.getText().toString(), this.o.getText().toString(), this.d.getText().toString(), this.e.getText().toString(), this.getIntent().getStringExtra("enyzmCode"));
                        return;
                    } else {
                        this.n.setText("密码格式错误！");
                        this.n.setVisibility(0);
                        com.yunke.common.utils.t.e("至少8位并包含大小写字母、数字和特殊字符");
                        return;
                    }
                } else {
                    this.m.setText("密码格式错误！");
                    this.m.setVisibility(0);
                    com.yunke.common.utils.t.e("至少8位并包含大小写字母、数字和特殊字符");
                    return;
                }
            }
        } else {
            this.v.setVisibility(0);
            return;
        }
    }

    void k0()
    {
        if (this.t.isChecked()) {
            if (!android.text.TextUtils.isEmpty(this.d.getText().toString().trim())) {
                this.b.setVisibility(8);
                this.c.setVisibility(0);
                this.f.setVisibility(8);
                this.h.setText("设置登录密码");
                this.i.setText("企业注册2/2");
                return;
            } else {
                this.f.setVisibility(0);
                this.f.setText("填写公司名称");
                return;
            }
        } else {
            this.v.setVisibility(0);
            return;
        }
    }

    public boolean onOptionsItemSelected(android.view.MenuItem p3)
    {
        if (p3.getItemId() != 16908332) {
            return super.onOptionsItemSelected(p3);
        } else {
            this.finish();
            return 1;
        }
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        return com.yunke.login.R$layout.activity_enterprise_register;
    }
}

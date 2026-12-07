package com.yunke.login;
public class SaleRegisterActivity extends com.yunke.view.YunkeBaseActivity {
    android.widget.TextView a;
    android.widget.LinearLayout b;
    com.yunke.login.ClearableEditText c;
    com.yunke.login.ClearableEditText d;
    android.widget.TextView e;
    android.widget.TextView f;
    android.widget.TextView g;
    android.widget.EditText h;
    android.widget.CheckBox i;
    android.widget.ImageView j;
    android.widget.TextView k;
    android.widget.TextView l;
    android.widget.EditText m;
    android.widget.CheckBox n;
    android.widget.ImageView o;
    android.widget.Button p;
    android.widget.CheckBox q;
    android.widget.LinearLayout r;
    android.widget.RelativeLayout s;
    private CharSequence t;
    private CharSequence u;

    public SaleRegisterActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.login.SaleRegisterActivity p0, android.view.View p1)
    {
        p0.j0();
        return;
    }

    public static synthetic void K(com.yunke.login.SaleRegisterActivity p0, android.view.View p1)
    {
        p0.g0();
        return;
    }

    public static synthetic void L(com.yunke.login.SaleRegisterActivity p0, android.view.View p1)
    {
        p0.i0();
        return;
    }

    public static synthetic void M(com.yunke.login.SaleRegisterActivity p0, android.view.View p1)
    {
        p0.a0();
        return;
    }

    public static synthetic void N(com.yunke.login.SaleRegisterActivity p0, android.view.View p1)
    {
        p0.k0();
        return;
    }

    public static synthetic void O(com.yunke.login.SaleRegisterActivity p0, android.view.View p1)
    {
        p0.f0();
        return;
    }

    public static synthetic void P(com.yunke.login.SaleRegisterActivity p0, android.view.View p1)
    {
        p0.h0();
        return;
    }

    public static synthetic void Q(com.yunke.login.SaleRegisterActivity p0, android.view.View p1)
    {
        p0.l0();
        return;
    }

    static bridge synthetic CharSequence R(com.yunke.login.SaleRegisterActivity p0)
    {
        return p0.t;
    }

    static bridge synthetic CharSequence S(com.yunke.login.SaleRegisterActivity p0)
    {
        return p0.u;
    }

    static bridge synthetic void T(com.yunke.login.SaleRegisterActivity p0, CharSequence p1)
    {
        p0.t = p1;
        return;
    }

    static bridge synthetic void U(com.yunke.login.SaleRegisterActivity p0, CharSequence p1)
    {
        p0.u = p1;
        return;
    }

    static bridge synthetic void V(com.yunke.login.SaleRegisterActivity p0)
    {
        p0.c0();
        return;
    }

    public static android.content.Intent X(android.content.Context p2, String p3)
    {
        android.content.Intent v0_1 = new android.content.Intent(p2, com.yunke.login.SaleRegisterActivity);
        String v2_2 = new StringBuilder();
        v2_2.append(p3);
        v2_2.append("");
        v0_1.putExtra("sayzmCode", v2_2.toString());
        return v0_1;
    }

    private void b0(String p9, String p10, String p11, String p12, String p13)
    {
        try {
            retrofit2.Call v9_1 = com.yunke.login.q.d(p9);
        } catch (Exception) {
            v9_1 = 0;
        }
        com.yunke.common.net.d.C().j(com.yunke.login.l0.B().provideLoginType(), new com.yunke.common.net.request.AppRegRequest(v9_1, com.yunke.common.utils.b0.j(), "sales", 0, p11, p12, p13)).enqueue(new com.yunke.login.SaleRegisterActivity$a(this));
        return;
    }

    private void c0()
    {
        if ((android.text.TextUtils.isEmpty(this.d.getText())) || ((android.text.TextUtils.isEmpty(this.m.getText())) || (android.text.TextUtils.isEmpty(this.h.getText())))) {
            int v1_5 = 0;
        } else {
            v1_5 = 1;
        }
        this.p.setEnabled(v1_5);
        return;
    }

    private void m0()
    {
        int v0_7 = ((androidx.appcompat.widget.Toolbar) this.findViewById(com.yunke.login.R$id.toolbar));
        v0_7.findViewById(com.yunke.login.R$id.class_member).setVisibility(4);
        this.a.setText("个人注册");
        this.setSupportActionBar(v0_7);
        this.getSupportActionBar().setDisplayShowTitleEnabled(0);
        this.getSupportActionBar().setHomeAsUpIndicator(com.yunke.login.R$mipmap.icon_back);
        this.getSupportActionBar().setDisplayHomeAsUpEnabled(1);
        com.yunke.login.m1.f(this, this.getResources().getColor(com.yunke.login.R$color.bottom_menu), 1);
        return;
    }

    void W()
    {
        this.c.addTextChangedListener(new com.yunke.login.SaleRegisterActivity$b(this));
        this.d.addTextChangedListener(new com.yunke.login.SaleRegisterActivity$c(this));
        this.m.addTextChangedListener(new com.yunke.login.SaleRegisterActivity$d(this));
        this.h.addTextChangedListener(new com.yunke.login.SaleRegisterActivity$e(this));
        return;
    }

    public void Y(int p3)
    {
        if (p3 != 1) {
            this.e.setVisibility(0);
            this.e.setText("企业串码输入有误!");
            com.yunke.common.utils.t.e("企业串码输入有误，请重新输入");
            return;
        } else {
            this.k.setVisibility(0);
            this.l.setVisibility(0);
            this.j.setVisibility(8);
            this.o.setVisibility(8);
            String v0_2 = com.yunke.login.R$drawable.et_underline_error;
            this.m.setBackgroundResource(v0_2);
            this.h.setBackgroundResource(v0_2);
            com.yunke.common.utils.t.e("密码输入不一致，请重新输入");
            return;
        }
    }

    public void Z(com.yunke.common.net.entity.APPUser p1)
    {
        com.yunke.common.utils.t.e("注册成功");
        com.yunke.login.l0.B().loginOk(this);
        return;
    }

    void a0()
    {
        this.s.setVisibility(8);
        this.q.setChecked((this.q.isChecked() ^ 1));
        return;
    }

    public void d0(boolean p2)
    {
        android.widget.ImageView v2_8;
        this.i.setChecked(p2);
        int v0_2 = this.h;
        if (p2 == null) {
            v2_8 = android.text.method.PasswordTransformationMethod.getInstance();
        } else {
            v2_8 = android.text.method.HideReturnsTransformationMethod.getInstance();
        }
        v0_2.setTransformationMethod(v2_8);
        if ((!this.h.getText().toString().equals("")) && (this.h.getText().toString() != null)) {
            return;
        } else {
            this.j.setVisibility(8);
            return;
        }
    }

    public void e0(boolean p2)
    {
        android.widget.ImageView v2_8;
        this.n.setChecked(p2);
        int v0_2 = this.m;
        if (p2 == null) {
            v2_8 = android.text.method.PasswordTransformationMethod.getInstance();
        } else {
            v2_8 = android.text.method.HideReturnsTransformationMethod.getInstance();
        }
        v0_2.setTransformationMethod(v2_8);
        if ((!this.m.getText().toString().equals("")) && (this.m.getText().toString() != null)) {
            return;
        } else {
            this.o.setVisibility(8);
            return;
        }
    }

    void f0()
    {
        com.yunke.common.module.web.WebActivity.N(this, com.yunke.login.l0.B().providePrivacy());
        return;
    }

    void g0()
    {
        com.yunke.common.module.web.WebActivity.N(this, com.yunke.login.l0.B().provideUserAgreement());
        return;
    }

    void h0()
    {
        this.h.setText("");
        this.j.setVisibility(8);
        return;
    }

    void i0()
    {
        this.m.setText("");
        this.o.setVisibility(8);
        return;
    }

    protected void initView()
    {
        this.a = ((android.widget.TextView) this.findViewById(com.yunke.login.R$id.toolbar_title));
        this.b = ((android.widget.LinearLayout) this.findViewById(com.yunke.login.R$id.sale_two));
        this.c = ((com.yunke.login.ClearableEditText) this.findViewById(com.yunke.login.R$id.sale_edit_company));
        this.d = ((com.yunke.login.ClearableEditText) this.findViewById(com.yunke.login.R$id.sale_edit_name));
        this.e = ((android.widget.TextView) this.findViewById(com.yunke.login.R$id.sale_error_cpm));
        this.f = ((android.widget.TextView) this.findViewById(com.yunke.login.R$id.sale_error_name));
        this.g = ((android.widget.TextView) this.findViewById(com.yunke.login.R$id.sale_title));
        this.h = ((android.widget.EditText) this.findViewById(com.yunke.login.R$id.sale_edit_pass));
        android.widget.LinearLayout v0_25 = com.yunke.login.R$id.sale_isshow;
        this.i = ((android.widget.CheckBox) this.findViewById(v0_25));
        com.yunke.login.g1 v1_16 = com.yunke.login.R$id.sale_error_pass_image;
        this.j = ((android.widget.ImageView) this.findViewById(v1_16));
        this.k = ((android.widget.TextView) this.findViewById(com.yunke.login.R$id.sale_error));
        this.l = ((android.widget.TextView) this.findViewById(com.yunke.login.R$id.sale_error_again));
        this.m = ((android.widget.EditText) this.findViewById(com.yunke.login.R$id.sale_edit_pass_again));
        int v2_11 = com.yunke.login.R$id.sale_isshow_again;
        this.n = ((android.widget.CheckBox) this.findViewById(v2_11));
        com.yunke.login.c1 v3_8 = com.yunke.login.R$id.sale_error_pass_image_again;
        this.o = ((android.widget.ImageView) this.findViewById(v3_8));
        int v4_2 = com.yunke.login.R$id.sale_login;
        this.p = ((android.widget.Button) this.findViewById(v4_2));
        this.r = ((android.widget.LinearLayout) this.findViewById(com.yunke.login.R$id.ll_box));
        com.yunke.login.z0 v5_10 = ((android.widget.CheckBox) this.findViewById(com.yunke.login.R$id.checkbox));
        this.q = v5_10;
        v5_10.setChecked(1);
        com.yunke.login.z0 v5_13 = ((android.widget.RelativeLayout) this.findViewById(com.yunke.login.R$id.rl_remind));
        this.s = v5_13;
        v5_13.setVisibility(8);
        this.m0();
        this.W();
        this.getWindow().setSoftInputMode(5);
        this.findViewById(v1_16).setOnClickListener(new com.yunke.login.z0(this));
        this.findViewById(v3_8).setOnClickListener(new com.yunke.login.a1(this));
        this.findViewById(com.yunke.login.R$id.xieyi).setOnClickListener(new com.yunke.login.b1(this));
        this.findViewById(com.yunke.login.R$id.tv_privacy).setOnClickListener(new com.yunke.login.c1(this));
        this.findViewById(v0_25).setOnClickListener(new com.yunke.login.d1(this));
        this.findViewById(v2_11).setOnClickListener(new com.yunke.login.e1(this));
        this.findViewById(v4_2).setOnClickListener(new com.yunke.login.f1(this));
        this.r.setOnClickListener(new com.yunke.login.g1(this));
        return;
    }

    void j0()
    {
        if (!this.i.isChecked()) {
            this.d0(0);
            return;
        } else {
            this.d0(1);
            return;
        }
    }

    void k0()
    {
        if (!this.n.isChecked()) {
            this.e0(0);
            return;
        } else {
            this.e0(1);
            return;
        }
    }

    void l0()
    {
        if (this.q.isChecked()) {
            if (!android.text.TextUtils.isEmpty(this.d.getText().toString().trim())) {
                if (this.h.getText().toString().equals(this.m.getText().toString())) {
                    if (com.yunke.common.utils.g.k(this.h.getText().toString())) {
                        if (com.yunke.common.utils.g.k(this.m.getText().toString())) {
                            this.b0(this.h.getText().toString(), this.m.getText().toString(), this.d.getText().toString(), this.c.getText().toString(), this.getIntent().getStringExtra("sayzmCode"));
                            return;
                        } else {
                            this.l.setText("密码格式错误！");
                            this.l.setVisibility(0);
                            com.yunke.common.utils.t.e("至少8位并包含大小写字母、数字和特殊字符");
                            return;
                        }
                    } else {
                        this.k.setText("密码格式错误！");
                        this.k.setVisibility(0);
                        com.yunke.common.utils.t.e("至少8位并包含大小写字母、数字和特殊字符");
                        return;
                    }
                } else {
                    this.Y(1);
                    return;
                }
            } else {
                this.f.setText("请输入姓名！");
                this.f.setVisibility(0);
                return;
            }
        } else {
            this.s.setVisibility(0);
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
        return com.yunke.login.R$layout.activity_sale_register;
    }
}

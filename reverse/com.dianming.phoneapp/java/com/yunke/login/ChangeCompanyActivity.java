package com.yunke.login;
public class ChangeCompanyActivity extends com.yunke.view.YunkeBaseActivity implements com.yunke.login.VerifyEditText$b, com.yunke.login.x0$a {
    com.yunke.login.x0 A;
    String B;
    android.os.CountDownTimer C;
    String D;
    private CharSequence E;
    private CharSequence F;
    android.widget.TextView a;
    android.widget.TextView b;
    android.widget.Button c;
    android.widget.TextView d;
    android.widget.TextView e;
    android.widget.Button f;
    android.widget.Button g;
    com.yunke.login.VerifyEditText h;
    android.widget.RelativeLayout i;
    android.widget.TextView j;
    android.widget.TextView k;
    android.widget.LinearLayout l;
    android.widget.LinearLayout m;
    android.widget.RelativeLayout n;
    com.google.android.material.textfield.TextInputLayout o;
    android.widget.EditText p;
    android.widget.ImageView q;
    android.widget.TextView r;
    android.widget.TextView s;
    android.widget.TextView t;
    android.widget.TextView u;
    android.widget.TextView v;
    private android.view.View w;
    private android.view.View x;
    private com.yunke.common.net.entity.ApplyBindCompanyStatusEntity$CreateCompanyBean y;
    android.content.ClipboardManager z;

    public ChangeCompanyActivity()
    {
        this.B = 0;
        return;
    }

    public static synthetic void J(com.yunke.login.ChangeCompanyActivity p0, android.view.View p1)
    {
        p0.l0();
        return;
    }

    public static synthetic void K(com.yunke.login.ChangeCompanyActivity p0, android.view.View p1)
    {
        p0.n0();
        return;
    }

    public static synthetic void L(com.yunke.login.ChangeCompanyActivity p0, android.view.View p1)
    {
        p0.i0();
        return;
    }

    public static synthetic void M(com.yunke.login.ChangeCompanyActivity p0, android.view.View p1)
    {
        p0.j0();
        return;
    }

    public static synthetic void N(com.yunke.login.ChangeCompanyActivity p3, android.view.View p4)
    {
        if (p3.y != null) {
            com.yunke.common.net.d.C().h(com.yunke.login.l0.B().provideLoginType(), new com.yunke.common.net.entity.ApplyBindCompanyEntity().applyId(p3.y.getApplyId()).userId(com.yunke.login.l0.C().userId)).enqueue(new com.yunke.login.ChangeCompanyActivity$a(p3));
        }
        return;
    }

    public static synthetic void O(com.yunke.login.ChangeCompanyActivity p0, android.view.View p1)
    {
        p0.k0();
        return;
    }

    static bridge synthetic android.view.View P(com.yunke.login.ChangeCompanyActivity p0)
    {
        return p0.x;
    }

    static bridge synthetic com.yunke.common.net.entity.ApplyBindCompanyStatusEntity$CreateCompanyBean Q(com.yunke.login.ChangeCompanyActivity p0)
    {
        return p0.y;
    }

    static bridge synthetic CharSequence R(com.yunke.login.ChangeCompanyActivity p0)
    {
        return p0.E;
    }

    static bridge synthetic android.view.View S(com.yunke.login.ChangeCompanyActivity p0)
    {
        return p0.w;
    }

    static bridge synthetic void T(com.yunke.login.ChangeCompanyActivity p0, com.yunke.common.net.entity.ApplyBindCompanyStatusEntity$CreateCompanyBean p1)
    {
        p0.y = p1;
        return;
    }

    static bridge synthetic void U(com.yunke.login.ChangeCompanyActivity p0, CharSequence p1)
    {
        p0.E = p1;
        return;
    }

    public static boolean V()
    {
        return (android.text.TextUtils.isEmpty(com.yunke.login.m1.a().companyCode) ^ 1);
    }

    private void W(String p4, String p5, String p6, String p7)
    {
        String v6_2;
        if (!p6.equals("用户未注册")) {
            if (!p6.equals("忘记密码")) {
                if (!p6.equals("绑定企业")) {
                    if (!p6.equals("取消绑定")) {
                        if (!p6.equals("重置手机号")) {
                            v6_2 = "Login";
                        } else {
                            v6_2 = "RevisePhone";
                        }
                    } else {
                        v6_2 = "CancelCompanyUser";
                    }
                } else {
                    v6_2 = "UpgradeCompanyUser";
                }
            } else {
                v6_2 = "ForgotPassword";
            }
        } else {
            v6_2 = "Register";
        }
        com.yunke.common.net.d.C().m(com.yunke.login.l0.B().provideLoginType(), new com.yunke.common.net.request.CheckCodeRequest(p4, p5, v6_2, p7)).enqueue(new com.yunke.login.ChangeCompanyActivity$e(this));
        return;
    }

    public static android.content.Intent X(android.content.Context p2, int p3)
    {
        android.content.Intent v0_1 = new android.content.Intent(p2, com.yunke.login.ChangeCompanyActivity);
        String v2_2 = new StringBuilder();
        v2_2.append(p3);
        v2_2.append("");
        v0_1.putExtra("comtype", v2_2.toString());
        return v0_1;
    }

    private void Y(String p5, String p6, String p7)
    {
        String v7_2;
        if (!p7.equals("用户未注册")) {
            if (!p7.equals("忘记密码")) {
                if (!p7.equals("绑定企业")) {
                    if (!p7.equals("取消绑定")) {
                        if (!p7.equals("重置手机号")) {
                            v7_2 = "Login";
                        } else {
                            v7_2 = "RevisePhone";
                        }
                    } else {
                        v7_2 = "CancelCompanyUser";
                    }
                } else {
                    v7_2 = "UpgradeCompanyUser";
                }
            } else {
                v7_2 = "ForgotPassword";
            }
        } else {
            v7_2 = "Register";
        }
        com.yunke.common.net.d.C().g(com.yunke.login.l0.B().provideLoginType(), com.yunke.login.l0.B().getChannelCode(), new com.yunke.common.net.request.GetYzmRequest(p5, p6, v7_2)).enqueue(new com.yunke.login.ChangeCompanyActivity$c(this));
        return;
    }

    private void Z()
    {
        this.b.setText("转为企业");
        this.d.setText("当前账号 ");
        this.e.setText(com.yunke.login.m1.a().phone);
        return;
    }

    private void a0()
    {
        this.p.addTextChangedListener(new com.yunke.login.ChangeCompanyActivity$g(this));
        return;
    }

    private void m0()
    {
        android.content.ClipboardManager v0_7 = ((androidx.appcompat.widget.Toolbar) this.findViewById(com.yunke.login.R$id.toolbar));
        v0_7.findViewById(com.yunke.login.R$id.class_member).setVisibility(4);
        this.a.setText("");
        this.setSupportActionBar(v0_7);
        this.getSupportActionBar().setDisplayShowTitleEnabled(0);
        this.getSupportActionBar().setHomeAsUpIndicator(com.yunke.login.R$mipmap.icon_back);
        this.getSupportActionBar().setDisplayHomeAsUpEnabled(1);
        com.yunke.login.m1.f(this, this.getResources().getColor(com.yunke.login.R$color.bottom_menu), 1);
        this.z = ((android.content.ClipboardManager) this.getSystemService("clipboard"));
        return;
    }

    private void n0()
    {
        if (this.k.getText().toString().equals("重新获取验证码!")) {
            android.os.CountDownTimer v0_2 = this.e.getText().toString();
            String v1_1 = new StringBuilder();
            v1_1.append(System.currentTimeMillis());
            v1_1.append("");
            this.Y(v0_2, v1_1.toString(), "绑定企业");
            this.B = 0;
            this.C.start();
        }
        return;
    }

    public void B(int p1, String p2)
    {
        if (p1 != 1) {
            this.startActivity(com.yunke.login.SelectRolesActivity.O(this, this.D));
            return;
        } else {
            this.C.start();
            this.B = 0;
            return;
        }
    }

    public void b(com.yunke.login.VerifyEditText p4, String p5)
    {
        this.D = p5;
        String v4_2 = this.e.getText().toString();
        String v0_2 = new StringBuilder();
        v0_2.append(System.currentTimeMillis());
        v0_2.append("");
        this.W(v4_2, v0_2.toString(), "绑定企业", p5);
        return;
    }

    public void b0()
    {
        com.yunke.login.x0 v0_1 = new com.yunke.login.x0(this, 2, this);
        this.A = v0_1;
        v0_1.show();
        return;
    }

    public void c0(String p4)
    {
        this.r.setVisibility(0);
        this.q.setVisibility(8);
        com.yunke.common.utils.t.e(p4);
        if ((!p4.equals("验证码已过期，请重新获取")) && (!p4.equals("请重新获取验证码"))) {
            return;
        } else {
            this.i.setVisibility(8);
            this.l.setVisibility(8);
            this.m.setVisibility(0);
            this.f.setVisibility(0);
            this.f.setClickable(1);
            return;
        }
    }

    public void d0()
    {
        this.f.setVisibility(8);
        this.i.setVisibility(0);
        this.C.start();
        this.B = 0;
        this.h.setVisibility(0);
        this.m.setVisibility(8);
        this.s.setText(com.yunke.login.m1.a().phone);
        this.u.setText("填写验证码");
        this.t.setText("验证码已通过短信发送至 ");
        return;
    }

    public void e0()
    {
        com.yunke.common.utils.t.e("验证码输入错误，请重新输入");
        return;
    }

    public void f0()
    {
        this.C.cancel();
        this.l.setVisibility(0);
        this.f.setVisibility(8);
        this.h.setVisibility(8);
        this.n.setVisibility(8);
        this.s.setVisibility(8);
        this.u.setText("升级企业配置");
        this.c.setText("升级企业2/2");
        this.t.setVisibility(8);
        if (this.p.getText().toString().length() <= 0) {
            this.g.setClickable(0);
            this.g.setBackgroundResource(com.yunke.login.R$drawable.login_button_bg_unenabled);
            return;
        } else {
            this.g.setClickable(1);
            this.g.setBackgroundResource(com.yunke.login.R$drawable.login_button_bg_selector);
            return;
        }
    }

    public void g0(String p11, String p12, String p13, String p14, String p15)
    {
        com.yunke.common.net.d.C().k(com.yunke.login.l0.B().provideLoginType(), new com.yunke.common.net.request.UpgradeCompanyUserRequest(com.yunke.login.m1.a().userId, p11, p12, p13, p14, p15, "create")).enqueue(new com.yunke.login.ChangeCompanyActivity$f(this));
        return;
    }

    void h0()
    {
        this.C = new com.yunke.login.ChangeCompanyActivity$d(this, 60000, 1000);
        return;
    }

    void i0()
    {
        String v0_2 = this.e.getText().toString();
        String v1_2 = new StringBuilder();
        v1_2.append(System.currentTimeMillis());
        v1_2.append("");
        this.Y(v0_2, v1_2.toString(), "绑定企业");
        return;
    }

    protected void initView()
    {
        this.v = ((android.widget.TextView) this.findViewById(com.yunke.login.R$id.tv_apply_hint));
        this.w = this.findViewById(com.yunke.login.R$id.rl_pending);
        this.x = this.findViewById(com.yunke.login.R$id.ll_normal);
        this.a = ((android.widget.TextView) this.findViewById(com.yunke.login.R$id.toolbar_title));
        this.b = ((android.widget.TextView) this.findViewById(com.yunke.login.R$id.company_title));
        this.c = ((android.widget.Button) this.findViewById(com.yunke.login.R$id.change_title));
        this.d = ((android.widget.TextView) this.findViewById(com.yunke.login.R$id.company_title_size));
        this.e = ((android.widget.TextView) this.findViewById(com.yunke.login.R$id.company_title_size_phone));
        android.widget.TextView v0_24 = com.yunke.login.R$id.company_code_login;
        this.f = ((android.widget.Button) this.findViewById(v0_24));
        com.yunke.login.o v1_8 = com.yunke.login.R$id.company_pass_login_again;
        this.g = ((android.widget.Button) this.findViewById(v1_8));
        this.h = ((com.yunke.login.VerifyEditText) this.findViewById(com.yunke.login.R$id.company_verify_edit_text));
        this.i = ((android.widget.RelativeLayout) this.findViewById(com.yunke.login.R$id.company_yzm_rel));
        com.yunke.login.l v2_10 = com.yunke.login.R$id.company_verify_yuying;
        this.j = ((android.widget.TextView) this.findViewById(v2_10));
        this.k = ((android.widget.TextView) this.findViewById(com.yunke.login.R$id.company_verify_time));
        this.l = ((android.widget.LinearLayout) this.findViewById(com.yunke.login.R$id.update_linear));
        this.m = ((android.widget.LinearLayout) this.findViewById(com.yunke.login.R$id.linear_one));
        this.n = ((android.widget.RelativeLayout) this.findViewById(com.yunke.login.R$id.rela_two));
        this.o = ((com.google.android.material.textfield.TextInputLayout) this.findViewById(com.yunke.login.R$id.textinputlayout));
        this.p = ((android.widget.EditText) this.findViewById(com.yunke.login.R$id.company_edit_pass_again));
        int v3_20 = com.yunke.login.R$id.company_error_pass_image_again;
        this.q = ((android.widget.ImageView) this.findViewById(v3_20));
        this.r = ((android.widget.TextView) this.findViewById(com.yunke.login.R$id.company_error_again));
        this.s = ((android.widget.TextView) this.findViewById(com.yunke.login.R$id.change_phone));
        this.t = ((android.widget.TextView) this.findViewById(com.yunke.login.R$id.yzm_title_show));
        this.u = ((android.widget.TextView) this.findViewById(com.yunke.login.R$id.yzm_title));
        this.findViewById(com.yunke.login.R$id.tv_cancel).setOnClickListener(new com.yunke.login.j(this));
        this.m0();
        this.a0();
        this.Z();
        this.h.setInputCompleteListener(this);
        this.i.setVisibility(8);
        this.h0();
        this.l.setVisibility(8);
        this.findViewById(v0_24).setOnClickListener(new com.yunke.login.k(this));
        this.findViewById(v2_10).setOnClickListener(new com.yunke.login.l(this));
        this.findViewById(v1_8).setOnClickListener(new com.yunke.login.m(this));
        this.findViewById(v3_20).setOnClickListener(new com.yunke.login.n(this));
        this.k.setOnClickListener(new com.yunke.login.o(this));
        return;
    }

    void j0()
    {
        this.p.setText("");
        this.q.setVisibility(8);
        return;
    }

    void k0()
    {
        if (com.yunke.common.utils.g.b(this.p.getText().toString())) {
            this.g0(this.e.getText().toString(), this.D, 0, this.p.getText().toString(), "50");
            return;
        } else {
            this.c0("填写公司名称！");
            return;
        }
    }

    void l0()
    {
        this.C.cancel();
        this.k.setText("");
        android.widget.Toast v0_5 = new com.yunke.login.x0(this, 1, this);
        this.A = v0_5;
        v0_5.show();
        android.widget.Toast.makeText(this, "语音验证码", 0).show();
        return;
    }

    protected void onDestroy()
    {
        super.onDestroy();
        this.C.cancel();
        return;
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

    public void q(int p2)
    {
        this.f.setVisibility(0);
        this.i.setVisibility(8);
        return;
    }

    protected void refresh()
    {
        com.yunke.common.utils.f.c(this);
        com.yunke.common.net.d.C().e(com.yunke.login.l0.B().provideLoginType(), new com.yunke.common.net.request.EmptyBody()).enqueue(new com.yunke.login.ChangeCompanyActivity$b(this));
        return;
    }

    protected int setContentId()
    {
        return com.yunke.login.R$layout.activity_change_company;
    }
}

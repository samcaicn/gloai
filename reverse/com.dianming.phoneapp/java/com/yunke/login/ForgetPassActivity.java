package com.yunke.login;
public class ForgetPassActivity extends com.yunke.view.YunkeBaseActivity implements android.text.TextWatcher, com.yunke.login.VerifyEditText$b, com.yunke.login.x0$a {
    String A;
    private CharSequence B;
    private int C;
    private int D;
    String E;
    android.widget.TextView a;
    android.widget.TextView b;
    android.widget.TextView c;
    android.widget.TextView d;
    android.widget.TextView e;
    android.widget.Button f;
    android.widget.Button g;
    com.yunke.login.ClearableEditText h;
    com.yunke.login.VerifyEditText i;
    android.widget.RelativeLayout j;
    android.widget.RelativeLayout k;
    android.widget.TextView l;
    android.widget.TextView m;
    android.widget.LinearLayout n;
    android.widget.EditText o;
    android.widget.CheckBox p;
    android.widget.ImageView q;
    android.widget.EditText r;
    android.widget.CheckBox s;
    android.widget.ImageView t;
    android.widget.TextView u;
    android.widget.TextView v;
    android.content.ClipboardManager w;
    com.yunke.login.x0 x;
    String y;
    android.os.CountDownTimer z;

    public ForgetPassActivity()
    {
        this.y = 0;
        return;
    }

    public static synthetic void J(com.yunke.login.ForgetPassActivity p0, android.view.View p1)
    {
        p0.l0();
        return;
    }

    public static synthetic void K(com.yunke.login.ForgetPassActivity p0, android.view.View p1)
    {
        p0.o0();
        return;
    }

    public static synthetic void L(com.yunke.login.ForgetPassActivity p0, android.view.View p1)
    {
        p0.r0();
        return;
    }

    public static synthetic void M(com.yunke.login.ForgetPassActivity p0, android.view.View p1)
    {
        p0.m0();
        return;
    }

    public static synthetic void N(com.yunke.login.ForgetPassActivity p0, android.view.View p1)
    {
        p0.p0();
        return;
    }

    public static synthetic void O(com.yunke.login.ForgetPassActivity p0, android.view.View p1)
    {
        p0.n0();
        return;
    }

    public static synthetic void P(com.yunke.login.ForgetPassActivity p0, android.view.View p1)
    {
        p0.j0();
        return;
    }

    public static synthetic void Q(com.yunke.login.ForgetPassActivity p0, android.view.View p1)
    {
        p0.k0();
        return;
    }

    private void R(String p4, String p5, String p6, String p7)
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
        com.yunke.common.net.d.C().m(com.yunke.login.l0.B().provideLoginType(), new com.yunke.common.net.request.CheckCodeRequest(p4, p5, v6_2, p7)).enqueue(new com.yunke.login.ForgetPassActivity$d(this));
        return;
    }

    private void S(String p4)
    {
        com.yunke.common.net.d.C().a(com.yunke.login.l0.B().provideLoginType(), new com.yunke.common.net.request.CheckPhoneBody().phone(p4)).enqueue(new com.yunke.login.ForgetPassActivity$a(this));
        return;
    }

    public static android.content.Intent T(android.content.Context p2)
    {
        return new android.content.Intent(p2, com.yunke.login.ForgetPassActivity);
    }

    private void U(String p5, String p6, String p7)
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
        com.yunke.common.net.d.C().g(com.yunke.login.l0.B().provideLoginType(), com.yunke.login.l0.B().getChannelCode(), new com.yunke.common.net.request.GetYzmRequest(p5, p6, v7_2)).enqueue(new com.yunke.login.ForgetPassActivity$c(this));
        return;
    }

    private void V()
    {
        this.r.addTextChangedListener(new com.yunke.login.ForgetPassActivity$f(this));
        this.o.addTextChangedListener(new com.yunke.login.ForgetPassActivity$g(this));
        return;
    }

    private void f0(String p4, String p5, String p6)
    {
        com.yunke.common.net.d.C().l(com.yunke.login.l0.B().provideLoginType(), new com.yunke.common.net.request.PasswordForgotRequest(p4, p5, p6)).enqueue(new com.yunke.login.ForgetPassActivity$e(this));
        return;
    }

    private void q0()
    {
        android.content.ClipboardManager v0_7 = ((androidx.appcompat.widget.Toolbar) this.findViewById(com.yunke.login.R$id.toolbar));
        v0_7.findViewById(com.yunke.login.R$id.class_member).setVisibility(4);
        this.a.setText("");
        this.setSupportActionBar(v0_7);
        this.getSupportActionBar().setDisplayShowTitleEnabled(0);
        this.getSupportActionBar().setHomeAsUpIndicator(com.yunke.login.R$mipmap.icon_back);
        this.getSupportActionBar().setDisplayHomeAsUpEnabled(1);
        com.yunke.login.m1.f(this, this.getResources().getColor(com.yunke.login.R$color.bottom_menu), 1);
        this.w = ((android.content.ClipboardManager) this.getSystemService("clipboard"));
        return;
    }

    public void B(int p3, String p4)
    {
        if (p3 != 1) {
            this.c.setText("忘记密码");
            String v3_6 = this.h.getText().toString();
            String v4_2 = new StringBuilder();
            v4_2.append(System.currentTimeMillis());
            v4_2.append("");
            this.U(v3_6, v4_2.toString(), "用户未注册");
            return;
        } else {
            this.y = 0;
            this.z.start();
            return;
        }
    }

    public void W(boolean p1)
    {
        if (p1 != null) {
            if (!com.yunke.common.utils.g.e(this.A).booleanValue()) {
                this.d0();
            } else {
                com.yunke.common.utils.b0.v(0);
                this.startActivity(com.yunke.login.SelectRolesActivity.O(this, this.E));
                this.finish();
                return;
            }
        }
        return;
    }

    public void X(String p4)
    {
        this.A = p4;
        if (!com.yunke.common.utils.g.e(p4).booleanValue()) {
            String v4_1 = this.h.getText().toString();
            String v0_1 = new StringBuilder();
            v0_1.append(System.currentTimeMillis());
            v0_1.append("");
            this.U(v4_1, v0_1.toString(), "忘记密码");
            return;
        } else {
            this.Y(this.A);
            return;
        }
    }

    public void Y(String p2)
    {
        if (com.yunke.common.utils.g.e(p2).booleanValue()) {
            com.yunke.login.x0 v2_4 = new com.yunke.login.x0(this, 2, this);
            this.x = v2_4;
            v2_4.show();
        }
        return;
    }

    public void Z()
    {
        this.u.setVisibility(0);
        this.v.setVisibility(0);
        this.q.setVisibility(8);
        this.t.setVisibility(8);
        this.u.setText("密码不一致!");
        this.v.setText("密码不一致!");
        com.yunke.common.utils.t.e("密码输入不一致，请重新输入");
        return;
    }

    public void a0()
    {
        android.widget.Toast.makeText(this, "密码已更新，请重新登录", 0).show();
        this.startActivity(com.yunke.login.LoginPassActivity.M(this));
        this.finish();
        return;
    }

    public void afterTextChanged(android.text.Editable p4)
    {
        int v0_2;
        this.C = this.h.getSelectionStart();
        this.D = this.h.getSelectionEnd();
        if (this.h.getText().length() != 11) {
            v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        this.f.setEnabled(v0_2);
        if (this.h.getText().toString().length() <= 11) {
            if (this.h.getText().toString().length() != 11) {
                this.b.setVisibility(8);
                this.h.setBackgroundResource(com.yunke.login.R$drawable.et_underline_selector);
                return;
            } else {
                this.h.setBackgroundResource(com.yunke.login.R$drawable.et_underline_selector);
                this.b.setText("");
                this.b.setVisibility(8);
                this.f.setVisibility(0);
                this.k.setVisibility(0);
                return;
            }
        } else {
            this.b.setText("请输入正确的手机格式！");
            this.b.setVisibility(0);
            this.f.setVisibility(0);
            this.k.setVisibility(0);
            this.h.setBackgroundResource(com.yunke.login.R$drawable.et_underline_error);
            return;
        }
    }

    public void b(com.yunke.login.VerifyEditText p5, String p6)
    {
        this.E = p6;
        if (!com.yunke.common.utils.g.e(this.A).booleanValue()) {
            String v5_2 = this.h.getText().toString();
            String v1_1 = new StringBuilder();
            v1_1.append(System.currentTimeMillis());
            v1_1.append("");
            this.R(v5_2, v1_1.toString(), "忘记密码", p6);
            return;
        } else {
            String v5_5 = this.h.getText().toString();
            String v1_4 = new StringBuilder();
            v1_4.append(System.currentTimeMillis());
            v1_4.append("");
            this.R(v5_5, v1_4.toString(), "用户未注册", p6);
            return;
        }
    }

    public void b0()
    {
        this.f.setVisibility(8);
        this.j.setVisibility(0);
        this.k.setVisibility(8);
        this.z.start();
        this.y = 0;
        this.h.clearFocus();
        this.i.requestFocus();
        this.c.setText("忘记密码");
        this.d.setText("验证码已通过短信发送至 ");
        this.e.setVisibility(0);
        this.e.setText(this.h.getText().toString());
        com.yunke.common.utils.b0.w(this.h.getText().toString());
        return;
    }

    public void beforeTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        this.B = p1;
        return;
    }

    public void c0()
    {
        com.yunke.common.utils.t.e("验证码输入错误，请重新输入");
        return;
    }

    public void d0()
    {
        this.z.cancel();
        this.n.setVisibility(0);
        this.f.setVisibility(8);
        this.j.setVisibility(8);
        this.k.setVisibility(8);
        this.i.clearFocus();
        this.h.clearFocus();
        this.o.requestFocus();
        this.d.setText("手机号为");
        this.c.setText("重置密码");
        this.e.setText(this.h.getText().toString());
        return;
    }

    void e0()
    {
        this.b.setText("请输入正确的手机格式！");
        this.b.setVisibility(0);
        this.h.setBackgroundResource(com.yunke.login.R$drawable.et_underline_error);
        return;
    }

    public void g0(boolean p2)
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

    public void h0(boolean p2)
    {
        android.widget.ImageView v2_8;
        this.s.setChecked(p2);
        int v0_2 = this.r;
        if (p2 == null) {
            v2_8 = android.text.method.PasswordTransformationMethod.getInstance();
        } else {
            v2_8 = android.text.method.HideReturnsTransformationMethod.getInstance();
        }
        v0_2.setTransformationMethod(v2_8);
        if ((!this.r.getText().toString().equals("")) && (this.r.getText().toString() != null)) {
            return;
        } else {
            this.t.setVisibility(8);
            return;
        }
    }

    void i0()
    {
        this.z = new com.yunke.login.ForgetPassActivity$b(this, 60000, 1000);
        return;
    }

    protected void initView()
    {
        android.view.View v0_21 = com.yunke.login.l0.B().provideLoginLogo();
        if (v0_21 != null) {
            ((android.widget.ImageView) this.findViewById(com.yunke.login.R$id.iv_login_logo)).setImageDrawable(v0_21);
        }
        this.a = ((android.widget.TextView) this.findViewById(com.yunke.login.R$id.toolbar_title));
        this.b = ((android.widget.TextView) this.findViewById(com.yunke.login.R$id.forget_error));
        this.c = ((android.widget.TextView) this.findViewById(com.yunke.login.R$id.forget_title));
        this.d = ((android.widget.TextView) this.findViewById(com.yunke.login.R$id.forget_title_size));
        this.e = ((android.widget.TextView) this.findViewById(com.yunke.login.R$id.forget_title_size_phone));
        android.view.View v0_25 = com.yunke.login.R$id.forget_code_login;
        this.f = ((android.widget.Button) this.findViewById(v0_25));
        com.yunke.login.i0 v1_4 = com.yunke.login.R$id.pass_login_again;
        this.g = ((android.widget.Button) this.findViewById(v1_4));
        this.h = ((com.yunke.login.ClearableEditText) this.findViewById(com.yunke.login.R$id.forget_edit_code_phone));
        this.i = ((com.yunke.login.VerifyEditText) this.findViewById(com.yunke.login.R$id.forget_verify_edit_text));
        this.j = ((android.widget.RelativeLayout) this.findViewById(com.yunke.login.R$id.forget_yzm_rel));
        this.k = ((android.widget.RelativeLayout) this.findViewById(com.yunke.login.R$id.forget_phone_rel));
        com.yunke.login.h0 v2_26 = com.yunke.login.R$id.forget_verify_yuying;
        this.l = ((android.widget.TextView) this.findViewById(v2_26));
        int v3_2 = com.yunke.login.R$id.forget_verify_time;
        this.m = ((android.widget.TextView) this.findViewById(v3_2));
        this.n = ((android.widget.LinearLayout) this.findViewById(com.yunke.login.R$id.update_linear));
        this.o = ((android.widget.EditText) this.findViewById(com.yunke.login.R$id.edit_pass));
        int v4_8 = com.yunke.login.R$id.isshow;
        this.p = ((android.widget.CheckBox) this.findViewById(v4_8));
        int v5_2 = com.yunke.login.R$id.error_pass_image;
        this.q = ((android.widget.ImageView) this.findViewById(v5_2));
        this.r = ((android.widget.EditText) this.findViewById(com.yunke.login.R$id.edit_pass_again));
        int v6_0 = com.yunke.login.R$id.isshow_again;
        this.s = ((android.widget.CheckBox) this.findViewById(v6_0));
        int v7_2 = com.yunke.login.R$id.error_pass_image_again;
        this.t = ((android.widget.ImageView) this.findViewById(v7_2));
        this.u = ((android.widget.TextView) this.findViewById(com.yunke.login.R$id.error));
        this.v = ((android.widget.TextView) this.findViewById(com.yunke.login.R$id.error_again));
        this.q0();
        this.V();
        this.i.setInputCompleteListener(this);
        this.j.setVisibility(8);
        this.i0();
        this.c.setText("忘记密码");
        this.d.setText("请输入您的手机号码");
        this.e.setVisibility(8);
        this.h.addTextChangedListener(this);
        this.n.setVisibility(8);
        this.p.setChecked(0);
        this.s.setChecked(0);
        if (!android.text.TextUtils.isEmpty(com.yunke.common.utils.b0.j())) {
            this.h.setText(com.yunke.common.utils.b0.j());
            com.yunke.login.b0 v8_20 = this.h;
            v8_20.setSelection(v8_20.getText().length());
        }
        this.h.requestFocus();
        this.findViewById(v0_25).setOnClickListener(new com.yunke.login.b0(this));
        this.findViewById(v2_26).setOnClickListener(new com.yunke.login.c0(this));
        this.findViewById(v3_2).setOnClickListener(new com.yunke.login.d0(this));
        this.findViewById(v5_2).setOnClickListener(new com.yunke.login.e0(this));
        this.findViewById(v7_2).setOnClickListener(new com.yunke.login.f0(this));
        this.findViewById(v4_8).setOnClickListener(new com.yunke.login.g0(this));
        this.findViewById(v6_0).setOnClickListener(new com.yunke.login.h0(this));
        this.findViewById(v1_4).setOnClickListener(new com.yunke.login.i0(this));
        return;
    }

    void j0()
    {
        if ((!this.b.getText().toString().equals("")) && (this.b.getText().toString() != null)) {
            this.f.setVisibility(0);
            this.j.setVisibility(8);
            this.k.setVisibility(0);
            return;
        } else {
            if (com.yunke.common.utils.g.i(this.h.getText().toString())) {
                this.S(this.h.getText().toString());
                return;
            } else {
                this.e0();
                return;
            }
        }
    }

    void k0()
    {
        this.o.setText("");
        this.q.setVisibility(8);
        return;
    }

    void l0()
    {
        this.r.setText("");
        this.t.setVisibility(8);
        return;
    }

    void m0()
    {
        if (this.m.getText().toString().equals("重新获取验证码!")) {
            this.i0();
        }
        return;
    }

    void n0()
    {
        if (!this.p.isChecked()) {
            this.g0(0);
            return;
        } else {
            this.g0(1);
            return;
        }
    }

    void o0()
    {
        if (!this.s.isChecked()) {
            this.h0(0);
            return;
        } else {
            this.h0(1);
            return;
        }
    }

    protected void onDestroy()
    {
        super.onDestroy();
        this.z.cancel();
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

    public void onTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }

    void p0()
    {
        if (!this.o.getText().toString().equals(this.r.getText().toString())) {
            this.Z();
            return;
        } else {
            if (com.yunke.common.utils.g.k(this.o.getText().toString())) {
                if (com.yunke.common.utils.g.k(this.r.getText().toString())) {
                    this.f0(this.h.getText().toString(), this.E, this.o.getText().toString());
                    return;
                } else {
                    this.v.setText("密码格式错误！");
                    this.v.setVisibility(0);
                    com.yunke.common.utils.t.e("至少8位并包含大小写字母、数字和特殊字符");
                    return;
                }
            } else {
                this.u.setText("密码格式错误！");
                this.u.setVisibility(0);
                com.yunke.common.utils.t.e("至少8位并包含大小写字母、数字和特殊字符");
                return;
            }
        }
    }

    public void q(int p3)
    {
        this.f.setVisibility(0);
        this.j.setVisibility(8);
        this.k.setVisibility(0);
        this.i.clearFocus();
        this.h.requestFocus();
        this.o.requestFocus();
        return;
    }

    void r0()
    {
        this.z.cancel();
        this.m.setText("");
        com.yunke.login.x0 v0_3 = new com.yunke.login.x0(this, 1, this);
        this.x = v0_3;
        v0_3.show();
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        return com.yunke.login.R$layout.activity_forget_pass;
    }
}

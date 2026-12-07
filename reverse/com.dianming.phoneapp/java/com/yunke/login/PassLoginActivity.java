package com.yunke.login;
public class PassLoginActivity extends com.yunke.view.YunkeBaseActivity implements com.yunke.login.x0$a {
    android.widget.TextView a;
    android.widget.TextView b;
    android.widget.ImageView c;
    android.widget.TextView d;
    android.widget.TextView e;
    android.widget.Button f;
    com.yunke.login.ClearableEditText g;
    android.widget.EditText h;
    android.widget.CheckBox i;
    android.widget.CheckBox j;
    android.widget.LinearLayout k;
    private boolean l;
    android.widget.RelativeLayout m;
    com.yunke.login.x0 n;

    public PassLoginActivity()
    {
        this.l = 0;
        return;
    }

    public static synthetic void J(com.yunke.login.PassLoginActivity p0, android.view.View p1)
    {
        p0.h0();
        return;
    }

    public static synthetic void K(com.yunke.login.PassLoginActivity p0, android.view.View p1)
    {
        p0.k0();
        return;
    }

    public static synthetic void L(com.yunke.login.PassLoginActivity p0, android.view.View p1)
    {
        p0.i0();
        return;
    }

    public static synthetic void M(com.yunke.login.PassLoginActivity p0, android.view.View p1)
    {
        p0.e0();
        return;
    }

    public static synthetic void N(com.yunke.login.PassLoginActivity p0, android.view.View p1)
    {
        p0.d0();
        return;
    }

    public static synthetic void O(com.yunke.login.PassLoginActivity p0, android.view.View p1)
    {
        p0.g0();
        return;
    }

    public static synthetic void P(com.yunke.login.PassLoginActivity p0, android.view.View p1)
    {
        p0.a0();
        return;
    }

    public static synthetic void Q(com.yunke.login.PassLoginActivity p0, android.view.View p1)
    {
        p0.f0();
        return;
    }

    public static synthetic void R(com.yunke.login.PassLoginActivity p0, android.view.View p1)
    {
        p0.c0();
        return;
    }

    static bridge synthetic void S(com.yunke.login.PassLoginActivity p0, boolean p1)
    {
        p0.l = p1;
        return;
    }

    public static android.content.Intent T(android.content.Context p2)
    {
        return new android.content.Intent(p2, com.yunke.login.PassLoginActivity);
    }

    private void U()
    {
        this.g.addTextChangedListener(new com.yunke.login.PassLoginActivity$a(this));
        this.h.addTextChangedListener(new com.yunke.login.PassLoginActivity$b(this));
        return;
    }

    private void V(String p6, String p7)
    {
        try {
            if (!android.text.TextUtils.isEmpty(p7)) {
                p7 = com.yunke.login.q.d(p7);
            }
        } catch (Exception) {
        }
        com.yunke.common.net.d.r();
        com.yunke.common.net.d.C().n(com.yunke.login.l0.B().provideLoginType(), new com.yunke.common.net.request.AppLoginRequest(p7, p6, 0, "")).enqueue(new com.yunke.login.PassLoginActivity$c(this));
        return;
    }

    private void j0()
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

    public void B(int p1, String p2)
    {
        com.yunke.login.CodeLoginActivity.U(this);
        return;
    }

    public void W(String p2, int p3)
    {
        if (p3 != 3) {
            if (p3 != 1) {
                this.h.requestFocus();
                this.h.setBackgroundResource(com.yunke.login.R$drawable.et_underline_error);
            } else {
                this.b.setVisibility(8);
                this.g.requestFocus();
                this.g.setBackgroundResource(com.yunke.login.R$drawable.et_underline_error);
            }
            com.yunke.common.utils.t.e(p2);
            return;
        } else {
            com.yunke.login.x0 v2_2 = new com.yunke.login.x0(this, 2, this);
            this.n = v2_2;
            v2_2.show();
            return;
        }
    }

    public void X(com.yunke.common.net.entity.APPUser p3)
    {
        com.yunke.common.utils.b0.v("2");
        if (!this.l) {
            com.yunke.login.l0.B().loginOk(this);
            return;
        } else {
            com.yunke.login.l0.B().startChooseIdentity(this, p3.getPhone(), p3.getUserId());
            return;
        }
    }

    void Y(String p2)
    {
        this.e.setText(p2);
        this.e.setVisibility(0);
        this.b.setVisibility(8);
        this.h.setBackgroundResource(com.yunke.login.R$drawable.et_underline_error);
        return;
    }

    void Z()
    {
        this.b.setText("请输入正确的手机格式！");
        this.b.setVisibility(0);
        this.g.setBackgroundResource(com.yunke.login.R$drawable.et_underline_error);
        return;
    }

    void a0()
    {
        this.m.setVisibility(8);
        this.j.setChecked((this.j.isChecked() ^ 1));
        return;
    }

    public void b0(boolean p2)
    {
        android.widget.EditText v2_9;
        this.i.setChecked(p2);
        int v0_2 = this.h;
        if (p2 == null) {
            v2_9 = android.text.method.PasswordTransformationMethod.getInstance();
        } else {
            v2_9 = android.text.method.HideReturnsTransformationMethod.getInstance();
        }
        v0_2.setTransformationMethod(v2_9);
        if ((!this.h.getText().toString().equals("")) && (this.h.getText().toString() != null)) {
            android.widget.EditText v2_7 = this.h;
            v2_7.setSelection(v2_7.getText().toString().length());
            return;
        } else {
            this.c.setVisibility(8);
            return;
        }
    }

    void c0()
    {
        com.yunke.common.module.web.WebActivity.N(this, com.yunke.login.l0.B().providePrivacy());
        return;
    }

    void d0()
    {
        com.yunke.common.module.web.WebActivity.N(this, com.yunke.login.l0.B().provideUserAgreement());
        return;
    }

    void e0()
    {
        this.h.setText("");
        this.c.setVisibility(8);
        return;
    }

    void f0()
    {
        this.startActivity(com.yunke.login.ForgetPassActivity.T(this));
        return;
    }

    void g0()
    {
        if (!this.i.isChecked()) {
            this.b0(0);
            return;
        } else {
            this.b0(1);
            return;
        }
    }

    void h0()
    {
        if (this.j.isChecked()) {
            if (com.yunke.common.utils.g.i(this.g.getText().toString())) {
                if (com.yunke.common.utils.g.c(this.h.getText().toString())) {
                    this.V(this.g.getText().toString(), this.h.getText().toString());
                    return;
                } else {
                    this.Y("密码格式错误！");
                    return;
                }
            } else {
                this.Z();
                return;
            }
        } else {
            this.hideIM();
            this.m.setVisibility(0);
            return;
        }
    }

    void i0()
    {
        this.g.setCursorVisible(0);
        ((android.view.inputmethod.InputMethodManager) this.getSystemService("input_method")).toggleSoftInput(0, 2);
        return;
    }

    protected void initView()
    {
        android.widget.LinearLayout v0_12 = com.yunke.login.l0.B().provideLoginLogo();
        if (v0_12 != null) {
            ((android.widget.ImageView) this.findViewById(com.yunke.login.R$id.iv_login_logo)).setImageDrawable(v0_12);
        }
        this.a = ((android.widget.TextView) this.findViewById(com.yunke.login.R$id.toolbar_title));
        this.b = ((android.widget.TextView) this.findViewById(com.yunke.login.R$id.error_phone));
        android.widget.LinearLayout v0_11 = com.yunke.login.R$id.error_pass_image;
        this.c = ((android.widget.ImageView) this.findViewById(v0_11));
        this.d = ((android.widget.TextView) this.findViewById(com.yunke.login.R$id.pass_title));
        this.e = ((android.widget.TextView) this.findViewById(com.yunke.login.R$id.error_pass));
        com.yunke.login.w0 v1_22 = com.yunke.login.R$id.pass_login;
        this.f = ((android.widget.Button) this.findViewById(v1_22));
        this.g = ((com.yunke.login.ClearableEditText) this.findViewById(com.yunke.login.R$id.edit_pass_phone));
        this.h = ((android.widget.EditText) this.findViewById(com.yunke.login.R$id.edit_pass));
        com.yunke.login.t0 v2_10 = com.yunke.login.R$id.isshow;
        this.i = ((android.widget.CheckBox) this.findViewById(v2_10));
        this.k = ((android.widget.LinearLayout) this.findViewById(com.yunke.login.R$id.ll_box));
        this.j = ((android.widget.CheckBox) this.findViewById(com.yunke.login.R$id.checkbox));
        this.m = ((android.widget.RelativeLayout) this.findViewById(com.yunke.login.R$id.rl_remind));
        this.j0();
        this.U();
        this.i.setChecked(0);
        this.m.setVisibility(8);
        if (!android.text.TextUtils.isEmpty(com.yunke.common.utils.b0.j())) {
            this.g.setText(com.yunke.common.utils.b0.j());
            com.yunke.login.s0 v3_24 = this.g;
            v3_24.setSelection(v3_24.getText().length());
        }
        this.findViewById(v1_22).setOnClickListener(new com.yunke.login.o0(this));
        this.findViewById(com.yunke.login.R$id.forget_pass).setOnClickListener(new com.yunke.login.p0(this));
        this.findViewById(com.yunke.login.R$id.xieyi).setOnClickListener(new com.yunke.login.q0(this));
        this.findViewById(com.yunke.login.R$id.tv_privacy).setOnClickListener(new com.yunke.login.r0(this));
        this.findViewById(com.yunke.login.R$id.pass_rela).setOnClickListener(new com.yunke.login.s0(this));
        this.findViewById(v2_10).setOnClickListener(new com.yunke.login.t0(this));
        this.findViewById(v0_11).setOnClickListener(new com.yunke.login.u0(this));
        this.findViewById(com.yunke.login.R$id.yzm_login).setOnClickListener(new com.yunke.login.v0(this));
        this.k.setOnClickListener(new com.yunke.login.w0(this));
        return;
    }

    void k0()
    {
        com.yunke.login.CodeLoginActivity.U(this);
        return;
    }

    protected void onDestroy()
    {
        super.onDestroy();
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

    public void q(int p1)
    {
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        return com.yunke.login.R$layout.activity_pass_login;
    }
}

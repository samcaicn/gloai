package com.yunke.login;
public class LoginPassActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    private com.yunke.login.databinding.ActivityLoginPassBinding a;

    public LoginPassActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.login.LoginPassActivity p0, android.view.View p1)
    {
        p0.a.editPass.setText("");
        return;
    }

    static bridge synthetic com.yunke.login.databinding.ActivityLoginPassBinding K(com.yunke.login.LoginPassActivity p0)
    {
        return p0.a;
    }

    static bridge synthetic void L(com.yunke.login.LoginPassActivity p0)
    {
        p0.V();
        return;
    }

    public static android.content.Intent M(android.content.Context p2)
    {
        return new android.content.Intent(p2, com.yunke.login.LoginPassActivity);
    }

    private void N()
    {
        this.a.editPassPhone.addTextChangedListener(new com.yunke.login.LoginPassActivity$b(this));
        this.a.editPass.addTextChangedListener(new com.yunke.login.LoginPassActivity$c(this));
        this.Q();
        return;
    }

    private void O(String p4, String p5)
    {
        com.yunke.common.net.d.F().i("wxz", new com.yunke.common.net.request.CheckUserInfoBody().method("PASSWD").account(p4).passwd(p5).scope("all").passwdEncrypt(Boolean.FALSE)).enqueue(new com.yunke.login.LoginPassActivity$g(this, p4, p5));
        return;
    }

    private void Q()
    {
        android.widget.TextView v0_1 = new android.text.SpannableString("已阅读并同意《用户协议》 以及《隐私政策》");
        int v1_7 = this.getResources().getColor(com.yunke.login.R$color.label_blue_text);
        v0_1.setSpan(new com.yunke.login.LoginPassActivity$e(this, v1_7), 6, 12, 17);
        v0_1.setSpan(new com.yunke.login.LoginPassActivity$f(this, v1_7), 15, 21, 17);
        this.a.tvText.setText(v0_1);
        this.a.tvText.setMovementMethod(android.text.method.LinkMovementMethod.getInstance());
        this.a.tvText.setHighlightColor(0);
        return;
    }

    private void V()
    {
        String v0_4 = com.yunke.common.i.c().o();
        com.tencent.mm.opensdk.openapi.IWXAPI v1_1 = com.tencent.mm.opensdk.openapi.WXAPIFactory.createWXAPI(this, 0);
        v1_1.registerApp(v0_4);
        if (!v1_1.isWXAppInstalled()) {
            com.yunke.common.util.a.b(this, "微信未安装");
            return;
        } else {
            String v0_3 = new com.tencent.mm.opensdk.modelmsg.SendAuth$Req();
            v0_3.scope = "snsapi_userinfo";
            v0_3.state = "wechat_wxz_login";
            v1_1.sendReq(v0_3);
            return;
        }
    }

    public void P(String p1, int p2)
    {
        com.yunke.common.util.a.b(this, p1);
        return;
    }

    void R()
    {
        com.yunke.common.util.a.b(this, "请输入正确的手机格式！");
        return;
    }

    void S()
    {
        if (com.yunke.common.utils.g.i(this.a.editPassPhone.getText().toString())) {
            if (com.yunke.common.utils.g.c(this.a.editPass.getText().toString())) {
                this.O(this.a.editPassPhone.getText().toString(), this.a.editPass.getText().toString());
                return;
            } else {
                com.yunke.common.util.a.b(this, "密码格式错误！");
                return;
            }
        } else {
            this.R();
            return;
        }
    }

    public void T(boolean p2)
    {
        android.widget.EditText v2_12;
        this.a.isshow.setChecked(p2);
        int v0_7 = this.a.editPass;
        if (p2 == null) {
            v2_12 = android.text.method.PasswordTransformationMethod.getInstance();
        } else {
            v2_12 = android.text.method.HideReturnsTransformationMethod.getInstance();
        }
        v0_7.setTransformationMethod(v2_12);
        if ((!this.a.editPass.getText().toString().equals("")) && (this.a.editPass.getText().toString() != null)) {
            android.widget.EditText v2_11 = this.a.editPass;
            v2_11.setSelection(v2_11.getText().toString().length());
        }
        return;
    }

    void U()
    {
        if (!this.a.isshow.isChecked()) {
            this.T(0);
            return;
        } else {
            this.T(1);
            return;
        }
    }

    protected void initView()
    {
        this.a.tvName.setText(com.blankj.utilcode.util.h.l());
        com.yunke.login.LoginPassActivity$a v1_1 = 0;
        this.a.isshow.setChecked(0);
        this.N();
        if (!android.text.TextUtils.isEmpty(com.yunke.common.utils.b0.j())) {
            this.a.editPassPhone.setText(com.yunke.common.utils.b0.j());
            android.widget.TextView v0_7 = this.a.editPassPhone;
            v0_7.setSelection(v0_7.getText().length());
        }
        if (!"微小助".equals(com.blankj.utilcode.util.h.l())) {
            v1_1 = 8;
        }
        this.a.groupWechatLogin.setVisibility(v1_1);
        this.a.isshow.setOnClickListener(this);
        this.a.tvForgotPassword.setOnClickListener(this);
        this.a.clAgreement.setOnClickListener(this);
        this.a.ivWechatLogin.setOnClickListener(this);
        this.a.passLogin.setOnClickListener(this);
        this.a.ivClear.setOnClickListener(new com.yunke.login.m0(this));
        this.a.ivClear.setVisibility(8);
        com.blankj.utilcode.util.u.q(this.a.tvLogin, 3000, new com.yunke.login.LoginPassActivity$a(this));
        return;
    }

    public void onClick(android.view.View p3)
    {
        android.content.Intent v3_1 = p3.getId();
        if (v3_1 != this.a.isshow.getId()) {
            if (v3_1 != this.a.clAgreement.getId()) {
                if (v3_1 != this.a.ivWechatLogin.getId()) {
                    if (v3_1 != this.a.tvForgotPassword.getId()) {
                        if (v3_1 == this.a.passLogin.getId()) {
                            com.yunke.login.CodeLoginActivity.U(this);
                        }
                        return;
                    } else {
                        this.startActivity(com.yunke.login.ForgetPassActivity.T(this));
                        return;
                    }
                } else {
                    if (this.a.checkbox.isChecked()) {
                        this.V();
                        return;
                    } else {
                        int v0_12 = Boolean.FALSE;
                        new com.lxj.xpopup.XPopup$Builder(this).M(v0_12).N(v0_12).O(0).r(new com.yunke.login.LoginAgreementDialog(this).Y(new com.yunke.login.LoginPassActivity$d(this))).P();
                        return;
                    }
                }
            } else {
                android.content.Intent v3_13 = this.a.checkbox;
                v3_13.setChecked((v3_13.isChecked() ^ 1));
                return;
            }
        } else {
            this.U();
            return;
        }
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        this.getWindow().getDecorView().setSystemUiVisibility(1280);
        this.getWindow().setStatusBarColor(this.getResources().getColor(com.yunke.login.R$color.transparent));
        int v0_2 = com.yunke.login.databinding.ActivityLoginPassBinding.inflate(android.view.LayoutInflater.from(this));
        this.a = v0_2;
        this.setRootView(v0_2.getRoot());
        return 0;
    }
}

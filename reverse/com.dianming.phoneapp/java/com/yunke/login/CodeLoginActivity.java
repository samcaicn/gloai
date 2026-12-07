package com.yunke.login;
public class CodeLoginActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    private com.yunke.login.databinding.ActivityCodeLoginBinding a;
    String b;
    String c;
    private long d;

    public CodeLoginActivity()
    {
        this.d = 0;
        return;
    }

    static bridge synthetic com.yunke.login.databinding.ActivityCodeLoginBinding J(com.yunke.login.CodeLoginActivity p0)
    {
        return p0.a;
    }

    static bridge synthetic void K(com.yunke.login.CodeLoginActivity p0, String p1, String p2, String p3, String p4)
    {
        p0.M(p1, p2, p3, p4);
        return;
    }

    static bridge synthetic void L(com.yunke.login.CodeLoginActivity p0)
    {
        p0.V();
        return;
    }

    private void M(String p4, String p5, String p6, String p7)
    {
        String v1 = "Login";
        if (!android.text.TextUtils.isEmpty(p6)) {
            if (!p6.equals("用户未注册")) {
                if (!p6.equals("忘记密码")) {
                    if (!p6.equals("绑定企业")) {
                        if (!p6.equals("取消绑定")) {
                            if (p6.equals("重置手机号")) {
                                v1 = "RevisePhone";
                            }
                        } else {
                            v1 = "CancelCompanyUser";
                        }
                    } else {
                        v1 = "UpgradeCompanyUser";
                    }
                } else {
                    v1 = "ForgotPassword";
                }
            } else {
                v1 = "Register";
            }
        }
        com.yunke.common.net.d.C().m(com.yunke.login.l0.B().provideLoginType(), new com.yunke.common.net.request.CheckCodeRequest(p4, p5, v1, p7)).enqueue(new com.yunke.login.CodeLoginActivity$j(this));
        return;
    }

    private void O(String p5, String p6, String p7)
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
        com.yunke.common.net.d.C().g(com.yunke.login.l0.B().provideLoginType(), com.yunke.login.l0.B().getChannelCode(), new com.yunke.common.net.request.GetYzmRequest(p5, p6, v7_2)).enqueue(new com.yunke.login.CodeLoginActivity$i(this));
        return;
    }

    private void S()
    {
        android.widget.TextView v0_1 = new android.text.SpannableString("已阅读并同意《用户协议》 以及《隐私政策》");
        int v1_7 = this.getResources().getColor(com.yunke.login.R$color.label_blue_text);
        v0_1.setSpan(new com.yunke.login.CodeLoginActivity$g(this, v1_7), 6, 12, 17);
        v0_1.setSpan(new com.yunke.login.CodeLoginActivity$h(this, v1_7), 15, 21, 17);
        this.a.tvText.setText(v0_1);
        this.a.tvText.setMovementMethod(android.text.method.LinkMovementMethod.getInstance());
        this.a.tvText.setHighlightColor(0);
        return;
    }

    private void T(String p4)
    {
        com.yunke.common.net.d.F().i("wxz", new com.yunke.common.net.request.CheckUserInfoBody().method("SMSCODE").account(com.yunke.common.utils.b0.j()).smsCode(p4).scope("all")).enqueue(new com.yunke.login.CodeLoginActivity$a(this, p4));
        return;
    }

    public static void U(android.app.Activity p3)
    {
        android.content.Intent v0_1 = new android.content.Intent(com.yunke.login.l0.A().a(), com.yunke.login.CodeLoginActivity);
        if (p3 == null) {
            v0_1.addFlags(268435456);
            com.yunke.login.l0.A().a().startActivity(v0_1);
        } else {
            p3.startActivity(v0_1);
        }
        com.yunke.common.utils.a.c(com.yunke.login.CodeLoginActivity.getName());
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

    void N()
    {
        com.yunke.common.utils.b0.w(this.a.editCodePhone.getText().toString());
        String v0_3 = this.a.editCodePhone.getText().toString();
        String v1_1 = new StringBuilder();
        v1_1.append(System.currentTimeMillis());
        v1_1.append("");
        this.O(v0_3, v1_1.toString(), this.c);
        return;
    }

    public void P(boolean p1)
    {
        if (p1 != null) {
            if (!com.yunke.common.utils.g.e(this.c).booleanValue()) {
                this.T(this.b);
            } else {
                com.yunke.common.utils.b0.v(0);
                this.startActivity(com.yunke.login.SelectRolesActivity.O(this, this.b));
                return;
            }
        }
        return;
    }

    public void Q(String p1)
    {
        this.c = p1;
        if (!com.yunke.common.utils.g.e(p1).booleanValue()) {
            this.N();
            return;
        } else {
            this.R(this.c);
            return;
        }
    }

    public void R(String p1)
    {
        if (com.yunke.common.utils.g.e(p1).booleanValue()) {
            this.N();
        }
        return;
    }

    protected void initView()
    {
        com.yunke.login.CodeLoginActivity$c v1_1;
        this.a.tvName.setText(com.blankj.utilcode.util.h.l());
        if (!"微小助".equals(com.blankj.utilcode.util.h.l())) {
            v1_1 = 8;
        } else {
            v1_1 = 0;
        }
        this.a.groupWechatLogin.setVisibility(v1_1);
        this.a.tvLogin.setEnabled(0);
        this.a.tvGetCode.setOnClickListener(this);
        this.a.clAgreement.setOnClickListener(this);
        this.a.passLogin.setOnClickListener(this);
        this.a.ivWechatLogin.setOnClickListener(this);
        this.S();
        this.a.editCode.addTextChangedListener(new com.yunke.login.CodeLoginActivity$b(this));
        com.blankj.utilcode.util.u.q(this.a.tvLogin, 3000, new com.yunke.login.CodeLoginActivity$c(this));
        return;
    }

    public void onClick(android.view.View p8)
    {
        com.lxj.xpopup.core.BasePopupView v8_1 = p8.getId();
        if (v8_1 != this.a.tvGetCode.getId()) {
            if (v8_1 != this.a.clAgreement.getId()) {
                if (v8_1 != this.a.passLogin.getId()) {
                    if (v8_1 == this.a.ivWechatLogin.getId()) {
                        if (this.a.checkbox.isChecked()) {
                            this.V();
                        } else {
                            com.yunke.login.LoginAgreementDialog v0_9 = Boolean.FALSE;
                            new com.lxj.xpopup.XPopup$Builder(this).M(v0_9).N(v0_9).O(0).r(new com.yunke.login.LoginAgreementDialog(this).Y(new com.yunke.login.CodeLoginActivity$f(this))).P();
                            return;
                        }
                    }
                    return;
                } else {
                    this.startActivity(new android.content.Intent(this, com.yunke.login.LoginPassActivity));
                    return;
                }
            } else {
                com.lxj.xpopup.core.BasePopupView v8_15 = this.a.checkbox;
                v8_15.setChecked((v8_15.isChecked() ^ 1));
                return;
            }
        } else {
            if (com.yunke.common.utils.g.i(this.a.editCodePhone.getText().toString())) {
                com.yunke.common.net.d.r();
                com.yunke.common.net.d.C().a(com.yunke.login.l0.B().provideLoginType(), new com.yunke.common.net.request.CheckPhoneBody().phone(this.a.editCodePhone.getText().toString())).enqueue(new com.yunke.login.CodeLoginActivity$d(this));
                new com.yunke.login.CodeLoginActivity$e(this, 60000, 1000).start();
                return;
            } else {
                com.yunke.common.util.a.b(this, "请输入正确的手机格式！");
                return;
            }
        }
    }

    public boolean onKeyDown(int p3, android.view.KeyEvent p4)
    {
        if ((p3 != 4) || (p4.getAction() != 0)) {
            return super.onKeyDown(p3, p4);
        } else {
            if ((System.currentTimeMillis() - this.d) <= 2000) {
                this.finish();
            } else {
                android.widget.Toast.makeText(this.getApplicationContext(), "再按一次退出程序", 0).show();
                this.d = System.currentTimeMillis();
            }
            return 1;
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
        int v0_2 = com.yunke.login.databinding.ActivityCodeLoginBinding.inflate(android.view.LayoutInflater.from(this));
        this.a = v0_2;
        this.setRootView(v0_2.getRoot());
        return 0;
    }
}

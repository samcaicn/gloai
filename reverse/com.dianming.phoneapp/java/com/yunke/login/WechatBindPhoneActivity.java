package com.yunke.login;
public class WechatBindPhoneActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    private com.yunke.login.databinding.ActivityWechatLoginBinding a;
    private com.yunke.common.net.entity.AuthLoginEntity b;

    public WechatBindPhoneActivity()
    {
        return;
    }

    static bridge synthetic com.yunke.login.databinding.ActivityWechatLoginBinding J(com.yunke.login.WechatBindPhoneActivity p0)
    {
        return p0.a;
    }

    static bridge synthetic void K(com.yunke.login.WechatBindPhoneActivity p0, com.yunke.common.net.entity.AuthBindEntity p1)
    {
        p0.P(p1);
        return;
    }

    private void L(String p3, String p4)
    {
        com.yunke.common.net.r v0_1 = new StringBuilder();
        v0_1.append("---openId");
        v0_1.append(p3);
        v0_1.append("---unionId");
        v0_1.append(p4);
        com.yunke.util.j.d(v0_1.toString());
        com.yunke.common.net.d.witchNewWxz().M2(new com.yunke.common.net.request.InviteBindBody().inviteesAppOpenid(p3).inviteesUnionid(p4)).enqueue(new com.yunke.login.WechatBindPhoneActivity$f(this));
        return;
    }

    private void M(String p4, String p5)
    {
        if (this.b != null) {
            this.a.tvErrorMessage.setText("");
            com.yunke.common.net.d.F().n(new com.yunke.common.net.request.AuthBindPhoneBody().openId(this.b.getOpenId()).openToken(this.b.getOpenToken()).phone(p4).smsCode(p5).smsCodeType("authBind").channelId(com.blankj.utilcode.util.h.l()).device(com.blankj.utilcode.util.d0.k()).version(com.yunke.common.utils.y.g(this).a()).platform(com.yunke.common.i.c().k()).loginType(com.yunke.common.b.a()).authType("2")).enqueue(new com.yunke.login.WechatBindPhoneActivity$d(this));
        }
        return;
    }

    private com.yunke.common.net.entity.APPUser N(com.yunke.common.net.entity.AuthBindEntity p3)
    {
        com.yunke.common.net.entity.APPUser v0_1 = new com.yunke.common.net.entity.APPUser();
        v0_1.setPhone(p3.getPhone());
        v0_1.setName(p3.getName());
        v0_1.setToken(p3.getToken());
        v0_1.setUserId(p3.getUserId());
        v0_1.setCompanyCode(p3.getCompanyCode());
        String v3_1 = p3.getDataExt();
        if (v3_1 != null) {
            v0_1.setHeadUrl(v3_1.getHeadimgurl());
        }
        return v0_1;
    }

    private void O(String p6, String p7)
    {
        com.yunke.common.net.d.C().g(com.yunke.login.l0.B().provideLoginType(), com.yunke.login.l0.B().getChannelCode(), new com.yunke.common.net.request.GetYzmRequest(p6, p7, "authBind")).enqueue(new com.yunke.login.WechatBindPhoneActivity$c(this));
        return;
    }

    private void P(com.yunke.common.net.entity.AuthBindEntity p3)
    {
        com.yunke.common.net.d.r();
        com.yunke.common.utils.b0.v(0);
        com.yunke.common.net.entity.APPUser v0_1 = this.N(p3);
        com.yunke.login.m1.d(v0_1);
        if (p3.getDataExt() == null) {
            com.yunke.util.LogUtils.a.c("---数据返回异常");
        } else {
            this.L(p3.getDataExt().getOpenId(), p3.getDataExt().getUnionId());
        }
        com.yunke.common.net.d.F().g().enqueue(new com.yunke.login.WechatBindPhoneActivity$e(this, v0_1));
        return;
    }

    protected void initView()
    {
        android.widget.EditText v0_11 = this.getIntent().getStringExtra("body");
        if (!android.text.TextUtils.isEmpty(v0_11)) {
            this.b = ((com.yunke.common.net.entity.AuthLoginEntity) com.yunke.util.GsonUtils.a.a(v0_11, com.yunke.common.net.entity.AuthLoginEntity));
        }
        this.a.tvLogin.setEnabled(0);
        this.a.tvGetCode.setOnClickListener(this);
        this.a.tvLogin.setOnClickListener(this);
        this.a.editCode.addTextChangedListener(new com.yunke.login.WechatBindPhoneActivity$a(this));
        return;
    }

    public void onClick(android.view.View p8)
    {
        String v8_1 = p8.getId();
        if (v8_1 != this.a.tvGetCode.getId()) {
            if (v8_1 == this.a.tvLogin.getId()) {
                this.M(this.a.editCodePhone.getText().toString(), this.a.editCode.getText().toString());
            }
            return;
        } else {
            if (com.yunke.common.utils.g.i(this.a.editCodePhone.getText().toString())) {
                String v8_14 = this.a.editCodePhone.getText().toString();
                String v0_8 = new StringBuilder();
                v0_8.append(System.currentTimeMillis());
                v0_8.append("");
                this.O(v8_14, v0_8.toString());
                new com.yunke.login.WechatBindPhoneActivity$b(this, 60000, 1000).start();
                return;
            } else {
                com.yunke.common.util.a.b(this, "请输入正确的手机格式！");
                return;
            }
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
        int v0_2 = com.yunke.login.databinding.ActivityWechatLoginBinding.inflate(android.view.LayoutInflater.from(this));
        this.a = v0_2;
        this.setRootView(v0_2.getRoot());
        return 0;
    }
}

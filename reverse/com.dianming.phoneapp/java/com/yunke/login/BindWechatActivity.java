package com.yunke.login;
public class BindWechatActivity extends com.yunke.view.YunkeBaseActivity {
    private com.yunke.login.databinding.ActivityBindWechatBinding a;

    public BindWechatActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.login.BindWechatActivity p0, android.view.View p1)
    {
        p0.getClass();
        com.yunke.login.BindWechatActivity.N(p0);
        return;
    }

    static bridge synthetic com.yunke.login.databinding.ActivityBindWechatBinding K(com.yunke.login.BindWechatActivity p0)
    {
        return p0.a;
    }

    private void L(com.yunke.common.net.entity.AuthLoginEntity p5, android.content.Context p6)
    {
        if (p5 == null) {
            com.yunke.common.util.a.b(p6, "绑定失败");
            return;
        } else {
            if (android.text.TextUtils.isEmpty(p5.getUserId())) {
                com.yunke.common.net.d.F().n(new com.yunke.common.net.request.AuthBindPhoneBody().openId(p5.getOpenId()).openToken(p5.getOpenToken()).phone(com.yunke.common.i.d().getPhone()).smsCodeType("authBind").channelId(com.blankj.utilcode.util.h.l()).device(com.blankj.utilcode.util.d0.k()).version(com.yunke.common.utils.y.g(p6).a()).platform(com.yunke.common.i.c().k()).loginType(com.yunke.common.b.a()).authType("2")).enqueue(new com.yunke.login.BindWechatActivity$a(this, p5, p6));
                return;
            } else {
                com.yunke.common.util.a.b(this, "该微信号已绑定其他手机号");
                return;
            }
        }
    }

    public static String M(String p3)
    {
        if ((p3 != null) && (p3.length() == 11)) {
            StringBuilder v0_2 = new StringBuilder();
            v0_2.append(p3.substring(0, 3));
            v0_2.append("****");
            v0_2.append(p3.substring(7));
            p3 = v0_2.toString();
        }
        return p3;
    }

    private static void N(android.content.Context p2)
    {
        String v0_4 = com.yunke.common.i.c().o();
        com.tencent.mm.opensdk.openapi.IWXAPI v1_1 = com.tencent.mm.opensdk.openapi.WXAPIFactory.createWXAPI(p2, 0);
        v1_1.registerApp(v0_4);
        if (!v1_1.isWXAppInstalled()) {
            com.yunke.common.util.a.b(p2, "微信未安装");
            return;
        } else {
            com.tencent.mm.opensdk.modelmsg.SendAuth$Req v2_2 = new com.tencent.mm.opensdk.modelmsg.SendAuth$Req();
            v2_2.scope = "snsapi_userinfo";
            v2_2.state = "wechat_wxz_bind";
            v1_1.sendReq(v2_2);
            return;
        }
    }

    protected void initView()
    {
        org.greenrobot.eventbus.EventBus.getDefault().register(this);
        this.a.tvPhone.setText(com.yunke.login.BindWechatActivity.M(com.yunke.common.i.d().getPhone()));
        this.a.slBtn.setOnClickListener(new com.yunke.login.h(this));
        this.a.titleBar.a(this, "");
        this.a.titleBar.d();
        this.a.titleBar.setBackground(androidx.core.content.ContextCompat.getColor(this, com.yunke.login.R$color.translucent));
        return;
    }

    public void onBindSuccessEvent(com.yunke.common.event.OnBindWechatUserInfoEvent p3)
    {
        if (!android.text.TextUtils.isEmpty(p3.getBody())) {
            this.L(((com.yunke.common.net.entity.AuthLoginEntity) com.yunke.util.GsonUtils.a.a(p3.getBody(), com.yunke.common.net.entity.AuthLoginEntity)), this);
        }
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        this.getWindow().getDecorView().setSystemUiVisibility(1280);
        this.getWindow().setStatusBarColor(this.getResources().getColor(com.yunke.login.R$color.transparent));
        int v0_2 = com.yunke.login.databinding.ActivityBindWechatBinding.inflate(android.view.LayoutInflater.from(this));
        this.a = v0_2;
        this.setRootView(v0_2.getRoot());
        return 0;
    }
}

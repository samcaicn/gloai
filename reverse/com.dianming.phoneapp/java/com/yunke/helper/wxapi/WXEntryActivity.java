package com.yunke.helper.wxapi;
public class WXEntryActivity extends android.app.Activity implements com.tencent.mm.opensdk.openapi.IWXAPIEventHandler {

    public WXEntryActivity()
    {
        return;
    }

    static bridge synthetic void a(com.yunke.helper.wxapi.WXEntryActivity p0, com.yunke.common.net.entity.WxAuthEntity p1)
    {
        p0.g(p1);
        return;
    }

    static bridge synthetic void b(com.yunke.helper.wxapi.WXEntryActivity p0, com.yunke.common.net.entity.AuthLoginEntity p1)
    {
        p0.i(p1);
        return;
    }

    static bridge synthetic void c(com.yunke.helper.wxapi.WXEntryActivity p0, String p1, String p2)
    {
        p0.j(p1, p2);
        return;
    }

    static bridge synthetic void d(com.yunke.helper.wxapi.WXEntryActivity p0, com.yunke.common.net.entity.AuthLoginEntity p1)
    {
        p0.k(p1);
        return;
    }

    private void e(String p4, String p5)
    {
        com.yunke.common.net.d.F().h(new com.yunke.common.net.request.AuthLoginBody().appId(com.yunke.common.i.c().o()).code(p4).authType("2").channelId(com.blankj.utilcode.util.h.l()).device(com.blankj.utilcode.util.d0.k()).version(com.yunke.common.utils.y.g(this).a()).platform(String.valueOf(-75)).loginType(com.yunke.common.b.a())).enqueue(new com.yunke.helper.wxapi.WXEntryActivity$d(this, p5));
        return;
    }

    private com.yunke.common.net.entity.APPUser f(com.yunke.common.net.entity.AuthLoginEntity p3)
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

    private void g(com.yunke.common.net.entity.WxAuthEntity p3)
    {
        com.yunke.common.net.d.with().g(p3.getAccess_token(), p3.getOpenid()).enqueue(new com.yunke.helper.wxapi.WXEntryActivity$a(this));
        return;
    }

    private void h(String p3)
    {
        if ((!android.text.TextUtils.isEmpty(com.yunke.helper.vip.c.b)) && (!android.text.TextUtils.isEmpty(com.yunke.helper.vip.c.c))) {
            return;
        } else {
            retrofit2.Call v0_1 = com.yunke.common.utils.b0.h("key_appid", "");
            if (android.text.TextUtils.isEmpty(v0_1)) {
                com.yunke.common.net.d.with().s1().enqueue(new com.yunke.helper.wxapi.WXEntryActivity$b(this, p3));
                return;
            } else {
                this.j(v0_1, p3);
                return;
            }
        }
    }

    private void i(com.yunke.common.net.entity.AuthLoginEntity p3)
    {
        com.yunke.common.net.d.r();
        com.yunke.common.utils.b0.v(0);
        com.yunke.login.m1.d(this.f(p3));
        com.yunke.common.net.d.F().g().enqueue(new com.yunke.helper.wxapi.WXEntryActivity$e(this, p3));
        return;
    }

    private void j(String p3, String p4)
    {
        try {
            String v3_4 = com.yunke.helper.vip.a.a(p3).split("x-");
        } catch (Exception) {
            com.yunke.common.util.a.b(this, "获取微信信息失败");
            return;
        }
        if (v3_4.length != 4) {
            return;
        } else {
            com.yunke.helper.vip.c.c = com.yunke.helper.vip.a.a(v3_4[0]);
            com.yunke.helper.vip.c.b = com.yunke.helper.vip.a.a(v3_4[1]);
            com.yunke.helper.vip.c.d = com.yunke.helper.vip.a.a(v3_4[2]);
            com.yunke.helper.vip.c.e = com.yunke.helper.vip.a.a(v3_4[3]);
            this.l(p4);
            return;
        }
    }

    private void k(com.yunke.common.net.entity.AuthLoginEntity p3)
    {
        com.yunke.helper.event.OnObtainWechatUserSuccessEvent v0_1 = new com.yunke.common.net.entity.WxUserInfoEntity();
        org.greenrobot.eventbus.EventBus v3_7 = p3.getDataExt();
        if (v3_7 != null) {
            v0_1.setOpenid(v3_7.getOpenid());
            v0_1.setNickname(v3_7.getNickname());
            v0_1.setHeadimgurl(v3_7.getHeadimgurl());
            v0_1.setUnionid(v3_7.getUnionid());
            org.greenrobot.eventbus.EventBus v3_3 = new StringBuilder();
            v3_3.append("---authLogin--setWxUserInfo--");
            v3_3.append(com.yunke.util.GsonUtils.a.d(v0_1));
            com.yunke.util.j.d(v3_3.toString());
            com.yunke.common.utils.b0.s("key_wechat_auth_user_info", new com.google.gson.Gson().toJson(v0_1));
            com.yunke.common.utils.b0.h("key_wechat_auth_user_info", "");
            org.greenrobot.eventbus.EventBus.getDefault().post(new com.yunke.helper.event.OnObtainWechatUserSuccessEvent());
        }
        return;
    }

    private void l(String p5)
    {
        com.yunke.common.net.d.with().k(com.yunke.helper.vip.c.b, com.yunke.helper.vip.c.c, p5, "authorization_code").enqueue(new com.yunke.helper.wxapi.WXEntryActivity$c(this));
        return;
    }

    public void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        this.setContentView(2131558715);
        com.yunke.common.i.c().o();
        com.tencent.mm.opensdk.openapi.WXAPIFactory.createWXAPI(this, com.yunke.common.i.c().o()).handleIntent(this.getIntent(), this);
        return;
    }

    protected void onNewIntent(android.content.Intent p2)
    {
        super.onNewIntent(p2);
        this.setIntent(p2);
        com.tencent.mm.opensdk.openapi.WXAPIFactory.createWXAPI(this, com.yunke.common.i.c().o()).handleIntent(this.getIntent(), this);
        return;
    }

    public void onReq(com.tencent.mm.opensdk.modelbase.BaseReq p3)
    {
        p3.toString();
        if (p3.getType() == 4) {
            android.content.Intent v3_10 = ((com.tencent.mm.opensdk.modelmsg.ShowMessageFromWX$Req) p3).message;
            Class v0_5 = v3_10.messageExt;
            if ((android.text.TextUtils.isEmpty(v0_5)) || (!"wxz_invite_friends".equals(v0_5))) {
                android.content.Intent v3_3 = ((com.tencent.mm.opensdk.modelmsg.WXAppExtendObject) v3_10.mediaObject).extInfo;
                Class v0_3 = new android.content.Intent(this, com.yunke.helper.ui.task.TaskDetailsActivity);
                v0_3.putExtra("task_key", v3_3);
                this.startActivity(v0_3);
            } else {
                android.content.Intent v3_4 = com.yunke.common.i.d();
                if ((v3_4 != null) && (!android.text.TextUtils.isEmpty(v3_4.getPhone()))) {
                    this.startActivity(new android.content.Intent(this, com.yunke.helper.ui.newMain.NewMainActivity));
                } else {
                    com.yunke.login.CodeLoginActivity.U(this);
                }
            }
            this.finish();
        }
        return;
    }

    public void onResp(com.tencent.mm.opensdk.modelbase.BaseResp p4)
    {
        com.yunke.util.GsonUtils.a.d(p4);
        p4.getType();
        String v0_3 = p4.errCode;
        if ((v0_3 == -4) || (v0_3 == -2)) {
            if (1 == p4.getType()) {
                com.yunke.common.util.a.b(this, "登录失败");
            }
        } else {
            if ((v0_3 == null) && (1 == p4.getType())) {
                String v0_2 = ((com.tencent.mm.opensdk.modelmsg.SendAuth$Resp) p4).code;
                boolean v4_4 = ((com.tencent.mm.opensdk.modelmsg.SendAuth$Resp) p4).state;
                if ((android.text.TextUtils.isEmpty(v4_4)) || ((!"wechat_wxz_login".equals(v4_4)) && ((!"wechat_wxz_bind".equals(v4_4)) && (!"wechat_wxz_tx".equals(v4_4))))) {
                    if ((!android.text.TextUtils.isEmpty(com.yunke.helper.vip.c.b)) && (!android.text.TextUtils.isEmpty(com.yunke.helper.vip.c.c))) {
                        this.l(v0_2);
                    } else {
                        this.h(v0_2);
                    }
                } else {
                    this.e(v0_2, v4_4);
                }
            }
        }
        this.finish();
        return;
    }

    protected void onResume()
    {
        super.onResume();
        return;
    }
}

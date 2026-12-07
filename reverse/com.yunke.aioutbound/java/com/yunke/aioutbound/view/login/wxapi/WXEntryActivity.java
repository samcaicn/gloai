package com.yunke.aioutbound.view.login.wxapi;
public final class WXEntryActivity extends android.app.Activity implements com.tencent.mm.opensdk.openapi.IWXAPIEventHandler {
    public com.tencent.mm.opensdk.openapi.IWXAPI a;

    public WXEntryActivity()
    {
        return;
    }

    public final void a(String p4)
    {
        android.content.Intent v0_1 = new android.content.Intent("com.yunke.aioutbound.action.WECHAT_LOGIN_CALLBACK");
        v0_1.putExtra("wechat_code", p4);
        this.sendBroadcast(v0_1);
        android.content.Intent v0_3 = new android.content.Intent("com.yunke.aioutbound.action.WECHAT_LOGIN_CALLBACK_PSW");
        v0_3.putExtra("wechat_code", p4);
        this.sendBroadcast(v0_3);
        return;
    }

    public final void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        com.tencent.mm.opensdk.openapi.IWXAPI v2_2 = com.tencent.mm.opensdk.openapi.WXAPIFactory.createWXAPI(this, "your_wechat_app_id", 0);
        this.a = v2_2;
        if (v2_2 != null) {
            v2_2.handleIntent(this.getIntent(), this);
        }
        return;
    }

    public final void onNewIntent(android.content.Intent p2)
    {
        p2.getClass();
        super.onNewIntent(p2);
        this.setIntent(p2);
        com.tencent.mm.opensdk.openapi.IWXAPI v0 = this.a;
        if (v0 != null) {
            v0.handleIntent(p2, this);
        }
        return;
    }

    public final void onReq(com.tencent.mm.opensdk.modelbase.BaseReq p2)
    {
        String v1_0;
        if (p2 == null) {
            v1_0 = 0;
        } else {
            v1_0 = Integer.valueOf(p2.getType());
        }
        String v2_3 = new StringBuilder("onReq: ");
        v2_3.append(v1_0);
        com.yunke.lib_common.util.LogUtil.i("WXEntryActivity", v2_3.toString());
        return;
    }

    public final void onResp(com.tencent.mm.opensdk.modelbase.BaseResp p6)
    {
        String v1_4;
        String v0 = 0;
        if (p6 == null) {
            v1_4 = 0;
        } else {
            v1_4 = Integer.valueOf(p6.getType());
        }
        if ((v1_4 == null) || (v1_4.intValue() != 1)) {
            if (p6 != null) {
                v0 = Integer.valueOf(p6.getType());
            }
            String v6_9 = new StringBuilder("未知的微信回调类型: ");
            v6_9.append(v0);
            com.yunke.lib_common.util.LogUtil.w("WXEntryActivity", v6_9.toString());
        } else {
            String v1_2;
            if (!(p6 instanceof com.tencent.mm.opensdk.modelmsg.SendAuth$Resp)) {
                v1_2 = 0;
            } else {
                v1_2 = ((com.tencent.mm.opensdk.modelmsg.SendAuth$Resp) p6);
            }
            String v3_1 = p6.errCode;
            if (v3_1 == -2) {
                com.yunke.lib_common.util.LogUtil.w("WXEntryActivity", "用户取消微信授权");
                this.a(0);
            } else {
                if (v3_1 == null) {
                    if (v1_2 != null) {
                        v0 = v1_2.code;
                    }
                    String v6_3 = new StringBuilder("微信授权成功，code: ");
                    v6_3.append(v0);
                    com.yunke.lib_common.util.LogUtil.i("WXEntryActivity", v6_3.toString());
                    this.a(v0);
                } else {
                    String v6_5 = p6.errStr;
                    String v1_7 = new StringBuilder("微信授权失败，errCode: ");
                    v1_7.append(v3_1);
                    v1_7.append(", errStr: ");
                    v1_7.append(v6_5);
                    com.yunke.lib_common.util.LogUtil.e("WXEntryActivity", v1_7.toString());
                    this.a(0);
                }
            }
        }
        this.finish();
        return;
    }
}

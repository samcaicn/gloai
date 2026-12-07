package com.yunke.helper.wxapi;
public class WXPayEntryActivity extends android.app.Activity implements com.tencent.mm.opensdk.openapi.IWXAPIEventHandler {

    public WXPayEntryActivity()
    {
        return;
    }

    private void a()
    {
        com.yunke.common.net.d.with().m0().enqueue(new com.yunke.helper.wxapi.WXPayEntryActivity$a(this));
        return;
    }

    public void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        this.setContentView(2131558715);
        com.yunke.helper.vip.c.d(this).e().handleIntent(this.getIntent(), this);
        return;
    }

    protected void onNewIntent(android.content.Intent p2)
    {
        super.onNewIntent(p2);
        this.setIntent(p2);
        com.yunke.helper.vip.c.d(this).e().handleIntent(p2, this);
        return;
    }

    public void onReq(com.tencent.mm.opensdk.modelbase.BaseReq p2)
    {
        com.yunke.util.GsonUtils.a.d(p2);
        p2.toString();
        return;
    }

    public void onResp(com.tencent.mm.opensdk.modelbase.BaseResp p4)
    {
        com.yunke.util.GsonUtils.a.d(p4);
        p4.getType();
        if (5 == p4.getType()) {
            int v2_1;
            int v0_4 = org.greenrobot.eventbus.EventBus.getDefault();
            com.yunke.helper.event.OnPayOverEvent v1_0 = new com.yunke.helper.event.OnPayOverEvent();
            if (p4.errCode != 0) {
                v2_1 = 0;
            } else {
                v2_1 = 1;
            }
            String v4_2;
            v0_4.post(v1_0.isSuccess(v2_1));
            String v4_1 = p4.errCode;
            if (v4_1 == -2) {
                v4_2 = "支付取消";
            } else {
                if (v4_1 == -1) {
                    v4_2 = "支付失败";
                } else {
                    if (v4_1 == null) {
                        this.a();
                        v4_2 = "支付成功";
                    } else {
                        v4_2 = "";
                    }
                }
            }
            com.yunke.helper.util.f.a(v4_2);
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

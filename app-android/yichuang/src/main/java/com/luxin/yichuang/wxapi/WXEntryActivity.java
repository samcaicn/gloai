package com.luxin.yichuang.wxapi;

import android.content.Intent;
import android.os.Bundle;
import cn.sharesdk.wechat.utils.WechatHandlerActivity;
import com.six.common.app.CommonApp;
import com.tencent.mm.opensdk.modelbase.BaseReq;
import com.tencent.mm.opensdk.modelbase.BaseResp;
import com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram;
import com.tencent.mm.opensdk.modelmsg.SendAuth;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.IWXAPIEventHandler;
import f.r.a.d.b1;
import f.r.a.d.u;
import f.w.a.m.a;
import f.w.a.m.b;
import org.json.JSONObject;
import q.a.a.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class WXEntryActivity extends WechatHandlerActivity implements IWXAPIEventHandler {
    private IWXAPI mWeixinAPI;

    private void handleMiniProgramResp(WXLaunchMiniProgram.Resp resp) {
        if (((BaseResp) resp).errCode != 0 || resp.extMsg == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(resp.extMsg);
            if (jSONObject.optBoolean("paid", false)) {
                String optString = jSONObject.optString("orderNo");
                if (optString.isEmpty()) {
                    return;
                }
                c.c().l(new u(optString));
            }
        } catch (Exception unused) {
            a.c("解析汇付小程序返回数据失败:" + resp.extMsg);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        a.b("aaat", "WXEntryActivity_onCreate");
        c.c().l(new b1("onCreate"));
        IWXAPI g = CommonApp.g();
        this.mWeixinAPI = g;
        g.handleIntent(getIntent(), this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDestroy() {
        super/*android.app.Activity*/.onDestroy();
        a.c("onDestroy");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        this.mWeixinAPI.handleIntent(intent, this);
    }

    public void onReq(BaseReq baseReq) {
        a.c("onReq:");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onResp(BaseResp baseResp) {
        a.b("aaat", "WXEntryActivity_onResp");
        a.c("onResp:" + baseResp.errCode);
        if (baseResp instanceof WXLaunchMiniProgram.Resp) {
            handleMiniProgramResp((WXLaunchMiniProgram.Resp) baseResp);
            finish();
            return;
        }
        int i = baseResp.errCode;
        if (i == -4) {
            b.f("微信登录失败");
        } else if (i == -2) {
            b.f("微信登录取消");
        } else if (i == 0) {
            c.c().l(new b1(((SendAuth.Resp) baseResp).code));
        }
        finish();
    }
}

package cn.sharesdk.wechat.utils;

import android.os.Bundle;

/* compiled from: AuthResp.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class c extends WechatResp {
    public String a;
    public String b;

    /* renamed from: c, reason: collision with root package name */
    public String f172c;

    /* renamed from: d, reason: collision with root package name */
    public String f173d;

    /* renamed from: e, reason: collision with root package name */
    public String f174e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f175f = false;

    public c(Bundle bundle) {
        a(bundle);
    }

    @Override // cn.sharesdk.wechat.utils.WechatResp
    public int a() {
        return 1;
    }

    @Override // cn.sharesdk.wechat.utils.WechatResp
    public void a(Bundle bundle) {
        super.a(bundle);
        this.a = bundle.getString("_wxapi_sendauth_resp_token");
        this.b = bundle.getString("_wxapi_sendauth_resp_state");
        this.f172c = bundle.getString("_wxapi_sendauth_resp_url");
        this.f173d = bundle.getString("_wxapi_sendauth_resp_lang");
        this.f174e = bundle.getString("_wxapi_sendauth_resp_country");
        this.f175f = bundle.getBoolean("_wxapi_sendauth_resp_auth_result");
    }

    @Override // cn.sharesdk.wechat.utils.WechatResp
    public void b(Bundle bundle) {
        super.b(bundle);
        bundle.putString("_wxapi_sendauth_resp_token", this.a);
        bundle.putString("_wxapi_sendauth_resp_state", this.b);
        bundle.putString("_wxapi_sendauth_resp_url", this.f172c);
        bundle.putString("_wxapi_sendauth_resp_lang", this.f173d);
        bundle.putString("_wxapi_sendauth_resp_country", this.f174e);
        bundle.putBoolean("_wxapi_sendauth_resp_auth_result", this.f175f);
    }
}

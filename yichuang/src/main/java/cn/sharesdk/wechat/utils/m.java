package cn.sharesdk.wechat.utils;

import android.os.Bundle;

/* compiled from: WechatReq.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public abstract class m {

    /* renamed from: e, reason: collision with root package name */
    public String f215e;

    /* renamed from: f, reason: collision with root package name */
    public String f216f;

    public abstract int a();

    public void a(Bundle bundle) {
        this.f215e = n.a(bundle, "_wxapi_basereq_transaction");
        this.f216f = n.a(bundle, "_wxapi_basereq_openid");
    }

    public void b(Bundle bundle) {
        bundle.putInt("_wxapi_command_type", a());
        bundle.putString("_wxapi_basereq_transaction", this.f215e);
        bundle.putString("_wxapi_basereq_openid", this.f216f);
    }

    public abstract boolean b();
}

package cn.sharesdk.wechat.utils;

import android.os.Bundle;
import cn.sharesdk.framework.utils.SSDKLog;
import cn.sharesdk.onekeyshare.OnekeyShare;

/* compiled from: SubscribeMessageReq.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class g extends m {
    public int a;
    public String b;

    /* renamed from: c, reason: collision with root package name */
    public String f177c;

    @Override // cn.sharesdk.wechat.utils.m
    public int a() {
        return 18;
    }

    @Override // cn.sharesdk.wechat.utils.m
    public void a(Bundle bundle) {
        super.a(bundle);
        this.a = bundle.getInt("_wxapi_subscribemessage_req_scene");
        this.b = bundle.getString("_wxapi_subscribemessage_req_templateid");
        this.f177c = bundle.getString("_wxapi_subscribemessage_req_reserved");
    }

    @Override // cn.sharesdk.wechat.utils.m
    public void b(Bundle bundle) {
        super.b(bundle);
        bundle.putInt("_wxapi_subscribemessage_req_scene", this.a);
        bundle.putString("_wxapi_subscribemessage_req_templateid", this.b);
        bundle.putString("_wxapi_subscribemessage_req_reserved", this.f177c);
    }

    @Override // cn.sharesdk.wechat.utils.m
    public boolean b() {
        String str = this.b;
        if (str != null && str.length() != 0) {
            if (this.b.length() > 1024) {
                SSDKLog.b().d(OnekeyShare.SHARESDK_TAG, "MicroMsg.SDK.SubscribeMessage.ReqcheckArgs fail, templateID is too long");
                return false;
            }
            String str2 = this.f177c;
            if (str2 == null || str2.length() <= 1024) {
                return true;
            }
            SSDKLog.b().d(OnekeyShare.SHARESDK_TAG, "MicroMsg.SDK.SubscribeMessage.ReqcheckArgs fail, reserved is too long");
            return false;
        }
        SSDKLog.b().d(OnekeyShare.SHARESDK_TAG, "MicroMsg.SDK.SubscribeMessage.ReqcheckArgs fail, templateID is null");
        return false;
    }
}

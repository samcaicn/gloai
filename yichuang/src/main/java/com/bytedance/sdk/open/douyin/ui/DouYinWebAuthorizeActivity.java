package com.bytedance.sdk.open.douyin.ui;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.RelativeLayout;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.frameworks.baselib.network.http.util.HttpHost;
import com.bytedance.sdk.open.aweme.a_.b.b;
import com.bytedance.sdk.open.aweme.authorize.b_.a;
import com.bytedance.sdk.open.aweme.authorize.model.Authorization;
import com.bytedance.sdk.open.aweme.f.j_;
import com.bytedance.sdk.open.douyin.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class DouYinWebAuthorizeActivity extends a {
    private com.bytedance.sdk.open.douyin.a_.a o;
    private boolean p = false;

    @Override // com.bytedance.sdk.open.aweme.authorize.b_.a
    public void a(Authorization.Request request, b bVar) {
        if (bVar != null && this.d != null) {
            if (bVar.extras == null) {
                bVar.extras = new Bundle();
            }
            bVar.extras.putString("wap_authorize_url", this.d.getUrl());
            bVar.extras.putString("aweme_auth_host_app", "H5");
        }
        a("douyinapi.DouYinEntryActivity", request, bVar);
    }

    @Override // com.bytedance.sdk.open.aweme.authorize.b_.a
    public boolean a() {
        return true;
    }

    @Override // com.bytedance.sdk.open.aweme.authorize.b_.a
    public boolean a(Intent intent, com.bytedance.sdk.open.aweme.a_.a.a aVar) {
        com.bytedance.sdk.open.aweme.a_.a.a aVar2 = (com.bytedance.sdk.open.aweme.a_.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.sdk.open.aweme.a_.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.bytedance.sdk.open.douyin.a_.a aVar3 = this.o;
        if (aVar3 != null) {
            return aVar3.a(intent, aVar2);
        }
        return false;
    }

    @Override // com.bytedance.sdk.open.aweme.authorize.b_.a
    public String b() {
        return this.p ? HttpHost.DEFAULT_SCHEME_NAME : "https";
    }

    @Override // com.bytedance.sdk.open.aweme.authorize.b_.a
    public String c() {
        return this.p ? "open-boe.douyin.com" : "open.douyin.com";
    }

    @Override // com.bytedance.sdk.open.aweme.authorize.b_.a
    public String d() {
        return "/platform/oauth/mobile/auth/";
    }

    @Override // com.bytedance.sdk.open.aweme.authorize.b_.a
    public String e() {
        return "api.snssdk.com";
    }

    @Override // com.bytedance.sdk.open.aweme.authorize.b_.a
    public void i() {
        RelativeLayout relativeLayout = this.h;
        if (relativeLayout != null) {
            relativeLayout.setBackgroundColor(Color.parseColor("#ffffff"));
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.sdk.open.aweme.authorize.b_.a
    public void onCreate(Bundle bundle) {
        this.o = d.a((Activity) this);
        this.p = d.a();
        super.onCreate(bundle);
        j.a(this, Color.parseColor("#FFFFFF"));
        j.a((Activity) this);
    }
}

package com.bytedance.sdk.open.douyin.impl.openapp.startapp;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.open.aweme.a.b.b;
import com.bytedance.sdk.open.douyin.d;
import com.volcengine.zeus.activity.GeneratePluginActivity;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class DouYinSDKEntryActivity extends GeneratePluginActivity implements com.bytedance.sdk.open.aweme.a.a.a {
    @Override // com.bytedance.sdk.open.aweme.a.a.a
    public void a(Intent intent) {
    }

    @Override // com.bytedance.sdk.open.aweme.a.a.a
    public void a(com.bytedance.sdk.open.aweme.a.b.a aVar) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.sdk.open.aweme.a.a.a
    public void a(b bVar) {
        a.a().a((Context) this, bVar);
    }

    public String getPluginPkgName() {
        return BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle bundle) {
        super/*android.app.Activity*/.onCreate(bundle);
        com.bytedance.sdk.open.douyin.a.a a = d.a((Activity) this);
        if (a != null) {
            a.a(getIntent(), this);
        }
        finish();
    }
}

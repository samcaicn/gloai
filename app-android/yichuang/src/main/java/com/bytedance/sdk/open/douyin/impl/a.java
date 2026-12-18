package com.bytedance.sdk.open.douyin.impl;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.open.aweme.a_;
import com.bytedance.sdk.open.aweme.authorize.model.Authorization;
import com.bytedance.sdk.open.aweme.b.a;
import com.bytedance.sdk.open.b.d;
import com.bytedance.sdk.open.b.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a extends d implements com.bytedance.sdk.open.douyin.a_.a {
    public a(Activity activity, String str) {
        super((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str);
    }

    @Override // com.bytedance.sdk.open.douyin.a_.a
    public boolean a(int i) {
        Iterator<f> it = glide.a((Context) ZeusTransformUtils.preCheckCast(this.b.get(), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), a.EnumC0095a.AUTO).iterator();
        while (it.hasNext()) {
            if (((f) ZeusTransformUtils.preCheckCast(it.next(), glide.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(5, com.bytedance.sdk.open.aweme.b.a.a(i))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.open.douyin.a_.a
    public boolean a(int i, int i2) {
        return super.a(i, i2, a.EnumC0095a.AUTO);
    }

    @Override // com.bytedance.sdk.open.b.d, com.bytedance.sdk.open.douyin.a_.a
    public boolean a(Intent intent, com.bytedance.sdk.open.aweme.a_.a.a aVar) {
        return super.a(intent, (com.bytedance.sdk.open.aweme.a_.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.sdk.open.aweme.a_.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.sdk.open.douyin.a_.a
    public boolean a(Authorization.Request request) {
        return super.a(request, a.EnumC0095a.AUTO);
    }

    @Override // com.bytedance.sdk.open.douyin.a_.a
    public boolean a(a.C0097a c0097a) {
        return super.a(c0097a, a.EnumC0095a.AUTO);
    }
}

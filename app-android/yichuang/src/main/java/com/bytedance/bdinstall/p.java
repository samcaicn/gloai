package com.bytedance.bdinstall;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: DeviceTokenServiceImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
final class p extends a {
    private final Context a;
    private volatile r b;
    private volatile ai c;

    public p(ai aiVar, r rVar) {
        this.c = aiVar;
        this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(aiVar.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = rVar;
    }

    @Override // com.bytedance.bdinstall.o
    public void a(String str, r rVar) {
        SharedPreferences a;
        this.b = rVar;
        if (rVar != null && (a = rVar.a(this.c)) != null) {
            a.edit().putString("device_token", str).apply();
        }
        at.a(this.a).a(this.c.b(), "device_token", str);
    }

    @Override // com.bytedance.bdinstall.a
    public String b() {
        return this.b.a(this.a).getString("device_token", null);
    }
}

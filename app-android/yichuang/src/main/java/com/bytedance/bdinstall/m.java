package com.bytedance.bdinstall;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.bdinstall.at;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: CpDeviceTokenServiceImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
final class m extends a implements at.a {
    private volatile String a;

    public m(ai aiVar) {
        at.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(aiVar.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(aiVar.b(), "device_token", this);
    }

    @Override // com.bytedance.bdinstall.a
    public String b() {
        return this.a;
    }

    @Override // com.bytedance.bdinstall.o
    public void a(String str, r rVar) {
        this.a = str;
    }

    @Override // com.bytedance.bdinstall.at.a
    public void a(String str, String str2) {
        a(str, (r) null);
    }
}

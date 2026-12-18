package com.bytedance.bdinstall.b_;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.bdinstall.u;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: HeaderUpdateCallback.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d extends c<com.bytedance.bdinstall.b_.a_.a, u> implements a<com.bytedance.bdinstall.b_.a_.a> {
    @Override // com.bytedance.bdinstall.b_.a
    public /* synthetic */ void a(com.bytedance.bdinstall.b_.a_.a aVar) {
        a2((com.bytedance.bdinstall.b_.a_.a) ZeusTransformUtils.preCheckCast(aVar, com.bytedance.bdinstall.b_.a_.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public d(u uVar) {
        super((u) ZeusTransformUtils.wrapperContextForParams(uVar, u.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(com.bytedance.bdinstall.b_.a_.a aVar) {
        u uVar = (u) ZeusTransformUtils.preCheckCast(a(), u.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (uVar != null) {
            uVar.onHeaderUpdate(aVar.a());
        }
    }
}

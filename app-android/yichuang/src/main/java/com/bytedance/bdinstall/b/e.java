package com.bytedance.bdinstall.b;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.bdinstall.ac;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: InstallFinishCallback.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e extends c<com.bytedance.bdinstall.b.a.b, ac> implements a<com.bytedance.bdinstall.b.a.b> {
    @Override // com.bytedance.bdinstall.b.a
    public /* synthetic */ void a(com.bytedance.bdinstall.b.a.b bVar) {
        a2((com.bytedance.bdinstall.b.a.b) ZeusTransformUtils.preCheckCast(bVar, com.bytedance.bdinstall.b.a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public e(ac acVar) {
        super((ac) ZeusTransformUtils.wrapperContextForParams(acVar, ac.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(com.bytedance.bdinstall.b.a.b bVar) {
        ac acVar = (ac) ZeusTransformUtils.preCheckCast(a(), ac.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (acVar != null) {
            acVar.installFinished(bVar.a());
        }
    }
}

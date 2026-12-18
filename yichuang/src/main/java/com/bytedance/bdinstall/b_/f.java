package com.bytedance.bdinstall.b_;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.bdinstall.IOaidObserver;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: OaidCallback.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class f extends c<com.bytedance.bdinstall.b_.a_.d, IOaidObserver> implements a<com.bytedance.bdinstall.b_.a_.d> {
    @Override // com.bytedance.bdinstall.b_.a
    public /* synthetic */ void a(com.bytedance.bdinstall.b_.a_.d dVar) {
        a2((com.bytedance.bdinstall.b_.a_.d) ZeusTransformUtils.preCheckCast(dVar, com.bytedance.bdinstall.b_.a_.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public f(IOaidObserver iOaidObserver) {
        super((IOaidObserver) ZeusTransformUtils.wrapperContextForParams(iOaidObserver, IOaidObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(com.bytedance.bdinstall.b_.a_.d dVar) {
        IOaidObserver iOaidObserver = (IOaidObserver) ZeusTransformUtils.preCheckCast(a(), IOaidObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iOaidObserver != null) {
            iOaidObserver.onOaidLoaded(dVar.a());
        }
    }
}

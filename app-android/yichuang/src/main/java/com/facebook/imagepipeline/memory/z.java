package com.facebook.imagepipeline.memory;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: NativeMemoryChunkPool.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class z extends u {
    public z(com.facebook.common.f.d dVar, af afVar, ag agVar) {
        super((com.facebook.common.f.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.common.f.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), afVar, (ag) ZeusTransformUtils.wrapperContextForParams(agVar, ag.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.facebook.imagepipeline.memory.u
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public NativeMemoryChunk b(int i) {
        return new NativeMemoryChunk(i);
    }
}

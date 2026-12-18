package com.lynx.tasm.behavior.c_;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: UpdatePropsOperation.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class q extends f {
    private ReadableMap a;
    private final boolean b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(int i, boolean z, ReadableMap readableMap) {
        super(i, 4);
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = readableMap2;
        this.b = z;
    }

    @Override // com.lynx.tasm.behavior.c_.f, com.lynx.tasm.behavior.c_.m
    public void a(m mVar) {
        JavaOnlyMap javaOnlyMap = (JavaOnlyMap) ZeusTransformUtils.preCheckCast(((q) ZeusTransformUtils.preCheckCast(mVar, q.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a, JavaOnlyMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        javaOnlyMap.merge(this.a);
        this.a = javaOnlyMap;
    }

    @Override // com.lynx.tasm.behavior.c_.m
    public void a(com.lynx.tasm.behavior.m mVar) {
        int b = b();
        boolean z = this.b;
        ReadableMap readableMap = this.a;
        mVar.a(b, z, readableMap != null ? new com.lynx.tasm.behavior.q(readableMap) : null);
    }
}

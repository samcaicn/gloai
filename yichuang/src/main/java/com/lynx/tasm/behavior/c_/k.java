package com.lynx.tasm.behavior.c_;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.ReadableMap;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: SetKeyframesOperation.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class k extends h {
    private final ReadableMap a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(ReadableMap readableMap) {
        super(12);
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = readableMap2;
    }

    @Override // com.lynx.tasm.behavior.c_.m
    public void a(com.lynx.tasm.behavior.m mVar) {
        ((com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(mVar.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(this.a.getMap("keyframes"));
    }
}

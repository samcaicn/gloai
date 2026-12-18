package com.lynx.tasm.behavior.c_;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: CreateViewOperation.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class a extends n {
    Map<String, com.lynx.tasm.b_.a> a;
    private final String b;
    private final com.lynx.tasm.behavior.q c;
    private final boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(int i, String str, com.lynx.tasm.behavior.q qVar, Map<String, com.lynx.tasm.b_.a> map, boolean z) {
        super(i, 0);
        Map<String, com.lynx.tasm.b_.a> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c = qVar;
        this.a = map2;
        this.b = str;
        this.d = z;
    }

    @Override // com.lynx.tasm.behavior.c_.m
    public void a(com.lynx.tasm.behavior.m mVar) {
        mVar.a(b(), this.b, this.c, this.a, this.d);
    }
}

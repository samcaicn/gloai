package com.bytedance.sdk.component.a.b.a_.c_;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.component.a.b.ab;
import com.bytedance.sdk.component.a.b.u;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: RealResponseBody.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class h extends ab {
    private final String a;
    private final long b;
    private final com.bytedance.sdk.component.a.a.e c;

    public h(String str, long j, com.bytedance.sdk.component.a.a.e eVar) {
        com.bytedance.sdk.component.a.a.e eVar2 = (com.bytedance.sdk.component.a.a.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.sdk.component.a.a.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = str;
        this.b = j;
        this.c = eVar2;
    }

    @Override // com.bytedance.sdk.component.a.b.ab
    public u a() {
        String str = this.a;
        if (str != null) {
            return u.a(str);
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.a.b.ab
    public long b() {
        return this.b;
    }

    @Override // com.bytedance.sdk.component.a.b.ab
    public com.bytedance.sdk.component.a.a.e c() {
        return this.c;
    }
}

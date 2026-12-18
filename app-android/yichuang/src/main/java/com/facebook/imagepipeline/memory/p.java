package com.facebook.imagepipeline.memory;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: FlexByteArrayPool.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class p {
    final a a;
    private final com.facebook.common.g.c<byte[]> b;

    public p(com.facebook.common.f.d dVar, af afVar) {
        com.facebook.common.f.d dVar2 = (com.facebook.common.f.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.common.f.d_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.internal.h.a(afVar.g > 0);
        this.a = new a(dVar2, afVar, aa.a());
        this.b = new com.facebook.common.g.c<byte[]>() { // from class: com.facebook.imagepipeline.memory.p.1
            @Override // com.facebook.common.g.c
            public void a(byte[] bArr) {
                p.this.a(bArr);
            }
        };
    }

    public com.facebook.common.g.a<byte[]> a(int i) {
        return com.facebook.common.g.a.a(this.a.a(i), this.b);
    }

    public void a(byte[] bArr) {
        this.a.a((a) bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FlexByteArrayPool.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a extends q {
        public a(com.facebook.common.f.d dVar, af afVar, ag agVar) {
            super((com.facebook.common.f.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.common.f.d_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), afVar, (ag) ZeusTransformUtils.wrapperContextForParams(agVar, ag.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        @Override // com.facebook.imagepipeline.memory.a
        f<byte[]> g(int i) {
            return new ab(d(i), this.b.g, 0);
        }
    }
}

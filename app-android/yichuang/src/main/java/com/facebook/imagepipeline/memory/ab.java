package com.facebook.imagepipeline.memory;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedList;

/* compiled from: OOMSoftReferenceBucket.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class ab<V> extends f<V> {
    private LinkedList<com.facebook.common.g.b<V>> d;

    public ab(int i, int i2, int i3) {
        super(i, i2, i3, false);
        this.d = new LinkedList<>();
    }

    @Override // com.facebook.imagepipeline.memory.f
    public V d() {
        com.facebook.common.g.b<V> bVar = (com.facebook.common.g.b) ZeusTransformUtils.preCheckCast(this.c.poll(), com.facebook.common.g.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        V a = bVar.a();
        bVar.b();
        this.d.add(bVar);
        return a;
    }

    @Override // com.facebook.imagepipeline.memory.f
    void b(V v) {
        com.facebook.common.g.b bVar = (com.facebook.common.g.b) ZeusTransformUtils.preCheckCast(this.d.poll(), com.facebook.common.g.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bVar == null) {
            bVar = new com.facebook.common.g.b();
        }
        bVar.a(v);
        this.c.add(bVar);
    }
}

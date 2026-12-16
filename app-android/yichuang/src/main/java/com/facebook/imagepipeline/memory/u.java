package com.facebook.imagepipeline.memory;

import android.util.SparseIntArray;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.imagepipeline.memory.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: MemoryChunkPool.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class u extends a<t> {
    private final int[] g;

    @Override // com.facebook.imagepipeline.memory.a
    public int d(int i) {
        return i;
    }

    @Override // com.facebook.imagepipeline.memory.a
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public abstract t b(int i);

    @Override // com.facebook.imagepipeline.memory.a
    public /* synthetic */ void b(t tVar) {
        a((t) ZeusTransformUtils.preCheckCast(tVar, t.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.facebook.imagepipeline.memory.a
    public /* synthetic */ int c(t tVar) {
        return b2((t) ZeusTransformUtils.preCheckCast(tVar, t.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.facebook.imagepipeline.memory.a
    public /* synthetic */ boolean d(t tVar) {
        return c2((t) ZeusTransformUtils.preCheckCast(tVar, t.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public u(com.facebook.common.f.d dVar, af afVar, ag agVar) {
        super((com.facebook.common.f.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.common.f.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), afVar, (ag) ZeusTransformUtils.wrapperContextForParams(agVar, ag.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        SparseIntArray sparseIntArray = afVar.c;
        this.g = new int[sparseIntArray.size()];
        int i = 0;
        while (true) {
            int[] iArr = this.g;
            if (i < iArr.length) {
                iArr[i] = sparseIntArray.keyAt(i);
                i++;
            } else {
                a();
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int f() {
        return this.g[0];
    }

    public void a(t tVar) {
        t tVar2 = (t) ZeusTransformUtils.wrapperContextForParams(tVar, t.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.internal.h.a(tVar2);
        tVar2.close();
    }

    @Override // com.facebook.imagepipeline.memory.a
    public int c(int i) {
        if (i <= 0) {
            throw new a.b(Integer.valueOf(i));
        }
        for (int i2 : this.g) {
            if (i2 >= i) {
                return i2;
            }
        }
        return i;
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    public int b2(t tVar) {
        t tVar2 = (t) ZeusTransformUtils.wrapperContextForParams(tVar, t.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.internal.h.a(tVar2);
        return tVar2.b();
    }

    /* renamed from: c, reason: avoid collision after fix types in other method */
    public boolean c2(t tVar) {
        com.facebook.common.internal.h.a((t) ZeusTransformUtils.wrapperContextForParams(tVar, t.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        return !r3.a();
    }
}

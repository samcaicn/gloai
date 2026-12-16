package com.facebook.imagepipeline.memory;

import android.util.SparseIntArray;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.imagepipeline.memory.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: GenericByteArrayPool.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class q extends a<byte[]> implements com.facebook.common.f.a {
    private final int[] g;

    @Override // com.facebook.imagepipeline.memory.a
    public int d(int i) {
        return i;
    }

    public q(com.facebook.common.f.d dVar, af afVar, ag agVar) {
        super((com.facebook.common.f.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.common.f.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), afVar, (ag) ZeusTransformUtils.wrapperContextForParams(agVar, ag.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        SparseIntArray sparseIntArray = afVar.c;
        this.g = new int[sparseIntArray.size()];
        for (int i = 0; i < sparseIntArray.size(); i++) {
            this.g[i] = sparseIntArray.keyAt(i);
        }
        a();
    }

    @Override // com.facebook.imagepipeline.memory.a
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public byte[] b(int i) {
        return new byte[i];
    }

    @Override // com.facebook.imagepipeline.memory.a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(byte[] bArr) {
        com.facebook.common.internal.h.a(bArr);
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

    @Override // com.facebook.imagepipeline.memory.a
    /* renamed from: b, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public int c(byte[] bArr) {
        com.facebook.common.internal.h.a(bArr);
        return bArr.length;
    }
}

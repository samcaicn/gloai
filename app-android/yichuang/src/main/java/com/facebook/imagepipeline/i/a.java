package com.facebook.imagepipeline.i;

import android.graphics.BitmapFactory;
import androidx.core.util.Pools;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ArtDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a extends b {
    public a(com.facebook.imagepipeline.memory.d dVar, int i, Pools.SynchronizedPool synchronizedPool) {
        super((com.facebook.imagepipeline.memory.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.imagepipeline.memory.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i, synchronizedPool);
    }

    @Override // com.facebook.imagepipeline.i.b
    public int a(int i, int i2, BitmapFactory.Options options) {
        return com.facebook.imageutils.a.a(i, i2, options.inPreferredConfig);
    }
}

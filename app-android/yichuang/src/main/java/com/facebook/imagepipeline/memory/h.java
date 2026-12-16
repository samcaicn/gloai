package com.facebook.imagepipeline.memory;

import android.graphics.Bitmap;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.annotation.Nullable;

/* compiled from: BucketsBitmapPool.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class h extends a<Bitmap> implements d {
    @Override // com.facebook.imagepipeline.memory.a
    public int c(int i) {
        return i;
    }

    @Override // com.facebook.imagepipeline.memory.a
    public int d(int i) {
        return i;
    }

    @Override // com.facebook.imagepipeline.memory.a
    public /* synthetic */ void b(Bitmap bitmap) {
        a((Bitmap) ZeusTransformUtils.preCheckCast(bitmap, Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.facebook.imagepipeline.memory.a
    public /* synthetic */ int c(Bitmap bitmap) {
        return b2((Bitmap) ZeusTransformUtils.preCheckCast(bitmap, Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.facebook.imagepipeline.memory.a
    public /* synthetic */ boolean d(Bitmap bitmap) {
        return c2((Bitmap) ZeusTransformUtils.preCheckCast(bitmap, Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public h(com.facebook.common.f.d dVar, af afVar, ag agVar) {
        super((com.facebook.common.f.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.common.f.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), afVar, (ag) ZeusTransformUtils.wrapperContextForParams(agVar, ag.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        a();
    }

    @Override // com.facebook.imagepipeline.memory.a
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public Bitmap b(int i) {
        return Bitmap.createBitmap(1, (int) Math.ceil(i / 2.0d), Bitmap.Config.RGB_565);
    }

    public void a(Bitmap bitmap) {
        com.facebook.common.internal.h.a(bitmap);
        bitmap.recycle();
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    public int b2(Bitmap bitmap) {
        com.facebook.common.internal.h.a(bitmap);
        return bitmap.getAllocationByteCount();
    }

    /* renamed from: c, reason: avoid collision after fix types in other method */
    public boolean c2(Bitmap bitmap) {
        com.facebook.common.internal.h.a(bitmap);
        return !bitmap.isRecycled() && bitmap.isMutable();
    }

    @Override // com.facebook.imagepipeline.memory.a
    @Nullable
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Bitmap a(f<Bitmap> fVar) {
        Bitmap bitmap = (Bitmap) ZeusTransformUtils.preCheckCast(super.a((f) fVar), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bitmap != null) {
            bitmap.eraseColor(0);
        }
        return bitmap;
    }
}

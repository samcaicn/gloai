package com.facebook.imagepipeline.memory;

import android.graphics.Bitmap;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BitmapPoolBackend.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e extends s<Bitmap> {
    @Override // com.facebook.imagepipeline.memory.s, com.facebook.imagepipeline.memory.ac
    public /* synthetic */ void a(Object obj) {
        a((Bitmap) ZeusTransformUtils.preCheckCast(obj, Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.facebook.imagepipeline.memory.ac
    public /* synthetic */ int b(Object obj) {
        return b((Bitmap) ZeusTransformUtils.preCheckCast(obj, Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void a(Bitmap bitmap) {
        if (c(bitmap)) {
            super.a((e) bitmap);
        }
    }

    @Override // com.facebook.imagepipeline.memory.s, com.facebook.imagepipeline.memory.ac
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Bitmap b(int i) {
        Bitmap bitmap = (Bitmap) ZeusTransformUtils.preCheckCast(super.b(i), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bitmap == null || !c(bitmap)) {
            return null;
        }
        bitmap.eraseColor(0);
        return bitmap;
    }

    public int b(Bitmap bitmap) {
        return com.facebook.imageutils.a.a(bitmap);
    }

    public boolean c(Bitmap bitmap) {
        if (bitmap == null) {
            return false;
        }
        if (bitmap.isRecycled()) {
            com.facebook.common.d.a.d("BitmapPoolBackend", "Cannot reuse a recycled bitmap: %s", bitmap);
            return false;
        }
        if (bitmap.isMutable()) {
            return true;
        }
        com.facebook.common.d.a.d("BitmapPoolBackend", "Cannot reuse an immutable bitmap: %s", bitmap);
        return false;
    }
}

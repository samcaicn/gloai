package com.facebook.imagepipeline.memory;

import android.graphics.Bitmap;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: DummyBitmapPool.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class o implements d {
    @Override // com.facebook.common.f.c
    public void a(com.facebook.common.f.b bVar) {
    }

    @Override // com.facebook.common.f.f, com.facebook.common.g.c
    public /* synthetic */ void a(Object obj) {
        a((Bitmap) ZeusTransformUtils.preCheckCast(obj, Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.facebook.common.f.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Bitmap a(int i) {
        return Bitmap.createBitmap(1, (int) Math.ceil(i / 2.0d), Bitmap.Config.RGB_565);
    }

    public void a(Bitmap bitmap) {
        bitmap.recycle();
    }
}

package com.facebook.imagepipeline.i;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.common.f.h_;
import com.facebook.imagepipeline.memory.p;
import com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: KitKatPurgeableDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d extends DalvikPurgeableDecoder {
    private final p b;

    public d(p pVar) {
        this.b = pVar;
    }

    @Override // com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder
    public Bitmap a(com.facebook.common.g.a<h> aVar, BitmapFactory.Options options) {
        h hVar = (h) ZeusTransformUtils.preCheckCast(aVar.a(), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int a = hVar.a();
        com.facebook.common.g.a<byte[]> a2 = this.b.a(a);
        try {
            byte[] a3 = a2.a();
            hVar.a(0, a3, 0, a);
            return (Bitmap) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(BitmapFactory.decodeByteArray(a3, 0, a, options), "BitmapFactory returned null"), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } finally {
            com.facebook.common.g.a.c(a2);
        }
    }

    @Override // com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder
    public Bitmap a(com.facebook.common.g.a<h> aVar, int i, BitmapFactory.Options options) {
        byte[] bArr = a(aVar, i) ? null : a;
        h hVar = (h) ZeusTransformUtils.preCheckCast(aVar.a(), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.internal.h.a(i <= hVar.a());
        int i2 = i + 2;
        com.facebook.common.g.a<byte[]> a = this.b.a(i2);
        try {
            byte[] a2 = a.a();
            hVar.a(0, a2, 0, i);
            if (bArr != null) {
                a(a2, i);
                i = i2;
            }
            return (Bitmap) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(BitmapFactory.decodeByteArray(a2, 0, i, options), "BitmapFactory returned null"), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } finally {
            com.facebook.common.g.a.c(a);
        }
    }

    private static void a(byte[] bArr, int i) {
        bArr[i] = -1;
        bArr[i + 1] = -39;
    }
}

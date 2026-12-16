package com.facebook.imagepipeline.b;

import android.graphics.Bitmap;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: SimpleBitmapReleaser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class g implements com.facebook.common.g.c<Bitmap> {
    private static g a;

    @Override // com.facebook.common.g.c
    public /* synthetic */ void a(Bitmap bitmap) {
        a2((Bitmap) ZeusTransformUtils.preCheckCast(bitmap, Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static g a() {
        if (a == null) {
            a = new g();
        }
        return a;
    }

    private g() {
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(Bitmap bitmap) {
        bitmap.recycle();
    }
}

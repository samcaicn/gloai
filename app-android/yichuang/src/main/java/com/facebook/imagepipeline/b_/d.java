package com.facebook.imagepipeline.b_;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.common.f.h_;
import com.facebook.imagepipeline.memory.ae;
import com.facebook.imagepipeline.memory.p;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: HoneycombBitmapCreator.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d implements com.facebook.common.k.a {
    private final b a;
    private final p b;

    public d(ae aeVar) {
        this.b = aeVar.c();
        this.a = new b(aeVar.f());
    }

    @Override // com.facebook.common.k.a
    public Bitmap a(int i, int i2, Bitmap.Config config) {
        com.facebook.imagepipeline.g.e eVar;
        com.facebook.common.g.a<h> a = this.a.a((short) i, (short) i2);
        com.facebook.common.g.a<byte[]> aVar = null;
        try {
            eVar = new com.facebook.imagepipeline.g.e(a);
            try {
                eVar.a(com.facebook.d.b.a);
                BitmapFactory.Options a2 = a(eVar.q(), config);
                int a3 = ((h) ZeusTransformUtils.preCheckCast(a.a(), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
                h hVar = (h) ZeusTransformUtils.preCheckCast(a.a(), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                aVar = this.b.a(a3 + 2);
                byte[] a4 = aVar.a();
                hVar.a(0, a4, 0, a3);
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(a4, 0, a3, a2);
                decodeByteArray.setHasAlpha(true);
                decodeByteArray.eraseColor(0);
                com.facebook.common.g.a.c(aVar);
                com.facebook.imagepipeline.g.e.d(eVar);
                com.facebook.common.g.a.c(a);
                return decodeByteArray;
            } catch (Throwable th) {
                th = th;
                com.facebook.common.g.a.c(aVar);
                com.facebook.imagepipeline.g.e.d(eVar);
                com.facebook.common.g.a.c(a);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            eVar = null;
        }
    }

    private static BitmapFactory.Options a(int i, Bitmap.Config config) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDither = true;
        options.inPreferredConfig = config;
        options.inPurgeable = true;
        options.inInputShareable = true;
        options.inSampleSize = i;
        if (Build.VERSION.SDK_INT >= 11) {
            options.inMutable = true;
        }
        return options;
    }
}

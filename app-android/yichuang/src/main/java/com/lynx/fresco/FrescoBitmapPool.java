package com.lynx.fresco;

import android.graphics.Bitmap;
import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.imagepipeline.core.l;
import com.lynx.tasm.base.LLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class FrescoBitmapPool extends com.lynx.b.a {
    @Override // com.lynx.b.a
    public com.lynx.d.b<Bitmap> require(int i, int i2, Bitmap.Config config) {
        try {
            final com.facebook.common.g.a<Bitmap> b = l.a().k().b(i, i2, config);
            Bitmap bitmap = (Bitmap) ZeusTransformUtils.preCheckCast(b.a(), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (bitmap == null) {
                LLog.d("Image", "maybe oom " + Log.getStackTraceString(new OutOfMemoryError()));
                return null;
            }
            return new com.lynx.d.b<>(bitmap, new com.lynx.d.a<Bitmap>() { // from class: com.lynx.fresco.FrescoBitmapPool.1
                @Override // com.lynx.d.a
                public /* synthetic */ void a(Bitmap bitmap2) {
                    a2((Bitmap) ZeusTransformUtils.preCheckCast(bitmap2, Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }

                /* renamed from: a, reason: avoid collision after fix types in other method */
                public void a2(Bitmap bitmap2) {
                    b.close();
                }
            });
        } catch (Throwable th) {
            LLog.d("Image", "maybe oom: " + i + "x" + i2 + ", " + Log.getStackTraceString(new RuntimeException(th)));
            return null;
        }
    }
}

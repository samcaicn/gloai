package com.lynx.fresco;

import android.graphics.Bitmap;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.b.d;
import com.lynx.tasm.base.LLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class FrescoImageConverter implements d {
    @Override // com.lynx.b.d
    public com.lynx.d.b<Bitmap> convert(Object obj) {
        if (!ZeusTransformUtils.instanceOf(obj, com.facebook.common.g.a.class)) {
            StringBuilder sb = new StringBuilder();
            sb.append("unknown class type:");
            sb.append(obj == null ? "null" : obj.getClass().getName());
            LLog.d("Image", sb.toString());
            return null;
        }
        final com.facebook.common.g.a aVar = (com.facebook.common.g.a) ZeusTransformUtils.preCheckCast(obj, com.facebook.common.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Bitmap bitmap = (Bitmap) ZeusTransformUtils.preCheckCast(aVar.a(), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bitmap == null) {
            LLog.d("Image", "convert failed, bitmap null");
            return null;
        }
        return new com.lynx.d.b<>(bitmap, new com.lynx.d.a<Bitmap>() { // from class: com.lynx.fresco.FrescoImageConverter.1
            @Override // com.lynx.d.a
            public /* synthetic */ void a(Bitmap bitmap2) {
                a2((Bitmap) ZeusTransformUtils.preCheckCast(bitmap2, Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public void a2(Bitmap bitmap2) {
                aVar.close();
            }
        });
    }
}

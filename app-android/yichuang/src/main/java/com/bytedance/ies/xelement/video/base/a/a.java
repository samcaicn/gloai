package com.bytedance.ies.xelement.video.base.a;

import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.drawee.backends.pipeline.e;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.common.d;
import com.facebook.imagepipeline.k.c;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: FrescoHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    public static void a(com.bytedance.ies.xelement.video.base.b.a aVar, String str) {
        a(aVar, str, -1, -1);
    }

    public static void a(com.bytedance.ies.xelement.video.base.b.a aVar, String str, int i, int i2) {
        a(aVar, str, i, i2, Bitmap.Config.ARGB_8888);
    }

    public static void a(com.bytedance.ies.xelement.video.base.b.a aVar, String str, int i, int i2, Bitmap.Config config) {
        a((SimpleDraweeView) aVar, str, i, i2, config);
    }

    public static void a(SimpleDraweeView simpleDraweeView, String str, int i, int i2, Bitmap.Config config) {
        if (simpleDraweeView == null || TextUtils.isEmpty(str)) {
            return;
        }
        d dVar = null;
        if (i > 0 && i2 > 0) {
            dVar = new d(i, i2);
        }
        c a = c.a(Uri.parse(str));
        if (dVar != null) {
            a.a(dVar);
        }
        if (config != null) {
            com.facebook.imagepipeline.common.c cVar = new com.facebook.imagepipeline.common.c();
            cVar.a(config);
            a.a(new com.facebook.imagepipeline.common.b(cVar));
        }
        simpleDraweeView.setController(((e) ZeusTransformUtils.preCheckCast(((e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().b(simpleDraweeView.getController()), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b((e) a.s()), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).o());
    }
}

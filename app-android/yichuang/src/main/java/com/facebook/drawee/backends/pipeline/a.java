package com.facebook.drawee.backends.pipeline;

import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.drawee.d.i;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.annotation.Nullable;

/* compiled from: DefaultDrawableFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a implements com.facebook.imagepipeline.f.a {
    private final Resources a;

    @Nullable
    private final com.facebook.imagepipeline.f.a b;

    @Override // com.facebook.imagepipeline.f.a
    public boolean a(com.facebook.imagepipeline.g.c cVar) {
        return true;
    }

    public a(Resources resources, @Nullable com.facebook.imagepipeline.f.a aVar) {
        com.facebook.imagepipeline.f.a aVar2 = (com.facebook.imagepipeline.f.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.imagepipeline.f.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = resources;
        this.b = aVar2;
    }

    @Override // com.facebook.imagepipeline.f.a
    @Nullable
    public Drawable b(com.facebook.imagepipeline.g.c cVar) {
        try {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a("DefaultDrawableFactory#createDrawable");
            }
            if (ZeusTransformUtils.instanceOf(cVar, com.facebook.imagepipeline.g.d.class)) {
                com.facebook.imagepipeline.g.d dVar = (com.facebook.imagepipeline.g.d) ZeusTransformUtils.preCheckCast(cVar, com.facebook.imagepipeline.g.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                BitmapDrawable bitmapDrawable = new BitmapDrawable(this.a, dVar.f());
                if (!a(dVar) && !b(dVar)) {
                    return bitmapDrawable;
                }
                i iVar = new i(bitmapDrawable, dVar.k(), dVar.l());
                if (com.facebook.imagepipeline.l.b.b()) {
                    com.facebook.imagepipeline.l.b.a();
                }
                return iVar;
            }
            com.facebook.imagepipeline.f.a aVar = this.b;
            if (aVar == null || !aVar.a(cVar)) {
                if (com.facebook.imagepipeline.l.b.b()) {
                    com.facebook.imagepipeline.l.b.a();
                }
                return null;
            }
            Drawable b = this.b.b(cVar);
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
            }
            return b;
        } finally {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
            }
        }
    }

    private static boolean a(com.facebook.imagepipeline.g.d dVar) {
        return (dVar.k() == 0 || dVar.k() == -1) ? false : true;
    }

    private static boolean b(com.facebook.imagepipeline.g.d dVar) {
        return (dVar.l() == 1 || dVar.l() == 0) ? false : true;
    }
}

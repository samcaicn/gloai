package com.facebook.drawee.e;

import android.content.res.Resources;
import android.graphics.PointF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Build;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.common.internal.h;
import com.facebook.drawee.d.g;
import com.facebook.drawee.d.j;
import com.facebook.drawee.d.k;
import com.facebook.drawee.d.l;
import com.facebook.drawee.d.m;
import com.facebook.drawee.d.o;
import com.facebook.drawee.d.p;
import com.facebook.drawee.d.q;
import com.facebook.drawee.e.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.annotation.Nullable;

/* compiled from: WrappingUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class f {
    private static final Drawable a = new ColorDrawable(0);

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    public static Drawable a(@Nullable Drawable drawable, @Nullable q.b bVar) {
        return a(drawable, (q.b) ZeusTransformUtils.wrapperContextForParams(bVar, q.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (PointF) null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    public static Drawable a(@Nullable Drawable drawable, @Nullable q.b bVar, @Nullable PointF pointF) {
        q.b bVar2 = (q.b) ZeusTransformUtils.wrapperContextForParams(bVar, q.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a("WrappingUtils#maybeWrapWithScaleType");
        }
        if (drawable == null || bVar2 == null) {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
            }
            return drawable;
        }
        p pVar = new p(drawable, bVar2);
        if (pointF != null) {
            pVar.a(pointF);
        }
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a();
        }
        return pVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static p a(com.facebook.drawee.d.c cVar, q.b bVar) {
        com.facebook.drawee.d.c cVar2 = (com.facebook.drawee.d.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.drawee.d.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Drawable a2 = a(cVar2.a(a), (q.b) ZeusTransformUtils.wrapperContextForParams(bVar, q.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        cVar2.a(a2);
        h.a(a2, "Parent has no child drawable!");
        return (p) ZeusTransformUtils.preCheckCast(a2, p.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(com.facebook.drawee.d.c cVar, @Nullable e eVar) {
        com.facebook.drawee.d.c cVar2 = (com.facebook.drawee.d.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.drawee.d.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Drawable a2 = cVar2.a();
        if (eVar != null && eVar.c() == e.a.OVERLAY_COLOR) {
            if (ZeusTransformUtils.instanceOf(a2, m.class)) {
                m mVar = (m) ZeusTransformUtils.preCheckCast(a2, m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                a((j) mVar, eVar);
                mVar.a(eVar.d());
                return;
            }
            cVar2.a(a(cVar2.a(a), eVar));
            return;
        }
        if (ZeusTransformUtils.instanceOf(a2, m.class)) {
            m mVar2 = (m) ZeusTransformUtils.preCheckCast(a2, m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Drawable drawable = a;
            cVar2.a(mVar2.b(drawable));
            drawable.setCallback(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(com.facebook.drawee.d.c cVar, @Nullable e eVar, Resources resources) {
        com.facebook.drawee.d.c a2 = a((com.facebook.drawee.d.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.drawee.d.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        Drawable a3 = a2.a();
        if (eVar != null && eVar.c() == e.a.BITMAP_ONLY) {
            if (ZeusTransformUtils.instanceOf(a3, j.class)) {
                a((j) ZeusTransformUtils.preCheckCast(a3, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), eVar);
                return;
            } else {
                if (a3 != null) {
                    a2.a(a);
                    a2.a(b(a3, eVar, resources));
                    return;
                }
                return;
            }
        }
        if (ZeusTransformUtils.instanceOf(a3, j.class)) {
            a((j) ZeusTransformUtils.preCheckCast(a3, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Drawable a(@Nullable Drawable drawable, @Nullable e eVar) {
        try {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a("WrappingUtils#maybeWrapWithRoundedOverlayColor");
            }
            if (drawable != null && eVar != null && eVar.c() == e.a.OVERLAY_COLOR) {
                m mVar = new m(drawable);
                a((j) mVar, eVar);
                mVar.a(eVar.d());
                return mVar;
            }
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
            }
            return drawable;
        } finally {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Drawable a(@Nullable Drawable drawable, @Nullable e eVar, Resources resources) {
        try {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a("WrappingUtils#maybeApplyLeafRounding");
            }
            if (drawable != null && eVar != null && eVar.c() == e.a.BITMAP_ONLY) {
                if (ZeusTransformUtils.instanceOf(drawable, g.class)) {
                    com.facebook.drawee.d.c a2 = a((g) ZeusTransformUtils.preCheckCast(drawable, g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    a2.a(b(a2.a(a), eVar, resources));
                    return drawable;
                }
                Drawable b = b(drawable, eVar, resources);
                if (com.facebook.imagepipeline.l.b.b()) {
                    com.facebook.imagepipeline.l.b.a();
                }
                return b;
            }
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
            }
            return drawable;
        } finally {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
            }
        }
    }

    private static Drawable b(Drawable drawable, e eVar, Resources resources) {
        if (ZeusTransformUtils.instanceOf(drawable, BitmapDrawable.class)) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) ZeusTransformUtils.preCheckCast(drawable, BitmapDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            k kVar = new k(resources, bitmapDrawable.getBitmap(), bitmapDrawable.getPaint());
            a((j) kVar, eVar);
            return kVar;
        }
        if (ZeusTransformUtils.instanceOf(drawable, NinePatchDrawable.class)) {
            o oVar = new o((NinePatchDrawable) ZeusTransformUtils.preCheckCast(drawable, NinePatchDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            a((j) oVar, eVar);
            return oVar;
        }
        if (ZeusTransformUtils.instanceOf(drawable, ColorDrawable.class) && Build.VERSION.SDK_INT >= 11) {
            l a2 = l.a((ColorDrawable) ZeusTransformUtils.preCheckCast(drawable, ColorDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            a((j) a2, eVar);
            return a2;
        }
        com.facebook.common.d.a.b("WrappingUtils", "Don't know how to round that drawable: %s", drawable);
        return drawable;
    }

    static void a(j jVar, e eVar) {
        j jVar2 = (j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        jVar2.a(eVar.a());
        jVar2.a(eVar.b());
        jVar2.a(eVar.f(), eVar.e());
        jVar2.b(eVar.g());
        jVar2.b(eVar.h());
    }

    static void a(j jVar) {
        j jVar2 = (j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        jVar2.a(false);
        jVar2.a(0.0f);
        jVar2.a(0, 0.0f);
        jVar2.b(0.0f);
        jVar2.b(false);
    }

    static com.facebook.drawee.d.c a(com.facebook.drawee.d.c cVar) {
        com.facebook.drawee.d.c cVar2;
        Object wrapperContextForParams = ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.drawee.d.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        while (true) {
            cVar2 = (com.facebook.drawee.d.c) wrapperContextForParams;
            Drawable a2 = cVar2.a();
            if (a2 == cVar2 || !ZeusTransformUtils.instanceOf(a2, com.facebook.drawee.d.c.class)) {
                break;
            }
            wrapperContextForParams = ZeusTransformUtils.preCheckCast(a2, com.facebook.drawee.d.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return cVar2;
    }
}

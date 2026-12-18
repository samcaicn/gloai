package com.facebook.drawee.backends.pipeline;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.common.internal.k;
import com.facebook.drawee.b.h;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.core.i;
import com.facebook.imagepipeline.core.l;
import com.fackbook.drawee.DefaultDraweeConfig;
import com.fackbook.imagepipeline.DefaultImagepipelineConfig;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import javax.annotation.Nullable;

/* compiled from: Fresco.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c {
    private static final Class<?> a = c.class;
    private static f b;
    private static h c;
    private static volatile boolean d;
    private static boolean e;

    static {
        d = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(DefaultImagepipelineConfig.b.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null;
        e = true;
    }

    private c() {
    }

    public static void a(Context context, @Nullable i iVar) {
        a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), iVar, null);
    }

    public static void a(Context context, @Nullable i iVar, @Nullable b bVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a("Fresco#initialize");
        }
        if (d) {
            com.facebook.common.d.a_.c(a, "Fresco has already been initialized! `Fresco.initialize(...)` should only be called 1 single time to avoid memory leaks!");
            if (!e) {
                if (com.facebook.imagepipeline.l.b.b()) {
                    com.facebook.imagepipeline.l.b.a();
                    return;
                }
                return;
            }
        } else {
            d = true;
        }
        try {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a("Fresco.initialize->SoLoader.init");
            }
            com.facebook.imageutils.b.a(context2);
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
            }
        } catch (IOException e2) {
            com.facebook.common.d.a_.a(a, e2, "Could not initialize SoLoader", new Object[0]);
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
            }
        }
        Context context3 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iVar == null) {
            l.a(context3);
        } else {
            l.a(iVar);
        }
        a(context3, bVar);
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a();
        }
    }

    private static void a(Context context, @Nullable b bVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a("Fresco.initializeDrawee");
        }
        h hVar = new h(context2, bVar) { // from class: com.facebook.drawee.backends.pipeline.c.1
            final /* synthetic */ Context a;
            final /* synthetic */ b b;
            private volatile f c = null;

            {
                this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context2, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.b = bVar;
            }

            @Override // com.facebook.drawee.b.h
            public k<? extends com.facebook.drawee.b.b> a() {
                if (this.c == null) {
                    synchronized (this) {
                        if (this.c == null) {
                            this.c = new f(this.a, this.b);
                        }
                    }
                }
                return this.c;
            }
        };
        c = hVar;
        SimpleDraweeView.initialize(hVar);
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a();
        }
    }

    private static void e() {
        h hVar;
        if (b == null && DefaultDraweeConfig.b.a() != null) {
            b = (f) ZeusTransformUtils.preCheckCast(DefaultDraweeConfig.b.a(), glide.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (b != null || (hVar = c) == null) {
            return;
        }
        b = (f) ZeusTransformUtils.preCheckCast(hVar.a(), glide.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static e a() {
        e();
        return b.get();
    }

    public static l b() {
        return l.a();
    }

    public static com.facebook.imagepipeline.core.h c() {
        return b().j();
    }

    public static boolean d() {
        return d;
    }
}

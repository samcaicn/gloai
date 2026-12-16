package com.bytedance.lighten.loader;

import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: FrescoBareImageLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class k {

    /* compiled from: FrescoBareImageLoader.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface b {
        void a(b bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(ImageView imageView, com.bytedance.lighten.a.r rVar) {
        if (imageView == null || rVar == null) {
            return;
        }
        Object a2 = com.bytedance.lighten.a.d.a.a(imageView);
        com.facebook.imagepipeline.k.b[] bVarArr = null;
        com.facebook.drawee.view.b bVar = ZeusTransformUtils.instanceOf(a2, com.facebook.drawee.view.b.class) ? (com.facebook.drawee.view.b) ZeusTransformUtils.preCheckCast(a2, com.facebook.drawee.view.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null;
        c cVar = new c();
        cVar.a(rVar);
        if (bVar == null) {
            bVar = com.facebook.drawee.view.b.a(null, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(imageView.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            a aVar = new a(bVar);
            bVar.a((com.facebook.drawee.view.b) b(imageView, rVar));
            if (rVar.J() != null && !rVar.J().b()) {
                bVarArr = p.a(rVar);
            } else if (rVar.a() != null) {
                bVarArr = new com.facebook.imagepipeline.k.b[]{p.a(rVar, rVar.a())};
            }
            if (bVarArr == null || bVarArr.length == 0) {
                return;
            }
            bVar.a(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().c(rVar.b()), com.facebook.drawee.backends.pipeline.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a((com.facebook.drawee.b.e) cVar), com.facebook.drawee.backends.pipeline.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(bVar.e()), com.facebook.drawee.backends.pipeline.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a((Object[]) bVarArr), com.facebook.drawee.backends.pipeline.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(false), com.facebook.drawee.backends.pipeline.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(rVar.F() > 0), com.facebook.drawee.backends.pipeline.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).o());
            if (ZeusTransformUtils.instanceOf(imageView, b.class)) {
                ((b) ZeusTransformUtils.preCheckCast(imageView, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(aVar);
            }
            if (a(imageView)) {
                aVar.onViewAttachedToWindow(imageView);
            }
            imageView.addOnAttachStateChangeListener(aVar);
            imageView.setOnTouchListener(aVar);
            com.bytedance.lighten.a.d.a.a(imageView, bVar);
        } else {
            bVar.d();
            bVar.a((com.facebook.drawee.view.b) b(imageView, rVar));
            if (rVar.J() != null && !rVar.J().b()) {
                bVarArr = p.a(rVar);
            } else if (rVar.a() != null) {
                bVarArr = new com.facebook.imagepipeline.k.b[]{p.a(rVar, rVar.a())};
            }
            if (bVarArr == null || bVarArr.length == 0) {
                return;
            }
            bVar.a(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().c(rVar.b()), com.facebook.drawee.backends.pipeline.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a((com.facebook.drawee.b.e) cVar), com.facebook.drawee.backends.pipeline.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a((Object[]) bVarArr), com.facebook.drawee.backends.pipeline.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(bVar.e()), com.facebook.drawee.backends.pipeline.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(false), com.facebook.drawee.backends.pipeline.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(rVar.F() > 0), com.facebook.drawee.backends.pipeline.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).o());
            bVar.b();
        }
        imageView.setImageDrawable(bVar.h());
    }

    private static com.facebook.drawee.e.a b(ImageView imageView, com.bytedance.lighten.a.r rVar) {
        if (imageView == null || rVar == null) {
            return null;
        }
        com.facebook.drawee.e.e eVar = new com.facebook.drawee.e.e();
        if (rVar.p() != null) {
            eVar = p.a(eVar, rVar.p());
        }
        com.facebook.drawee.e.b a2 = new com.facebook.drawee.e.b(ZeusTransformUtils.getResources(imageView, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).e(rVar.m()).a(eVar);
        if (rVar.o() != null) {
            a2.e(v.a(rVar.o()));
        }
        if (rVar.j() > 0) {
            a2.b(rVar.j());
            if (rVar.D() != null) {
                a2.a(v.a(rVar.D()));
            }
        } else if (rVar.k() != null) {
            a2.a(rVar.k());
        }
        if (rVar.l() > 0) {
            a2.d(rVar.l());
            if (rVar.E() != null) {
                a2.c(v.a(rVar.E()));
            }
        }
        if (rVar.F() > 0) {
            a2.c(rVar.F());
            if (rVar.G() != null) {
                a2.b(v.a(rVar.G()));
            }
        }
        if (rVar.i() > 0) {
            a2.a(rVar.i());
        }
        return a2.r();
    }

    private static boolean a(View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            return view.isAttachedToWindow();
        }
        return view.getWindowToken() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FrescoBareImageLoader.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a implements View.OnAttachStateChangeListener, View.OnTouchListener, b {
        com.facebook.drawee.view.b<com.facebook.drawee.g.b> a;

        @Override // com.bytedance.lighten.loader.k.b
        public void a(b bVar) {
        }

        public a(com.facebook.drawee.view.b<com.facebook.drawee.g.b> bVar) {
            this.a = bVar;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            com.facebook.drawee.view.b<com.facebook.drawee.g.b> bVar = this.a;
            if (bVar != null) {
                bVar.b();
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            com.facebook.drawee.view.b<com.facebook.drawee.g.b> bVar = this.a;
            if (bVar != null) {
                bVar.d();
            }
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            com.facebook.drawee.view.b<com.facebook.drawee.g.b> bVar = this.a;
            return bVar != null && bVar.a(motionEvent);
        }
    }
}

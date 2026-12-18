package com.bytedance.lighten.loader;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.lighten.a.e;
import com.facebook.drawee.d.q;
import com.facebook.drawee.e.e;
import com.facebook.drawee.view.SimpleDraweeView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class SmartImageView extends SimpleDraweeView implements com.bytedance.lighten.a.j, com.bytedance.lighten.a.k {
    private WeakReference<com.bytedance.lighten.a.c_.a> a;
    private c b;
    private com.bytedance.lighten.a.r c;
    private String d;
    private com.facebook.common.g.a<Bitmap> e;
    private boolean f;
    private boolean g;

    public void a() {
    }

    public com.bytedance.lighten.a.j getSmartHierarchy() {
        return this;
    }

    public SmartImageView(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        a();
    }

    public void a(com.bytedance.lighten.a.r rVar) {
        this.c = rVar;
        if (rVar.B()) {
            if (rVar.J() != null && !rVar.J().b()) {
                this.d = (String) ZeusTransformUtils.preCheckCast(rVar.J().a().get(0), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            } else {
                this.d = rVar.a().toString();
            }
            d();
        }
        if (rVar.J() != null && !rVar.J().b()) {
            setController(p.a(rVar));
        } else {
            setController(p.a(rVar, rVar.a()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getAnimPreviewFrameCacheKey() {
        return this.d;
    }

    private void d() {
        ((com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(getHierarchy(), com.facebook.drawee.e.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).e((Drawable) null);
        com.facebook.common.g.a<Bitmap> a = a.b().a(this.d);
        this.e = a;
        if (a == null || !a.d()) {
            return;
        }
        Bitmap bitmap = (Bitmap) ZeusTransformUtils.preCheckCast(this.e.a(), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!bitmap.isRecycled()) {
            ((com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(getHierarchy(), com.facebook.drawee.e.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).e(new com.facebook.drawee.d.p(new BitmapDrawable(bitmap), q.b.g));
        } else {
            ((com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(getHierarchy(), com.facebook.drawee.e.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).e((Drawable) null);
        }
    }

    public void setAnimationListener(com.bytedance.lighten.a.c_.a aVar) {
        this.a = new WeakReference<>((com.bytedance.lighten.a.c_.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.lighten.a.c_.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void b() {
        c cVar;
        Animatable r;
        if (getController() == null || (cVar = this.b) == null || !this.f || !cVar.a() || !this.g || (r = getController().r()) == null || r.isRunning()) {
            return;
        }
        r.start();
        WeakReference<com.bytedance.lighten.a.c_.a> weakReference = this.a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        ((com.bytedance.lighten.a.c_.a) ZeusTransformUtils.preCheckCast(this.a.get(), com.bytedance.lighten.a.c_.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
    }

    public void c() {
        Animatable r;
        if (getController() == null || (r = getController().r()) == null || !r.isRunning()) {
            return;
        }
        r.stop();
        WeakReference<com.bytedance.lighten.a.c_.a> weakReference = this.a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        ((com.bytedance.lighten.a.c_.a) ZeusTransformUtils.preCheckCast(this.a.get(), com.bytedance.lighten.a.c_.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b();
    }

    public void setAttached(boolean z) {
        this.f = z;
    }

    public void setUserVisibleHint(boolean z) {
        this.g = z;
    }

    private void setController(com.facebook.imagepipeline.k.b[] bVarArr) {
        if (bVarArr.length == 0) {
            return;
        }
        com.facebook.drawee.backends.pipeline.e eVar = (com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().b(getController()), com.facebook.drawee.backends.pipeline.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c(this.c.b()), com.facebook.drawee.backends.pipeline.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(this.c.F() > 0), com.facebook.drawee.backends.pipeline.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a((Object) this.c.t()), com.facebook.drawee.backends.pipeline.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a((Object[]) bVarArr), com.facebook.drawee.backends.pipeline.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!TextUtils.isEmpty(this.c.t())) {
            eVar.a((Object) this.c.t());
        }
        c cVar = this.b;
        if (cVar != null) {
            cVar.a(this.c);
            eVar.a((com.facebook.drawee.b.e) this.b);
        } else {
            c cVar2 = new c();
            this.b = cVar2;
            cVar2.a(this.c);
            eVar.a((com.facebook.drawee.b.e) this.b);
        }
        setController(eVar.o());
    }

    private void setController(com.facebook.imagepipeline.k.b bVar) {
        com.facebook.drawee.backends.pipeline.e eVar = (com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().b(getController()), com.facebook.drawee.backends.pipeline.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c(this.c.b()), com.facebook.drawee.backends.pipeline.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(this.c.F() > 0), com.facebook.drawee.backends.pipeline.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b((com.facebook.drawee.backends.pipeline.e) bVar), com.facebook.drawee.backends.pipeline.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!TextUtils.isEmpty(this.c.t())) {
            eVar.a((Object) this.c.t());
        }
        c cVar = this.b;
        if (cVar != null) {
            cVar.a(this.c);
            eVar.a((com.facebook.drawee.b.e) this.b);
        } else {
            c cVar2 = new c();
            this.b = cVar2;
            cVar2.a(this.c);
            eVar.a((com.facebook.drawee.b.e) this.b);
        }
        setController(eVar.o());
    }

    public void setImageDisplayListener(com.bytedance.lighten.a.c_.i iVar) {
        com.bytedance.lighten.a.c_.i iVar2 = (com.bytedance.lighten.a.c_.i) ZeusTransformUtils.wrapperContextForParams(iVar, com.bytedance.lighten.a.c_.i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        c cVar = this.b;
        if (cVar != null) {
            cVar.a(iVar2);
        }
    }

    public void setPlaceholderImage(int i) {
        if (i > 0) {
            ((com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(getHierarchy(), com.facebook.drawee.e.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(i);
        }
    }

    public void setPlaceholderImage(Drawable drawable) {
        ((com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(getHierarchy(), com.facebook.drawee.e.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(drawable);
    }

    public void setActualImageScaleType(com.bytedance.lighten.a.t tVar) {
        if (tVar != null) {
            ((com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(getHierarchy(), com.facebook.drawee.e.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(v.a(tVar));
        }
    }

    public void setCircleOptions(com.bytedance.lighten.a.e eVar) {
        com.facebook.drawee.e.e eVar2;
        if (eVar == null) {
            return;
        }
        if (((com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(getHierarchy(), com.facebook.drawee.e.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c() != null) {
            eVar2 = ((com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(getHierarchy(), com.facebook.drawee.e.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c();
        } else {
            eVar2 = new com.facebook.drawee.e.e();
        }
        if (eVar.h() != null) {
            e.b h = eVar.h();
            eVar2.a(h.a(), h.b(), h.c(), h.d());
        }
        eVar2.a(eVar.b());
        eVar2.a(eVar.f());
        eVar2.c(eVar.c());
        eVar2.b(eVar.d());
        eVar2.a(eVar.e());
        eVar2.d(eVar.g());
        eVar2.a(x.a(eVar.i()));
        if (eVar.i() != null) {
            if (eVar.i() == e.c.OVERLAY_COLOR) {
                eVar2.a(e.a.OVERLAY_COLOR);
            } else {
                eVar2.a(e.a.BITMAP_ONLY);
            }
        }
        ((com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(getHierarchy(), com.facebook.drawee.e.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(eVar2);
    }
}

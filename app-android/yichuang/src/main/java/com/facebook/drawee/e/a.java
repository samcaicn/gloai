package com.facebook.drawee.e;

import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PointF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.drawee.d.g;
import com.facebook.drawee.d.h;
import com.facebook.drawee.d.p;
import com.facebook.drawee.d.q;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import javax.annotation.Nullable;

/* compiled from: GenericDraweeHierarchy.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a implements com.facebook.drawee.g.c {
    private final Drawable a;
    private final Resources b;

    @Nullable
    private e c;
    private final d d;
    private final com.facebook.drawee.d.f e;
    private final g f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(b bVar) {
        int i = 0;
        ColorDrawable colorDrawable = new ColorDrawable(0);
        this.a = colorDrawable;
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a("GenericDraweeHierarchy()");
        }
        this.b = ZeusTransformUtils.getResources(bVar, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c = bVar.q();
        g gVar = new g(colorDrawable);
        this.f = gVar;
        int i2 = 1;
        int size = (bVar.o() != null ? bVar.o().size() : 1) + (bVar.p() != null ? 1 : 0);
        Drawable[] drawableArr = new Drawable[size + 6];
        drawableArr[0] = d(bVar.n(), null);
        drawableArr[1] = d(bVar.c(), bVar.d());
        drawableArr[2] = a(gVar, bVar.k(), bVar.l(), bVar.m());
        drawableArr[3] = d(bVar.i(), bVar.j());
        drawableArr[4] = d(bVar.e(), bVar.f());
        drawableArr[5] = d(bVar.g(), bVar.h());
        if (size > 0) {
            if (bVar.o() != null) {
                Iterator<Drawable> it = bVar.o().iterator();
                while (it.hasNext()) {
                    drawableArr[i + 6] = d((Drawable) ZeusTransformUtils.preCheckCast(it.next(), Drawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), null);
                    i++;
                }
                i2 = i;
            }
            if (bVar.p() != null) {
                drawableArr[i2 + 6] = d(bVar.p(), null);
            }
        }
        com.facebook.drawee.d.f fVar = new com.facebook.drawee.d.f(drawableArr);
        this.e = fVar;
        fVar.c(bVar.a());
        d dVar = new d(glide.a(fVar, this.c));
        this.d = dVar;
        dVar.mutate();
        e();
        if (com.facebook.imagepipeline.l.b.b()) {
            com.facebook.imagepipeline.l.b.a();
        }
    }

    @Nullable
    private Drawable a(Drawable drawable, @Nullable q.b bVar, @Nullable PointF pointF, @Nullable ColorFilter colorFilter) {
        q.b bVar2 = (q.b) ZeusTransformUtils.wrapperContextForParams(bVar, q.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        drawable.setColorFilter(colorFilter);
        return glide.a(drawable, bVar2, pointF);
    }

    @Nullable
    private Drawable d(@Nullable Drawable drawable, @Nullable q.b bVar) {
        return glide.a(glide.a(drawable, this.c, this.b), (q.b) ZeusTransformUtils.wrapperContextForParams(bVar, q.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    private void d() {
        this.f.a(this.a);
    }

    private void e() {
        com.facebook.drawee.d.f fVar = this.e;
        if (fVar != null) {
            fVar.b();
            this.e.d();
            f();
            e(1);
            this.e.e();
            this.e.c();
        }
    }

    private void f() {
        f(1);
        f(2);
        f(3);
        f(4);
        f(5);
    }

    private void e(int i) {
        if (i >= 0) {
            this.e.d(i);
        }
    }

    private void f(int i) {
        if (i >= 0) {
            this.e.e(i);
        }
    }

    private void a(float f) {
        Drawable a = this.e.a(3);
        if (a == null) {
            return;
        }
        if (f >= 0.999f) {
            if (ZeusTransformUtils.instanceOf(a, Animatable.class)) {
                ((Animatable) ZeusTransformUtils.preCheckCast(a, Animatable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).stop();
            }
            f(3);
        } else {
            if (ZeusTransformUtils.instanceOf(a, Animatable.class)) {
                ((Animatable) ZeusTransformUtils.preCheckCast(a, Animatable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).start();
            }
            e(3);
        }
        a.setLevel(Math.round(f * 10000.0f));
    }

    @Override // com.facebook.drawee.g.b
    public Drawable a() {
        return this.d;
    }

    @Override // com.facebook.drawee.g.c
    public void b() {
        d();
        e();
    }

    @Override // com.facebook.drawee.g.c
    public void a(Drawable drawable, float f, boolean z) {
        Drawable a = glide.a(drawable, this.c, this.b);
        a.mutate();
        this.f.a(a);
        this.e.b();
        f();
        e(2);
        a(f);
        if (z) {
            this.e.e();
        }
        this.e.c();
    }

    @Override // com.facebook.drawee.g.c
    public void a(float f, boolean z) {
        if (this.e.a(3) == null) {
            return;
        }
        this.e.b();
        a(f);
        if (z) {
            this.e.e();
        }
        this.e.c();
    }

    @Override // com.facebook.drawee.g.c
    public void a(Throwable th) {
        this.e.b();
        f();
        if (this.e.a(5) != null) {
            e(5);
        } else {
            e(1);
        }
        this.e.c();
    }

    @Override // com.facebook.drawee.g.c
    public void b(Throwable th) {
        this.e.b();
        f();
        if (this.e.a(4) != null) {
            e(4);
        } else {
            e(1);
        }
        this.e.c();
    }

    @Override // com.facebook.drawee.g.c
    public void a(@Nullable Drawable drawable) {
        this.d.d(drawable);
    }

    private com.facebook.drawee.d.c g(int i) {
        com.facebook.drawee.d.c b = this.e.b(i);
        if (ZeusTransformUtils.instanceOf(b.a(), h.class)) {
            b = (h) ZeusTransformUtils.preCheckCast(b.a(), h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return ZeusTransformUtils.instanceOf(b.a(), p.class) ? (p) ZeusTransformUtils.preCheckCast(b.a(), p.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : b;
    }

    private void a(int i, @Nullable Drawable drawable) {
        if (drawable == null) {
            this.e.a(i, null);
        } else {
            g(i).a(glide.a(drawable, this.c, this.b));
        }
    }

    private p h(int i) {
        com.facebook.drawee.d.c g = g(i);
        if (ZeusTransformUtils.instanceOf(g, p.class)) {
            return (p) ZeusTransformUtils.preCheckCast(g, p.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return glide.a(g, q.b.a);
    }

    public void a(int i) {
        this.e.c(i);
    }

    public void a(PointF pointF) {
        com.facebook.common.internal.h.a(pointF);
        h(2).a(pointF);
    }

    public void a(q.b bVar) {
        q.b bVar2 = (q.b) ZeusTransformUtils.wrapperContextForParams(bVar, q.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.internal.h.a(bVar2);
        h(2).a(bVar2);
    }

    public void b(@Nullable Drawable drawable) {
        a(1, drawable);
    }

    public void a(Drawable drawable, q.b bVar) {
        q.b bVar2 = (q.b) ZeusTransformUtils.wrapperContextForParams(bVar, q.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a(1, drawable);
        h(1).a(bVar2);
    }

    public void b(int i) {
        b(this.b.getDrawable(i));
    }

    public void a(int i, q.b bVar) {
        a(this.b.getDrawable(i), (q.b) ZeusTransformUtils.wrapperContextForParams(bVar, q.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void c(@Nullable Drawable drawable) {
        a(5, drawable);
    }

    public void b(Drawable drawable, q.b bVar) {
        q.b bVar2 = (q.b) ZeusTransformUtils.wrapperContextForParams(bVar, q.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a(5, drawable);
        h(5).a(bVar2);
    }

    public void c(int i) {
        c(this.b.getDrawable(i));
    }

    public void b(int i, q.b bVar) {
        b(this.b.getDrawable(i), (q.b) ZeusTransformUtils.wrapperContextForParams(bVar, q.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void d(@Nullable Drawable drawable) {
        a(4, drawable);
    }

    public void c(Drawable drawable, q.b bVar) {
        q.b bVar2 = (q.b) ZeusTransformUtils.wrapperContextForParams(bVar, q.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a(4, drawable);
        h(4).a(bVar2);
    }

    public void d(int i) {
        d(this.b.getDrawable(i));
    }

    public void c(int i, q.b bVar) {
        c(this.b.getDrawable(i), (q.b) ZeusTransformUtils.wrapperContextForParams(bVar, q.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void e(@Nullable Drawable drawable) {
        a(0, drawable);
    }

    public void a(@Nullable e eVar) {
        this.c = eVar;
        glide.a((com.facebook.drawee.d.c) this.d, eVar);
        for (int i = 0; i < this.e.a(); i++) {
            glide.a(g(i), this.c, this.b);
        }
    }

    @Nullable
    public e c() {
        return this.c;
    }
}

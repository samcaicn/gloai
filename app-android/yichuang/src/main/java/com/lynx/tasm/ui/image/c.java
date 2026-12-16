package com.lynx.tasm.ui.image;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.drawee.d.q;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: FrescoInlineImageSpan.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class c extends com.lynx.tasm.behavior.ui.text.a {
    private Drawable a;
    private final com.facebook.drawee.b.b b;
    private final com.facebook.drawee.view.b<com.facebook.drawee.e.a> c;

    /* renamed from: d, reason: collision with root package name */
    private final Object f105d;

    /* renamed from: e, reason: collision with root package name */
    private final com.facebook.drawee.b.c f106e;

    /* renamed from: f, reason: collision with root package name */
    private Uri f107f;

    /* renamed from: g, reason: collision with root package name */
    private q.b f108g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Resources resources, int i, int i2, int[] iArr, Uri uri, q.b bVar, com.facebook.drawee.b.b bVar2, Object obj, com.facebook.drawee.b.c cVar) {
        super(i, i2, iArr);
        q.b bVar3 = (q.b) ZeusTransformUtils.wrapperContextForParams(bVar, q.b.class, "com.byted.broadcast.lite");
        this.c = new com.facebook.drawee.view.b<>(com.facebook.drawee.e.b.a(resources).r());
        this.b = bVar2;
        this.f105d = obj;
        this.f107f = uri == null ? Uri.EMPTY : uri;
        this.f108g = bVar3;
        this.f106e = cVar;
    }

    public void a(Drawable.Callback callback) {
        Drawable.Callback callback2 = (Drawable.Callback) ZeusTransformUtils.wrapperContextForParams(callback, Drawable.Callback.class, "com.byted.broadcast.lite");
        super.a(callback2);
        if (callback2 != null && this.a == null) {
            com.facebook.imagepipeline.k.c a = com.facebook.imagepipeline.k.c.a(this.f107f);
            com.lynx.tasm.ui.image.b.b.a(a);
            this.c.a(this.b.c().b(this.c.e()).a(this.f105d).b(com.lynx.tasm.ui.image.a.d.a(a, null)).a(this.f106e).j());
            this.b.c();
            Drawable h = this.c.h();
            this.a = h;
            if (h != null) {
                h.setBounds(0, 0, g(), h());
                this.a.setCallback(f());
                ((com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(this.c.f(), com.facebook.drawee.e.a.class, "com.byted.broadcast.lite")).a(this.f108g);
            }
        }
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setCallback(callback2);
        }
    }

    public void b() {
        this.c.d();
    }

    public void c() {
        this.c.d();
    }

    public void d() {
        this.c.b();
    }

    public void e() {
        this.c.b();
    }

    public Drawable a() {
        return this.a;
    }

    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f2, int i3, int i4, int i5, Paint paint) {
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
        if (f() == null) {
            return;
        }
        super.draw(canvas, charSequence2, i, i2, f2, i3, i4, i5, paint);
    }
}

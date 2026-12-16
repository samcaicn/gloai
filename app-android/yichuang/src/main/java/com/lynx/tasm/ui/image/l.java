package com.lynx.tasm.ui.image;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import com.lynx.tasm.LynxEnv;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: TemporaryDraweeHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class l extends com.facebook.drawee.view.b<com.facebook.drawee.e.a> {

    /* renamed from: e, reason: collision with root package name */
    private static Drawable f120e = new ColorDrawable();
    private com.facebook.common.g.a<com.facebook.imagepipeline.g.c> a;
    private Drawable b;
    private Handler c;

    /* renamed from: d, reason: collision with root package name */
    private com.facebook.drawee.d.g f121d;

    public void b() {
    }

    public l(com.facebook.common.g.a<com.facebook.imagepipeline.g.c> aVar) {
        super((com.facebook.drawee.g.b) null);
        this.c = new Handler(Looper.getMainLooper());
        this.a = aVar;
        this.b = new BitmapDrawable(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LynxEnv.e().v(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite"), ((com.facebook.imagepipeline.g.d) ZeusTransformUtils.preCheckCast(aVar.a(), com.facebook.imagepipeline.g.d.class, "com.byted.broadcast.lite")).f());
        this.f121d = new com.facebook.drawee.d.g(this.b);
    }

    public void d() {
        this.f121d.a(f120e);
        this.c.post(new Runnable() { // from class: com.lynx.tasm.ui.image.l.1
            @Override // java.lang.Runnable
            public void run() {
                com.facebook.common.g.a.c(l.this.a);
            }
        });
    }

    public Drawable h() {
        return this.f121d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static com.facebook.common.g.a<com.facebook.imagepipeline.g.c> a(com.facebook.imagepipeline.k.b bVar) {
        if (bVar == null) {
            return null;
        }
        com.facebook.common.g.a<com.facebook.imagepipeline.g.c> a = com.facebook.drawee.backends.pipeline.c.c().a().a(com.facebook.drawee.backends.pipeline.c.c().b().b(bVar, (Object) null));
        if (a == null || a.a() == null || !ZeusTransformUtils.instanceOf(a.a(), com.facebook.imagepipeline.g.d.class)) {
            return null;
        }
        return a;
    }
}

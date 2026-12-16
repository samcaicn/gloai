package com.lynx.tasm.ui.image;

import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import com.facebook.drawee.d.q;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.shadow.n;
import com.lynx.tasm.behavior.shadow.text.AbsInlineImageShadowNode;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class FrescoInlineImageShadowNode extends AbsInlineImageShadowNode {

    /* renamed from: g, reason: collision with root package name */
    private Uri f75g;
    private String j = null;
    private boolean k = false;
    private boolean l = false;
    private final com.facebook.drawee.b.b i = com.facebook.drawee.backends.pipeline.c.a();
    private q.b h = h.a();
    private final com.facebook.drawee.b.c m = new com.facebook.drawee.b.c() { // from class: com.lynx.tasm.ui.image.FrescoInlineImageShadowNode.1
        public void onFinalImageSet(String str, Object obj, Animatable animatable) {
            Animatable animatable2 = (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite");
            super.onFinalImageSet(str, obj, animatable2);
            if (ZeusTransformUtils.instanceOf(obj, com.facebook.imagepipeline.g.d.class)) {
                com.facebook.common.g.a g2 = ((com.facebook.imagepipeline.g.d) ZeusTransformUtils.preCheckCast(obj, com.facebook.imagepipeline.g.d.class, "com.byted.broadcast.lite")).g();
                if (g2 == null) {
                    FrescoInlineImageShadowNode.this.a("reference null");
                    ((com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(FrescoInlineImageShadowNode.this.getContext(), "com.byted.broadcast.lite"), com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite")).a(FrescoInlineImageShadowNode.this.j, "image", "reference null");
                    return;
                }
                Bitmap bitmap = (Bitmap) ZeusTransformUtils.preCheckCast(g2.a(), Bitmap.class, "com.byted.broadcast.lite");
                if (bitmap == null) {
                    FrescoInlineImageShadowNode.this.a("bitmap null");
                    ((com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(FrescoInlineImageShadowNode.this.getContext(), "com.byted.broadcast.lite"), com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite")).a(FrescoInlineImageShadowNode.this.j, "image", "bitmap null");
                    return;
                } else {
                    FrescoInlineImageShadowNode.this.a(bitmap.getWidth(), bitmap.getHeight());
                    return;
                }
            }
            if (ZeusTransformUtils.instanceOf(animatable2, com.facebook.fresco.animation.b.a.class)) {
                FrescoInlineImageShadowNode.this.a(((com.facebook.fresco.animation.b.a) ZeusTransformUtils.preCheckCast(animatable2, com.facebook.fresco.animation.b.a.class, "com.byted.broadcast.lite")).getIntrinsicWidth(), ((com.facebook.fresco.animation.b.a) ZeusTransformUtils.preCheckCast(animatable2, com.facebook.fresco.animation.b.a.class, "com.byted.broadcast.lite")).getIntrinsicHeight());
                com.lynx.tasm.ui.image.b.b.a((com.facebook.fresco.animation.b.a) ZeusTransformUtils.preCheckCast(animatable2, com.facebook.fresco.animation.b.a.class, "com.byted.broadcast.lite"));
            }
        }

        public void onFailure(String str, Throwable th) {
            super.onFailure(str, th);
            String message = th == null ? "unknown" : th.getMessage();
            FrescoInlineImageShadowNode.this.a(message);
            ((com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(FrescoInlineImageShadowNode.this.getContext(), "com.byted.broadcast.lite"), com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite")).a(FrescoInlineImageShadowNode.this.j, "image", message);
        }
    };

    @LynxProp(defaultBoolean = false, name = "skip-redirection")
    public void setSkipRedirection(boolean z) {
        this.l = z;
    }

    public void setSource(String str) {
        this.j = str;
        this.k = true;
        g();
    }

    public void setMode(String str) {
        this.h = h.a(str);
    }

    public com.lynx.tasm.behavior.ui.text.a a() {
        c cVar = new c(ZeusTransformUtils.getResources((com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite"), (int) Math.ceil(h().a()), (int) Math.ceil(h().b()), h().c(), this.f75g, this.h, this.i, null, this.m);
        n r = r();
        if (r != null) {
            cVar.a(r.a, r.b);
        }
        return cVar;
    }

    public void o() {
        if (this.k) {
            Uri uri = null;
            if (this.j != null) {
                if (!this.l) {
                    this.j = com.lynx.tasm.behavior.ui.image.a.a((com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite"), this.j);
                }
                Uri parse = Uri.parse(this.j);
                if (parse.getScheme() == null) {
                    LLog.e("Lynx", "Image src should not be relative url : " + this.j);
                } else {
                    uri = parse;
                }
            }
            this.f75g = uri;
            this.k = false;
        }
        g();
    }
}

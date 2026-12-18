package com.lynx.tasm.ui.image;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.facebook.drawee.d.q;
import com.lynx.devtoolwrapper.LynxDevtoolGlobalHelper;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.ui.LynxFlattenUI;
import com.lynx.tasm.ui.image.b_.a;
import com.lynx.tasm.ui.image.j;
import com.ss.texturerender.TextureRenderKeys;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class FlattenUIImage extends LynxFlattenUI implements Drawable.Callback, j.a {
    protected final j a;
    String b;
    String c;

    /* renamed from: d, reason: collision with root package name */
    private com.lynx.tasm.ui.image.b_.a f68d;

    /* renamed from: e, reason: collision with root package name */
    private final Handler f69e;

    /* renamed from: f, reason: collision with root package name */
    private Drawable f70f;

    /* renamed from: g, reason: collision with root package name */
    private int f71g;
    private boolean h;
    private float i;
    private float j;
    private boolean k;
    private com.facebook.common.g.a<?> l;
    private q.b m;
    private boolean n;
    private String o;
    private String p;
    private boolean q;
    private boolean r;
    private boolean s;
    private int t;
    private boolean u;
    private com.lynx.tasm.behavior.ui.d v;
    private boolean w;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    class a implements a.b {
        @Override // com.lynx.tasm.ui.image.b_.a.b
        public void a(String str) {
        }

        a() {
        }

        @Override // com.lynx.tasm.ui.image.b_.a.b
        public void a(a.c cVar) {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                FlattenUIImage.this.h();
            } else {
                FlattenUIImage.this.invalidate();
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FlattenUIImage(com.lynx.tasm.behavior.j r4) {
        /*
            r3 = this;
            java.lang.Class<com.lynx.tasm.behavior.j> r0 = com.lynx.tasm.behavior.j.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            com.lynx.tasm.behavior.j r4 = (com.lynx.tasm.behavior.j) r4
            r3.<init>(r4)
            r0 = 0
            r3.f70f = r0
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            r3.i = r1
            r3.j = r1
            r1 = 0
            r3.k = r1
            r3.l = r0
            com.facebook.drawee.d.q$b r2 = com.facebook.drawee.d.q.b.a
            r3.m = r2
            r3.b = r0
            r3.c = r0
            r3.n = r1
            r3.o = r0
            r3.p = r0
            r3.q = r1
            r3.r = r1
            r3.s = r1
            r3.t = r1
            com.lynx.tasm.ui.image.j r4 = r3.a(r4)
            r3.a = r4
            com.lynx.tasm.ui.image.FlattenUIImage$1 r0 = new com.lynx.tasm.ui.image.FlattenUIImage$1
            r0.<init>()
            r4.b = r0
            android.os.Handler r4 = new android.os.Handler
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            r4.<init>(r0)
            r3.f69e = r4
            r3.f71g = r1
            r3.h = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.ui.image.FlattenUIImage.<init>(com.lynx.tasm.behavior.j):void");
    }

    public j a(Context context) {
        return new j((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), com.facebook.drawee.backends.pipeline.c.a(), null, null, this, false);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidate();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        com.lynx.tasm.utils.k.a((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"), drawable, j);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        com.lynx.tasm.utils.k.a((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"), drawable);
    }

    private void e() {
        int i = this.f71g + 1;
        this.f71g = i;
        com.lynx.tasm.ui.image.b_.a aVar = this.f68d;
        if (aVar != null) {
            aVar.a(i);
        }
    }

    @LynxProp(defaultBoolean = false, name = "skip-redirection")
    public void setSkipRedirection(boolean z) {
        this.s = z;
    }

    @LynxProp(name = "src")
    public void setSource(String str) {
        if (!TextUtils.equals(str, this.a.c())) {
            this.f70f = null;
            com.facebook.common.g.a<?> aVar = this.l;
            if (aVar != null) {
                aVar.close();
                this.l = null;
            }
        }
        this.o = str;
        this.q = true;
        e();
        invalidate();
    }

    @LynxProp(name = "placeholder")
    public void setPlaceholder(String str) {
        this.r = true;
        this.p = str;
    }

    @LynxProp(name = "capInsets")
    public void setCapInsets(String str) {
        if (str == null || str.equalsIgnoreCase("")) {
            this.b = null;
        } else {
            this.b = str;
        }
        this.a.a(this.b);
    }

    @LynxProp(name = "cap-insets")
    public void setCapInsetsBackUp(String str) {
        setCapInsets(str);
    }

    @LynxProp(name = "cap-insets-scale")
    public void setCapInsetsScale(String str) {
        if (str == null || str.equalsIgnoreCase("")) {
            this.c = null;
        } else {
            this.c = str;
        }
        this.a.b(this.c);
    }

    @LynxProp(name = "mode")
    public void setObjectFit(String str) {
        q.b a2 = h.a(str);
        this.m = a2;
        this.a.a(a2);
    }

    @LynxProp(name = "blur-radius")
    public void setBlurRadius(String str) {
        this.a.a(Math.round(com.lynx.tasm.utils.l.a(str, this.mContext.p().getFontSize(), this.mFontSize, r0.getWidth(), r0.getHeight(), this.mContext.c())));
    }

    public void onBorderRadiusUpdated(int i) {
        this.a.a(getLynxBackground().e());
    }

    @LynxProp(defaultBoolean = false, name = "repeat")
    public void setRepeat(boolean z) {
        this.h = z;
    }

    @LynxProp(name = "loop-count")
    public void setLoopCount(int i) {
        if (i <= 0) {
            i = 0;
        }
        this.a.b(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        if (this.w && this.t != 0) {
            this.u = true;
            return;
        }
        if (getWidth() <= 0 && getHeight() <= 0) {
            float f2 = this.i;
            if (f2 > 0.0f) {
                float f3 = this.j;
                if (f3 > 0.0f) {
                    this.a.a((int) f2, (int) f3, this.mPaddingLeft + this.mBorderLeftWidth, this.mPaddingTop + this.mBorderTopWidth, this.mPaddingRight + this.mBorderRightWidth, this.mPaddingBottom + this.mBorderBottomWidth);
                    return;
                }
            }
        }
        this.a.a(getWidth(), getHeight(), this.mPaddingLeft + this.mBorderLeftWidth, this.mPaddingTop + this.mBorderTopWidth, this.mPaddingRight + this.mBorderRightWidth, this.mPaddingBottom + this.mBorderBottomWidth);
    }

    @LynxProp(name = "image-config")
    public void setImageConfig(String str) {
        super.setImageConfig(str);
        this.a.a(this.mBitmapConfig);
    }

    public void renderIfNeeded() {
        f();
    }

    public void onLayoutUpdated() {
        super.onLayoutUpdated();
        g();
        f();
    }

    public void onPropsUpdated() {
        super.onPropsUpdated();
        if (this.q) {
            if (this.s) {
                this.a.c(this.o);
            } else {
                this.a.d(this.o);
            }
            this.q = false;
        }
        if (this.r) {
            this.r = false;
            this.a.a(this.p, !this.s);
        }
        f();
    }

    public void setParent(com.lynx.tasm.behavior.ui.g gVar) {
        super.setParent((com.lynx.tasm.behavior.ui.g) ZeusTransformUtils.wrapperContextForParams(gVar, com.lynx.tasm.behavior.ui.g.class, "com.byted.broadcast.lite"));
        this.a.a();
    }

    public void destroy() {
        super.destroy();
        this.a.b();
        com.lynx.tasm.ui.image.b_.a aVar = this.f68d;
        if (aVar != null) {
            aVar.a();
        }
        com.facebook.common.g.a<?> aVar2 = this.l;
        if (aVar2 != null) {
            aVar2.close();
            this.l = null;
        }
    }

    public void c(Canvas canvas) {
        super.c(canvas);
        if (this.u) {
            return;
        }
        if (this.f70f == null && this.l == null) {
            return;
        }
        com.facebook.common.g.a<?> aVar = this.l;
        if (aVar != null && aVar.d() && this.k) {
            Bitmap bitmap = null;
            Object a2 = this.l.a();
            if (ZeusTransformUtils.instanceOf(a2, com.facebook.imagepipeline.g.b.class)) {
                bitmap = ((com.facebook.imagepipeline.g.b) ZeusTransformUtils.preCheckCast(a2, com.facebook.imagepipeline.g.b.class, "com.byted.broadcast.lite")).f();
            } else if (ZeusTransformUtils.instanceOf(a2, Bitmap.class)) {
                bitmap = (Bitmap) ZeusTransformUtils.preCheckCast(a2, Bitmap.class, "com.byted.broadcast.lite");
            }
            Bitmap bitmap2 = bitmap;
            if (bitmap2 != null) {
                LLog.c("Lynx Android Flatten Image", "draw image from local cache");
                if (com.lynx.tasm.ui.image.a_.b.a(getWidth(), getHeight(), bitmap2.getWidth(), bitmap2.getHeight(), this.m, this.b, this.c, canvas, bitmap2)) {
                    return;
                }
            }
        }
        if (!this.n && this.b != null) {
            LLog.c("Lynx Android Flatten Image", "load origin bitmap to draw image with cap-insets");
            if (this.f68d == null) {
                this.f68d = new com.lynx.tasm.ui.image.b_.a(new a(), this.f71g);
            }
            if (this.f68d.c((com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getLynxContext(), "com.byted.broadcast.lite"), com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite"), canvas, this.a.d(), new a.C0002a(this.f71g, getWidth(), getHeight(), this.h, this.m, this.a.c(), com.lynx.tasm.ui.image.b_.a.a(canvas), this.b, this.c))) {
                return;
            }
        }
        try {
            this.f70f.draw(canvas);
        } catch (Throwable th) {
            LLog.e("Lynx-Image", th.getMessage() + ", view sie:" + getWidth() + TextureRenderKeys.KEY_IS_X + getHeight() + ", url:" + this.o);
        }
    }

    @Override // com.lynx.tasm.ui.image.j.a
    public void a(Drawable drawable) {
        this.f70f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        g();
        if (LynxEnv.e().r()) {
            LynxDevtoolGlobalHelper.getInstance().recordResourceWithDrawable(this.o, this.f70f);
        }
        invalidate();
    }

    @Override // com.lynx.tasm.ui.image.j.a
    public void a(com.facebook.common.g.a<?> aVar) {
        if (aVar == null || !this.k) {
            return;
        }
        this.l = aVar.b();
        if (LynxEnv.e().r()) {
            Object a2 = this.l.a();
            Bitmap bitmap = null;
            if (ZeusTransformUtils.instanceOf(a2, com.facebook.imagepipeline.g.b.class)) {
                bitmap = ((com.facebook.imagepipeline.g.b) ZeusTransformUtils.preCheckCast(a2, com.facebook.imagepipeline.g.b.class, "com.byted.broadcast.lite")).f();
            } else if (ZeusTransformUtils.instanceOf(a2, Bitmap.class)) {
                bitmap = (Bitmap) ZeusTransformUtils.preCheckCast(a2, Bitmap.class, "com.byted.broadcast.lite");
            }
            LynxDevtoolGlobalHelper.getInstance().recordResourceWithImage(this.o, bitmap);
        }
        invalidate();
    }

    @Override // com.lynx.tasm.ui.image.j.a
    public void U_() {
        g();
    }

    private void g() {
        Drawable drawable = this.f70f;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(0, 0, getWidth(), getHeight());
    }

    public void onAttach() {
        super.onAttach();
        this.a.a();
        this.a.a(true);
        f();
    }

    public void onDetach() {
        super.onDetach();
        this.a.b();
        com.lynx.tasm.ui.image.b_.a aVar = this.f68d;
        if (aVar != null) {
            aVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        Handler handler = this.f69e;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.lynx.tasm.ui.image.FlattenUIImage.2
                @Override // java.lang.Runnable
                public void run() {
                    FlattenUIImage.this.invalidate();
                }
            });
        }
    }

    public Drawable d() {
        return this.f70f;
    }

    @LynxProp(name = "prefetch-width")
    public void setPreFetchWidth(String str) {
        this.i = com.lynx.tasm.utils.l.a(str, 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, this.mContext.c());
    }

    @LynxProp(name = "prefetch-height")
    public void setPreFetchHeight(String str) {
        this.j = com.lynx.tasm.utils.l.a(str, 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, this.mContext.c());
    }

    @LynxProp(name = "local-cache")
    public void setLocalCache(Boolean bool) {
        if (this.a == null) {
            return;
        }
        if (bool == null) {
            this.k = false;
        }
        boolean booleanValue = bool.booleanValue();
        this.k = booleanValue;
        this.a.b(booleanValue);
    }

    @LynxProp(defaultBoolean = false, name = "fresco-nine-patch")
    public void setFrescoNinePatch(boolean z) {
        this.n = z;
    }

    @LynxProp(name = "suspendable")
    public void setSuspendable(com.lynx.react.bridge.a aVar) {
        com.lynx.react.bridge.a aVar2 = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, "com.byted.broadcast.lite");
        this.w = false;
        if (aVar2 != null) {
            int i = AnonymousClass4.a[aVar2.getType().ordinal()];
            if (i == 1) {
                this.w = aVar2.b();
            } else if (i == 2) {
                this.w = TextUtils.equals("true", aVar2.f());
            }
        }
        if (!this.w) {
            unRegisterScrollStateListener(this.v);
            return;
        }
        if (this.v == null) {
            this.v = new com.lynx.tasm.behavior.ui.d() { // from class: com.lynx.tasm.ui.image.FlattenUIImage.3
                public void a(int i2) {
                    FlattenUIImage.this.t = i2;
                    if (FlattenUIImage.this.u && i2 == 0) {
                        FlattenUIImage.this.u = false;
                        FlattenUIImage.this.f();
                    }
                }
            };
        }
        registerScrollStateListener(this.v);
    }

    /* renamed from: com.lynx.tasm.ui.image.FlattenUIImage$4, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ReadableType.values().length];
            a = iArr;
            try {
                iArr[ReadableType.Boolean.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ReadableType.String.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }
}

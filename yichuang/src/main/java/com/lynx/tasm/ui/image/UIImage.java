package com.lynx.tasm.ui.image;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.ui.image.AbsUIImage;
import com.lynx.tasm.ui.image.FrescoImageView;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class UIImage<T extends FrescoImageView> extends AbsUIImage<T> {
    private int a;
    protected com.facebook.drawee.b.b b;
    private int c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f76d;

    /* renamed from: e, reason: collision with root package name */
    private String f77e;

    /* renamed from: f, reason: collision with root package name */
    private String f78f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f79g;
    private boolean h;
    private boolean i;
    private int j;
    private boolean k;
    private com.lynx.tasm.behavior.ui.d l;
    private boolean m;

    public /* synthetic */ View createView(Context context) {
        return a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    public UIImage(com.lynx.tasm.behavior.j jVar) {
        super((com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite"));
        this.a = 0;
        this.c = 0;
        this.f76d = false;
        this.f77e = null;
        this.f78f = null;
        this.f79g = false;
        this.h = false;
        this.i = false;
        this.j = 0;
    }

    public void renderIfNeeded() {
        a();
    }

    public T a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.b = com.facebook.drawee.backends.pipeline.c.a();
        T t = (T) new FrescoImageView(context2, this.b, null, null);
        t.setNoSubSampleMode(this.f76d);
        t.setImageLoaderCallback(new e() { // from class: com.lynx.tasm.ui.image.UIImage.1
            @Override // com.lynx.tasm.ui.image.e
            public void a(int i, int i2) {
                if (UIImage.this.mEvents == null || !UIImage.this.mEvents.containsKey("load")) {
                    return;
                }
                com.lynx.tasm.b_.c cVar = new com.lynx.tasm.b_.c(UIImage.this.getSign(), "load");
                cVar.a("height", Integer.valueOf(i2));
                cVar.a("width", Integer.valueOf(i));
                ((com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(UIImage.this.getLynxContext(), "com.byted.broadcast.lite"), com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite")).j().a(cVar);
            }

            @Override // com.lynx.tasm.ui.image.e
            public void a(String str) {
                com.lynx.tasm.b_.c cVar = new com.lynx.tasm.b_.c(UIImage.this.getSign(), "error");
                cVar.a("errMsg", str);
                ((com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(UIImage.this.getLynxContext(), "com.byted.broadcast.lite"), com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite")).j().a(cVar);
                ((com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(UIImage.this.getLynxContext(), "com.byted.broadcast.lite"), com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite")).j().a(new com.lynx.tasm.b_.f(UIImage.this.getSign(), 0));
                ((com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(UIImage.this.getLynxContext(), "com.byted.broadcast.lite"), com.lynx.tasm.behavior.j.class, "com.byted.broadcast.lite")).a(UIImage.this.f77e, "image", str);
            }

            @Override // com.lynx.tasm.ui.image.e
            public void b(int i, int i2) {
                UIImage.this.c = i;
                UIImage.this.a = i2;
            }

            @Override // com.lynx.tasm.ui.image.e
            public boolean a() {
                return UIImage.this.k;
            }
        });
        return t;
    }

    public void onLayoutUpdated() {
        super.onLayoutUpdated();
        int i = this.mPaddingLeft + this.mBorderLeftWidth;
        int i2 = this.mPaddingRight + this.mBorderRightWidth;
        int i3 = this.mPaddingTop + this.mBorderTopWidth;
        int i4 = this.mPaddingBottom + this.mBorderBottomWidth;
        if ((this.c < getWidth() || this.a < getHeight()) && !hasAnimationRunning()) {
            ((FrescoImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoImageView.class, "com.byted.broadcast.lite")).markDirty();
        }
        ((FrescoImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoImageView.class, "com.byted.broadcast.lite")).setPadding(i, i3, i2, i4);
    }

    @LynxProp(name = "subsample")
    public void setSubSample(String str) {
        if (str != null && (str.equalsIgnoreCase("false") || str.equalsIgnoreCase("no"))) {
            this.f76d = true;
        } else {
            this.f76d = false;
        }
        if (this.mView != null) {
            ((FrescoImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoImageView.class, "com.byted.broadcast.lite")).setNoSubSampleMode(this.f76d);
        }
    }

    @LynxProp(name = "local-cache")
    public void setLocalCache(Boolean bool) {
        if (this.mView == null) {
            return;
        }
        if (bool == null) {
            ((FrescoImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoImageView.class, "com.byted.broadcast.lite")).setLocalCache(false);
        }
        ((FrescoImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoImageView.class, "com.byted.broadcast.lite")).setLocalCache(bool.booleanValue());
    }

    @LynxProp(defaultBoolean = false, name = "skip-redirection")
    public void setSkipRedirection(boolean z) {
        this.i = z;
    }

    public void setSource(String str) {
        this.f77e = str;
        this.f79g = true;
    }

    public void setPlaceholder(String str) {
        this.h = true;
        this.f78f = str;
    }

    public void onBorderRadiusUpdated(int i) {
        ((FrescoImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoImageView.class, "com.byted.broadcast.lite")).setBorderRadius(getLynxBackground().e());
    }

    public void setObjectFit(String str) {
        ((FrescoImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoImageView.class, "com.byted.broadcast.lite")).setScaleType(h.a(str));
    }

    public void setBlurRadius(String str) {
        ((FrescoImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoImageView.class, "com.byted.broadcast.lite")).setBlurRadius(Math.round(com.lynx.tasm.utils.l.a(str, this.mContext.p().getFontSize(), this.mFontSize, r0.getWidth(), r0.getHeight(), this.mContext.c())));
    }

    public void setRepeat(boolean z) {
        ((FrescoImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoImageView.class, "com.byted.broadcast.lite")).setRepeat(z);
    }

    public void setCoverStart(boolean z) {
        ((FrescoImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoImageView.class, "com.byted.broadcast.lite")).setCoverStart(z);
    }

    public void onPropsUpdated() {
        if (this.f79g) {
            if (this.i) {
                ((FrescoImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoImageView.class, "com.byted.broadcast.lite")).setSrcSkippingRedirection(this.f77e);
            } else {
                ((FrescoImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoImageView.class, "com.byted.broadcast.lite")).setSrc(this.f77e);
                ((FrescoImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoImageView.class, "com.byted.broadcast.lite")).invalidate();
            }
            this.f79g = false;
        }
        if (this.h) {
            this.h = false;
            ((FrescoImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoImageView.class, "com.byted.broadcast.lite")).setPlaceholder(this.f78f, !this.i);
        }
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        if (this.m && this.j != 0) {
            this.k = true;
        } else {
            ((FrescoImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoImageView.class, "com.byted.broadcast.lite")).maybeUpdateView();
        }
    }

    public void setLoopCount(int i) {
        if (i <= 0) {
            i = 0;
        }
        ((FrescoImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoImageView.class, "com.byted.broadcast.lite")).setLoopCount(i);
    }

    public void setPreFetchWidth(String str) {
        ((FrescoImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoImageView.class, "com.byted.broadcast.lite")).setPreFetchWidth(com.lynx.tasm.utils.l.a(str, 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, this.mContext.c()));
    }

    public void setPreFetchHeight(String str) {
        ((FrescoImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoImageView.class, "com.byted.broadcast.lite")).setPreFetchHeight(com.lynx.tasm.utils.l.a(str, 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, this.mContext.c()));
    }

    public void setDisableDefaultPlaceholder(boolean z) {
        if (this.mView != null) {
            ((FrescoImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoImageView.class, "com.byted.broadcast.lite")).setDisableDefaultPlaceHolder(z);
        }
    }

    public void destroy() {
        super.destroy();
        ((FrescoImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoImageView.class, "com.byted.broadcast.lite")).destroy();
    }

    public void onDetach() {
        super.onDetach();
        ((FrescoImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoImageView.class, "com.byted.broadcast.lite")).destroy();
    }

    public void setCapInsets(String str) {
        if (str == null || str.equalsIgnoreCase("")) {
            ((FrescoImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoImageView.class, "com.byted.broadcast.lite")).setCapInsets(null);
        } else {
            ((FrescoImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoImageView.class, "com.byted.broadcast.lite")).setCapInsets(str);
        }
    }

    @LynxProp(name = "cap-insets")
    public void setCapInsetsBackUp(String str) {
        setCapInsets(str);
    }

    @LynxProp(name = "cap-insets-scale")
    public void setCapInsetsScale(String str) {
        if (str == null || str.equalsIgnoreCase("")) {
            ((FrescoImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoImageView.class, "com.byted.broadcast.lite")).setCapInsetsScale(null);
        } else {
            ((FrescoImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoImageView.class, "com.byted.broadcast.lite")).setCapInsetsScale(str);
        }
    }

    @LynxProp(name = "fresco-attach")
    public void setFrescoAttach(String str) {
        if (str != null) {
            if (str.equalsIgnoreCase("true") || str.equalsIgnoreCase("yes")) {
                ((FrescoImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoImageView.class, "com.byted.broadcast.lite")).mIsFrescoAttach = true;
                ((FrescoImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoImageView.class, "com.byted.broadcast.lite")).setFrescoAttach();
            }
        }
    }

    @LynxProp(name = "fresco-visible")
    public void setFrescoVisible(String str) {
        if (str != null) {
            if (str.equalsIgnoreCase("true") || str.equalsIgnoreCase("yes")) {
                ((FrescoImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoImageView.class, "com.byted.broadcast.lite")).mIsFrescoVisible = true;
                ((FrescoImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoImageView.class, "com.byted.broadcast.lite")).setFrescoVisible();
            }
        }
    }

    @LynxProp(name = "visibility")
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (((FrescoImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoImageView.class, "com.byted.broadcast.lite")).mIsFrescoVisible) {
            ((FrescoImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoImageView.class, "com.byted.broadcast.lite")).setFrescoVisible();
        }
    }

    @LynxProp(name = "image-config")
    public void setImageConfig(String str) {
        super.setImageConfig(str);
        ((FrescoImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoImageView.class, "com.byted.broadcast.lite")).setBitmapConfig(this.mBitmapConfig);
        invalidate();
    }

    @LynxProp(defaultBoolean = false, name = "fresco-nine-patch")
    public void setFrescoNinePatch(boolean z) {
        if (this.mView != null) {
            ((FrescoImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoImageView.class, "com.byted.broadcast.lite")).setFrescoNinePatch(z);
        }
    }

    @LynxProp(name = "fix-fresco-bug")
    public void fixFrescoWebPBug(boolean z) {
        if (this.mView != null) {
            ((FrescoImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoImageView.class, "com.byted.broadcast.lite")).fixFrescoWebPBug(z);
        }
    }

    @LynxProp(name = "suspendable")
    public void setSuspendable(com.lynx.react.bridge.a aVar) {
        com.lynx.react.bridge.a aVar2 = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, "com.byted.broadcast.lite");
        this.m = false;
        if (aVar2 != null) {
            int i = AnonymousClass3.a[aVar2.getType().ordinal()];
            if (i == 1) {
                this.m = aVar2.b();
            } else if (i == 2) {
                this.m = TextUtils.equals("true", aVar2.f());
            }
        }
        if (!this.m) {
            unRegisterScrollStateListener(this.l);
            return;
        }
        if (this.l == null) {
            this.l = new com.lynx.tasm.behavior.ui.d() { // from class: com.lynx.tasm.ui.image.UIImage.2
                public void a(int i2) {
                    UIImage.this.j = i2;
                    if (UIImage.this.k && i2 == 0) {
                        UIImage.this.k = false;
                        UIImage.this.a();
                    }
                }
            };
        }
        registerScrollStateListener(this.l);
    }

    /* renamed from: com.lynx.tasm.ui.image.UIImage$3, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static /* synthetic */ class AnonymousClass3 {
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

    public void onBeforeAnimation(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i3 > this.c || i4 > this.a) {
            ((FrescoImageView) ZeusTransformUtils.preCheckCast(this.mView, FrescoImageView.class, "com.byted.broadcast.lite")).tryFetchImage(i3, i4, i5, i6, i7, i8);
        }
    }
}

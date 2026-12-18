package com.lynx.tasm.ui.image;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Looper;
import android.view.MotionEvent;
import com.facebook.drawee.d.q;
import com.facebook.drawee.e.e;
import com.facebook.drawee.view.SimpleDraweeView;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.f;
import com.lynx.tasm.ui.image.b_.a;
import com.lynx.tasm.ui.image.b_.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import javax.xml.transform.Transformer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class FrescoImageView extends SimpleDraweeView {
    public static final int REMOTE_IMAGE_FADE_DURATION_MS = 300;
    private static final int sMaxRetryCount = 1;
    private static ConcurrentHashMap<String, b> sUrlImageSizeMap = new ConcurrentHashMap<>();
    private com.lynx.tasm.ui.image.b_.a mBigImageHelper;
    private Bitmap.Config mBitmapConfig;
    private com.lynx.tasm.behavior.ui.utils.b mBorderRadii;
    private com.lynx.tasm.ui.image.b_.c mCachedImageSource;
    private final Object mCallerContext;
    private String mCapInsets;
    private String mCapInsetsScale;
    private com.facebook.drawee.b.e mControllerForTesting;
    private com.facebook.drawee.b.e mControllerListener;
    private boolean mCoverStart;
    private com.facebook.imagepipeline.k.b mCurImageRequest;
    private boolean mDisableDefaultPlaceholder;
    private final com.facebook.drawee.b.b mDraweeControllerBuilder;
    private int mFadeDurationMs;
    private boolean mFixFrescoBug;
    private boolean mFrescoNinePatch;
    private d mGlobalImageLoadListener;
    private ReadableMap mHeaders;
    private com.lynx.tasm.ui.image.b_.c mImagePlaceholder;
    private com.lynx.tasm.ui.image.b_.c mImageSource;
    protected boolean mIsBorderRadiusDirty;
    protected boolean mIsDirty;
    public boolean mIsFrescoAttach;
    public boolean mIsFrescoVisible;
    private boolean mIsNoSubSampleMode;
    private com.facebook.imagepipeline.j.a mIterativeBoxBlurPostProcessor;
    private e mLoaderCallback;
    private Drawable mLoadingImageDrawable;
    private int mLoopCount;
    private int mOverlayColor;
    private float mPreFetchHeight;
    private float mPreFetchWidth;
    private boolean mProgressiveRenderingEnabled;
    private String mRawSrc;
    private com.facebook.common.g.a<?> mRef;
    private boolean mRepeat;
    private g mResizeMethod;
    private int mRetryCount;
    private q.b mScaleType;
    private int mShowCnt;
    private int mSourceImageHeight;
    private int mSourceImageWidth;
    private final List<com.lynx.tasm.ui.image.b_.c> mSources;
    private com.facebook.common.g.a<Bitmap> mTempPlaceHolder;
    private boolean mUseLocalCache;

    public boolean hasOverlappingRendering() {
        return false;
    }

    public void onImageRequestLoaded() {
    }

    public void onPostprocessorPreparing(List<com.facebook.imagepipeline.k.d> list) {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class b {
        private int a;
        private int b;

        public b(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public int a() {
            return this.a;
        }

        public int b() {
            return this.b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class c extends com.lynx.tasm.ui.image.a_.b {
        private String a;

        c(String str, int i, int i2, int i3, int i4, int i5, int i6, float[] fArr, q.b bVar, String str2, String str3, Bitmap.Config config) {
            super(str, i, i2, i3, i4, i5, i6, fArr, (q.b) ZeusTransformUtils.wrapperContextForParams(bVar, q.b.class, "com.byted.broadcast.lite"), str2, str3, config);
            this.a = str;
        }

        @Override // com.lynx.tasm.ui.image.a_.b
        public com.facebook.common.g.a<Bitmap> a(Bitmap bitmap, com.facebook.imagepipeline.b_.f fVar) {
            if (!FrescoImageView.sUrlImageSizeMap.containsKey(this.a)) {
                FrescoImageView.sUrlImageSizeMap.put(this.a, new b(bitmap.getWidth(), bitmap.getHeight()));
            }
            return super.a(bitmap, fVar);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    class a implements a.b {
        @Override // com.lynx.tasm.ui.image.b_.a.b
        public void a(String str) {
        }

        a() {
        }

        @Override // com.lynx.tasm.ui.image.b_.a.b
        public void a(a.c cVar) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                FrescoImageView.this.invalidate();
            } else {
                FrescoImageView.this.postInvalidate();
            }
        }
    }

    private static com.facebook.drawee.e.a buildHierarchy(Context context) {
        return new com.facebook.drawee.e.b(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite")).a(com.facebook.drawee.e.e.b(0.0f)).r();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FrescoImageView(android.content.Context r3, com.facebook.drawee.b.b r4, com.lynx.tasm.ui.image.d r5, java.lang.Object r6) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<com.lynx.tasm.ui.image.d> r0 = com.lynx.tasm.ui.image.d.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            com.lynx.tasm.ui.image.d r5 = (com.lynx.tasm.ui.image.d) r5
            com.facebook.drawee.e.a r0 = buildHierarchy(r3)
            r2.<init>(r3, r0)
            com.lynx.tasm.ui.image.g r3 = com.lynx.tasm.ui.image.g.RESIZE
            r2.mResizeMethod = r3
            r3 = 0
            r2.mLoopCount = r3
            r2.mSourceImageWidth = r3
            r2.mSourceImageHeight = r3
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            r2.mPreFetchWidth = r0
            r2.mPreFetchHeight = r0
            r2.mUseLocalCache = r3
            r2.mIsFrescoVisible = r3
            r2.mIsFrescoAttach = r3
            r2.mFrescoNinePatch = r3
            r0 = -1
            r2.mFadeDurationMs = r0
            r0 = 0
            r2.mBorderRadii = r0
            r2.mCapInsets = r0
            r2.mCapInsetsScale = r0
            r2.mIsNoSubSampleMode = r3
            r2.mRef = r0
            r2.mBitmapConfig = r0
            r2.mDisableDefaultPlaceholder = r3
            r2.mTempPlaceHolder = r0
            com.facebook.drawee.d.q$b r0 = com.lynx.tasm.ui.image.h.a()
            r2.mScaleType = r0
            r2.mDraweeControllerBuilder = r4
            r2.mGlobalImageLoadListener = r5
            r2.mCallerContext = r6
            java.util.LinkedList r4 = new java.util.LinkedList
            r4.<init>()
            r2.mSources = r4
            r2.mShowCnt = r3
            r2.mRepeat = r3
            r2.mCoverStart = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.ui.image.FrescoImageView.<init>(android.content.Context, com.facebook.drawee.b.b, com.lynx.tasm.ui.image.d, java.lang.Object):void");
    }

    public void setFrescoAttach() {
        doAttach();
    }

    public void setFrescoVisible() {
        Drawable drawable = getDrawable();
        if (drawable != null) {
            drawable.setVisible(true, false);
        }
    }

    public void setBlurRadius(int i) {
        if (i == 0) {
            this.mIterativeBoxBlurPostProcessor = null;
        } else {
            this.mIterativeBoxBlurPostProcessor = new com.facebook.imagepipeline.j.a(i);
        }
        this.mIsDirty = true;
    }

    public void setBorderColor(int i) {
        this.mIsDirty = true;
    }

    public void setOverlayColor(int i) {
        this.mOverlayColor = i;
        this.mIsDirty = true;
    }

    public void setBorderWidth(float f2) {
        this.mIsDirty = true;
    }

    public void setBorderRadius(com.lynx.tasm.behavior.ui.utils.b bVar) {
        this.mBorderRadii = bVar;
        this.mIsDirty = true;
        this.mIsBorderRadiusDirty = true;
    }

    public void setCapInsets(String str) {
        this.mCapInsets = str;
        this.mIsDirty = true;
    }

    public void setCapInsetsScale(String str) {
        this.mCapInsetsScale = str;
        this.mIsDirty = true;
    }

    public void setScaleType(q.b bVar) {
        this.mScaleType = (q.b) ZeusTransformUtils.wrapperContextForParams(bVar, q.b.class, "com.byted.broadcast.lite");
        this.mIsDirty = true;
    }

    public void setCoverStart(boolean z) {
        this.mCoverStart = z;
        this.mIsDirty = true;
    }

    public q.b getFrescoScaleType() {
        return this.mScaleType;
    }

    public void setResizeMethod(g gVar) {
        this.mResizeMethod = gVar;
        this.mIsDirty = true;
    }

    private void onSourceSetted() {
        int i = this.mShowCnt + 1;
        this.mShowCnt = i;
        com.lynx.tasm.ui.image.b_.a aVar = this.mBigImageHelper;
        if (aVar != null) {
            aVar.a(i);
        }
    }

    public void setSource(ReadableArray readableArray) {
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, "com.byted.broadcast.lite");
        this.mSources.clear();
        if (readableArray2 != null && readableArray2.size() != 0) {
            if (readableArray2.size() == 1) {
                String string = readableArray2.getMap(0).getString("uri");
                com.lynx.tasm.ui.image.b_.c cVar = new com.lynx.tasm.ui.image.b_.c((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), string);
                this.mSources.add(cVar);
                if (Uri.EMPTY.equals(cVar.b())) {
                    warnImageSource(string);
                }
            } else {
                for (int i = 0; i < readableArray2.size(); i++) {
                    ReadableMap map = readableArray2.getMap(i);
                    String string2 = map.getString("uri");
                    com.lynx.tasm.ui.image.b_.c cVar2 = new com.lynx.tasm.ui.image.b_.c((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), string2, map.getDouble("width"), map.getDouble("height"));
                    this.mSources.add(cVar2);
                    if (Uri.EMPTY.equals(cVar2.b())) {
                        warnImageSource(string2);
                    }
                }
            }
        }
        onSourceSetted();
        this.mIsDirty = true;
    }

    public void setSrc(String str) {
        this.mRawSrc = str;
        this.mRetryCount = 1;
        setSrc(str, true);
    }

    public void setSrcSkippingRedirection(String str) {
        setSrc(str, false);
    }

    private void setSrc(String str, boolean z) {
        if (z) {
            str = com.lynx.tasm.behavior.ui.image.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), str);
        }
        this.mSources.clear();
        if (str != null && !str.isEmpty()) {
            com.lynx.tasm.ui.image.b_.c cVar = new com.lynx.tasm.ui.image.b_.c((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), str);
            this.mSources.add(cVar);
            if (Uri.EMPTY.equals(cVar.b())) {
                warnImageSource(str);
            }
        } else {
            setController(null);
        }
        onSourceSetted();
        com.facebook.common.g.a<?> aVar = this.mRef;
        if (aVar != null) {
            aVar.close();
            this.mRef = null;
        }
        if (this.mTempPlaceHolder != null) {
            com.facebook.drawee.e.a aVar2 = (com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(getHierarchy(), com.facebook.drawee.e.a.class, "com.byted.broadcast.lite");
            if (aVar2 != null) {
                aVar2.b((Drawable) null);
            }
            this.mTempPlaceHolder.close();
            this.mTempPlaceHolder = null;
        }
        this.mIsDirty = true;
    }

    public void setPlaceholder(String str) {
        setPlaceholder(str, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setPlaceholder(String str, boolean z) {
        if (z) {
            str = com.lynx.tasm.behavior.ui.image.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), str);
        }
        if (str != null && !str.isEmpty()) {
            com.lynx.tasm.ui.image.b_.c cVar = new com.lynx.tasm.ui.image.b_.c((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), str);
            this.mImagePlaceholder = cVar;
            if (Uri.EMPTY.equals(cVar.b())) {
                warnImageSource(str);
            }
        }
        this.mIsDirty = true;
    }

    public String getSrc() {
        List<com.lynx.tasm.ui.image.b_.c> list = this.mSources;
        if (list == null || list.size() <= 0 || this.mSources.get(0) == null) {
            return null;
        }
        return ((com.lynx.tasm.ui.image.b_.c) ZeusTransformUtils.preCheckCast(this.mSources.get(0), com.lynx.tasm.ui.image.b_.c.class, "com.byted.broadcast.lite")).b().toString();
    }

    public void setSource(String str) {
        this.mSources.clear();
        if (str != null) {
            com.lynx.tasm.ui.image.b_.c cVar = new com.lynx.tasm.ui.image.b_.c((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), str);
            this.mSources.add(cVar);
            if (Uri.EMPTY.equals(cVar.b())) {
                warnImageSource(str);
            }
        }
        onSourceSetted();
        this.mIsDirty = true;
    }

    public void setLoadingIndicatorSource(String str) {
        Drawable b2 = com.lynx.tasm.ui.image.b_.e.a().b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), str);
        this.mLoadingImageDrawable = b2 != null ? new com.facebook.drawee.d.b(b2, 1000) : null;
        this.mIsDirty = true;
    }

    public void setProgressiveRenderingEnabled(boolean z) {
        this.mProgressiveRenderingEnabled = z;
    }

    public void setFadeDuration(int i) {
        this.mFadeDurationMs = i;
    }

    public void setNoSubSampleMode(boolean z) {
        this.mIsNoSubSampleMode = z;
    }

    public void setHeaders(ReadableMap readableMap) {
        this.mHeaders = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, "com.byted.broadcast.lite");
    }

    public com.facebook.imagepipeline.k.c createImageRequestBuilder(Uri uri) {
        com.facebook.imagepipeline.k.c a2 = com.facebook.imagepipeline.k.c.a(uri);
        com.lynx.tasm.ui.image.b_.b.a(a2);
        return a2;
    }

    public void setRepeat(boolean z) {
        this.mRepeat = z;
    }

    public void setLocalCache(boolean z) {
        this.mUseLocalCache = z;
    }

    public void setFrescoNinePatch(boolean z) {
        this.mFrescoNinePatch = z;
    }

    public com.facebook.imagepipeline.k.b createImageRequest(com.lynx.tasm.ui.image.b_.c cVar, int i, int i2, int i3, int i4, int i5, int i6, float[] fArr, q.b bVar) {
        boolean z;
        LinkedList linkedList;
        q.b bVar2 = (q.b) ZeusTransformUtils.wrapperContextForParams(bVar, q.b.class, "com.byted.broadcast.lite");
        if (cVar == null) {
            return null;
        }
        boolean shouldResize = shouldResize(cVar);
        boolean z2 = (bVar2 == q.b.g || bVar2 == q.b.h) ? false : true;
        LinkedList linkedList2 = new LinkedList();
        if (z2) {
            z = shouldResize;
            linkedList = linkedList2;
            linkedList.add(new c(cVar.b().toString(), i, i2, i3, i4, i5, i6, fArr, bVar2, this.mCapInsets, this.mCapInsetsScale, this.mBitmapConfig));
        } else {
            z = shouldResize;
            linkedList = linkedList2;
        }
        com.facebook.imagepipeline.j.a aVar = this.mIterativeBoxBlurPostProcessor;
        if (aVar != null) {
            linkedList.add(aVar);
        }
        onPostprocessorPreparing(linkedList);
        com.facebook.imagepipeline.k.d a2 = k.a(linkedList);
        com.facebook.imagepipeline.common.d dVar = z ? new com.facebook.imagepipeline.common.d(i, i2) : null;
        Bitmap.Config config = this.mBitmapConfig;
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        com.facebook.imagepipeline.k.c b2 = createImageRequestBuilder(cVar.b()).a(dVar).a(true).a(new com.facebook.imagepipeline.common.c().a(config).l()).b(this.mProgressiveRenderingEnabled);
        if (isSupportPostProcess()) {
            b2.a(a2);
        }
        return com.lynx.tasm.ui.image.a_.d.a(b2, this.mHeaders);
    }

    public void maybeUpdateView() {
        if ((!this.mIsDirty || hasMultipleSources() || getWidth() <= 0 || getHeight() <= 0) && this.mPreFetchWidth <= 0.0f && this.mPreFetchHeight <= 0.0f) {
            return;
        }
        if (getWidth() > 0 && getHeight() > 0) {
            maybeUpdateViewInternal(getWidth(), getHeight(), getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        } else {
            tryFetchImage((int) this.mPreFetchWidth, (int) this.mPreFetchHeight, getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
    }

    private void maybeUpdateViewInternal(int i, int i2, int i3, int i4, int i5, int i6) {
        com.lynx.tasm.ui.image.b_.c cVar;
        com.facebook.drawee.e.e b2;
        setSourceImage();
        com.lynx.tasm.ui.image.b_.c cVar2 = this.mImageSource;
        if (cVar2 == null && this.mImagePlaceholder == null) {
            return;
        }
        if (!shouldResize(cVar2) || (i > 0 && i2 > 0)) {
            tryFetchImageFromLocalCache(i, i2);
            com.facebook.drawee.e.a aVar = (com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(getHierarchy(), com.facebook.drawee.e.a.class, "com.byted.broadcast.lite");
            if (!this.mFixFrescoBug) {
                aVar.a(this.mScaleType);
            }
            if (this.mScaleType == q.b.g && this.mCoverStart) {
                i iVar = new i();
                this.mScaleType = iVar;
                aVar.a(iVar);
            }
            Drawable drawable = this.mLoadingImageDrawable;
            if (drawable != null) {
                aVar.a(drawable, q.b.e);
            }
            boolean z = (this.mScaleType == q.b.g || this.mScaleType == q.b.h) ? false : true;
            float[] fArr = null;
            com.lynx.tasm.behavior.ui.utils.b bVar = this.mBorderRadii;
            if (bVar != null) {
                if (bVar.a(i + i3 + i5, i2 + i4 + i6)) {
                    this.mIsBorderRadiusDirty = true;
                }
                fArr = adjustBorderRadiusArrayWithPadding(this.mBorderRadii.c());
            }
            float[] fArr2 = fArr;
            if (this.mIsBorderRadiusDirty) {
                if (!z && fArr2 != null) {
                    b2 = com.facebook.drawee.e.e.b(fArr2);
                } else {
                    b2 = com.facebook.drawee.e.e.b(0.0f);
                }
                int i7 = this.mOverlayColor;
                if (i7 != 0) {
                    b2.a(i7);
                } else {
                    b2.a(e.a.b);
                }
                aVar.a(b2);
                this.mIsBorderRadiusDirty = true;
            }
            int i8 = this.mFadeDurationMs;
            if (i8 < 0) {
                i8 = 0;
            }
            aVar.a(i8);
            com.facebook.imagepipeline.k.b createImageRequest = createImageRequest(this.mImageSource, i, i2, 0, 0, 0, 0, fArr2, this.mScaleType);
            this.mCurImageRequest = createImageRequest;
            com.facebook.imagepipeline.k.b createImageRequest2 = createImageRequest(this.mCachedImageSource, i, i2, 0, 0, 0, 0, fArr2, this.mScaleType);
            com.facebook.imagepipeline.k.b createImageRequest3 = createImageRequest(this.mImagePlaceholder, i, i2, 0, 0, 0, 0, fArr2, this.mScaleType);
            if (createImageRequest2 == null) {
                createImageRequest2 = createImageRequest3;
            }
            d dVar = this.mGlobalImageLoadListener;
            if (dVar != null && (cVar = this.mImageSource) != null) {
                dVar.a(cVar.b());
            }
            this.mDraweeControllerBuilder.c();
            final WeakReference weakReference = new WeakReference(this);
            this.mDraweeControllerBuilder.c(true).a(this.mCallerContext).b(getController()).b(createImageRequest).c(createImageRequest2);
            final String str = this.mRawSrc;
            com.facebook.drawee.b.c<com.facebook.imagepipeline.g.f> cVar3 = new com.facebook.drawee.b.c<com.facebook.imagepipeline.g.f>() { // from class: com.lynx.tasm.ui.image.FrescoImageView.1
                public /* synthetic */ void onFinalImageSet(String str2, Object obj, Animatable animatable) {
                    a(str2, (com.facebook.imagepipeline.g.f) ZeusTransformUtils.preCheckCast(obj, com.facebook.imagepipeline.g.f.class, "com.byted.broadcast.lite"), (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite"));
                }

                public void onSubmit(String str2, Object obj) {
                    LLog.e("FrescoImageView", "onFinalImageSet");
                }

                public void a(String str2, com.facebook.imagepipeline.g.f fVar, Animatable animatable) {
                    com.facebook.imagepipeline.g.f fVar2 = (com.facebook.imagepipeline.g.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.facebook.imagepipeline.g.f.class, "com.byted.broadcast.lite");
                    Animatable animatable2 = (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite");
                    if (weakReference.get() != null) {
                        ((FrescoImageView) ZeusTransformUtils.preCheckCast(weakReference.get(), FrescoImageView.class, "com.byted.broadcast.lite")).onImageRequestLoaded();
                    }
                    if (FrescoImageView.this.mDisableDefaultPlaceholder && ZeusTransformUtils.instanceOf(fVar2, com.facebook.imagepipeline.g.d.class)) {
                        FrescoImageView.this.mTempPlaceHolder = ((com.facebook.imagepipeline.g.d) ZeusTransformUtils.preCheckCast(fVar2, com.facebook.imagepipeline.g.d.class, "com.byted.broadcast.lite")).g();
                        com.facebook.drawee.e.a aVar2 = (com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(FrescoImageView.this.getHierarchy(), com.facebook.drawee.e.a.class, "com.byted.broadcast.lite");
                        if (aVar2 != null && FrescoImageView.this.mTempPlaceHolder != null && FrescoImageView.this.mTempPlaceHolder.a() != null) {
                            aVar2.b(new BitmapDrawable(ZeusTransformUtils.getResources(FrescoImageView.this, "com.byted.broadcast.lite"), (Bitmap) ZeusTransformUtils.preCheckCast(FrescoImageView.this.mTempPlaceHolder.a(), Bitmap.class, "com.byted.broadcast.lite")));
                        }
                    }
                    if (FrescoImageView.sUrlImageSizeMap.containsKey(FrescoImageView.this.mImageSource.b().toString())) {
                        b bVar2 = (b) ZeusTransformUtils.preCheckCast(FrescoImageView.sUrlImageSizeMap.get(FrescoImageView.this.mImageSource.b().toString()), b.class, "com.byted.broadcast.lite");
                        FrescoImageView.this.mSourceImageHeight = bVar2.b();
                        FrescoImageView.this.mSourceImageWidth = bVar2.a();
                    } else {
                        FrescoImageView.this.mSourceImageWidth = fVar2.a();
                        FrescoImageView.this.mSourceImageHeight = fVar2.b();
                    }
                    if (FrescoImageView.this.mLoaderCallback != null) {
                        FrescoImageView.this.mLoaderCallback.a(FrescoImageView.this.mSourceImageWidth, FrescoImageView.this.mSourceImageHeight);
                    }
                    if (ZeusTransformUtils.instanceOf(animatable2, com.facebook.fresco.animation.b.a.class)) {
                        com.facebook.fresco.animation.b.a aVar3 = (com.facebook.fresco.animation.b.a) ZeusTransformUtils.preCheckCast(animatable2, com.facebook.fresco.animation.b.a.class, "com.byted.broadcast.lite");
                        aVar3.a(new com.lynx.tasm.ui.image.a_.c(aVar3.b(), FrescoImageView.this.getLoopCount()));
                        com.lynx.tasm.ui.image.b_.b.a(aVar3);
                    }
                    LLog.e("FrescoImageView", "onFinalImageSet");
                }

                public void onFailure(String str2, Throwable th) {
                    if (FrescoImageView.this.retryWithRawSrc(str)) {
                        return;
                    }
                    FrescoImageView.this.mIsDirty = true;
                    if (FrescoImageView.this.mLoaderCallback != null) {
                        FrescoImageView.this.mLoaderCallback.a("Android FrescoImageView loading image failed, and the url is " + FrescoImageView.this.getSrc() + ". The Fresco throw error msg is " + th.getMessage());
                    }
                    LLog.e("FrescoImageView", "onFailed src:" + str + "with reason" + th.getMessage());
                }
            };
            this.mControllerListener = cVar3;
            if (this.mControllerForTesting == null) {
                this.mDraweeControllerBuilder.a(cVar3);
            } else {
                com.facebook.drawee.b.g gVar = new com.facebook.drawee.b.g();
                gVar.a(this.mControllerListener);
                gVar.a(this.mControllerForTesting);
                this.mDraweeControllerBuilder.a(gVar);
            }
            setController(this.mDraweeControllerBuilder.j());
            this.mIsDirty = false;
            this.mDraweeControllerBuilder.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean retryWithRawSrc(String str) {
        if (str != null && str.equals(this.mRawSrc) && str.startsWith("http")) {
            int i = this.mRetryCount;
            this.mRetryCount = i - 1;
            if (i > 0) {
                setSrc(str, false);
                maybeUpdateView();
                return true;
            }
        }
        return false;
    }

    public void setControllerListener(com.facebook.drawee.b.e eVar) {
        this.mControllerForTesting = (com.facebook.drawee.b.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.facebook.drawee.b.e.class, "com.byted.broadcast.lite");
        this.mIsDirty = true;
        maybeUpdateView();
    }

    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i <= 0 || i2 <= 0) {
            return;
        }
        this.mIsDirty = this.mIsDirty || hasMultipleSources();
        maybeUpdateView();
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.mIsFrescoVisible) {
            setFrescoVisible();
        }
        if (this.mIsFrescoAttach) {
            setFrescoAttach();
        }
    }

    private boolean hasMultipleSources() {
        return this.mSources.size() > 1;
    }

    private void setSourceImage() {
        this.mImageSource = null;
        if (this.mSources.isEmpty()) {
            return;
        }
        if (hasMultipleSources()) {
            d.a a2 = com.lynx.tasm.ui.image.b_.d.a(getWidth(), getHeight(), this.mSources);
            this.mImageSource = a2.a();
            this.mCachedImageSource = a2.b();
            return;
        }
        this.mImageSource = (com.lynx.tasm.ui.image.b_.c) ZeusTransformUtils.preCheckCast(this.mSources.get(0), com.lynx.tasm.ui.image.b_.c.class, "com.byted.broadcast.lite");
    }

    private boolean shouldResize(com.lynx.tasm.ui.image.b_.c cVar) {
        if (cVar == null) {
            return false;
        }
        return this.mResizeMethod == g.AUTO ? com.facebook.common.j.f.d(cVar.b()) || com.facebook.common.j.f.c(cVar.b()) : this.mResizeMethod == g.RESIZE;
    }

    private void warnImageSource(String str) {
        LLog.d("Lynx", "Warning: Image source \"" + str + "\" doesn't exist");
    }

    public void setImageLoaderCallback(e eVar) {
        this.mLoaderCallback = eVar;
    }

    private boolean isSupportPostProcess() {
        com.lynx.tasm.ui.image.b_.c cVar = this.mImageSource;
        if (cVar == null) {
            return false;
        }
        String lowerCase = cVar.b().toString().toLowerCase();
        return (lowerCase.endsWith(".gif") || lowerCase.endsWith(".apng")) ? false : true;
    }

    private float[] adjustBorderRadiusArrayWithPadding(float[] fArr) {
        if (fArr == null || fArr.length != 8) {
            return null;
        }
        float[] fArr2 = new float[8];
        fArr2[0] = getPaddingLeft();
        fArr2[1] = getPaddingTop();
        fArr2[2] = getPaddingRight();
        fArr2[3] = getPaddingTop();
        fArr2[4] = getPaddingRight();
        fArr2[5] = getPaddingBottom();
        fArr2[6] = getPaddingLeft();
        fArr2[7] = getPaddingBottom();
        for (int i = 0; i < 8; i++) {
            fArr2[i] = Math.max(0.0f, fArr[i] - fArr2[i]);
        }
        return fArr2;
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        try {
            return super.onTouchEvent(motionEvent);
        } catch (Throwable th) {
            LLog.e("Lynx FrescoImageView", "catch onTouchEvent exception: " + th.toString());
            return false;
        }
    }

    public void onDraw(Canvas canvas) {
        e eVar = this.mLoaderCallback;
        if (eVar != null) {
            eVar.b(getWidth(), getHeight());
            if (this.mLoaderCallback.a()) {
                return;
            }
        }
        com.facebook.common.g.a<?> aVar = this.mRef;
        if (aVar != null && aVar.d() && this.mUseLocalCache) {
            Bitmap bitmap = null;
            Object a2 = this.mRef.a();
            if (ZeusTransformUtils.instanceOf(a2, com.facebook.imagepipeline.g.b.class)) {
                bitmap = ((com.facebook.imagepipeline.g.b) ZeusTransformUtils.preCheckCast(a2, com.facebook.imagepipeline.g.b.class, "com.byted.broadcast.lite")).f();
            } else if (ZeusTransformUtils.instanceOf(a2, Bitmap.class)) {
                bitmap = (Bitmap) ZeusTransformUtils.preCheckCast(a2, Bitmap.class, "com.byted.broadcast.lite");
            }
            Bitmap bitmap2 = bitmap;
            if (bitmap2 != null) {
                LLog.c("Lynx Android Image", "draw image from local cache");
                if (com.lynx.tasm.ui.image.a_.b.a(canvas.getWidth(), canvas.getHeight(), bitmap2.getWidth(), bitmap2.getHeight(), this.mScaleType, this.mCapInsets, this.mCapInsetsScale, canvas, bitmap2)) {
                    return;
                }
            }
        }
        if (!this.mFrescoNinePatch && this.mCapInsets != null) {
            LLog.c("Lynx Android Image", "load origin bitmap to draw image with cap-insets");
            if (this.mBigImageHelper == null) {
                this.mBigImageHelper = new com.lynx.tasm.ui.image.b_.a(new a(), this.mShowCnt);
            }
            if (this.mBigImageHelper.c((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), canvas, this.mCurImageRequest, new a.C0002a(this.mShowCnt, getWidth(), getHeight(), this.mRepeat, this.mScaleType, getSrc(), com.lynx.tasm.ui.image.b_.a.a(canvas), this.mCapInsets, this.mCapInsetsScale))) {
                return;
            }
        }
        TraceEvent.a("FrescoImageView.onDraw");
        if (this.mIsNoSubSampleMode || (getController() != null && getController().r() == null && this.mCapInsets == null)) {
            if (this.mBigImageHelper == null) {
                this.mBigImageHelper = new com.lynx.tasm.ui.image.b_.a(new a(), this.mShowCnt);
            }
            a.C0002a c0002a = new a.C0002a(this.mShowCnt, getWidth(), getHeight(), this.mRepeat, this.mScaleType, getSrc(), com.lynx.tasm.ui.image.b_.a.a(canvas), this.mCapInsets, this.mCapInsetsScale);
            if (this.mIsNoSubSampleMode && this.mBigImageHelper.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), canvas, this.mCurImageRequest, c0002a)) {
                TraceEvent.b("FrescoImageView.onDraw");
                return;
            } else if (this.mBigImageHelper.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), canvas, this.mCurImageRequest, c0002a)) {
                TraceEvent.b("FrescoImageView.onDraw");
                return;
            }
        }
        try {
            super.onDraw(canvas);
        } catch (OutOfMemoryError e2) {
            LLog.e("FrescoImageView", e2.getMessage());
        }
        TraceEvent.b("FrescoImageView.onDraw");
    }

    public void setBitmapConfig(Bitmap.Config config) {
        this.mBitmapConfig = config;
        this.mIsDirty = true;
    }

    public void setLoopCount(int i) {
        this.mLoopCount = i;
    }

    public void setPreFetchWidth(float f2) {
        this.mPreFetchWidth = f2;
    }

    public void setPreFetchHeight(float f2) {
        this.mPreFetchHeight = f2;
    }

    public void setDisableDefaultPlaceHolder(boolean z) {
        this.mDisableDefaultPlaceholder = z;
    }

    public int getLoopCount() {
        return this.mLoopCount;
    }

    public void destroy() {
        com.lynx.tasm.ui.image.b_.a aVar = this.mBigImageHelper;
        if (aVar != null) {
            aVar.a();
        }
        com.facebook.common.g.a<?> aVar2 = this.mRef;
        if (aVar2 != null) {
            aVar2.close();
            this.mRef = null;
        }
        if (this.mTempPlaceHolder != null) {
            com.facebook.drawee.e.a aVar3 = (com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(getHierarchy(), com.facebook.drawee.e.a.class, "com.byted.broadcast.lite");
            if (aVar3 != null) {
                aVar3.b((Drawable) null);
            }
            this.mTempPlaceHolder.close();
            this.mTempPlaceHolder = null;
        }
    }

    public void markDirty() {
        this.mIsDirty = true;
    }

    public void tryFetchImage(int i, int i2, int i3, int i4, int i5, int i6) {
        maybeUpdateViewInternal(i, i2, i3, i4, i5, i6);
    }

    public void tryFetchImageFromLocalCache(int i, int i2) {
        com.lynx.tasm.ui.image.b_.c cVar = this.mImageSource;
        if (cVar == null || cVar.a() == null || !this.mUseLocalCache || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        final String a2 = this.mImageSource.a();
        com.lynx.tasm.behavior.ui.image.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), (String) null, a2, i, i2, (Transformer) null, new glide.a() { // from class: com.lynx.tasm.ui.image.FrescoImageView.2
            public void a(final Object obj, Throwable th) {
                if (ZeusTransformUtils.instanceOf(obj, com.facebook.common.g.a.class)) {
                    Runnable runnable = new Runnable() { // from class: com.lynx.tasm.ui.image.FrescoImageView.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (FrescoImageView.this.mImageSource == null || !a2.equals(FrescoImageView.this.mImageSource.a())) {
                                return;
                            }
                            FrescoImageView.this.mRef = ((com.facebook.common.g.a) ZeusTransformUtils.preCheckCast(obj, com.facebook.common.g.a.class, "com.byted.broadcast.lite")).b();
                            FrescoImageView.this.postInvalidate();
                        }
                    };
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        runnable.run();
                    } else {
                        FrescoImageView.this.post(runnable);
                    }
                }
            }
        });
    }

    public void fixFrescoWebPBug(boolean z) {
        this.mFixFrescoBug = z;
    }
}

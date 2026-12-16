package com.lynx.tasm.ui.image;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Shader;
import com.facebook.drawee.d.q;
import com.facebook.imagepipeline.nativecode.NativeBlurFilter;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class FrescoFilterImageView extends FrescoImageView {
    private int mBlurRadius;
    private com.facebook.common.g.a<com.facebook.imagepipeline.g.c> mShadowBitmapRef;
    private com.facebook.cache.a.i mShadowCacheKey;
    private int mShadowColor;
    private int mShadowOffsetX;
    private int mShadowOffsetY;
    private int mShadowRadius;

    public FrescoFilterImageView(Context context, com.facebook.drawee.b.b bVar, d dVar, Object obj) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), bVar, (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite"), obj);
    }

    public void setShadowOffsetX(int i) {
        if (this.mShadowOffsetX != i) {
            this.mShadowOffsetX = i;
            markShadowDirty();
        }
    }

    public void setShadowOffsetY(int i) {
        if (this.mShadowOffsetY != i) {
            this.mShadowOffsetY = i;
            markShadowDirty();
        }
    }

    public void setShadowColor(int i) {
        if (this.mShadowColor != i) {
            this.mShadowColor = i;
            markShadowDirty();
        }
    }

    public void setShadowRadius(int i) {
        if (this.mShadowRadius != i) {
            this.mShadowRadius = i;
            markShadowDirty();
        }
    }

    @Override // com.lynx.tasm.ui.image.FrescoImageView
    public void setBlurRadius(int i) {
        if (this.mBlurRadius != i) {
            this.mBlurRadius = i;
            markShadowDirty();
        }
    }

    public void markShadowDirty() {
        this.mIsDirty = true;
    }

    public boolean isShadowDirty() {
        return this.mIsDirty;
    }

    @Override // com.lynx.tasm.ui.image.FrescoImageView
    public void setBorderRadius(com.lynx.tasm.behavior.ui.utils.b bVar) {
        super.setBorderRadius(bVar);
    }

    @Override // com.lynx.tasm.ui.image.FrescoImageView
    public void onDraw(Canvas canvas) {
        com.facebook.common.g.a<com.facebook.imagepipeline.g.c> aVar = this.mShadowBitmapRef;
        if (aVar != null && aVar.d() && this.mShadowBitmapRef.a() != null && getWidth() != 0 && getHeight() != 0) {
            canvas.drawBitmap(((com.facebook.imagepipeline.g.d) ZeusTransformUtils.preCheckCast(this.mShadowBitmapRef.a(), com.facebook.imagepipeline.g.d.class, "com.byted.broadcast.lite")).f(), 0.0f, 0.0f, (Paint) null);
        } else {
            super.onDraw(canvas);
        }
    }

    @Override // com.lynx.tasm.ui.image.FrescoImageView
    public void onPostprocessorPreparing(List<com.facebook.imagepipeline.k.d> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (getWidth() == 0 || getHeight() == 0) {
            return;
        }
        if (this.mShadowRadius == 0 && this.mShadowColor == 0 && this.mBlurRadius == 0) {
            return;
        }
        com.facebook.common.g.a<com.facebook.imagepipeline.g.c> aVar = this.mShadowBitmapRef;
        if (aVar != null) {
            com.facebook.common.g.a.c(aVar);
            this.mShadowBitmapRef = null;
        }
        list2.add(new a(getWidth(), getHeight(), getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom(), getFrescoScaleType(), this.mShadowOffsetX, this.mShadowOffsetY, this.mShadowColor, this.mShadowRadius, this.mBlurRadius, this.mShadowCacheKey));
    }

    @Override // com.lynx.tasm.ui.image.FrescoImageView
    public void onImageRequestLoaded() {
        if (this.mShadowCacheKey != null) {
            this.mShadowBitmapRef = com.facebook.common.g.a.b(com.facebook.drawee.backends.pipeline.c.b().e().a(this.mShadowCacheKey));
            invalidate();
        }
    }

    @Override // com.lynx.tasm.ui.image.FrescoImageView
    public void maybeUpdateView() {
        if (isShadowDirty() && getSrc() != null) {
            this.mShadowCacheKey = new com.facebook.cache.a.i(generateShadowCacheKey());
        }
        super.maybeUpdateView();
    }

    String generateShadowCacheKey() {
        return getSrc() + getWidth() + getHeight() + getPaddingBottom() + getPaddingTop() + getPaddingLeft() + getPaddingRight() + getFrescoScaleType() + this.mShadowOffsetX + this.mShadowOffsetY + this.mShadowColor + this.mShadowRadius;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static class a extends com.facebook.imagepipeline.k.a {
        private int a;
        private int b;
        private int c;

        /* renamed from: d, reason: collision with root package name */
        private int f72d;

        /* renamed from: f, reason: collision with root package name */
        private int f73f;

        /* renamed from: g, reason: collision with root package name */
        private int f74g;
        private int h;
        private int i;
        private int j;
        private int k;
        private int l;
        private com.facebook.cache.a.d m;
        private q.b n;

        public String a() {
            return "ShadowPostProcessor";
        }

        a(int i, int i2, int i3, int i4, int i5, int i6, q.b bVar, int i7, int i8, int i9, int i10, int i11, com.facebook.cache.a.d dVar) {
            q.b bVar2 = (q.b) ZeusTransformUtils.wrapperContextForParams(bVar, q.b.class, "com.byted.broadcast.lite");
            com.facebook.cache.a.d dVar2 = (com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.cache.a.d.class, "com.byted.broadcast.lite");
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.f74g = i4;
            this.f72d = i5;
            this.f73f = i6;
            this.n = bVar2;
            this.h = i7;
            this.i = i8;
            this.j = i9;
            this.k = i10;
            this.l = i11;
            this.m = dVar2;
        }

        public void a(Bitmap bitmap, Bitmap bitmap2) {
            com.facebook.common.g.a aVar;
            super.a(bitmap, bitmap2);
            if (this.a == 0 || this.b == 0) {
                return;
            }
            if (this.k == 0 && this.j == 0 && this.l == 0) {
                return;
            }
            com.facebook.common.g.a aVar2 = null;
            try {
                Bitmap b = b(bitmap2);
                com.facebook.common.g.a a = com.facebook.drawee.backends.pipeline.c.b().k().a(this.a, this.b, bitmap2.getConfig());
                try {
                    Canvas canvas = new Canvas((Bitmap) ZeusTransformUtils.preCheckCast(a.a(), Bitmap.class, "com.byted.broadcast.lite"));
                    if (this.j != 0) {
                        Paint paint = new Paint();
                        paint.setFlags(3);
                        paint.setColorFilter(new PorterDuffColorFilter(this.j, PorterDuff.Mode.SRC_IN));
                        canvas.drawBitmap(b, this.h, this.i, paint);
                    }
                    if (this.k != 0) {
                        NativeBlurFilter.a((Bitmap) ZeusTransformUtils.preCheckCast(a.a(), Bitmap.class, "com.byted.broadcast.lite"), 3, this.k);
                    }
                    canvas.drawBitmap(b, 0.0f, 0.0f, (Paint) null);
                    if (this.l != 0) {
                        NativeBlurFilter.a((Bitmap) ZeusTransformUtils.preCheckCast(a.a(), Bitmap.class, "com.byted.broadcast.lite"), 3, this.l);
                    }
                    aVar2 = com.facebook.common.g.a.a(new com.facebook.imagepipeline.g.d(a, com.facebook.imagepipeline.g.g.a, 0));
                    com.facebook.drawee.backends.pipeline.c.b().e().a(this.m, aVar2);
                    if (a != null) {
                        com.facebook.common.g.a.c(a);
                    }
                    if (aVar2 != null) {
                        com.facebook.common.g.a.c(aVar2);
                    }
                } catch (Throwable th) {
                    th = th;
                    aVar = aVar2;
                    aVar2 = a;
                    if (aVar2 != null) {
                        com.facebook.common.g.a.c(aVar2);
                    }
                    if (aVar != null) {
                        com.facebook.common.g.a.c(aVar);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                aVar = null;
            }
        }

        public Bitmap b(Bitmap bitmap) {
            int i;
            RectF rectF;
            RectF rectF2;
            int i2 = this.a;
            if (i2 == 0 || (i = this.b) == 0) {
                return bitmap;
            }
            Bitmap createBitmap = Bitmap.createBitmap(i2, i, bitmap.getConfig());
            Matrix matrix = new Matrix();
            Canvas canvas = new Canvas(createBitmap);
            canvas.translate(this.c, this.f74g);
            canvas.clipRect(0, 0, i2 - this.f72d, i - this.f73f);
            canvas.drawARGB(0, 0, 0, 0);
            Paint paint = new Paint(1);
            float f2 = (i2 - this.c) - this.f72d;
            float f3 = (i - this.f74g) - this.f73f;
            BitmapShader bitmapShader = new BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
            float width = bitmap.getWidth();
            float height = bitmap.getHeight();
            if (this.n == q.b.a) {
                matrix.setScale(f2 / width, f3 / height);
                matrix.postTranslate(0.0f, 0.0f);
                rectF = new RectF(0.0f, 0.0f, f2 + 0.0f, f3 + 0.0f);
            } else if (this.n == q.b.c) {
                float f4 = f2 / width;
                float f5 = f3 / height;
                if (f4 > f5) {
                    float f6 = width * f5;
                    float f7 = ((f2 - f6) / 2.0f) + 0.0f;
                    rectF = new RectF(f7, 0.0f, f6 + f7, f3 + 0.0f);
                    matrix.setScale(f5, f5);
                    matrix.postTranslate(f7, 0.0f);
                } else {
                    float f8 = height * f4;
                    float f9 = ((f3 - f8) / 2.0f) + 0.0f;
                    rectF2 = new RectF(0.0f, f9, f2 + 0.0f, f8 + f9);
                    matrix.setScale(f4, f4);
                    matrix.postTranslate(0.0f, f9);
                    rectF = rectF2;
                }
            } else if (this.n == q.b.g) {
                float f10 = f2 / width;
                float f11 = f3 / height;
                if (f10 > f11) {
                    rectF2 = new RectF(0.0f, 0.0f, f2 + 0.0f, f3 + 0.0f);
                    matrix.setScale(f10, f10);
                    matrix.postTranslate(0.0f, ((f3 - (height * f10)) / 2.0f) + 0.0f);
                } else {
                    float f12 = ((f2 - (width * f11)) / 2.0f) + 0.0f;
                    rectF2 = new RectF(0.0f, 0.0f, f2 + 0.0f, f3 + 0.0f);
                    matrix.setScale(f11, f11);
                    matrix.postTranslate(f12, 0.0f);
                }
                rectF = rectF2;
            } else {
                RectF rectF3 = new RectF(0.0f, 0.0f, f2, f3);
                matrix.setTranslate(Math.round((f2 - width) * 0.5f), Math.round((f3 - height) * 0.5f));
                rectF = rectF3;
            }
            bitmapShader.setLocalMatrix(matrix);
            paint.setShader(bitmapShader);
            paint.setFilterBitmap(true);
            canvas.drawRect(rectF, paint);
            return createBitmap;
        }

        public com.facebook.cache.a.d b() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.a);
            sb.append(this.b);
            sb.append(this.f73f);
            sb.append(this.f74g);
            sb.append(this.c);
            sb.append(this.f72d);
            sb.append(this.n);
            sb.append(this.h);
            sb.append(this.i);
            sb.append(this.j);
            sb.append(this.k);
            sb.append(this.l);
            return new com.facebook.cache.a.i(sb.toString());
        }
    }
}

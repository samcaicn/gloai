package com.ss.android.videoshop.mediaview;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import android.view.View;
import com.bytedance.common.utility.reflect.ReflectUtils;
import com.ss.android.socialbase.downloader.constants.DBDefinition;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.log.VideoLogger;
import com.ss.android.videoshop.log.VideoTracer;
import com.ss.android.videoshop.log.tracer.LogTracer;
import com.ss.android.videoshop.log.tracer.PathID;
import com.ss.android.videoshop.log.tracer.Trace;
import com.ss.android.videoshop.mediaview.IVideoView;
import com.ss.android.videoshop.widget.VideoViewAnimator;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class TextureVideoView extends TextureView implements IVideoView, b {
    private final String TAG;
    private int lastHeight;
    private int lastWidth;
    private Surface mCachedSurface;
    private SurfaceTexture mSurfaceTexture;
    private TextureView.SurfaceTextureListener mSurfaceTextureListener;
    private boolean mTextureValid;
    private IVideoView.ISurfaceCallback mVideoViewCallback;
    private h mViewOperator;
    private PlayEntity playEntity;
    private boolean reuseSurfaceTexture;

    @Override // com.ss.android.videoshop.mediaview.b
    public View getGestureView() {
        return this;
    }

    @Override // com.ss.android.videoshop.mediaview.IVideoView
    public SurfaceHolder getSurfaceHolder() {
        return null;
    }

    @Override // com.ss.android.videoshop.mediaview.IVideoView
    public View getView() {
        return this;
    }

    public TextureVideoView(Context context) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), null);
    }

    public TextureVideoView(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
        this.TAG = "TextureVideoView";
        this.reuseSurfaceTexture = false;
        initListener();
    }

    public void setReuseSurfaceTexture(boolean z) {
        this.reuseSurfaceTexture = z;
        if (Build.VERSION.SDK_INT < 21) {
            this.reuseSurfaceTexture = false;
        }
    }

    public boolean isReuseSurfaceTexture() {
        return this.reuseSurfaceTexture;
    }

    @Override // android.view.TextureView, android.view.View
    public void onVisibilityChanged(View view, int i) {
        try {
            super.onVisibilityChanged(view, i);
        } catch (Exception unused) {
        }
        if (view == this && i == 0) {
            setSurfaceTextureIfAvailable();
        }
    }

    @Override // android.view.View
    public void setKeepScreenOn(boolean z) {
        super.setKeepScreenOn(z);
        VideoLogger.d("TextureVideoView", "texture view keep_screen_on:" + Boolean.valueOf(z).toString());
    }

    private void initListener() {
        this.mViewOperator = new h(this, this);
        super.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: com.ss.android.videoshop.mediaview.TextureVideoView.1
            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
                if (TextureVideoView.this.reuseSurfaceTexture) {
                    if (TextureVideoView.this.mCachedSurface != null && (!TextureVideoView.this.mTextureValid || !TextureVideoView.this.mCachedSurface.isValid())) {
                        TextureVideoView.this.mCachedSurface.release();
                        TextureVideoView.this.mCachedSurface = null;
                        TextureVideoView.this.mSurfaceTexture = null;
                    }
                    if (TextureVideoView.this.mCachedSurface == null) {
                        TextureVideoView.this.mCachedSurface = new Surface(surfaceTexture);
                        TextureVideoView.this.mSurfaceTexture = surfaceTexture;
                    } else {
                        try {
                            if (Build.VERSION.SDK_INT >= 16) {
                                if (TextureVideoView.this.mSurfaceTexture != null) {
                                    TextureVideoView textureVideoView = TextureVideoView.this;
                                    if (!textureVideoView.isSurfaceTextureReleased(textureVideoView.mSurfaceTexture)) {
                                        if (TextureVideoView.this.mSurfaceTexture == TextureVideoView.this.getSurfaceTexture()) {
                                            VideoLogger.d("TextureVideoView", "surface_texture_available surface equal");
                                        } else {
                                            TextureVideoView textureVideoView2 = TextureVideoView.this;
                                            textureVideoView2.setSurfaceTexture(textureVideoView2.mSurfaceTexture);
                                        }
                                    }
                                }
                                TextureVideoView.this.mSurfaceTexture = surfaceTexture;
                                TextureVideoView.this.mCachedSurface = new Surface(surfaceTexture);
                            } else if (TextureVideoView.this.mSurfaceTexture != null) {
                                TextureVideoView.this.mCachedSurface = new Surface(surfaceTexture);
                            }
                        } catch (Exception e2) {
                            e2.printStackTrace();
                            VideoLogger.d("TextureVideoView", "surface_texture_available:" + e2.getMessage());
                            TextureVideoView.this.mSurfaceTexture = surfaceTexture;
                            TextureVideoView.this.mCachedSurface = new Surface(surfaceTexture);
                        }
                    }
                    TextureVideoView.this.mTextureValid = true;
                } else {
                    TextureVideoView.this.mCachedSurface = new Surface(surfaceTexture);
                    TextureVideoView.this.mSurfaceTexture = surfaceTexture;
                }
                if (TextureVideoView.this.mVideoViewCallback != null) {
                    TextureVideoView.this.mVideoViewCallback.onSurfaceCreated();
                }
                if (TextureVideoView.this.mSurfaceTextureListener != null) {
                    TextureVideoView.this.mSurfaceTextureListener.onSurfaceTextureAvailable(TextureVideoView.this.mSurfaceTexture, i, i2);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
                VideoLogger.d("TextureVideoView", "onSurfaceTextureSizeChanged width:" + i + " height:" + i2);
                if (TextureVideoView.this.mVideoViewCallback != null) {
                    TextureVideoView.this.mVideoViewCallback.onSurfaceChanged();
                }
                if (TextureVideoView.this.mSurfaceTextureListener != null) {
                    TextureVideoView.this.mSurfaceTextureListener.onSurfaceTextureSizeChanged(surfaceTexture, i, i2);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                if (TextureVideoView.this.reuseSurfaceTexture && !TextureVideoView.this.mTextureValid && TextureVideoView.this.mCachedSurface != null) {
                    TextureVideoView.this.mCachedSurface.release();
                    TextureVideoView.this.mCachedSurface = null;
                    TextureVideoView.this.mSurfaceTexture = null;
                }
                if (TextureVideoView.this.mSurfaceTextureListener != null) {
                    TextureVideoView.this.mSurfaceTextureListener.onSurfaceTextureDestroyed(surfaceTexture);
                }
                if (TextureVideoView.this.mVideoViewCallback != null) {
                    TextureVideoView.this.mVideoViewCallback.onSurfaceDestroyed();
                }
                if (!TextureVideoView.this.reuseSurfaceTexture) {
                    TextureVideoView.this.releaseSurface(false);
                }
                return !TextureVideoView.this.reuseSurfaceTexture;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                if (TextureVideoView.this.mSurfaceTextureListener != null) {
                    TextureVideoView.this.mSurfaceTextureListener.onSurfaceTextureUpdated(surfaceTexture);
                }
            }
        });
    }

    public void setVideoSize(int i, int i2) {
        this.mViewOperator.a(i, i2);
    }

    public void setTextureLayout(int i) {
        this.mViewOperator.b(i);
    }

    public void setTextureLayout(int i, VideoViewAnimator videoViewAnimator) {
        this.mViewOperator.a(i, videoViewAnimator);
    }

    public void setCropStrategy(com.ss.android.videoshop.widget.a aVar) {
        this.mViewOperator.a(aVar);
    }

    public boolean isCenterInside() {
        return this.mViewOperator.c();
    }

    public boolean isCenterInside(boolean z) {
        return this.mViewOperator.a(z);
    }

    public boolean isCenterCrop() {
        return this.mViewOperator.d();
    }

    public boolean isCenterCrop(boolean z) {
        return this.mViewOperator.b(z);
    }

    public boolean isBiggerThanCenterInside() {
        return this.mViewOperator.e();
    }

    public boolean isBiggerThanCenterCrop() {
        return this.mViewOperator.f();
    }

    public boolean isSmallerThanCenterInside() {
        return this.mViewOperator.g();
    }

    public boolean isSmallerThanCenterCrop() {
        return this.mViewOperator.h();
    }

    public void setResizeListener(a aVar) {
        this.mViewOperator.a((a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite"));
    }

    public float getCenterInsideScaleFactor() {
        return this.mViewOperator.j();
    }

    public float getCenterCropScaleFactor() {
        return this.mViewOperator.k();
    }

    public float getLayoutScaleFactor() {
        return this.mViewOperator.l();
    }

    public void setMaxScaleFactor(float f2) {
        this.mViewOperator.b(f2);
    }

    public void setMinScaleFactor(float f2) {
        this.mViewOperator.c(f2);
    }

    public boolean isRotated() {
        return this.mViewOperator.n();
    }

    public boolean isScaled() {
        return this.mViewOperator.o();
    }

    public boolean isTranslated() {
        return this.mViewOperator.p();
    }

    public boolean isResized() {
        return this.mViewOperator.q();
    }

    public boolean isResized(boolean z) {
        return this.mViewOperator.d(z);
    }

    public void rotate(float f2) {
        this.mViewOperator.d(f2);
    }

    public void rotate(float f2, float f3) {
        this.mViewOperator.a(f2, f3);
    }

    @Override // com.ss.android.videoshop.mediaview.b
    public void rotate(float f2, float f3, float f4) {
        this.mViewOperator.a(f2, f3, f4);
    }

    public void scale(float f2) {
        this.mViewOperator.e(f2);
    }

    public void scale(float f2, float f3) {
        this.mViewOperator.b(f2, f3);
    }

    @Override // com.ss.android.videoshop.mediaview.b
    public void scale(float f2, float f3, boolean z) {
        this.mViewOperator.a(f2, f3, z);
    }

    @Override // com.ss.android.videoshop.mediaview.b
    public void translate(float f2, float f3) {
        this.mViewOperator.c(f2, f3);
    }

    public boolean isZoomingEnabled() {
        return this.mViewOperator.u();
    }

    public void setZoomingEnabled(boolean z) {
        this.mViewOperator.f(z);
    }

    public void setOptimizeBlackSide(boolean z) {
        this.mViewOperator.g(z);
    }

    public void setOptimizeNormalFillScreen(boolean z) {
        this.mViewOperator.h(z);
    }

    public boolean isRotatable() {
        return this.mViewOperator.x();
    }

    public void setRotatable(boolean z) {
        this.mViewOperator.j(z);
    }

    public boolean isScalable() {
        return this.mViewOperator.r();
    }

    public void setScalable(boolean z) {
        this.mViewOperator.e(z);
    }

    public boolean isTranslatable() {
        return this.mViewOperator.v();
    }

    public void setTranslatable(boolean z) {
        this.mViewOperator.i(z);
    }

    @Override // android.view.TextureView
    public void setTransform(Matrix matrix) {
        super.setTransform(matrix);
        this.mViewOperator.i();
    }

    public float getRealWidth() {
        return getWidth() * getScaleX();
    }

    public float getRealHeight() {
        return getHeight() * getScaleY();
    }

    public float getRealLeft() {
        return getLeft() + ((getWidth() - getRealWidth()) / 2.0f) + getTranslationX();
    }

    public float getRealTop() {
        return getTop() + ((getHeight() - getRealHeight()) / 2.0f) + getTranslationY();
    }

    public float getRealRight() {
        return getRealLeft() + getRealWidth();
    }

    public float getRealBottom() {
        return getRealTop() + getRealHeight();
    }

    public Rect getRealViewRect() {
        return new Rect((int) getRealLeft(), (int) getRealTop(), (int) getRealRight(), (int) getRealBottom());
    }

    public RectF getRealViewRectF() {
        return new RectF(getRealLeft(), getRealTop(), getRealRight(), getRealBottom());
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        VideoLogger.v("TextureVideoView", "widthMeasureSpec:" + View.MeasureSpec.toString(i));
        VideoLogger.v("TextureVideoView", "heightMeasureSpec:" + View.MeasureSpec.toString(i2));
        Pair<Integer, Integer> a = this.mViewOperator.a(i, i2, getSuggestedMinimumWidth() + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumHeight() + getPaddingTop() + getPaddingBottom());
        setMeasuredDimension(((Integer) ZeusTransformUtils.preCheckCast(a.first, Integer.class, "com.byted.broadcast.lite")).intValue(), ((Integer) ZeusTransformUtils.preCheckCast(a.second, Integer.class, "com.byted.broadcast.lite")).intValue());
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int width = getWidth();
        int height = getHeight();
        if (this.lastWidth == width && this.lastHeight == height) {
            return;
        }
        this.lastWidth = width;
        this.lastHeight = height;
        String str = "tv_size_layout:" + width + "*" + height + " parent:" + this.mViewOperator.c + "*" + this.mViewOperator.f427d;
        VideoLogger.d("TextureVideoView", str);
        VideoTracer.INS.updateTextureSize(this.playEntity, width, height, this.mViewOperator.c, this.mViewOperator.f427d, getScaleX(), (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        Trace createTrace = Trace.createTrace("TVOnLayout", PathID.TEXTURE_SIZE, 6);
        if (createTrace != null) {
            createTrace.addData(DBDefinition.SEGMENT_INFO, str);
            LogTracer.INS.addTrace(this.playEntity, createTrace);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isSurfaceTextureReleased(SurfaceTexture surfaceTexture) {
        if (surfaceTexture == null) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return surfaceTexture.isReleased();
        }
        Method method = ReflectUtils.getMethod(SurfaceTexture.class, "isReleased", (Class[]) null);
        if (method == null) {
            return false;
        }
        try {
            Object invoke = method.invoke(surfaceTexture, new Object[0]);
            if (ZeusTransformUtils.instanceOf(invoke, Boolean.class)) {
                return ((Boolean) ZeusTransformUtils.preCheckCast(invoke, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
            }
            return false;
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
            return false;
        } catch (InvocationTargetException e3) {
            e3.printStackTrace();
            return false;
        }
    }

    @Override // android.view.TextureView
    public void setSurfaceTextureListener(TextureView.SurfaceTextureListener surfaceTextureListener) {
        this.mSurfaceTextureListener = (TextureView.SurfaceTextureListener) ZeusTransformUtils.wrapperContextForParams(surfaceTextureListener, TextureView.SurfaceTextureListener.class, "com.byted.broadcast.lite");
    }

    @Override // android.view.TextureView, android.view.View
    public void onAttachedToWindow() {
        this.mViewOperator.I();
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        if (Build.VERSION.SDK_INT < 21) {
            try {
                super.onDetachedFromWindow();
            } catch (Exception e2) {
                VideoLogger.d("TextureVideoView", "onDetachedFromWindow exception:" + Log.getStackTraceString(e2));
            }
        } else {
            super.onDetachedFromWindow();
        }
        try {
            if (Build.VERSION.SDK_INT < 21) {
                SurfaceTexture surfaceTexture = this.mSurfaceTexture;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                    this.mSurfaceTexture = null;
                }
                Surface surface = this.mCachedSurface;
                if (surface != null) {
                    surface.release();
                    this.mCachedSurface = null;
                }
                this.mTextureValid = false;
                this.mCachedSurface = null;
                this.mSurfaceTexture = null;
            }
        } catch (Exception e3) {
            VideoLogger.d("TextureVideoView", "onDetachedFromWindow release exception:" + Log.getStackTraceString(e3));
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (getVisibility() == 0 && i == 0) {
            setSurfaceTextureIfAvailable();
        }
    }

    private void setSurfaceTextureIfAvailable() {
        Surface surface;
        if (!this.reuseSurfaceTexture || Build.VERSION.SDK_INT < 16 || this.mSurfaceTexture == null || !this.mTextureValid || (surface = this.mCachedSurface) == null || !surface.isValid() || this.mSurfaceTexture == getSurfaceTexture()) {
            return;
        }
        boolean isSurfaceTextureReleased = isSurfaceTextureReleased(this.mSurfaceTexture);
        System.err.println("isSurfaceTextureReleased:" + isSurfaceTextureReleased);
        if (isSurfaceTextureReleased) {
            return;
        }
        setSurfaceTexture(this.mSurfaceTexture);
        VideoLogger.d("TextureVideoView", "onWindowVisibilityChanged setSurfaceTexture");
        IVideoView.ISurfaceCallback iSurfaceCallback = this.mVideoViewCallback;
        if (iSurfaceCallback != null) {
            iSurfaceCallback.onSurfaceCreated();
        }
        TextureView.SurfaceTextureListener surfaceTextureListener = this.mSurfaceTextureListener;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureAvailable(this.mSurfaceTexture, 0, 0);
        }
    }

    public void releaseSurface(boolean z) {
        Surface surface;
        if ((z || !this.reuseSurfaceTexture) && (surface = this.mCachedSurface) != null) {
            surface.release();
            this.mCachedSurface = null;
        }
        this.mTextureValid = false;
        this.mCachedSurface = null;
        this.mSurfaceTexture = null;
    }

    @Override // com.ss.android.videoshop.mediaview.IVideoView
    public Surface getSurface() {
        return this.mCachedSurface;
    }

    public int getVideoWidth() {
        return this.mViewOperator.G();
    }

    public int getVideoHeight() {
        return this.mViewOperator.H();
    }

    public PlayEntity getPlayEntity() {
        return this.playEntity;
    }

    @Override // com.ss.android.videoshop.mediaview.IVideoView
    public void setPlayEntity(PlayEntity playEntity) {
        this.playEntity = playEntity;
    }

    @Override // com.ss.android.videoshop.mediaview.IVideoView
    public void setSurfaceCallback(IVideoView.ISurfaceCallback iSurfaceCallback) {
        this.mVideoViewCallback = (IVideoView.ISurfaceCallback) ZeusTransformUtils.wrapperContextForParams(iSurfaceCallback, IVideoView.ISurfaceCallback.class, "com.byted.broadcast.lite");
    }

    public RectF getViewRect() {
        return this.mViewOperator.D();
    }
}

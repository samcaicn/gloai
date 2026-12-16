package com.android.internal.policy;

import android.graphics.Insets;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RenderNode;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.view.Choreographer;
import android.view.ThreadedRenderer;
import system.ext.loader.core.ExtLoader;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class BackdropFrameRenderer extends Thread implements Choreographer.FrameCallback {
    private Drawable mCaptionBackgroundDrawable;
    private Choreographer mChoreographer;
    private DecorView mDecorView;
    private RenderNode mFrameAndBackdropNode;
    private boolean mFullscreen;
    private int mLastContentHeight;
    private int mLastContentWidth;
    private int mLastXOffset;
    private int mLastYOffset;
    private ColorDrawable mNavigationBarColor;
    private boolean mOldFullscreen;
    private ThreadedRenderer mRenderer;
    private boolean mReportNextDraw;
    private Drawable mResizingBackgroundDrawable;
    private ColorDrawable mStatusBarColor;
    private RenderNode mSystemBarBackgroundNode;
    private Drawable mUserCaptionBackgroundDrawable;
    private final Rect mTargetRect = new Rect();
    private final Rect mOldTargetRect = new Rect();
    private final Rect mNewTargetRect = new Rect();
    private final Rect mOldSystemBarInsets = new Rect();
    private final Rect mSystemBarInsets = new Rect();
    private final Rect mTmpRect = new Rect();
    private IBackdropFrameRendererExt mBFRExt = (IBackdropFrameRendererExt) ExtLoader.type(IBackdropFrameRendererExt.class).base(this).create();

    public BackdropFrameRenderer(DecorView decorView, ThreadedRenderer renderer, Rect initialBounds, Drawable resizingBackgroundDrawable, Drawable captionBackgroundDrawable, Drawable userCaptionBackgroundDrawable, int statusBarColor, int navigationBarColor, boolean fullscreen, Insets systemBarInsets) {
        setName("ResizeFrame");
        this.mRenderer = renderer;
        onResourcesLoaded(decorView, resizingBackgroundDrawable, captionBackgroundDrawable, userCaptionBackgroundDrawable, statusBarColor, navigationBarColor);
        this.mFrameAndBackdropNode = RenderNode.create("FrameAndBackdropNode", null);
        this.mRenderer.addRenderNode(this.mFrameAndBackdropNode, true);
        this.mTargetRect.set(initialBounds);
        this.mFullscreen = fullscreen;
        this.mOldFullscreen = fullscreen;
        this.mSystemBarInsets.set(systemBarInsets.toRect());
        this.mOldSystemBarInsets.set(systemBarInsets.toRect());
        start();
    }

    void onResourcesLoaded(DecorView decorView, Drawable resizingBackgroundDrawable, Drawable captionBackgroundDrawableDrawable, Drawable userCaptionBackgroundDrawable, int statusBarColor, int navigationBarColor) {
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        synchronized (this) {
            this.mDecorView = decorView;
            if (resizingBackgroundDrawable != null && resizingBackgroundDrawable.getConstantState() != null) {
                drawable = resizingBackgroundDrawable.getConstantState().newDrawable();
            } else {
                drawable = null;
            }
            this.mResizingBackgroundDrawable = drawable;
            if (captionBackgroundDrawableDrawable != null && captionBackgroundDrawableDrawable.getConstantState() != null) {
                drawable2 = captionBackgroundDrawableDrawable.getConstantState().newDrawable();
            } else {
                drawable2 = null;
            }
            this.mCaptionBackgroundDrawable = drawable2;
            if (userCaptionBackgroundDrawable != null && userCaptionBackgroundDrawable.getConstantState() != null) {
                drawable3 = userCaptionBackgroundDrawable.getConstantState().newDrawable();
            } else {
                drawable3 = null;
            }
            this.mUserCaptionBackgroundDrawable = drawable3;
            if (this.mCaptionBackgroundDrawable == null) {
                this.mCaptionBackgroundDrawable = this.mResizingBackgroundDrawable;
            }
            if (statusBarColor != 0) {
                this.mStatusBarColor = new ColorDrawable(statusBarColor);
                addSystemBarNodeIfNeeded();
            } else {
                this.mStatusBarColor = null;
            }
            if (navigationBarColor != 0) {
                this.mNavigationBarColor = new ColorDrawable(navigationBarColor);
                addSystemBarNodeIfNeeded();
            } else {
                this.mNavigationBarColor = null;
            }
        }
    }

    private void addSystemBarNodeIfNeeded() {
        if (this.mSystemBarBackgroundNode != null) {
            return;
        }
        this.mSystemBarBackgroundNode = RenderNode.create("SystemBarBackgroundNode", null);
        this.mRenderer.addRenderNode(this.mSystemBarBackgroundNode, false);
    }

    public void setTargetRect(Rect newTargetBounds, boolean fullscreen, Rect systemBarInsets) {
        synchronized (this) {
            this.mFullscreen = fullscreen;
            this.mTargetRect.set(newTargetBounds);
            this.mSystemBarInsets.set(systemBarInsets);
            pingRenderLocked(false);
        }
    }

    public void onConfigurationChange() {
        synchronized (this) {
            if (this.mRenderer != null) {
                this.mOldTargetRect.set(0, 0, 0, 0);
                pingRenderLocked(false);
            }
        }
    }

    void releaseRenderer() {
        synchronized (this) {
            if (this.mRenderer != null) {
                this.mRenderer.setContentDrawBounds(0, 0, 0, 0);
                this.mRenderer.removeRenderNode(this.mFrameAndBackdropNode);
                if (this.mSystemBarBackgroundNode != null) {
                    this.mRenderer.removeRenderNode(this.mSystemBarBackgroundNode);
                }
                this.mRenderer = null;
                pingRenderLocked(false);
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            Looper.prepare();
            synchronized (this) {
                if (this.mRenderer == null) {
                    return;
                }
                this.mChoreographer = Choreographer.getInstance();
                Looper.loop();
                synchronized (this) {
                    this.mChoreographer = null;
                    Choreographer.releaseInstance();
                }
            }
        } finally {
            releaseRenderer();
        }
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long frameTimeNanos) {
        synchronized (this) {
            if (this.mRenderer == null) {
                reportDrawIfNeeded();
                Looper.myLooper().quit();
            } else {
                doFrameUncheckedLocked();
            }
        }
    }

    private void doFrameUncheckedLocked() {
        this.mNewTargetRect.set(this.mTargetRect);
        if (!this.mNewTargetRect.equals(this.mOldTargetRect) || this.mOldFullscreen != this.mFullscreen || !this.mSystemBarInsets.equals(this.mOldSystemBarInsets) || this.mReportNextDraw) {
            this.mOldFullscreen = this.mFullscreen;
            this.mOldTargetRect.set(this.mNewTargetRect);
            this.mOldSystemBarInsets.set(this.mSystemBarInsets);
            redrawLocked(this.mNewTargetRect, this.mFullscreen);
        }
    }

    boolean onContentDrawn(int xOffset, int yOffset, int xSize, int ySize) {
        boolean firstCall;
        synchronized (this) {
            firstCall = this.mLastContentWidth == 0;
            this.mLastContentWidth = xSize;
            this.mLastContentHeight = ySize;
            this.mLastXOffset = xOffset;
            this.mLastYOffset = yOffset;
            this.mRenderer.setContentDrawBounds(this.mLastXOffset, this.mLastYOffset, this.mLastXOffset + this.mLastContentWidth, this.mLastYOffset + this.mLastContentHeight);
        }
        return firstCall;
    }

    void onRequestDraw(boolean reportNextDraw) {
        synchronized (this) {
            this.mReportNextDraw = reportNextDraw;
            this.mOldTargetRect.set(0, 0, 0, 0);
            pingRenderLocked(true);
        }
    }

    private void redrawLocked(Rect newBounds, boolean fullscreen) {
        Drawable drawable;
        if (this.mLastContentWidth == 0 || this.mLastContentHeight == 0) {
            return;
        }
        int left = this.mLastXOffset + newBounds.left;
        int top = this.mLastYOffset + newBounds.top;
        int width = newBounds.width();
        int height = newBounds.height();
        this.mFrameAndBackdropNode.setLeftTopRightBottom(left, top, left + width, top + height);
        RecordingCanvas canvas = this.mFrameAndBackdropNode.beginRecording(width, height);
        if (this.mUserCaptionBackgroundDrawable == null) {
            drawable = this.mCaptionBackgroundDrawable;
        } else {
            drawable = this.mUserCaptionBackgroundDrawable;
        }
        if (drawable != null) {
            drawable.setBounds(0, 0, left + width, top);
            drawable.draw(canvas);
        }
        if (this.mSystemBarBackgroundNode != null && this.mStatusBarColor != null && this.mNavigationBarColor != null) {
            this.mBFRExt.checkSystemBarForceDark(this.mDecorView, this.mSystemBarBackgroundNode);
        }
        if (this.mResizingBackgroundDrawable != null) {
            this.mBFRExt.drawDarkModeBackground(this.mDecorView, this.mResizingBackgroundDrawable, 0, top, left, height, width, canvas, this.mFrameAndBackdropNode);
        }
        this.mFrameAndBackdropNode.endRecording();
        drawColorViews(left, top, width, height, fullscreen);
        this.mRenderer.drawRenderNode(this.mFrameAndBackdropNode);
        reportDrawIfNeeded();
    }

    private void drawColorViews(int left, int top, int width, int height, boolean fullscreen) {
        if (this.mSystemBarBackgroundNode == null) {
            return;
        }
        RecordingCanvas canvas = this.mSystemBarBackgroundNode.beginRecording(width, height);
        this.mSystemBarBackgroundNode.setLeftTopRightBottom(left, top, left + width, top + height);
        int topInset = this.mSystemBarInsets.top;
        if (this.mStatusBarColor != null) {
            this.mStatusBarColor.setBounds(0, 0, left + width, topInset);
            this.mStatusBarColor.draw(canvas);
        }
        if (this.mNavigationBarColor != null && fullscreen) {
            DecorView.getNavigationBarRect(width, height, this.mSystemBarInsets, this.mTmpRect, 1.0f);
            this.mNavigationBarColor.setBounds(this.mTmpRect);
            this.mNavigationBarColor.draw(canvas);
        }
        this.mSystemBarBackgroundNode.endRecording();
        this.mRenderer.drawRenderNode(this.mSystemBarBackgroundNode);
    }

    private void reportDrawIfNeeded() {
        if (this.mReportNextDraw) {
            if (this.mDecorView.isAttachedToWindow()) {
                this.mDecorView.getViewRootImpl().reportDrawFinish();
            }
            this.mReportNextDraw = false;
        }
    }

    private void pingRenderLocked(boolean drawImmediate) {
        if (this.mChoreographer != null && !drawImmediate) {
            this.mChoreographer.postFrameCallback(this);
        } else {
            doFrameUncheckedLocked();
        }
    }

    void setUserCaptionBackgroundDrawable(Drawable userCaptionBackgroundDrawable) {
        synchronized (this) {
            this.mUserCaptionBackgroundDrawable = userCaptionBackgroundDrawable;
        }
    }
}

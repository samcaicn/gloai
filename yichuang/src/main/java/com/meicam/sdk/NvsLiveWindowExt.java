package com.meicam.sdk;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import com.meicam.sdk.NvsLiveWindow;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsLiveWindowExt extends TextureView implements TextureView.SurfaceTextureListener {
    public static final int FILLMODE_PRESERVEASPECTCROP = 0;
    public static final int FILLMODE_PRESERVEASPECTFIT = 1;
    public static final int FILLMODE_PRESERVEASPECTFIT_BLUR = 3;
    public static final int FILLMODE_STRETCH = 2;
    public static final int HDR_DISPLAY_MODE_DEPEND_DEVICE = 1;
    public static final int HDR_DISPLAY_MODE_SDR = 0;
    public static final int HDR_DISPLAY_MODE_TONE_MAP_SDR = 2;
    public int m_fillMode;
    private Object m_frameInfoMutex;
    public int m_hdrDisplayMode;
    public long m_internalObject;
    private View m_overlayBuddy;
    private ArrayList<NvsLiveWindow.VideoFrameInfo> m_pendingVideoFrameInfoList;
    private Surface m_surface;
    private boolean m_verbose;
    private NvsLiveWindow.VideoFrameCallback m_videoFrameCallback;

    public NvsLiveWindowExt(Context context) {
        super(context);
        this.m_verbose = false;
        this.m_internalObject = 0L;
        this.m_fillMode = 0;
        this.m_hdrDisplayMode = 0;
        this.m_overlayBuddy = null;
        this.m_videoFrameCallback = null;
        this.m_pendingVideoFrameInfoList = new ArrayList<>();
        this.m_frameInfoMutex = new Object();
        NvsUtils.checkFunctionInMainThread();
        init();
    }

    public NvsLiveWindowExt(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m_verbose = false;
        this.m_internalObject = 0L;
        this.m_fillMode = 0;
        this.m_hdrDisplayMode = 0;
        this.m_overlayBuddy = null;
        this.m_videoFrameCallback = null;
        this.m_pendingVideoFrameInfoList = new ArrayList<>();
        this.m_frameInfoMutex = new Object();
        NvsUtils.checkFunctionInMainThread();
        init();
    }

    public NvsLiveWindowExt(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.m_verbose = false;
        this.m_internalObject = 0L;
        this.m_fillMode = 0;
        this.m_hdrDisplayMode = 0;
        this.m_overlayBuddy = null;
        this.m_videoFrameCallback = null;
        this.m_pendingVideoFrameInfoList = new ArrayList<>();
        this.m_frameInfoMutex = new Object();
        NvsUtils.checkFunctionInMainThread();
        init();
    }

    public NvsLiveWindowExt(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.m_verbose = false;
        this.m_internalObject = 0L;
        this.m_fillMode = 0;
        this.m_hdrDisplayMode = 0;
        this.m_overlayBuddy = null;
        this.m_videoFrameCallback = null;
        this.m_pendingVideoFrameInfoList = new ArrayList<>();
        this.m_frameInfoMutex = new Object();
        NvsUtils.checkFunctionInMainThread();
        init();
    }

    private void destroyCurrentSurface() {
        if (isInEditMode() || this.m_surface == null) {
            return;
        }
        nativeSurfaceDestroyed(this.m_internalObject);
        this.m_surface.release();
        this.m_surface = null;
    }

    private void init() {
        setSurfaceTextureListener(this);
        if (isInEditMode() || this.m_internalObject != 0) {
            return;
        }
        nativeInit(true);
    }

    private native void nativeClearVideoFrame(long j);

    private native void nativeClose(long j);

    private native boolean nativeGetStopRenderingBeforeNextSurfaceChange(long j);

    private native void nativeInit(boolean z);

    private native PointF nativeMapCanonicalToView(long j, PointF pointF);

    private native PointF nativeMapNormalizedToView(long j, PointF pointF);

    private native PointF nativeMapViewToCanonical(long j, PointF pointF);

    private native PointF nativeMapViewToNormalized(long j, PointF pointF);

    private native void nativeOnSizeChanged(long j, int i, int i2);

    private native void nativeRecordUpdateTime(long j);

    private native void nativeRepaintVideoFrame(long j);

    private native void nativeSetBackgroundColor(long j, float f2, float f3, float f4, float f5);

    private native void nativeSetFillMode(long j, int i);

    private native void nativeSetHDRDisplayMode(long j, int i);

    private native void nativeSetStopRenderingBeforeNextSurfaceChange(long j, boolean z);

    private native void nativeSetVideoFrameCallback(long j, NvsLiveWindow.InternalVideoFrameCallback internalVideoFrameCallback);

    private native void nativeSurfaceChanged(long j, Surface surface, int i, int i2);

    private native void nativeSurfaceDestroyed(long j);

    private native Bitmap nativeTakeScreenshot(long j);

    public void clearVideoFrame() {
        NvsUtils.checkFunctionInMainThread();
        nativeClearVideoFrame(this.m_internalObject);
    }

    public int getFillMode() {
        NvsUtils.checkFunctionInMainThread();
        return this.m_fillMode;
    }

    public int getHDRDisplayMode() {
        NvsUtils.checkFunctionInMainThread();
        return this.m_hdrDisplayMode;
    }

    public boolean getStopRenderingBeforeNextSurfaceChange() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetStopRenderingBeforeNextSurfaceChange(this.m_internalObject);
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        View view = this.m_overlayBuddy;
        if (view != null) {
            view.invalidate();
        }
    }

    public PointF mapCanonicalToView(PointF pointF) {
        NvsUtils.checkFunctionInMainThread();
        return nativeMapCanonicalToView(this.m_internalObject, pointF);
    }

    public PointF mapNormalizedToView(PointF pointF) {
        NvsUtils.checkFunctionInMainThread();
        return nativeMapNormalizedToView(this.m_internalObject, pointF);
    }

    public PointF mapViewToCanonical(PointF pointF) {
        NvsUtils.checkFunctionInMainThread();
        return nativeMapViewToCanonical(this.m_internalObject, pointF);
    }

    public PointF mapViewToNormalized(PointF pointF) {
        NvsUtils.checkFunctionInMainThread();
        return nativeMapViewToNormalized(this.m_internalObject, pointF);
    }

    @Override // android.view.TextureView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        init();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        this.m_overlayBuddy = null;
        this.m_videoFrameCallback = null;
        nativeSetVideoFrameCallback(this.m_internalObject, null);
        if (!isInEditMode()) {
            destroyCurrentSurface();
            long j = this.m_internalObject;
            if (j != 0) {
                nativeClose(j);
                this.m_internalObject = 0L;
            }
        }
        setSurfaceTextureListener(null);
        super.onDetachedFromWindow();
    }

    @Override // android.view.TextureView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        if (!isInEditMode()) {
            nativeOnSizeChanged(this.m_internalObject, i, i2);
        }
        super.onSizeChanged(i, i2, i3, i4);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        destroyCurrentSurface();
        if (isInEditMode() || i < 1 || i2 < 1) {
            return;
        }
        Surface surface = new Surface(surfaceTexture);
        this.m_surface = surface;
        nativeSurfaceChanged(this.m_internalObject, surface, i, i2);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        if (isInEditMode()) {
            return true;
        }
        destroyCurrentSurface();
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        destroyCurrentSurface();
        if (isInEditMode() || i < 1 || i2 < 1) {
            return;
        }
        Surface surface = new Surface(surfaceTexture);
        this.m_surface = surface;
        nativeSurfaceChanged(this.m_internalObject, surface, i, i2);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        if (this.m_videoFrameCallback == null) {
            return;
        }
        nativeRecordUpdateTime(this.m_internalObject);
        long timestamp = surfaceTexture.getTimestamp();
        if (this.m_verbose) {
            Log.d("Meishe", "surface texture updated, frame id=" + timestamp);
        }
        NvsLiveWindow.VideoFrameInfo videoFrameInfo = null;
        synchronized (this.m_frameInfoMutex) {
            Iterator<NvsLiveWindow.VideoFrameInfo> it = this.m_pendingVideoFrameInfoList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                NvsLiveWindow.VideoFrameInfo next = it.next();
                if (next.frameId == timestamp) {
                    if (this.m_verbose) {
                        Log.d("Meishe", "Found frame info, frame id=" + timestamp);
                    }
                    videoFrameInfo = next;
                }
            }
            if (videoFrameInfo != null) {
                while (!this.m_pendingVideoFrameInfoList.isEmpty() && this.m_pendingVideoFrameInfoList.get(0).frameId < timestamp) {
                    this.m_pendingVideoFrameInfoList.remove(0);
                }
            } else if (!this.m_pendingVideoFrameInfoList.isEmpty()) {
                videoFrameInfo = this.m_pendingVideoFrameInfoList.get(r9.size() - 1);
                this.m_pendingVideoFrameInfoList.clear();
            }
        }
        if (videoFrameInfo != null) {
            this.m_videoFrameCallback.onVideoFrameRendered(videoFrameInfo);
        }
    }

    public void repaintVideoFrame() {
        NvsUtils.checkFunctionInMainThread();
        nativeRepaintVideoFrame(this.m_internalObject);
    }

    public void setBackgroundColor(float f2, float f3, float f4) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetBackgroundColor(this.m_internalObject, f2, f3, f4, 1.0f);
    }

    public void setBackgroundColor(float f2, float f3, float f4, float f5) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetBackgroundColor(this.m_internalObject, f2, f3, f4, f5);
    }

    public void setFillMode(int i) {
        NvsUtils.checkFunctionInMainThread();
        if (i == this.m_fillMode) {
            return;
        }
        this.m_fillMode = i;
        nativeSetFillMode(this.m_internalObject, i);
    }

    public void setHDRDisplayMode(int i) {
        NvsUtils.checkFunctionInMainThread();
        if (i == this.m_hdrDisplayMode) {
            return;
        }
        this.m_hdrDisplayMode = i;
        nativeSetHDRDisplayMode(this.m_internalObject, i);
    }

    public void setOverlayBuddy(View view) {
        NvsUtils.checkFunctionInMainThread();
        this.m_overlayBuddy = view;
    }

    public void setStopRenderingBeforeNextSurfaceChange(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetStopRenderingBeforeNextSurfaceChange(this.m_internalObject, z);
    }

    public void setVideoFrameCallback(NvsLiveWindow.VideoFrameCallback videoFrameCallback) {
        NvsUtils.checkFunctionInMainThread();
        if (isInEditMode()) {
            return;
        }
        this.m_videoFrameCallback = videoFrameCallback;
        nativeSetVideoFrameCallback(this.m_internalObject, videoFrameCallback != null ? new NvsLiveWindow.InternalVideoFrameCallback() { // from class: com.meicam.sdk.NvsLiveWindowExt.1
            @Override // com.meicam.sdk.NvsLiveWindow.InternalVideoFrameCallback
            public void onVideoFrameRendered(NvsLiveWindow.VideoFrameInfo videoFrameInfo) {
                synchronized (NvsLiveWindowExt.this.m_frameInfoMutex) {
                    if (videoFrameInfo.frameId < 0) {
                        NvsLiveWindowExt.this.m_pendingVideoFrameInfoList.clear();
                    }
                    NvsLiveWindowExt.this.m_pendingVideoFrameInfoList.add(videoFrameInfo);
                }
            }
        } : null);
    }

    public Bitmap takeScreenshot() {
        NvsUtils.checkFunctionInMainThread();
        return nativeTakeScreenshot(this.m_internalObject);
    }
}

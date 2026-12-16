package com.tencent.liteav.videoproducer.capture;

import com.tencent.liteav.base.annotations.CalledByNative;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.frame.PixelFrame;
import com.tencent.liteav.videobase.videobase.IVideoReporter;
import com.tencent.liteav.videobase.videobase.i;
import com.tencent.liteav.videoproducer.capture.CaptureSourceInterface;

@JNINamespace("liteav::video")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class NativeVideoCaptureListener implements IVideoReporter, CaptureSourceInterface.CaptureSourceListener {
    private static final String TAG = "NativeVideoCaptureListener";
    private long mNativeHandler;

    @CalledByNative
    public NativeVideoCaptureListener(long j) {
        this.mNativeHandler = j;
    }

    private static native void nativeOnAutoFocusEnabled(long j, boolean z);

    private static native void nativeOnCaptureError(long j, int i, String str);

    private static native void nativeOnCaptureFirstFrame(long j);

    private static native void nativeOnCapturePaused(long j);

    private static native void nativeOnCaptureResumed(long j);

    private static native void nativeOnCaptureStopped(long j);

    private static native void nativeOnFrameAvailable(long j, PixelFrame pixelFrame);

    private static native void nativeOnScreenDisplayOrientationChanged(long j, boolean z);

    private static native void nativeOnStartFinish(long j, boolean z);

    private static native void nativeOnZoomEnabled(long j, boolean z);

    @Override // com.tencent.liteav.videobase.videobase.IVideoReporter
    public synchronized void notifyError(i.a aVar, String str, Object... objArr) {
        String str2 = "";
        if (str != null) {
            if (!str.isEmpty()) {
                str2 = "" + String.format(str, objArr);
            }
        }
        int a = com.tencent.liteav.videobase.videobase.i.a(aVar);
        if (a != 0) {
            nativeOnCaptureError(this.mNativeHandler, a, str2);
            return;
        }
        LiteavLog.i(TAG, "notifyError error code:" + aVar + ", do not need transfer to LiteAvCode:" + a);
    }

    @Override // com.tencent.liteav.videobase.videobase.IVideoReporter
    public synchronized void notifyEvent(i.b bVar, String str, Object... objArr) {
        long j = this.mNativeHandler;
        if (j == 0) {
            return;
        }
        if (bVar == i.b.EVT_VIDEO_CAPTURE_FIRST_FRAME) {
            nativeOnCaptureFirstFrame(j);
            return;
        }
        if (bVar == i.b.EVT_VIDEO_CAPTURE_SCREEN_CAPTURE_INTERRUPTED) {
            nativeOnCapturePaused(j);
        } else if (bVar == i.b.EVT_VIDEO_CAPTURE_SCREEN_CAPTURE_RESUME) {
            nativeOnCaptureResumed(j);
        } else {
            if (bVar == i.b.EVT_VIDEO_CAPTURE_SCREEN_CAPTURE_STOP_SUCCESS) {
                nativeOnCaptureStopped(j);
            }
        }
    }

    @Override // com.tencent.liteav.videobase.videobase.IVideoReporter
    public synchronized void notifyWarning(i.c cVar, String str, Object... objArr) {
    }

    @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface.CaptureSourceListener
    public synchronized void onCameraTouchEnable(boolean z) {
        long j = this.mNativeHandler;
        if (j != 0) {
            nativeOnAutoFocusEnabled(j, !z);
        }
    }

    @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface.CaptureSourceListener
    public synchronized void onCameraZoomEnable(boolean z) {
        long j = this.mNativeHandler;
        if (j != 0) {
            nativeOnZoomEnabled(j, z);
        }
    }

    @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface.CaptureSourceListener
    public synchronized void onCaptureError() {
    }

    @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface.CaptureSourceListener
    public synchronized void onCaptureFirstFrame() {
        long j = this.mNativeHandler;
        if (j != 0) {
            nativeOnCaptureFirstFrame(j);
        }
    }

    @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface.CaptureSourceListener
    public synchronized void onFrameAvailable(CaptureSourceInterface captureSourceInterface, PixelFrame pixelFrame) {
        long j = this.mNativeHandler;
        if (j != 0) {
            nativeOnFrameAvailable(j, pixelFrame);
        }
    }

    @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface.CaptureSourceListener
    public synchronized void onScreenDisplayOrientationChanged(boolean z) {
        long j = this.mNativeHandler;
        if (j != 0) {
            nativeOnScreenDisplayOrientationChanged(j, z);
        }
    }

    @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface.CaptureSourceListener
    public synchronized void onStartFinish(boolean z) {
        long j = this.mNativeHandler;
        if (j != 0) {
            nativeOnStartFinish(j, z);
        }
    }

    @CalledByNative
    public synchronized void resetNativeHandle() {
        this.mNativeHandler = 0L;
    }

    @Override // com.tencent.liteav.videobase.videobase.IVideoReporter
    public synchronized void updateStatus(com.tencent.liteav.videobase.videobase.j jVar, Object obj) {
    }

    @Override // com.tencent.liteav.videobase.videobase.IVideoReporter
    public synchronized void updateStatus(com.tencent.liteav.videobase.videobase.j jVar, int i, Object obj) {
    }
}

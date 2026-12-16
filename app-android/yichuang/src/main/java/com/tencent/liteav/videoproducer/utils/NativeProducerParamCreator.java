package com.tencent.liteav.videoproducer.utils;

import android.graphics.Bitmap;
import android.media.projection.MediaProjection;
import com.tencent.liteav.base.annotations.CalledByNative;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.videobase.base.GLConstants;
import com.tencent.liteav.videobase.common.SnapshotSourceType;
import com.tencent.liteav.videobase.utils.Rotation;
import com.tencent.liteav.videoproducer.capture.CameraCaptureParams;
import com.tencent.liteav.videoproducer.capture.CaptureSourceInterface;
import com.tencent.liteav.videoproducer.capture.ScreenCapturer;
import com.tencent.liteav.videoproducer.capture.VirtualCamera;
import com.tencent.liteav.videoproducer.encoder.NativeEncoderDataListener;
import com.tencent.liteav.videoproducer.encoder.VideoEncoderDef;
import com.tencent.liteav.videoproducer.producer.VideoProducerDef;

@JNINamespace("liteav::video")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class NativeProducerParamCreator {
    private static final String TAG = "CaptureParamsHelper";

    @CalledByNative
    public static Boolean createBooleanWithValue(boolean z) {
        return Boolean.valueOf(z);
    }

    @CalledByNative
    public static CameraCaptureParams createCameraParams(Boolean bool, int i, int i2, int i3) {
        CameraCaptureParams cameraCaptureParams = new CameraCaptureParams();
        cameraCaptureParams.a = bool;
        cameraCaptureParams.b = i;
        cameraCaptureParams.c = i2;
        cameraCaptureParams.d = i3;
        return cameraCaptureParams;
    }

    @CalledByNative
    public static VideoEncoderDef.EncodeStrategy createEncoderStrategy(int i) {
        return VideoEncoderDef.EncodeStrategy.a(i);
    }

    @CalledByNative
    public static VideoProducerDef.GSensorMode createGSensorMode(int i) {
        return VideoProducerDef.GSensorMode.a(i);
    }

    @CalledByNative
    public static VideoProducerDef.HomeOrientation createHomeOrientation(int i) {
        return VideoProducerDef.HomeOrientation.a(i);
    }

    @CalledByNative
    public static GLConstants.MirrorMode createMirrorMode(int i) {
        return GLConstants.MirrorMode.a(i);
    }

    @CalledByNative
    public static NativeEncoderDataListener createNativeEncoderDataListener(long j, int i) {
        return new NativeEncoderDataListener(j, i);
    }

    @CalledByNative
    public static GLConstants.Orientation createOrientation(int i) {
        return GLConstants.Orientation.a(i);
    }

    @CalledByNative
    public static GLConstants.PixelBufferType createPixelBufferType(int i) {
        return GLConstants.PixelBufferType.a(i);
    }

    @CalledByNative
    public static GLConstants.PixelFormatType createPixelFormatType(int i) {
        return GLConstants.PixelFormatType.a(i);
    }

    @CalledByNative
    public static VideoProducerDef.ProducerMode createProducerMode(int i) {
        return VideoProducerDef.ProducerMode.a(i);
    }

    @CalledByNative
    public static Rotation createRotation(int i) {
        return Rotation.a(i);
    }

    @CalledByNative
    public static GLConstants.GLScaleType createScaleType(int i) {
        return GLConstants.GLScaleType.a(i);
    }

    @CalledByNative
    public static ScreenCapturer.ScreenCaptureParams createScreenParams(boolean z, int i, int i2, int i3, MediaProjection mediaProjection) {
        ScreenCapturer.ScreenCaptureParams screenCaptureParams = new ScreenCapturer.ScreenCaptureParams();
        screenCaptureParams.a = z;
        screenCaptureParams.b = i;
        screenCaptureParams.c = i2;
        screenCaptureParams.d = i3;
        screenCaptureParams.f = mediaProjection;
        return screenCaptureParams;
    }

    @CalledByNative
    public static SnapshotSourceType createSnapshotSourceType(int i) {
        return SnapshotSourceType.a(i);
    }

    @CalledByNative
    public static CaptureSourceInterface.SourceType createSourceType(int i) {
        return CaptureSourceInterface.SourceType.a(i);
    }

    @CalledByNative
    public static VideoProducerDef.StreamType createStreamType(int i) {
        return VideoProducerDef.StreamType.a(i);
    }

    @CalledByNative
    public static VirtualCamera.VirtualCameraParams createVirtualParams(Bitmap bitmap, int i, int i2, int i3) {
        VirtualCamera.VirtualCameraParams virtualCameraParams = new VirtualCamera.VirtualCameraParams();
        virtualCameraParams.a = bitmap;
        virtualCameraParams.b = i;
        virtualCameraParams.c = i2;
        virtualCameraParams.d = i3;
        return virtualCameraParams;
    }
}

package com.tencent.liteav.videoproducer.capture;

import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.annotations.CalledByNative;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.frame.PixelFrame;
import com.tencent.liteav.videobase.videobase.IVideoReporter;
import java.util.Locale;

@JNINamespace("liteav::video")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public abstract class CaptureSourceInterface {
    private static final String TAG = "CaptureSourceInterface";

    /* renamed from: com.tencent.liteav.videoproducer.capture.CaptureSourceInterface$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SourceType.values().length];
            a = iArr;
            try {
                iArr[SourceType.CAMERA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[SourceType.SCREEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[SourceType.VIRTUAL_CAMERA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static class CaptureParams {
        public int b;
        public int c;
        public int d;
        public Rect e;

        public CaptureParams() {
        }

        public boolean equals(@Nullable Object obj) {
            if (!(obj instanceof CaptureParams)) {
                return false;
            }
            CaptureParams captureParams = (CaptureParams) obj;
            return this.b == captureParams.b && this.c == captureParams.c && this.d == captureParams.d;
        }

        @NonNull
        public String toString() {
            return String.format(Locale.ENGLISH, "size: %dx%d, fps: %d", Integer.valueOf(this.c), Integer.valueOf(this.d), Integer.valueOf(this.b));
        }

        public CaptureParams(CaptureParams captureParams) {
            this.b = captureParams.b;
            this.c = captureParams.c;
            this.d = captureParams.d;
            this.e = captureParams.e;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public interface CaptureSourceListener {
        void onCameraTouchEnable(boolean z);

        void onCameraZoomEnable(boolean z);

        void onCaptureError();

        void onCaptureFirstFrame();

        void onFrameAvailable(CaptureSourceInterface captureSourceInterface, PixelFrame pixelFrame);

        void onScreenDisplayOrientationChanged(boolean z);

        void onStartFinish(boolean z);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public enum SourceType {
        NONE(0),
        CAMERA(1),
        SCREEN(2),
        VIRTUAL_CAMERA(3),
        CUSTOM(4);

        private static final SourceType[] f = values();
        private final int mValue;

        SourceType(int i) {
            this.mValue = i;
        }

        public static SourceType a(int i) {
            for (SourceType sourceType : f) {
                if (sourceType.mValue == i) {
                    return sourceType;
                }
            }
            return NONE;
        }
    }

    @CalledByNative
    public static CaptureSourceInterface create(SourceType sourceType, IVideoReporter iVideoReporter, Handler handler) {
        if (handler != null && handler.getLooper() != null) {
            Looper looper = handler.getLooper();
            Context applicationContext = ContextUtils.getApplicationContext();
            int i = AnonymousClass1.a[sourceType.ordinal()];
            if (i == 1) {
                return new t(iVideoReporter, looper);
            }
            if (i == 2) {
                return new ScreenCapturer(applicationContext, looper, iVideoReporter);
            }
            if (i != 3) {
                return null;
            }
            return new VirtualCamera(looper, iVideoReporter);
        }
        LiteavLog.e(TAG, "create capture source instance with invalid handler ".concat(String.valueOf(handler)));
        return null;
    }

    @CalledByNative
    public abstract void pause();

    @CalledByNative
    public abstract void resume();

    @CalledByNative
    public abstract void setCaptureCloudConfig(CaptureCloudConfig captureCloudConfig);

    @CalledByNative
    public abstract void start(Object obj, CaptureParams captureParams, CaptureSourceListener captureSourceListener);

    @CalledByNative
    public abstract void stop();

    @CalledByNative
    public abstract void updateParams(CaptureParams captureParams);
}

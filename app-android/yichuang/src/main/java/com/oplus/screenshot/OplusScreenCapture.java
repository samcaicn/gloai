package com.oplus.screenshot;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.Rect;
import android.hardware.HardwareBuffer;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemProperties;
import android.util.Log;
import android.view.OplusWindowManager;
import android.view.SurfaceControl;
import android.window.ScreenCapture;
import java.util.Arrays;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusScreenCapture {
    private static final boolean DEBUG = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    private static final String TAG = "OplusScreenCapture";
    private final OplusWindowManager mOplusWindowManager;

    private OplusScreenCapture() {
        this.mOplusWindowManager = OplusWindowManager.getInstance();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private static class LazyHolder {
        private static final OplusScreenCapture INSTANCE = new OplusScreenCapture();

        private LazyHolder() {
        }
    }

    public static OplusScreenCapture getInstance() {
        return LazyHolder.INSTANCE;
    }

    public ScreenshotHardwareBuffer captureDisplay(DisplayCaptureArgs captureArgs) {
        Objects.requireNonNull(captureArgs, "captureDisplay captureArgs should non null");
        try {
            ScreenCapture.ScreenCaptureListener createSyncCaptureListener = ScreenCapture.createSyncCaptureListener();
            int status = this.mOplusWindowManager.captureDisplay(captureArgs, createSyncCaptureListener);
            if (status != 0) {
                Log.w(TAG, "captureDisplay status " + status);
                return null;
            }
            ScreenCapture.ScreenshotHardwareBuffer hardwareBuffer = createSyncCaptureListener.getBuffer();
            if (hardwareBuffer == null) {
                Log.w(TAG, "captureDisplay get null hardwareBuffer");
                return null;
            }
            return new ScreenshotHardwareBuffer(hardwareBuffer);
        } catch (Exception e) {
            Log.e(TAG, "captureDisplay has exception: " + e);
            return null;
        }
    }

    public ScreenshotHardwareBuffer captureLayers(LayerCaptureArgs captureArgs) {
        Objects.requireNonNull(captureArgs, "captureLayers captureArgs should non null");
        try {
            ScreenCapture.ScreenCaptureListener createSyncCaptureListener = ScreenCapture.createSyncCaptureListener();
            int status = this.mOplusWindowManager.captureLayers(captureArgs, createSyncCaptureListener);
            if (status != 0) {
                Log.w(TAG, "captureLayers status " + status);
                return null;
            }
            ScreenCapture.ScreenshotHardwareBuffer hardwareBuffer = createSyncCaptureListener.getBuffer();
            if (hardwareBuffer == null) {
                Log.w(TAG, "captureLayers get null hardwareBuffer");
                return null;
            }
            return new ScreenshotHardwareBuffer(hardwareBuffer);
        } catch (Exception e) {
            Log.w(TAG, "captureLayers has exception: " + e);
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class CaptureArgs implements Parcelable {
        final boolean mAllowProtected;
        final boolean mCaptureSecureLayers;
        final SurfaceControl[] mExcludeLayers;
        final float mFrameScaleX;
        final float mFrameScaleY;
        final boolean mGrayscale;
        final boolean mHintForSeamlessTransition;
        final int mPixelFormat;
        final Rect mSourceCrop;
        final long mUid;

        private CaptureArgs(Builder<? extends Builder<?>> builder) {
            this.mSourceCrop = new Rect();
            this.mPixelFormat = ((Builder) builder).mPixelFormat;
            this.mSourceCrop.set(((Builder) builder).mSourceCrop);
            this.mFrameScaleX = ((Builder) builder).mFrameScaleX;
            this.mFrameScaleY = ((Builder) builder).mFrameScaleY;
            this.mCaptureSecureLayers = ((Builder) builder).mCaptureSecureLayers;
            this.mAllowProtected = ((Builder) builder).mAllowProtected;
            this.mUid = ((Builder) builder).mUid;
            this.mGrayscale = ((Builder) builder).mGrayscale;
            this.mExcludeLayers = ((Builder) builder).mExcludeLayers;
            this.mHintForSeamlessTransition = ((Builder) builder).mHintForSeamlessTransition;
        }

        private CaptureArgs(Parcel in) {
            this.mSourceCrop = new Rect();
            this.mPixelFormat = in.readInt();
            this.mSourceCrop.readFromParcel(in);
            this.mFrameScaleX = in.readFloat();
            this.mFrameScaleY = in.readFloat();
            this.mCaptureSecureLayers = in.readBoolean();
            this.mAllowProtected = in.readBoolean();
            this.mUid = in.readLong();
            this.mGrayscale = in.readBoolean();
            int excludeLayersLength = in.readInt();
            if (excludeLayersLength > 0) {
                this.mExcludeLayers = new SurfaceControl[excludeLayersLength];
                for (int index = 0; index < excludeLayersLength; index++) {
                    this.mExcludeLayers[index] = (SurfaceControl) SurfaceControl.CREATOR.createFromParcel(in);
                }
            } else {
                this.mExcludeLayers = null;
            }
            this.mHintForSeamlessTransition = in.readBoolean();
        }

        public void release() {
            if (this.mExcludeLayers == null || this.mExcludeLayers.length == 0) {
                return;
            }
            for (SurfaceControl surfaceControl : this.mExcludeLayers) {
                if (surfaceControl != null) {
                    surfaceControl.release();
                }
            }
        }

        <T extends ScreenCapture.CaptureArgs.Builder<T>> T setBuilderArgs(ScreenCapture.CaptureArgs.Builder<T> builder) {
            return (T) builder.setPixelFormat(this.mPixelFormat).setSourceCrop(this.mSourceCrop).setFrameScale(this.mFrameScaleX, this.mFrameScaleY).setCaptureSecureLayers(this.mCaptureSecureLayers).setAllowProtected(this.mAllowProtected).setUid(this.mUid).setGrayscale(this.mGrayscale).setExcludeLayers(this.mExcludeLayers).setHintForSeamlessTransition(this.mHintForSeamlessTransition);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(this.mPixelFormat);
            this.mSourceCrop.writeToParcel(dest, flags);
            dest.writeFloat(this.mFrameScaleX);
            dest.writeFloat(this.mFrameScaleY);
            dest.writeBoolean(this.mCaptureSecureLayers);
            dest.writeBoolean(this.mAllowProtected);
            dest.writeLong(this.mUid);
            dest.writeBoolean(this.mGrayscale);
            if (this.mExcludeLayers != null) {
                dest.writeInt(this.mExcludeLayers.length);
                for (SurfaceControl excludeLayer : this.mExcludeLayers) {
                    excludeLayer.writeToParcel(dest, flags);
                }
            } else {
                dest.writeInt(0);
            }
            dest.writeBoolean(this.mHintForSeamlessTransition);
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        public static abstract class Builder<T extends Builder<T>> {
            private boolean mAllowProtected;
            private boolean mCaptureSecureLayers;
            private SurfaceControl[] mExcludeLayers;
            private boolean mGrayscale;
            private boolean mHintForSeamlessTransition;
            private final Rect mSourceCrop = new Rect();
            private int mPixelFormat = 1;
            private float mFrameScaleX = 1.0f;
            private float mFrameScaleY = 1.0f;
            private long mUid = -1;

            public abstract CaptureArgs build();

            public T setPixelFormat(int pixelFormat) {
                this.mPixelFormat = pixelFormat;
                return getThis();
            }

            public T setSourceCrop(Rect sourceCrop) {
                if (sourceCrop == null) {
                    this.mSourceCrop.setEmpty();
                } else {
                    this.mSourceCrop.set(sourceCrop);
                }
                return getThis();
            }

            public T setFrameScale(float frameScale) {
                this.mFrameScaleX = frameScale;
                this.mFrameScaleY = frameScale;
                return getThis();
            }

            public T setFrameScale(float frameScaleX, float frameScaleY) {
                this.mFrameScaleX = frameScaleX;
                this.mFrameScaleY = frameScaleY;
                return getThis();
            }

            public T setCaptureSecureLayers(boolean captureSecureLayers) {
                this.mCaptureSecureLayers = captureSecureLayers;
                return getThis();
            }

            public T setAllowProtected(boolean allowProtected) {
                this.mAllowProtected = allowProtected;
                return getThis();
            }

            public T setUid(long uid) {
                this.mUid = uid;
                return getThis();
            }

            public T setGrayscale(boolean grayscale) {
                this.mGrayscale = grayscale;
                return getThis();
            }

            public T setExcludeLayers(SurfaceControl[] excludeLayers) {
                this.mExcludeLayers = excludeLayers;
                return getThis();
            }

            public T setHintForSeamlessTransition(boolean hintForSeamlessTransition) {
                this.mHintForSeamlessTransition = hintForSeamlessTransition;
                return getThis();
            }

            T getThis() {
                return this;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class DisplayCaptureArgs extends CaptureArgs {
        public static final Parcelable.Creator<DisplayCaptureArgs> CREATOR = new Parcelable.Creator<DisplayCaptureArgs>() { // from class: com.oplus.screenshot.OplusScreenCapture.DisplayCaptureArgs.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public DisplayCaptureArgs createFromParcel(Parcel in) {
                return new DisplayCaptureArgs(in);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public DisplayCaptureArgs[] newArray(int size) {
                return new DisplayCaptureArgs[size];
            }
        };
        private final int mDisplayId;
        private final int mHeight;
        private final int mWidth;

        private DisplayCaptureArgs(Builder builder) {
            super(builder);
            this.mDisplayId = builder.mDisplayId;
            this.mWidth = builder.mWidth;
            this.mHeight = builder.mHeight;
        }

        private DisplayCaptureArgs(Parcel in) {
            super(in);
            this.mDisplayId = in.readInt();
            this.mWidth = in.readInt();
            this.mHeight = in.readInt();
        }

        public int getDisplayId() {
            return this.mDisplayId;
        }

        public ScreenCapture.DisplayCaptureArgs getDisplayCaptureArgs(IBinder displayToken) {
            ScreenCapture.DisplayCaptureArgs.Builder builder = new ScreenCapture.DisplayCaptureArgs.Builder(displayToken).setSize(this.mWidth, this.mHeight);
            return setBuilderArgs(builder).build();
        }

        @Override // com.oplus.screenshot.OplusScreenCapture.CaptureArgs, android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            super.writeToParcel(dest, flags);
            dest.writeInt(this.mDisplayId);
            dest.writeInt(this.mWidth);
            dest.writeInt(this.mHeight);
        }

        public String toString() {
            return "DisplayCaptureArgs{mDisplayId=" + this.mDisplayId + ", mWidth=" + this.mWidth + ", mHeight=" + this.mHeight + ", mPixelFormat=" + this.mPixelFormat + ", mSourceCrop=" + this.mSourceCrop + ", mFrameScaleX=" + this.mFrameScaleX + ", mFrameScaleY=" + this.mFrameScaleY + ", mCaptureSecureLayers=" + this.mCaptureSecureLayers + ", mAllowProtected=" + this.mAllowProtected + ", mUid=" + this.mUid + ", mGrayscale=" + this.mGrayscale + ", mExcludeLayers=" + Arrays.toString(this.mExcludeLayers) + ", mHintForSeamlessTransition=" + this.mHintForSeamlessTransition + '}';
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        public static class Builder extends CaptureArgs.Builder<Builder> {
            private final int mDisplayId;
            private int mHeight;
            private int mWidth;

            public Builder(int displayId) {
                this.mDisplayId = displayId;
            }

            public Builder setSize(int width, int height) {
                this.mWidth = width;
                this.mHeight = height;
                return this;
            }

            @Override // com.oplus.screenshot.OplusScreenCapture.CaptureArgs.Builder
            public DisplayCaptureArgs build() {
                if (this.mDisplayId == -1) {
                    throw new IllegalStateException("Can't take screenshot with invalid display id");
                }
                return new DisplayCaptureArgs(this);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class LayerCaptureArgs extends CaptureArgs {
        public static final Parcelable.Creator<LayerCaptureArgs> CREATOR = new Parcelable.Creator<LayerCaptureArgs>() { // from class: com.oplus.screenshot.OplusScreenCapture.LayerCaptureArgs.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public LayerCaptureArgs createFromParcel(Parcel in) {
                return new LayerCaptureArgs(in);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public LayerCaptureArgs[] newArray(int size) {
                return new LayerCaptureArgs[size];
            }
        };
        private final boolean mChildrenOnly;
        private final SurfaceControl mLayer;

        private LayerCaptureArgs(Builder builder) {
            super(builder);
            this.mLayer = builder.mLayer;
            this.mChildrenOnly = builder.mChildrenOnly;
        }

        private LayerCaptureArgs(Parcel in) {
            super(in);
            ClassLoader cl = getClass().getClassLoader();
            this.mLayer = (SurfaceControl) in.readParcelable(cl, SurfaceControl.class);
            this.mChildrenOnly = in.readBoolean();
        }

        public ScreenCapture.LayerCaptureArgs getLayerCaptureArgs() {
            ScreenCapture.LayerCaptureArgs.Builder builder = new ScreenCapture.LayerCaptureArgs.Builder(this.mLayer).setChildrenOnly(this.mChildrenOnly);
            return setBuilderArgs(builder).build();
        }

        @Override // com.oplus.screenshot.OplusScreenCapture.CaptureArgs, android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            super.writeToParcel(dest, flags);
            dest.writeParcelable(this.mLayer, flags);
            dest.writeBoolean(this.mChildrenOnly);
        }

        public String toString() {
            return "LayerCaptureArgs{mLayer=" + this.mLayer + ", mChildrenOnly=" + this.mChildrenOnly + ", mPixelFormat=" + this.mPixelFormat + ", mSourceCrop=" + this.mSourceCrop + ", mFrameScaleX=" + this.mFrameScaleX + ", mFrameScaleY=" + this.mFrameScaleY + ", mCaptureSecureLayers=" + this.mCaptureSecureLayers + ", mAllowProtected=" + this.mAllowProtected + ", mUid=" + this.mUid + ", mGrayscale=" + this.mGrayscale + ", mExcludeLayers=" + Arrays.toString(this.mExcludeLayers) + ", mHintForSeamlessTransition=" + this.mHintForSeamlessTransition + '}';
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        public static class Builder extends CaptureArgs.Builder<Builder> {
            private boolean mChildrenOnly = true;
            private final SurfaceControl mLayer;

            public Builder(SurfaceControl layer) {
                this.mLayer = layer;
            }

            public Builder setChildrenOnly(boolean childrenOnly) {
                this.mChildrenOnly = childrenOnly;
                return this;
            }

            @Override // com.oplus.screenshot.OplusScreenCapture.CaptureArgs.Builder
            public LayerCaptureArgs build() {
                if (this.mLayer == null) {
                    throw new IllegalStateException("Can't take screenshot with null layer");
                }
                return new LayerCaptureArgs(this);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class ScreenshotHardwareBuffer {
        private final ScreenCapture.ScreenshotHardwareBuffer mScreenshotHardwareBuffer;

        ScreenshotHardwareBuffer(ScreenCapture.ScreenshotHardwareBuffer screenshotHardwareBuffer) {
            this.mScreenshotHardwareBuffer = screenshotHardwareBuffer;
        }

        public HardwareBuffer getHardwareBuffer() {
            return this.mScreenshotHardwareBuffer.getHardwareBuffer();
        }

        public boolean containsSecureLayers() {
            return this.mScreenshotHardwareBuffer.containsSecureLayers();
        }

        public boolean containsHdrLayers() {
            return this.mScreenshotHardwareBuffer.containsHdrLayers();
        }

        public ColorSpace getColorSpace() {
            return this.mScreenshotHardwareBuffer.getColorSpace();
        }

        public Bitmap asBitmap() {
            HardwareBuffer hardwareBuffer = getHardwareBuffer();
            if (hardwareBuffer == null) {
                Log.w(OplusScreenCapture.TAG, "Failed to take screenshot. Null screenshot object");
                return null;
            }
            return Bitmap.wrapHardwareBuffer(hardwareBuffer, getColorSpace());
        }
    }
}

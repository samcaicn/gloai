package com.faceunity.fulivedemo.renderer;

import android.annotation.TargetApi;
import android.app.Activity;
import android.graphics.ImageFormat;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.Image;
import android.media.ImageReader;
import android.opengl.GLSurfaceView;
import android.util.Log;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.faceunity.fulivedemo.utils.CameraUtils;
import com.faceunity.gles.core.GlUtil;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.util.Arrays;

@TargetApi(21)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class Camera2Renderer extends BaseCameraRenderer implements ImageReader.OnImageAvailableListener {
    private static final String TAG = "Camera2Renderer";
    private CameraCharacteristics mBackCameraCharacteristics;
    private String mBackCameraId;
    private CameraCaptureSession mCameraCaptureSession;
    private CameraDevice mCameraDevice;
    private CameraManager mCameraManager;
    private CameraCaptureSession.CaptureCallback mCaptureCallback;
    private CaptureRequest.Builder mCaptureRequestBuilder;
    private CameraCharacteristics mFrontCameraCharacteristics;
    private String mFrontCameraId;
    private ImageReader mImageReader;
    private byte[] mYDataBuffer;
    private byte[] mYuvDataBuffer;
    private byte[][] mYuvDataBufferArray;
    private int mYuvDataBufferPosition;

    public Camera2Renderer(Activity activity, GLSurfaceView gLSurfaceView, OnRendererStatusListener onRendererStatusListener) {
        super(activity, gLSurfaceView, onRendererStatusListener);
        this.mCaptureCallback = new CameraCaptureSession.CaptureCallback() { // from class: com.faceunity.fulivedemo.renderer.Camera2Renderer.1
            @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
            public void onCaptureSequenceCompleted(CameraCaptureSession cameraCaptureSession, int i, long j) {
                super.onCaptureSequenceCompleted(cameraCaptureSession, i, j);
                Log.v(Camera2Renderer.TAG, "onCaptureSequenceCompleted() called with: session = [" + cameraCaptureSession + "], sequenceId = [" + i + "], frameNumber = [" + j + "]");
                Camera2Renderer.this.mCaptureRequestBuilder.set(CaptureRequest.CONTROL_AF_TRIGGER, 0);
                Camera2Renderer.this.mCaptureRequestBuilder.set(CaptureRequest.CONTROL_AF_TRIGGER, 2);
                Camera2Renderer.this.mCaptureRequestBuilder.set(CaptureRequest.CONTROL_AF_TRIGGER, null);
            }
        };
    }

    private void YUV420ToNV21(Image image) {
        int i;
        Rect rect;
        int i2;
        Rect cropRect = image.getCropRect();
        int width = cropRect.width();
        int height = cropRect.height();
        Image.Plane[] planes = image.getPlanes();
        if (this.mYDataBuffer == null) {
            this.mYDataBuffer = new byte[planes[0].getRowStride()];
        }
        int i3 = 1;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1;
        while (i4 < planes.length) {
            if (i4 != 0) {
                if (i4 == i3) {
                    i5 = (width * height) + i3;
                } else if (i4 == 2) {
                    i5 = width * height;
                }
                i6 = 2;
            } else {
                i5 = 0;
                i6 = 1;
            }
            ByteBuffer buffer = planes[i4].getBuffer();
            int rowStride = planes[i4].getRowStride();
            int pixelStride = planes[i4].getPixelStride();
            int i7 = i4 == 0 ? 0 : 1;
            int i8 = width >> i7;
            int i9 = height >> i7;
            buffer.position(((cropRect.top >> i7) * rowStride) + ((cropRect.left >> i7) * pixelStride));
            int i10 = 0;
            while (i10 < i9) {
                if (pixelStride == 1 && i6 == 1) {
                    buffer.get(this.mYuvDataBuffer, i5, i8);
                    i5 += i8;
                    rect = cropRect;
                    i2 = width;
                    i = i8;
                } else {
                    i = ((i8 - 1) * pixelStride) + 1;
                    rect = cropRect;
                    buffer.get(this.mYDataBuffer, 0, i);
                    int i11 = 0;
                    while (i11 < i8) {
                        this.mYuvDataBuffer[i5] = this.mYDataBuffer[i11 * pixelStride];
                        i5 += i6;
                        i11++;
                        width = width;
                    }
                    i2 = width;
                }
                if (i10 < i9 - 1) {
                    buffer.position((buffer.position() + rowStride) - i);
                }
                i10++;
                cropRect = rect;
                width = i2;
            }
            i4++;
            i3 = 1;
        }
    }

    private Range<Integer> getBestRange() {
        Range<Integer> range = null;
        try {
            Range<Integer>[] rangeArr = (Range[]) this.mCameraManager.getCameraCharacteristics(this.mCameraFacing == 1 ? this.mFrontCameraId : this.mBackCameraId).get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
            if (rangeArr != null) {
                for (Range<Integer> range2 : rangeArr) {
                    if (range2.getLower().intValue() >= 10) {
                        if (range != null) {
                            if (range2.getLower().intValue() <= 15) {
                                if (range2.getUpper().intValue() - range2.getLower().intValue() <= range.getUpper().intValue() - range.getLower().intValue()) {
                                }
                            }
                        }
                        range = range2;
                    }
                }
            }
        } catch (Exception e2) {
            Log.e(TAG, "getBestRange: ", e2);
        }
        return range;
    }

    private CameraCharacteristics getCurrentCameraInfo() {
        return this.mCameraFacing == 1 ? this.mFrontCameraCharacteristics : this.mBackCameraCharacteristics;
    }

    private boolean isMeteringAreaAFSupported() {
        Integer num = (Integer) getCurrentCameraInfo().get(CameraCharacteristics.CONTROL_MAX_REGIONS_AF);
        return num != null && num.intValue() >= 1;
    }

    @Override // com.faceunity.fulivedemo.renderer.BaseCameraRenderer
    public void changeResolution(final int i, final int i2) {
        super.changeResolution(i, i2);
        Log.d(TAG, "changeResolution() cameraWidth = [" + i + "], cameraHeight = [" + i2 + "]");
        this.mBackgroundHandler.post(new Runnable() { // from class: com.faceunity.fulivedemo.renderer.Camera2Renderer.3
            @Override // java.lang.Runnable
            public void run() {
                Camera2Renderer.this.mIsStopPreview = true;
                Camera2Renderer.this.mIsSwitchCamera = true;
                Camera2Renderer camera2Renderer = Camera2Renderer.this;
                camera2Renderer.mCameraWidth = i;
                camera2Renderer.mCameraHeight = i2;
                camera2Renderer.mYDataBuffer = null;
                Camera2Renderer.this.mYuvDataBuffer = null;
                Camera2Renderer.this.mYuvDataBufferArray = null;
                Camera2Renderer.this.closeCamera();
                Camera2Renderer camera2Renderer2 = Camera2Renderer.this;
                camera2Renderer2.openCamera(camera2Renderer2.mCameraFacing);
                Camera2Renderer.this.startPreview();
                Camera2Renderer.this.mIsSwitchCamera = false;
                Camera2Renderer.this.mIsStopPreview = false;
                Camera2Renderer camera2Renderer3 = Camera2Renderer.this;
                camera2Renderer3.mOnRendererStatusListener.onCameraChanged(camera2Renderer3.mCameraFacing, camera2Renderer3.mCameraOrientation);
            }
        });
    }

    @Override // com.faceunity.fulivedemo.renderer.BaseCameraRenderer
    public void closeCamera() {
        Log.d(TAG, "closeCamera. thread:" + Thread.currentThread().getName());
        CameraCaptureSession cameraCaptureSession = this.mCameraCaptureSession;
        if (cameraCaptureSession != null) {
            cameraCaptureSession.close();
            this.mCameraCaptureSession = null;
        }
        CameraDevice cameraDevice = this.mCameraDevice;
        if (cameraDevice != null) {
            cameraDevice.close();
            this.mCameraDevice = null;
        }
        ImageReader imageReader = this.mImageReader;
        if (imageReader != null) {
            imageReader.close();
            this.mImageReader = null;
        }
        this.mIsPreviewing = false;
        super.closeCamera();
    }

    @Override // com.faceunity.fulivedemo.renderer.BaseCameraRenderer
    public float getExposureCompensation() {
        int i;
        int i2;
        Range range = (Range) getCurrentCameraInfo().get(CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE);
        if (range != null) {
            i = ((Integer) range.getLower()).intValue();
            i2 = ((Integer) range.getUpper()).intValue();
        } else {
            i = -1;
            i2 = 1;
        }
        return ((((Integer) this.mCaptureRequestBuilder.get(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION)) != null ? r2.intValue() : 0) - i) / (i2 - i);
    }

    @Override // com.faceunity.fulivedemo.renderer.BaseCameraRenderer
    public void handleFocus(float f2, float f3, int i) {
        if (this.mCameraCaptureSession == null) {
            return;
        }
        if (!isMeteringAreaAFSupported()) {
            Log.e(TAG, "handleFocus not supported");
            return;
        }
        Rect rect = (Rect) getCurrentCameraInfo().get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        int i2 = i / 2;
        int i3 = i2 * 2;
        MeteringRectangle meteringRectangle = new MeteringRectangle(Math.max(((int) ((f3 / this.mViewHeight) * rect.width())) - i2, 0), Math.max(((int) ((f2 / this.mViewWidth) * rect.height())) - i2, 0), i3, i3, 999);
        try {
            this.mCameraCaptureSession.stopRepeating();
            this.mCaptureRequestBuilder.set(CaptureRequest.CONTROL_AF_TRIGGER, 0);
            this.mCaptureRequestBuilder.set(CaptureRequest.CONTROL_AF_MODE, 0);
            this.mCaptureRequestBuilder.set(CaptureRequest.CONTROL_AF_REGIONS, new MeteringRectangle[]{meteringRectangle});
            this.mCaptureRequestBuilder.set(CaptureRequest.CONTROL_AF_MODE, 1);
            this.mCaptureRequestBuilder.set(CaptureRequest.CONTROL_AF_TRIGGER, 1);
            this.mCameraCaptureSession.setRepeatingRequest(this.mCaptureRequestBuilder.build(), this.mCaptureCallback, this.mBackgroundHandler);
        } catch (CameraAccessException e2) {
            Log.e(TAG, "setExposureCompensation: ", e2);
        }
    }

    @Override // com.faceunity.fulivedemo.renderer.BaseCameraRenderer
    public void initCameraInfo() {
        String[] cameraIdList;
        CameraManager cameraManager = (CameraManager) this.mActivity.getSystemService("camera");
        this.mCameraManager = cameraManager;
        try {
            cameraIdList = cameraManager.getCameraIdList();
        } catch (CameraAccessException | IllegalArgumentException e2) {
            Log.e(TAG, "initCameraInfo: ", e2);
        }
        if (cameraIdList.length > 0) {
            for (String str : cameraIdList) {
                CameraCharacteristics cameraCharacteristics = this.mCameraManager.getCameraCharacteristics(str);
                Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
                if (num != null) {
                    if (num.intValue() == 0) {
                        this.mFrontCameraId = str;
                        Integer num2 = (Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION);
                        this.mFrontCameraOrientation = num2 == null ? BaseCameraRenderer.FRONT_CAMERA_ORIENTATION : num2.intValue();
                        this.mFrontCameraCharacteristics = cameraCharacteristics;
                    } else if (num.intValue() == 1) {
                        this.mBackCameraId = str;
                        Integer num3 = (Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION);
                        this.mBackCameraOrientation = num3 == null ? 90 : num3.intValue();
                        this.mBackCameraCharacteristics = cameraCharacteristics;
                    }
                }
            }
            this.mCameraOrientation = this.mCameraFacing == 1 ? this.mFrontCameraOrientation : this.mBackCameraOrientation;
            Log.i(TAG, "initCameraInfo. frontCameraId:" + this.mFrontCameraId + ", frontCameraOrientation:" + this.mFrontCameraOrientation + ", backCameraId:" + this.mBackCameraId + ", mBackCameraOrientation:" + this.mBackCameraOrientation);
            return;
        }
        throw new RuntimeException("No camera");
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public void onImageAvailable(ImageReader imageReader) {
        try {
            Image acquireLatestImage = imageReader.acquireLatestImage();
            if (acquireLatestImage == null) {
                if (acquireLatestImage != null) {
                    acquireLatestImage.close();
                    return;
                }
                return;
            }
            try {
                if (!this.mIsStopPreview) {
                    byte[][] bArr = this.mYuvDataBufferArray;
                    int i = this.mYuvDataBufferPosition;
                    this.mYuvDataBuffer = bArr[i];
                    int i2 = i + 1;
                    this.mYuvDataBufferPosition = i2;
                    this.mYuvDataBufferPosition = i2 % bArr.length;
                    YUV420ToNV21(acquireLatestImage);
                    this.mCameraNv21Byte = this.mYuvDataBuffer;
                    this.mGlSurfaceView.requestRender();
                }
                if (acquireLatestImage != null) {
                    acquireLatestImage.close();
                }
            } finally {
            }
        } catch (Exception e2) {
            Log.e(TAG, "onImageAvailable: ", e2);
        }
    }

    @Override // com.faceunity.fulivedemo.renderer.BaseCameraRenderer
    public void openCamera(int i) {
        if (ContextCompat.checkSelfPermission(this.mActivity, "android.permission.CAMERA") == 0) {
            try {
                String str = i == 1 ? this.mFrontCameraId : this.mBackCameraId;
                StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) this.mCameraManager.getCameraCharacteristics(str).get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                if (streamConfigurationMap != null) {
                    Size chooseOptimalSize = CameraUtils.chooseOptimalSize(streamConfigurationMap.getOutputSizes(SurfaceTexture.class), this.mCameraWidth, this.mCameraHeight, 1920, 1080, new Size(this.mCameraWidth, this.mCameraHeight));
                    this.mCameraWidth = chooseOptimalSize.getWidth();
                    this.mCameraHeight = chooseOptimalSize.getHeight();
                }
                StringBuilder sb = new StringBuilder();
                sb.append("openCamera. facing:");
                sb.append(this.mCameraFacing == 1 ? "front" : "back");
                sb.append(", orientation:");
                sb.append(this.mCameraOrientation);
                sb.append(", previewWidth:");
                sb.append(this.mCameraWidth);
                sb.append(", previewHeight:");
                sb.append(this.mCameraHeight);
                sb.append(", thread:");
                sb.append(Thread.currentThread().getName());
                Log.i(TAG, sb.toString());
                this.mYuvDataBufferArray = (byte[][]) Array.newInstance((Class<?>) byte.class, 3, ((this.mCameraWidth * this.mCameraHeight) * ImageFormat.getBitsPerPixel(35)) / 8);
                ImageReader newInstance = ImageReader.newInstance(this.mCameraWidth, this.mCameraHeight, 35, 3);
                this.mImageReader = newInstance;
                newInstance.setOnImageAvailableListener(this, this.mBackgroundHandler);
                this.mCameraManager.openCamera(str, new CameraDevice.StateCallback() { // from class: com.faceunity.fulivedemo.renderer.Camera2Renderer.2
                    @Override // android.hardware.camera2.CameraDevice.StateCallback
                    public void onDisconnected(@NonNull CameraDevice cameraDevice) {
                        Log.d(Camera2Renderer.TAG, "onCameraDisconnected: " + cameraDevice);
                        cameraDevice.close();
                        Camera2Renderer.this.mCameraDevice = null;
                    }

                    @Override // android.hardware.camera2.CameraDevice.StateCallback
                    public void onError(@NonNull CameraDevice cameraDevice, int i2) {
                        Log.e(Camera2Renderer.TAG, "onOpenCameraError: " + i2);
                        cameraDevice.close();
                        Camera2Renderer.this.mCameraDevice = null;
                    }

                    @Override // android.hardware.camera2.CameraDevice.StateCallback
                    public void onOpened(@NonNull CameraDevice cameraDevice) {
                        int i2;
                        Log.d(Camera2Renderer.TAG, "onCameraOpened: " + cameraDevice + ", thread:" + Thread.currentThread().getName());
                        Camera2Renderer.this.mCameraDevice = cameraDevice;
                        Camera2Renderer camera2Renderer = Camera2Renderer.this;
                        int i3 = camera2Renderer.mViewWidth;
                        if (i3 > 0 && (i2 = camera2Renderer.mViewHeight) > 0) {
                            camera2Renderer.mMvpMatrix = GlUtil.changeMVPMatrixCrop(i3, i2, camera2Renderer.mCameraHeight, camera2Renderer.mCameraWidth);
                        }
                        Camera2Renderer.this.startPreview();
                    }
                }, this.mBackgroundHandler);
                return;
            } catch (Exception e2) {
                Log.e(TAG, "openCamera: ", e2);
                return;
            }
        }
        throw new RuntimeException("Camera Permission Denied");
    }

    @Override // com.faceunity.fulivedemo.renderer.BaseCameraRenderer
    public void setExposureCompensation(float f2) {
        Range range;
        if (this.mCameraCaptureSession == null || (range = (Range) getCurrentCameraInfo().get(CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE)) == null) {
            return;
        }
        this.mCaptureRequestBuilder.set(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf((int) ((f2 * (((Integer) range.getUpper()).intValue() - r1)) + ((Integer) range.getLower()).intValue())));
        try {
            this.mCameraCaptureSession.setRepeatingRequest(this.mCaptureRequestBuilder.build(), this.mCaptureCallback, this.mBackgroundHandler);
        } catch (CameraAccessException e2) {
            Log.e(TAG, "setExposureCompensation: ", e2);
        }
    }

    @Override // com.faceunity.fulivedemo.renderer.BaseCameraRenderer
    public void startPreview() {
        if (this.mCameraTexId <= 0 || this.mCameraDevice == null || this.mIsPreviewing) {
            return;
        }
        this.mIsPreviewing = true;
        Log.i(TAG, "startPreview. cameraTexId:" + this.mCameraTexId + ", cameraDevice:" + this.mCameraDevice);
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.mCameraTexId);
        this.mSurfaceTexture = surfaceTexture;
        surfaceTexture.setDefaultBufferSize(this.mCameraWidth, this.mCameraHeight);
        showImageTexture(this.mShotBitmap);
        try {
            Range<Integer> bestRange = getBestRange();
            Log.d(TAG, "startPreview. rangeFPS: " + bestRange);
            CaptureRequest.Builder createCaptureRequest = this.mCameraDevice.createCaptureRequest(1);
            if (bestRange != null) {
                createCaptureRequest.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, bestRange);
            }
            createCaptureRequest.set(CaptureRequest.CONTROL_MODE, 1);
            createCaptureRequest.set(CaptureRequest.CONTROL_AE_LOCK, Boolean.FALSE);
            createCaptureRequest.set(CaptureRequest.CONTROL_AE_MODE, 1);
            createCaptureRequest.set(CaptureRequest.CONTROL_AF_MODE, 3);
            createCaptureRequest.set(CaptureRequest.CONTROL_AF_TRIGGER, 0);
            Surface surface = new Surface(this.mSurfaceTexture);
            createCaptureRequest.addTarget(surface);
            Surface surface2 = this.mImageReader.getSurface();
            createCaptureRequest.addTarget(surface2);
            this.mCaptureRequestBuilder = createCaptureRequest;
            this.mCameraDevice.createCaptureSession(Arrays.asList(surface, surface2), new CameraCaptureSession.StateCallback() { // from class: com.faceunity.fulivedemo.renderer.Camera2Renderer.4
                @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
                public void onConfigureFailed(@NonNull CameraCaptureSession cameraCaptureSession) {
                    Log.w(Camera2Renderer.TAG, "onConfigureFailed: " + cameraCaptureSession);
                    Camera2Renderer.this.mIsPreviewing = false;
                }

                @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
                public void onConfigured(@NonNull CameraCaptureSession cameraCaptureSession) {
                    Log.d(Camera2Renderer.TAG, "onConfigured: " + cameraCaptureSession + ", thread:" + Thread.currentThread().getName());
                    Camera2Renderer.this.mCameraCaptureSession = cameraCaptureSession;
                    try {
                        cameraCaptureSession.setRepeatingRequest(Camera2Renderer.this.mCaptureRequestBuilder.build(), Camera2Renderer.this.mCaptureCallback, Camera2Renderer.this.mBackgroundHandler);
                    } catch (CameraAccessException e2) {
                        Log.e(Camera2Renderer.TAG, "setRepeatingRequest: ", e2);
                    }
                }
            }, this.mBackgroundHandler);
        } catch (Exception e2) {
            Log.e(TAG, "startPreview: ", e2);
        }
    }
}

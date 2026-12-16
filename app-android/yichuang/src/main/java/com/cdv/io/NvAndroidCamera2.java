package com.cdv.io;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.MeteringRectangle;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.CamcorderProfile;
import android.media.Image;
import android.media.ImageReader;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaRecorder;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import android.view.OrientationEventListener;
import cn.sharesdk.onekeyshare.BuildConfig;
import cn.sharesdk.onekeyshare.themes.classic.PlatformPageAdapter;
import com.cdv.io.NvAndroidAudioRecorder;
import com.faceunity.fulivedemo.renderer.BaseCameraRenderer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class NvAndroidCamera2 {
    private static final int MEISHE_FLASH_MODE_AUTO = 2;
    private static final int MEISHE_FLASH_MODE_OFF = 0;
    private static final int MEISHE_FLASH_MODE_ON = 1;
    private static final int MEISHE_FLASH_MODE_TORCH = 3;
    private static final String TAG = "Meishe Camera2";
    private static final long m_replyTimeout = 10000;
    private CameraCharacteristics m_cameraCharacteristics;
    private CameraDevice m_cameraDevice;
    private String m_cameraId;
    private int m_cameraIndex;
    public CameraInfo m_cameraInfo;
    private CameraCaptureSession m_captureSession;
    private Handler m_handler;
    private ImageReader m_imageReader;
    private ImageReader m_imageReaderToTakePicture;
    private MediaRecorder m_mediaRecorder;
    private OrientationEventListener m_orientationEventListener;
    private Size m_previewSize;
    private CaptureRequest.Builder m_requestBuilder;
    private SurfaceTexture m_surfaceTexture;
    private int m_texId;
    private boolean m_verbose;
    private CaptureRequest.Key m_zoomRatioKey;
    private CameraCharacteristics.Key m_zoomRatioRangeKey;
    private boolean m_previewWithImageReader = false;
    private boolean m_needAccessPreviewDataWithCPU = false;
    private int m_expectedFps = 30;
    private boolean m_openingCameraDevice = false;
    private boolean m_openCameraDeviceSucceeded = false;
    private AtomicReference<CameraCaptureSession> m_captureSessionWaitingClose = new AtomicReference<>();
    private AtomicReference<CameraCaptureSession> m_captureSessionWaitingReady = new AtomicReference<>();
    private boolean m_capturePictureWithNewSession = false;
    private boolean m_capturePictureSucceeded = false;
    private boolean m_enableAEC = false;
    private NvAndroidAudioRecorder m_audioRecorder = null;
    private boolean m_isRecording = false;
    private AtomicReference<CaptureRequest> m_captureRequestToSync = new AtomicReference<>();
    private boolean m_isFocusing = false;
    private float m_zoomRatio = 1.0f;
    private int m_flashMode = 0;
    private int m_currentOrientationAngle = -1;
    private int m_lastValidOrientationAngle = -1;
    private NvSyncEvent m_replyEvent = new NvSyncEvent(false);
    private final CameraDevice.StateCallback m_cameraDeviceStateCallback = new CameraDevice.StateCallback() { // from class: com.cdv.io.NvAndroidCamera2.9
        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) {
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            Log.e(NvAndroidCamera2.TAG, "Camera '" + cameraDevice.getId() + "' has been disconnected!");
            if (!NvAndroidCamera2.this.m_openingCameraDevice) {
                NvAndroidCamera2.notifyCameraDisconnected(NvAndroidCamera2.this.m_cameraIndex);
                return;
            }
            NvAndroidCamera2.this.m_cameraDevice = cameraDevice;
            NvAndroidCamera2.this.m_openingCameraDevice = false;
            NvAndroidCamera2.this.m_openCameraDeviceSucceeded = false;
            NvAndroidCamera2.this.m_replyEvent.setEvent();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i) {
            Log.e(NvAndroidCamera2.TAG, "Camera '" + cameraDevice.getId() + "' has has encountered a serious error! errno=" + i);
            if (!NvAndroidCamera2.this.m_openingCameraDevice) {
                NvAndroidCamera2.notifyCameraError(NvAndroidCamera2.this.m_cameraIndex, i);
                return;
            }
            NvAndroidCamera2.this.m_cameraDevice = cameraDevice;
            NvAndroidCamera2.this.m_openingCameraDevice = false;
            NvAndroidCamera2.this.m_openCameraDeviceSucceeded = false;
            NvAndroidCamera2.this.m_replyEvent.setEvent();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice cameraDevice) {
            NvAndroidCamera2.this.m_cameraDevice = cameraDevice;
            NvAndroidCamera2.this.m_openingCameraDevice = false;
            NvAndroidCamera2.this.m_openCameraDeviceSucceeded = true;
            NvAndroidCamera2.this.m_replyEvent.setEvent();
        }
    };
    public final CameraCaptureSession.StateCallback m_cameraCaptureSessionStateCallback = new CameraCaptureSession.StateCallback() { // from class: com.cdv.io.NvAndroidCamera2.10
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onClosed(CameraCaptureSession cameraCaptureSession) {
            if (NvAndroidCamera2.this.m_captureSessionWaitingClose.compareAndSet(cameraCaptureSession, null)) {
                NvAndroidCamera2.this.m_replyEvent.setEvent();
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
            Log.e(NvAndroidCamera2.TAG, "Failed to configure camera capture session!");
            NvAndroidCamera2.this.m_captureSession = null;
            NvAndroidCamera2.this.m_replyEvent.setEvent();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession cameraCaptureSession) {
            NvAndroidCamera2.this.m_captureSession = cameraCaptureSession;
            NvAndroidCamera2.this.m_replyEvent.setEvent();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onReady(CameraCaptureSession cameraCaptureSession) {
            if (NvAndroidCamera2.this.m_captureSessionWaitingReady.compareAndSet(cameraCaptureSession, null)) {
                NvAndroidCamera2.this.m_replyEvent.setEvent();
            }
        }
    };
    public final CameraCaptureSession.CaptureCallback m_cameraCaptureSessionCaptureCallback = new CameraCaptureSession.CaptureCallback() { // from class: com.cdv.io.NvAndroidCamera2.11
        private void process(CaptureResult captureResult) {
            Integer num = (Integer) captureResult.get(CaptureResult.CONTROL_AF_STATE);
            if (num != null) {
                if ((num.intValue() == 4 || num.intValue() == 5) && NvAndroidCamera2.this.m_isFocusing) {
                    NvAndroidCamera2.this.m_isFocusing = false;
                    NvAndroidCamera2.notifyAutoFocusComplete(NvAndroidCamera2.this.m_cameraIndex, num.intValue() == 4);
                }
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            process(totalCaptureResult);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
            if (captureFailure.getReason() == 0) {
                Log.e(NvAndroidCamera2.TAG, "A capture request has failed!");
            }
            if (NvAndroidCamera2.this.m_captureRequestToSync.compareAndSet(captureRequest, null)) {
                AtomicBoolean atomicBoolean = (AtomicBoolean) captureRequest.getTag();
                if (atomicBoolean != null) {
                    atomicBoolean.set(false);
                }
                NvAndroidCamera2.this.m_replyEvent.setEvent();
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureProgressed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) {
            process(captureResult);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j, long j2) {
            if (NvAndroidCamera2.this.m_captureRequestToSync.compareAndSet(captureRequest, null)) {
                AtomicBoolean atomicBoolean = (AtomicBoolean) captureRequest.getTag();
                if (atomicBoolean != null) {
                    atomicBoolean.set(true);
                }
                NvAndroidCamera2.this.m_replyEvent.setEvent();
            }
        }
    };

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class CameraInfo {
        public float m_aeCompenationStep;
        public int m_cpuAccessibleImageFormat;
        public int m_hardwareLevel;
        public Size[] m_imageReaderVideoSizeArray;
        public int m_maxAECompensation;
        public float m_maxZoomRatio;
        public Size[] m_mediaRecorderVideoSizeArray;
        public int m_minAECompensation;
        public Rect m_sensorActiveArrayRect;
        public boolean m_supportAutoExposure;
        public boolean m_supportAutoExposureArea;
        public boolean m_supportAutoFocus;
        public boolean m_supportAutoWhiteBalanceArea;
        public boolean m_supportBuiltinZoomRatio;
        public boolean m_supportContinuousFocus;
        public boolean m_supportFlash;
        public boolean m_supportFocusArea;
        public boolean m_supportOpticalStabilization;
        public Size[] m_surfaceTextureVideoSizeArray;

        private CameraInfo(CameraCharacteristics cameraCharacteristics) {
            this.m_hardwareLevel = 2;
            this.m_cpuAccessibleImageFormat = 0;
            this.m_supportFlash = false;
            this.m_supportAutoFocus = false;
            this.m_supportContinuousFocus = false;
            this.m_supportFocusArea = false;
            this.m_supportAutoExposure = false;
            this.m_supportAutoExposureArea = false;
            this.m_supportAutoWhiteBalanceArea = false;
            this.m_supportBuiltinZoomRatio = false;
            this.m_maxZoomRatio = 1.0f;
            this.m_minAECompensation = 0;
            this.m_maxAECompensation = 0;
            this.m_aeCompenationStep = 0.0f;
            this.m_supportOpticalStabilization = false;
            int intValue = ((Integer) cameraCharacteristics.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL)).intValue();
            this.m_hardwareLevel = intValue;
            Log.d(NvAndroidCamera2.TAG, "Camera hardware level: " + (intValue == 2 ? "LEGACY" : intValue == 0 ? "LIMITED" : intValue == 1 ? "FULL" : intValue == 3 ? "LEVEL 3" : intValue == 4 ? "EXTERNAL" : "Unknown"));
            this.m_sensorActiveArrayRect = (Rect) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
            if (NvAndroidCamera2.this.m_verbose) {
                Log.d(NvAndroidCamera2.TAG, "SENSOR_INFO_PIXEL_ARRAY_SIZE: " + ((Size) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_PIXEL_ARRAY_SIZE)).toString());
                Log.d(NvAndroidCamera2.TAG, "SENSOR_INFO_ACTIVE_ARRAY_SIZE: " + this.m_sensorActiveArrayRect.toString());
            }
            StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
            if (streamConfigurationMap.isOutputSupportedFor(35)) {
                this.m_cpuAccessibleImageFormat = 35;
            } else {
                Log.e(NvAndroidCamera2.TAG, "We can't select a proper CPU accessible image format!");
            }
            this.m_surfaceTextureVideoSizeArray = streamConfigurationMap.getOutputSizes(SurfaceTexture.class);
            this.m_imageReaderVideoSizeArray = streamConfigurationMap.getOutputSizes(this.m_cpuAccessibleImageFormat);
            this.m_mediaRecorderVideoSizeArray = streamConfigurationMap.getOutputSizes(MediaRecorder.class);
            this.m_supportFlash = ((Boolean) cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE)).booleanValue();
            for (int i : (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES)) {
                if (i == 1) {
                    this.m_supportAutoFocus = true;
                } else if (i == 3) {
                    this.m_supportContinuousFocus = true;
                }
            }
            this.m_supportFocusArea = ((Integer) cameraCharacteristics.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AF)).intValue() >= 1;
            boolean z = ((Integer) cameraCharacteristics.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AE)).intValue() >= 1;
            this.m_supportAutoExposureArea = z;
            this.m_supportAutoExposure = z;
            this.m_supportAutoWhiteBalanceArea = ((Integer) cameraCharacteristics.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AWB)).intValue() >= 1;
            if (Build.VERSION.SDK_INT >= 30 && NvAndroidCamera2.this.m_zoomRatioRangeKey != null) {
                try {
                    Range range = (Range) cameraCharacteristics.get(NvAndroidCamera2.this.m_zoomRatioRangeKey);
                    if (range != null) {
                        if (NvAndroidCamera2.this.m_verbose) {
                            Log.d(NvAndroidCamera2.TAG, "CONTROL_ZOOM_RATIO_RANGE: " + range);
                        }
                        if (((Float) range.getUpper()).floatValue() > 1.0f) {
                            this.m_maxZoomRatio = ((Float) range.getUpper()).floatValue();
                            this.m_supportBuiltinZoomRatio = true;
                        }
                    }
                } catch (Exception e2) {
                    Log.e(NvAndroidCamera2.TAG, BuildConfig.FLAVOR + e2.getMessage());
                }
            }
            if (!this.m_supportBuiltinZoomRatio) {
                this.m_maxZoomRatio = ((Float) cameraCharacteristics.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM)).floatValue();
                if (NvAndroidCamera2.this.m_verbose) {
                    Log.d(NvAndroidCamera2.TAG, "SCALER_AVAILABLE_MAX_DIGITAL_ZOOM: " + this.m_maxZoomRatio);
                }
            }
            Range range2 = (Range) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE);
            this.m_minAECompensation = ((Integer) range2.getLower()).intValue();
            this.m_maxAECompensation = ((Integer) range2.getUpper()).intValue();
            Rational rational = (Rational) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_COMPENSATION_STEP);
            this.m_aeCompenationStep = rational.floatValue();
            if (NvAndroidCamera2.this.m_verbose) {
                Log.d(NvAndroidCamera2.TAG, "CONTROL_AE_COMPENSATION_RANGE: " + range2.toString());
                Log.d(NvAndroidCamera2.TAG, "CONTROL_AE_COMPENSATION_STEP: " + rational.toString());
            }
            int[] iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_AVAILABLE_OPTICAL_STABILIZATION);
            if (iArr != null) {
                for (int i2 : iArr) {
                    if (i2 == 1) {
                        this.m_supportOpticalStabilization = true;
                        return;
                    }
                }
            }
        }
    }

    private NvAndroidCamera2(Context context, int i, String str, Handler handler, int i2, boolean z) {
        this.m_verbose = false;
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                this.m_zoomRatioRangeKey = (CameraCharacteristics.Key) CameraCharacteristics.class.getField("CONTROL_ZOOM_RATIO_RANGE").get(CameraCharacteristics.class);
                this.m_zoomRatioKey = (CaptureRequest.Key) CaptureRequest.class.getField("CONTROL_ZOOM_RATIO").get(CaptureRequest.class);
            } catch (Exception e2) {
                Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
            }
        }
        this.m_cameraIndex = i;
        this.m_cameraId = str;
        this.m_handler = handler;
        this.m_texId = i2;
        this.m_verbose = z;
        CameraCharacteristics cameraCharacteristics = ((CameraManager) context.getSystemService("camera")).getCameraCharacteristics(str);
        this.m_cameraCharacteristics = cameraCharacteristics;
        this.m_cameraInfo = new CameraInfo(cameraCharacteristics);
        this.m_orientationEventListener = new OrientationEventListener(context, 3) { // from class: com.cdv.io.NvAndroidCamera2.1
            @Override // android.view.OrientationEventListener
            public void onOrientationChanged(int i3) {
                synchronized (NvAndroidCamera2.this) {
                    NvAndroidCamera2.this.m_currentOrientationAngle = i3;
                    if (i3 != -1) {
                        NvAndroidCamera2.this.m_lastValidOrientationAngle = i3;
                    }
                }
            }
        };
    }

    private int calcMediaRecorderOrientationHint() {
        int phasedDeviceOrienationAngle = getPhasedDeviceOrienationAngle();
        CameraCharacteristics cameraCharacteristics = this.m_cameraCharacteristics;
        boolean z = false;
        if (cameraCharacteristics != null && ((Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING)).intValue() != 0) {
            z = true;
        }
        int intValue = ((Integer) this.m_cameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION)).intValue();
        return (z ? intValue + phasedDeviceOrienationAngle : (intValue - phasedDeviceOrienationAngle) + 360) % 360;
    }

    private Rect calcRectFromNormalizedPreviewRect(float f2, float f3, float f4, float f5) {
        int width = this.m_cameraInfo.m_sensorActiveArrayRect.width();
        int height = this.m_cameraInfo.m_sensorActiveArrayRect.height();
        Rect rect = (Rect) this.m_requestBuilder.get(CaptureRequest.SCALER_CROP_REGION);
        if (rect == null) {
            rect = new Rect(0, 0, width, height);
        }
        int width2 = rect.width();
        int height2 = rect.height();
        float f6 = width2;
        int floor = (int) Math.floor(((f2 + 1.0f) / 2.0f) * f6);
        int ceil = (int) Math.ceil(f6 * ((f3 + 1.0f) / 2.0f));
        float f7 = height2;
        int floor2 = (int) Math.floor(f7 - (((f5 + 1.0f) / 2.0f) * f7));
        int ceil2 = (int) Math.ceil(f7 - (((f4 + 1.0f) / 2.0f) * f7));
        int min = Math.min(Math.max(floor, 0), width - 1);
        int min2 = Math.min(Math.max(ceil, min + 1), width);
        int min3 = Math.min(Math.max(floor2, 0), height - 1);
        Rect rect2 = new Rect(min, min3, min2, Math.min(Math.max(ceil2, min3 + 1), height));
        rect2.offset(rect.left, rect.top);
        return rect2;
    }

    private int calcVideoBitRate(int i, int i2, int i3, int i4, int i5) {
        return (int) ((((i4 * i5) * i3) + (r1 / 2)) / (i * i2));
    }

    private void doStartAutoExposure(Rect rect) {
        try {
            if (((Integer) this.m_requestBuilder.get(CaptureRequest.CONTROL_AE_MODE)).intValue() != 1) {
                this.m_requestBuilder.set(CaptureRequest.CONTROL_AE_MODE, 1);
            }
            if (rect != null) {
                this.m_requestBuilder.set(CaptureRequest.CONTROL_AE_REGIONS, new MeteringRectangle[]{new MeteringRectangle(rect, 1)});
            } else {
                this.m_requestBuilder.set(CaptureRequest.CONTROL_AE_REGIONS, null);
            }
            this.m_captureSession.setRepeatingRequest(this.m_requestBuilder.build(), this.m_cameraCaptureSessionCaptureCallback, this.m_handler);
        } catch (Exception e2) {
            Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
        }
    }

    private boolean doStartFocus() {
        try {
            Integer num = (Integer) this.m_requestBuilder.get(CaptureRequest.CONTROL_AF_MODE);
            if (num == null || num.intValue() != 1) {
                this.m_requestBuilder.set(CaptureRequest.CONTROL_AF_MODE, 1);
                this.m_captureSession.setRepeatingRequest(this.m_requestBuilder.build(), this.m_cameraCaptureSessionCaptureCallback, this.m_handler);
            }
            this.m_requestBuilder.set(CaptureRequest.CONTROL_AF_TRIGGER, 1);
            this.m_captureSession.capture(this.m_requestBuilder.build(), this.m_cameraCaptureSessionCaptureCallback, this.m_handler);
            this.m_isFocusing = true;
            return true;
        } catch (Exception e2) {
            Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
            return false;
        } finally {
            this.m_requestBuilder.set(CaptureRequest.CONTROL_AF_TRIGGER, 0);
        }
    }

    private void drainImageReader() {
        try {
            notifyCloseAcquiredImages(this.m_cameraIndex);
            while (true) {
                Image acquireLatestImage = this.m_imageReader.acquireLatestImage();
                if (acquireLatestImage == null) {
                    return;
                } else {
                    acquireLatestImage.close();
                }
            }
        } catch (Exception e2) {
            Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
        }
    }

    private static ArrayList<MediaCodecInfo> getAvcEncoderInfos() {
        boolean z;
        ArrayList<MediaCodecInfo> arrayList = new ArrayList<>();
        try {
            for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(1).getCodecInfos()) {
                if (mediaCodecInfo.isEncoder()) {
                    String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                    int length = supportedTypes.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            z = false;
                            break;
                        }
                        if (supportedTypes[i].equals("video/avc")) {
                            z = true;
                            break;
                        }
                        i++;
                    }
                    if (z) {
                        arrayList.add(mediaCodecInfo);
                    }
                }
            }
        } catch (Exception e2) {
            Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
        }
        return arrayList;
    }

    private int getPhasedOrientationAngle(int i) {
        if (i <= 45 || i >= 315) {
            return 0;
        }
        if (i < 135) {
            return 90;
        }
        if (i <= 225) {
            return 180;
        }
        return BaseCameraRenderer.FRONT_CAMERA_ORIENTATION;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void initCaptureRequestBuilder(android.hardware.camera2.CaptureRequest.Builder r10) {
        /*
            r9 = this;
            android.hardware.camera2.CaptureRequest$Key r0 = android.hardware.camera2.CaptureRequest.CONTROL_MODE
            r1 = 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r10.set(r0, r1)
            r9.setupRequestBuilderWithFlashMode(r10)
            com.cdv.io.NvAndroidCamera2$CameraInfo r0 = r9.m_cameraInfo
            boolean r2 = r0.m_supportContinuousFocus
            if (r2 == 0) goto L1e
            android.hardware.camera2.CaptureRequest$Key r0 = android.hardware.camera2.CaptureRequest.CONTROL_AF_MODE
            r1 = 3
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
        L1a:
            r10.set(r0, r1)
            goto L25
        L1e:
            boolean r0 = r0.m_supportAutoFocus
            if (r0 == 0) goto L25
            android.hardware.camera2.CaptureRequest$Key r0 = android.hardware.camera2.CaptureRequest.CONTROL_AF_MODE
            goto L1a
        L25:
            android.hardware.camera2.CameraCharacteristics r0 = r9.m_cameraCharacteristics
            android.hardware.camera2.CameraCharacteristics$Key r1 = android.hardware.camera2.CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES
            java.lang.Object r0 = r0.get(r1)
            android.util.Range[] r0 = (android.util.Range[]) r0
            boolean r1 = r9.m_verbose
            java.lang.String r2 = "Meishe Camera2"
            r3 = 0
            if (r1 == 0) goto L57
            int r1 = r0.length
            r4 = 0
        L38:
            if (r4 >= r1) goto L57
            r5 = r0[r4]
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "AE fps range: "
            r6.append(r7)
            java.lang.String r5 = r5.toString()
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            android.util.Log.d(r2, r5)
            int r4 = r4 + 1
            goto L38
        L57:
            int r1 = r0.length
            if (r1 <= 0) goto Lb5
            r1 = r0[r3]
            java.lang.Comparable r1 = r1.getLower()
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            r4 = 1000(0x3e8, float:1.401E-42)
            if (r1 < r4) goto L6d
            r1 = 1148846080(0x447a0000, float:1000.0)
            goto L6f
        L6d:
            r1 = 1065353216(0x3f800000, float:1.0)
        L6f:
            r4 = -1
            r5 = 0
        L71:
            int r6 = r0.length
            if (r3 >= r6) goto Lae
            r6 = r0[r3]
            java.lang.Comparable r7 = r6.getLower()
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            java.lang.Comparable r6 = r6.getUpper()
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            int r7 = r7 + r6
            float r6 = (float) r7
            r7 = 1073741824(0x40000000, float:2.0)
            float r7 = r7 * r1
            float r6 = r6 / r7
            if (r4 < 0) goto La9
            int r7 = r9.m_expectedFps
            float r7 = (float) r7
            float r7 = r6 - r7
            float r7 = java.lang.Math.abs(r7)
            int r8 = r9.m_expectedFps
            float r8 = (float) r8
            float r8 = r5 - r8
            float r8 = java.lang.Math.abs(r8)
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r7 >= 0) goto Lab
        La9:
            r4 = r3
            r5 = r6
        Lab:
            int r3 = r3 + 1
            goto L71
        Lae:
            android.hardware.camera2.CaptureRequest$Key r1 = android.hardware.camera2.CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE
            r0 = r0[r4]
            r10.set(r1, r0)
        Lb5:
            boolean r0 = r9.m_verbose
            if (r0 == 0) goto Ld3
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Current AE fps range: "
            r0.append(r1)
            android.hardware.camera2.CaptureRequest$Key r1 = android.hardware.camera2.CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE
            java.lang.Object r1 = r10.get(r1)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            android.util.Log.d(r2, r0)
        Ld3:
            r9.setupCropRegionByZoomRatio(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cdv.io.NvAndroidCamera2.initCaptureRequestBuilder(android.hardware.camera2.CaptureRequest$Builder):void");
    }

    public static boolean isLegacyCamera(Context context) {
        try {
            CameraManager cameraManager = (CameraManager) context.getSystemService("camera");
            return ((Integer) cameraManager.getCameraCharacteristics(cameraManager.getCameraIdList()[0]).get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL)).intValue() == 2;
        } catch (Exception e2) {
            Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native void notifyAudioRecordData(int i, ByteBuffer byteBuffer, int i2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void notifyAutoFocusComplete(int i, boolean z);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void notifyCameraDisconnected(int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void notifyCameraError(int i, int i2);

    private static native void notifyCloseAcquiredImages(int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void notifyImageReaderImageAvailable(int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void notifyMediaRecorderError(int i, int i2, int i3);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void notifyMediaRecorderInfo(int i, int i2, int i3);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void notifyPictureTaken(int i, Image image);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void notifySurfaceTextureFrameAvailable(int i);

    public static NvAndroidCamera2 open(Context context, int i, String str, Handler handler, int i2, boolean z) {
        try {
            CameraManager cameraManager = (CameraManager) context.getSystemService("camera");
            NvAndroidCamera2 nvAndroidCamera2 = new NvAndroidCamera2(context, i, str, handler, i2, z);
            if (nvAndroidCamera2.openCamera(cameraManager)) {
                return nvAndroidCamera2;
            }
            nvAndroidCamera2.close();
            return null;
        } catch (Exception e2) {
            Log.e(TAG, "Failed to open camera '" + str + "'!");
            StringBuilder sb = new StringBuilder();
            sb.append(BuildConfig.FLAVOR);
            sb.append(e2.getMessage());
            Log.e(TAG, sb.toString());
            return null;
        }
    }

    private boolean openCamera(CameraManager cameraManager) {
        try {
            this.m_openingCameraDevice = true;
            cameraManager.openCamera(this.m_cameraId, this.m_cameraDeviceStateCallback, this.m_handler);
            this.m_replyEvent.waitEvent(m_replyTimeout);
            this.m_openingCameraDevice = false;
            if (this.m_openCameraDeviceSucceeded) {
                return true;
            }
            this.m_cameraDevice.close();
            this.m_cameraDevice = null;
            return false;
        } catch (Exception e2) {
            Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
            return false;
        }
    }

    private void setupCropRegionByZoomRatio(CaptureRequest.Builder builder) {
        float f2;
        int width = this.m_cameraInfo.m_sensorActiveArrayRect.width();
        int height = this.m_cameraInfo.m_sensorActiveArrayRect.height();
        if (this.m_cameraInfo.m_supportBuiltinZoomRatio) {
            builder.set(this.m_zoomRatioKey, Float.valueOf(this.m_zoomRatio));
            f2 = 1.0f;
        } else {
            f2 = this.m_zoomRatio;
        }
        int i = (int) (width / f2);
        int i2 = (int) (height / f2);
        int i3 = (width - i) / 2;
        int i4 = (height - i2) / 2;
        Rect rect = new Rect(i3, i4, i + i3, i2 + i4);
        builder.set(CaptureRequest.SCALER_CROP_REGION, rect);
        if (this.m_verbose) {
            Log.d(TAG, "SCALER_CROP_REGION: " + rect);
        }
    }

    private boolean setupMediaRecorder(String str, Size size, int i, float f2) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int calcVideoBitRate = (int) (calcVideoBitRate(BaseCameraRenderer.DEFAULT_PREVIEW_WIDTH, BaseCameraRenderer.DEFAULT_PREVIEW_HEIGHT, 6000000, size.getWidth(), size.getHeight()) * f2);
        CamcorderProfile camcorderProfile = CamcorderProfile.get(1);
        if (camcorderProfile != null) {
            calcVideoBitRate = Math.min(calcVideoBitRate, calcVideoBitRate(camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight, camcorderProfile.videoBitRate, size.getWidth(), size.getHeight()));
            i5 = camcorderProfile.videoCodec;
            i6 = camcorderProfile.audioChannels;
            i2 = camcorderProfile.audioSampleRate;
            i3 = camcorderProfile.audioBitRate;
            i4 = camcorderProfile.audioCodec;
        } else {
            i2 = 44100;
            i3 = 128000;
            i4 = 3;
            i5 = 2;
            i6 = 2;
        }
        try {
            this.m_mediaRecorder.setAudioSource(this.m_enableAEC ? 7 : 5);
            this.m_mediaRecorder.setVideoSource(2);
            this.m_mediaRecorder.setOutputFormat(2);
            this.m_mediaRecorder.setOutputFile(str);
            this.m_mediaRecorder.setVideoEncodingBitRate(calcVideoBitRate);
            this.m_mediaRecorder.setVideoFrameRate(i);
            this.m_mediaRecorder.setVideoSize(size.getWidth(), size.getHeight());
            this.m_mediaRecorder.setVideoEncoder(i5);
            this.m_mediaRecorder.setAudioEncodingBitRate(i3);
            this.m_mediaRecorder.setAudioSamplingRate(i2);
            this.m_mediaRecorder.setAudioChannels(i6);
            this.m_mediaRecorder.setAudioEncoder(i4);
            this.m_mediaRecorder.setOrientationHint(calcMediaRecorderOrientationHint());
            if (this.m_verbose) {
                Log.d(TAG, "MediaRecroder conf: videoBitRate:" + calcVideoBitRate + ", videoFrameRate:" + i + ", audioBitRate:" + i3 + ", audioSampleRate:" + i2 + ", audioChannels:" + i6);
            }
            this.m_mediaRecorder.prepare();
            return true;
        } catch (Exception e2) {
            Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
            this.m_mediaRecorder.reset();
            return false;
        }
    }

    private void setupRequestBuilderWithFlashMode(CaptureRequest.Builder builder) {
        if (this.m_cameraInfo.m_supportFlash) {
            int i = this.m_flashMode;
            if (i == 0 || i == 3) {
                this.m_requestBuilder.set(CaptureRequest.CONTROL_AE_MODE, 1);
                this.m_requestBuilder.set(CaptureRequest.FLASH_MODE, Integer.valueOf(this.m_flashMode == 0 ? 0 : 2));
            } else if (i == 1 || i == 2) {
                this.m_requestBuilder.set(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(i == 1 ? 3 : 2));
            }
        }
    }

    public static boolean support4KAvcEncoding() {
        try {
            Iterator<MediaCodecInfo> it = getAvcEncoderInfos().iterator();
            while (it.hasNext()) {
                MediaCodecInfo.VideoCapabilities videoCapabilities = it.next().getCapabilitiesForType("video/avc").getVideoCapabilities();
                Range<Integer> supportedWidths = videoCapabilities.getSupportedWidths();
                Range<Integer> supportedHeights = videoCapabilities.getSupportedHeights();
                if (supportedWidths.getUpper().intValue() >= 3840 && supportedHeights.getUpper().intValue() >= 2160) {
                    return true;
                }
            }
            return false;
        } catch (Exception e2) {
            Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
            return false;
        }
    }

    public Image acquireLastestImage() {
        try {
            Image acquireLatestImage = this.m_imageReader.acquireLatestImage();
            if (acquireLatestImage == null) {
                return null;
            }
            return acquireLatestImage;
        } catch (Exception e2) {
            Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
            return null;
        }
    }

    public void cancelFocus() {
        if (this.m_captureSession != null && this.m_cameraInfo.m_supportAutoFocus && this.m_isFocusing) {
            try {
                try {
                    this.m_requestBuilder.set(CaptureRequest.CONTROL_AF_TRIGGER, 2);
                    this.m_captureSession.capture(this.m_requestBuilder.build(), this.m_cameraCaptureSessionCaptureCallback, this.m_handler);
                    this.m_isFocusing = false;
                } catch (Exception e2) {
                    Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
                }
            } finally {
                this.m_requestBuilder.set(CaptureRequest.CONTROL_AF_TRIGGER, 0);
            }
        }
    }

    public void close() {
        stopCapture();
        try {
            CameraDevice cameraDevice = this.m_cameraDevice;
            if (cameraDevice != null) {
                cameraDevice.close();
                this.m_cameraDevice = null;
            }
        } catch (Exception e2) {
            Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006c A[Catch: Exception -> 0x0081, TryCatch #0 {Exception -> 0x0081, blocks: (B:3:0x0003, B:5:0x0018, B:6:0x0023, B:7:0x0046, B:9:0x004a, B:11:0x004e, B:12:0x0055, B:14:0x006c, B:17:0x0072, B:19:0x0027, B:21:0x003a), top: B:2:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0072 A[Catch: Exception -> 0x0081, TRY_LEAVE, TryCatch #0 {Exception -> 0x0081, blocks: (B:3:0x0003, B:5:0x0018, B:6:0x0023, B:7:0x0046, B:9:0x004a, B:11:0x004e, B:12:0x0055, B:14:0x006c, B:17:0x0072, B:19:0x0027, B:21:0x003a), top: B:2:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean doStartPreview() {
        /*
            r6 = this;
            java.lang.String r0 = "Meishe Camera2"
            r1 = 0
            android.hardware.camera2.CameraDevice r2 = r6.m_cameraDevice     // Catch: java.lang.Exception -> L81
            r3 = 3
            android.hardware.camera2.CaptureRequest$Builder r2 = r2.createCaptureRequest(r3)     // Catch: java.lang.Exception -> L81
            r6.m_requestBuilder = r2     // Catch: java.lang.Exception -> L81
            r6.initCaptureRequestBuilder(r2)     // Catch: java.lang.Exception -> L81
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Exception -> L81
            r2.<init>()     // Catch: java.lang.Exception -> L81
            boolean r3 = r6.m_previewWithImageReader     // Catch: java.lang.Exception -> L81
            if (r3 == 0) goto L27
            android.media.ImageReader r3 = r6.m_imageReader     // Catch: java.lang.Exception -> L81
            android.view.Surface r3 = r3.getSurface()     // Catch: java.lang.Exception -> L81
            android.hardware.camera2.CaptureRequest$Builder r4 = r6.m_requestBuilder     // Catch: java.lang.Exception -> L81
            r4.addTarget(r3)     // Catch: java.lang.Exception -> L81
        L23:
            r2.add(r3)     // Catch: java.lang.Exception -> L81
            goto L46
        L27:
            android.view.Surface r3 = new android.view.Surface     // Catch: java.lang.Exception -> L81
            android.graphics.SurfaceTexture r4 = r6.m_surfaceTexture     // Catch: java.lang.Exception -> L81
            r3.<init>(r4)     // Catch: java.lang.Exception -> L81
            android.hardware.camera2.CaptureRequest$Builder r4 = r6.m_requestBuilder     // Catch: java.lang.Exception -> L81
            r4.addTarget(r3)     // Catch: java.lang.Exception -> L81
            r2.add(r3)     // Catch: java.lang.Exception -> L81
            boolean r3 = r6.m_needAccessPreviewDataWithCPU     // Catch: java.lang.Exception -> L81
            if (r3 == 0) goto L46
            android.media.ImageReader r3 = r6.m_imageReader     // Catch: java.lang.Exception -> L81
            android.view.Surface r3 = r3.getSurface()     // Catch: java.lang.Exception -> L81
            android.hardware.camera2.CaptureRequest$Builder r4 = r6.m_requestBuilder     // Catch: java.lang.Exception -> L81
            r4.addTarget(r3)     // Catch: java.lang.Exception -> L81
            goto L23
        L46:
            android.media.ImageReader r3 = r6.m_imageReaderToTakePicture     // Catch: java.lang.Exception -> L81
            if (r3 == 0) goto L55
            boolean r4 = r6.m_capturePictureWithNewSession     // Catch: java.lang.Exception -> L81
            if (r4 != 0) goto L55
            android.view.Surface r3 = r3.getSurface()     // Catch: java.lang.Exception -> L81
            r2.add(r3)     // Catch: java.lang.Exception -> L81
        L55:
            r3 = 0
            r6.m_captureSession = r3     // Catch: java.lang.Exception -> L81
            android.hardware.camera2.CameraDevice r3 = r6.m_cameraDevice     // Catch: java.lang.Exception -> L81
            android.hardware.camera2.CameraCaptureSession$StateCallback r4 = r6.m_cameraCaptureSessionStateCallback     // Catch: java.lang.Exception -> L81
            android.os.Handler r5 = r6.m_handler     // Catch: java.lang.Exception -> L81
            r3.createCaptureSession(r2, r4, r5)     // Catch: java.lang.Exception -> L81
            com.cdv.io.NvSyncEvent r2 = r6.m_replyEvent     // Catch: java.lang.Exception -> L81
            r3 = 10000(0x2710, double:4.9407E-320)
            r2.waitEvent(r3)     // Catch: java.lang.Exception -> L81
            android.hardware.camera2.CameraCaptureSession r2 = r6.m_captureSession     // Catch: java.lang.Exception -> L81
            if (r2 != 0) goto L72
            java.lang.String r2 = "Failed to create capture session!"
            android.util.Log.e(r0, r2)     // Catch: java.lang.Exception -> L81
            return r1
        L72:
            android.hardware.camera2.CaptureRequest$Builder r3 = r6.m_requestBuilder     // Catch: java.lang.Exception -> L81
            android.hardware.camera2.CaptureRequest r3 = r3.build()     // Catch: java.lang.Exception -> L81
            android.hardware.camera2.CameraCaptureSession$CaptureCallback r4 = r6.m_cameraCaptureSessionCaptureCallback     // Catch: java.lang.Exception -> L81
            android.os.Handler r5 = r6.m_handler     // Catch: java.lang.Exception -> L81
            r2.setRepeatingRequest(r3, r4, r5)     // Catch: java.lang.Exception -> L81
            r0 = 1
            return r0
        L81:
            r2 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = ""
            r3.append(r4)
            java.lang.String r2 = r2.getMessage()
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            android.util.Log.e(r0, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cdv.io.NvAndroidCamera2.doStartPreview():boolean");
    }

    public int getCurrentFps() {
        if (this.m_captureSession == null || this.m_previewSize == null) {
            Log.e(TAG, "You must call startPreview() before calling getCurrentFps()!");
            return 30;
        }
        Range range = (Range) this.m_requestBuilder.get(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE);
        if (range == null) {
            return 30;
        }
        int intValue = ((Integer) range.getUpper()).intValue();
        return ((Integer) range.getLower()).intValue() >= 1000 ? intValue / PlatformPageAdapter.MIN_CLICK_INTERVAL : intValue;
    }

    public int getPhasedDeviceOrienationAngle() {
        int i;
        synchronized (this) {
            i = this.m_currentOrientationAngle;
            if (i == -1 && (i = this.m_lastValidOrientationAngle) == -1) {
                i = 0;
            }
        }
        return getPhasedOrientationAngle(i);
    }

    public long getSurfaceTextureTimestamp() {
        SurfaceTexture surfaceTexture = this.m_surfaceTexture;
        if (surfaceTexture != null) {
            return surfaceTexture.getTimestamp();
        }
        return 0L;
    }

    public void getSurfaceTextureTransformMatrix(float[] fArr) {
        SurfaceTexture surfaceTexture = this.m_surfaceTexture;
        if (surfaceTexture != null) {
            surfaceTexture.getTransformMatrix(fArr);
        }
    }

    public boolean isOpticalStabilizationOn() {
        CaptureRequest.Builder builder;
        return this.m_cameraInfo.m_supportOpticalStabilization && this.m_captureSession != null && (builder = this.m_requestBuilder) != null && ((Integer) builder.get(CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE)).intValue() == 1;
    }

    public void setAECEnabled(boolean z) {
        if (z == this.m_enableAEC) {
            return;
        }
        this.m_enableAEC = z;
        if (this.m_audioRecorder != null) {
            startAudioRecording();
        }
    }

    public boolean setAECompensation(int i) {
        if (this.m_captureSession != null) {
            CameraInfo cameraInfo = this.m_cameraInfo;
            if (i >= cameraInfo.m_minAECompensation && i <= cameraInfo.m_maxAECompensation) {
                Integer num = (Integer) this.m_requestBuilder.get(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION);
                if (num != null && num.intValue() == i) {
                    return true;
                }
                try {
                    this.m_requestBuilder.set(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(i));
                    this.m_captureSession.setRepeatingRequest(this.m_requestBuilder.build(), this.m_cameraCaptureSessionCaptureCallback, this.m_handler);
                    return true;
                } catch (Exception e2) {
                    Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
                }
            }
        }
        return false;
    }

    public void setFlashMode(int i) {
        if (this.m_captureSession == null || !this.m_cameraInfo.m_supportFlash || i == this.m_flashMode) {
            return;
        }
        this.m_flashMode = i;
        try {
            setupRequestBuilderWithFlashMode(this.m_requestBuilder);
            this.m_captureSession.setRepeatingRequest(this.m_requestBuilder.build(), this.m_cameraCaptureSessionCaptureCallback, this.m_handler);
        } catch (Exception e2) {
            Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
        }
    }

    public boolean setZoomRatio(float f2) {
        if (this.m_captureSession != null && f2 >= 1.0f && f2 <= this.m_cameraInfo.m_maxZoomRatio) {
            if (Math.abs(f2 - this.m_zoomRatio) < 0.001d) {
                return true;
            }
            this.m_zoomRatio = f2;
            setupCropRegionByZoomRatio(this.m_requestBuilder);
            try {
                this.m_captureSession.setRepeatingRequest(this.m_requestBuilder.build(), this.m_cameraCaptureSessionCaptureCallback, this.m_handler);
                return true;
            } catch (Exception e2) {
                Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
            }
        }
        return false;
    }

    public boolean startAudioRecording() {
        stopAudioRecording();
        try {
            NvAndroidAudioRecorder nvAndroidAudioRecorder = new NvAndroidAudioRecorder(this.m_enableAEC);
            this.m_audioRecorder = nvAndroidAudioRecorder;
            boolean startRecord = nvAndroidAudioRecorder.startRecord(new NvAndroidAudioRecorder.RecordDataCallback() { // from class: com.cdv.io.NvAndroidCamera2.2
                @Override // com.cdv.io.NvAndroidAudioRecorder.RecordDataCallback
                public void onAudioRecordDataArrived(ByteBuffer byteBuffer, int i) {
                    NvAndroidCamera2.notifyAudioRecordData(NvAndroidCamera2.this.m_cameraIndex, byteBuffer, i);
                }
            });
            if (!startRecord) {
                this.m_audioRecorder.releaseAudioRecorder();
                this.m_audioRecorder = null;
            }
            return startRecord;
        } catch (Exception e2) {
            Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
            this.m_audioRecorder = null;
            return false;
        }
    }

    public void startAutoExposure() {
        if (this.m_captureSession == null || !this.m_cameraInfo.m_supportAutoExposure) {
            return;
        }
        doStartAutoExposure(null);
    }

    public void startAutoExposure(float f2, float f3, float f4, float f5) {
        if (this.m_captureSession == null || !this.m_cameraInfo.m_supportAutoExposure) {
            return;
        }
        Rect calcRectFromNormalizedPreviewRect = calcRectFromNormalizedPreviewRect(f2, f3, f4, f5);
        if (this.m_verbose) {
            Log.d(TAG, "Auto-exposure metering rect: " + calcRectFromNormalizedPreviewRect);
        }
        doStartAutoExposure(calcRectFromNormalizedPreviewRect);
    }

    public boolean startFocus() {
        if (this.m_captureSession == null) {
            return false;
        }
        CameraInfo cameraInfo = this.m_cameraInfo;
        if (!cameraInfo.m_supportAutoFocus) {
            return false;
        }
        if (cameraInfo.m_supportFocusArea) {
            this.m_requestBuilder.set(CaptureRequest.CONTROL_AF_REGIONS, null);
        }
        return doStartFocus();
    }

    public boolean startFocus(float f2, float f3, float f4, float f5) {
        if (this.m_captureSession != null) {
            CameraInfo cameraInfo = this.m_cameraInfo;
            if (cameraInfo.m_supportAutoFocus && cameraInfo.m_supportFocusArea) {
                try {
                    Rect calcRectFromNormalizedPreviewRect = calcRectFromNormalizedPreviewRect(f2, f3, f4, f5);
                    if (this.m_verbose) {
                        Log.d(TAG, "Auto-focus rect: " + calcRectFromNormalizedPreviewRect);
                    }
                    this.m_requestBuilder.set(CaptureRequest.CONTROL_AF_REGIONS, new MeteringRectangle[]{new MeteringRectangle(calcRectFromNormalizedPreviewRect, 1)});
                    return doStartFocus();
                } catch (Exception e2) {
                    Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
                }
            }
        }
        return false;
    }

    public int startPreview(Size size, Size size2, int i, boolean z, int i2, boolean z2, boolean z3) {
        Size size3;
        Size size4;
        NvAndroidCamera2 nvAndroidCamera2 = this;
        if (nvAndroidCamera2.m_cameraDevice == null || size == null) {
            return -1;
        }
        nvAndroidCamera2.m_previewSize = size;
        nvAndroidCamera2.m_previewWithImageReader = z;
        nvAndroidCamera2.m_needAccessPreviewDataWithCPU = z2;
        nvAndroidCamera2.m_expectedFps = i;
        if (z3) {
            try {
                startAudioRecording();
            } catch (Exception e2) {
                e = e2;
                Log.e(TAG, BuildConfig.FLAVOR + e.getMessage());
                stopCapture();
                return -1;
            }
        }
        if (z || z2) {
            if (z) {
                size4 = nvAndroidCamera2.m_previewSize;
            } else {
                Size[] sizeArr = nvAndroidCamera2.m_cameraInfo.m_imageReaderVideoSizeArray;
                int length = sizeArr.length;
                int i3 = 0;
                while (true) {
                    size3 = null;
                    if (i3 >= length) {
                        size4 = null;
                        break;
                    }
                    if (sizeArr[i3].equals(nvAndroidCamera2.m_previewSize)) {
                        size4 = nvAndroidCamera2.m_previewSize;
                        break;
                    }
                    i3++;
                }
                if (size4 == null) {
                    double width = nvAndroidCamera2.m_previewSize.getWidth() / nvAndroidCamera2.m_previewSize.getHeight();
                    int width2 = nvAndroidCamera2.m_previewSize.getWidth() * nvAndroidCamera2.m_previewSize.getHeight();
                    Size[] sizeArr2 = nvAndroidCamera2.m_cameraInfo.m_imageReaderVideoSizeArray;
                    int length2 = sizeArr2.length;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= length2) {
                            break;
                        }
                        try {
                            Size size5 = sizeArr2[i4];
                            if (size5.getWidth() * size5.getHeight() < width2) {
                                if (size3 == null) {
                                    size3 = size5;
                                }
                                if (Math.abs((size5.getWidth() / size5.getHeight()) - width) < 0.01d) {
                                    size4 = size5;
                                    break;
                                }
                            }
                            i4++;
                        } catch (Exception e3) {
                            e = e3;
                            Log.e(TAG, BuildConfig.FLAVOR + e.getMessage());
                            stopCapture();
                            return -1;
                        }
                    }
                    if (size4 != null) {
                        nvAndroidCamera2 = this;
                    } else if (size3 != null) {
                        nvAndroidCamera2 = this;
                        size4 = size3;
                    } else {
                        Log.w(TAG, "Failed to select a proper ImageReader size!");
                        nvAndroidCamera2 = this;
                        Size[] sizeArr3 = nvAndroidCamera2.m_cameraInfo.m_imageReaderVideoSizeArray;
                        size4 = sizeArr3[sizeArr3.length - 1];
                    }
                }
            }
            int i5 = nvAndroidCamera2.m_cameraInfo.m_cpuAccessibleImageFormat;
            if (!z2) {
                i5 = 34;
            }
            if (nvAndroidCamera2.m_verbose) {
                Log.d(TAG, "Create ImageReader with size: " + size4);
            }
            ImageReader newInstance = ImageReader.newInstance(size4.getWidth(), size4.getHeight(), i5, i2);
            nvAndroidCamera2.m_imageReader = newInstance;
            newInstance.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: com.cdv.io.NvAndroidCamera2.3
                @Override // android.media.ImageReader.OnImageAvailableListener
                public void onImageAvailable(ImageReader imageReader) {
                    NvAndroidCamera2.notifyImageReaderImageAvailable(NvAndroidCamera2.this.m_cameraIndex);
                }
            }, nvAndroidCamera2.m_handler);
        }
        if (!nvAndroidCamera2.m_previewWithImageReader) {
            SurfaceTexture surfaceTexture = new SurfaceTexture(nvAndroidCamera2.m_texId);
            nvAndroidCamera2.m_surfaceTexture = surfaceTexture;
            surfaceTexture.setDefaultBufferSize(nvAndroidCamera2.m_previewSize.getWidth(), nvAndroidCamera2.m_previewSize.getHeight());
            nvAndroidCamera2.m_surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: com.cdv.io.NvAndroidCamera2.4
                @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
                public void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                    NvAndroidCamera2.notifySurfaceTextureFrameAvailable(NvAndroidCamera2.this.m_cameraIndex);
                }
            }, nvAndroidCamera2.m_handler);
        }
        if (size2 != null) {
            int i6 = nvAndroidCamera2.m_cameraInfo.m_hardwareLevel;
            if (i6 == 2 || i6 == 0) {
                nvAndroidCamera2.m_capturePictureWithNewSession = true;
            }
            ImageReader newInstance2 = ImageReader.newInstance(size2.getWidth(), size2.getHeight(), nvAndroidCamera2.m_cameraInfo.m_cpuAccessibleImageFormat, 2);
            nvAndroidCamera2.m_imageReaderToTakePicture = newInstance2;
            newInstance2.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: com.cdv.io.NvAndroidCamera2.5
                @Override // android.media.ImageReader.OnImageAvailableListener
                public void onImageAvailable(ImageReader imageReader) {
                    try {
                        Image acquireLatestImage = imageReader.acquireLatestImage();
                        if (acquireLatestImage == null) {
                            return;
                        }
                        NvAndroidCamera2.notifyPictureTaken(NvAndroidCamera2.this.m_cameraIndex, acquireLatestImage);
                        acquireLatestImage.close();
                    } catch (Exception e4) {
                        Log.e(NvAndroidCamera2.TAG, BuildConfig.FLAVOR + e4.getMessage());
                    }
                }
            }, nvAndroidCamera2.m_handler);
        }
        if (!doStartPreview()) {
            stopCapture();
            return -1;
        }
        OrientationEventListener orientationEventListener = nvAndroidCamera2.m_orientationEventListener;
        if (orientationEventListener != null && orientationEventListener.canDetectOrientation()) {
            nvAndroidCamera2.m_orientationEventListener.enable();
        }
        return (z3 && nvAndroidCamera2.m_audioRecorder == null) ? 1 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00c4 A[Catch: Exception -> 0x0117, TryCatch #0 {Exception -> 0x0117, blocks: (B:11:0x0013, B:13:0x0017, B:14:0x0030, B:17:0x003b, B:19:0x005c, B:20:0x005f, B:22:0x0074, B:23:0x007f, B:24:0x00a2, B:26:0x00c4, B:28:0x00cf, B:30:0x0103, B:32:0x010e, B:34:0x0083, B:36:0x0096), top: B:10:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00cf A[Catch: Exception -> 0x0117, TryCatch #0 {Exception -> 0x0117, blocks: (B:11:0x0013, B:13:0x0017, B:14:0x0030, B:17:0x003b, B:19:0x005c, B:20:0x005f, B:22:0x0074, B:23:0x007f, B:24:0x00a2, B:26:0x00c4, B:28:0x00cf, B:30:0x0103, B:32:0x010e, B:34:0x0083, B:36:0x0096), top: B:10:0x0013 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean startRecord(java.lang.String r7, android.util.Size r8, float r9) {
        /*
            Method dump skipped, instructions count: 321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cdv.io.NvAndroidCamera2.startRecord(java.lang.String, android.util.Size, float):boolean");
    }

    public void stopAudioRecording() {
        try {
            NvAndroidAudioRecorder nvAndroidAudioRecorder = this.m_audioRecorder;
            if (nvAndroidAudioRecorder != null) {
                nvAndroidAudioRecorder.stopRecord();
                this.m_audioRecorder.releaseAudioRecorder();
                this.m_audioRecorder = null;
            }
        } catch (Exception e2) {
            Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
        }
    }

    public void stopCapture() {
        stopAudioRecording();
        OrientationEventListener orientationEventListener = this.m_orientationEventListener;
        if (orientationEventListener != null && orientationEventListener.canDetectOrientation()) {
            this.m_orientationEventListener.disable();
        }
        try {
            stopRecord();
            CameraCaptureSession cameraCaptureSession = this.m_captureSession;
            if (cameraCaptureSession != null) {
                cameraCaptureSession.stopRepeating();
                this.m_captureSession.abortCaptures();
                this.m_captureSessionWaitingClose.set(this.m_captureSession);
                this.m_captureSession.close();
                this.m_replyEvent.waitEvent(m_replyTimeout);
                this.m_captureSessionWaitingClose.set(null);
                this.m_captureSession = null;
            }
            MediaRecorder mediaRecorder = this.m_mediaRecorder;
            if (mediaRecorder != null) {
                mediaRecorder.release();
                this.m_mediaRecorder = null;
            }
            ImageReader imageReader = this.m_imageReaderToTakePicture;
            if (imageReader != null) {
                imageReader.close();
                this.m_imageReaderToTakePicture = null;
            }
            ImageReader imageReader2 = this.m_imageReader;
            if (imageReader2 != null) {
                imageReader2.close();
                this.m_imageReader = null;
            }
            this.m_requestBuilder = null;
            SurfaceTexture surfaceTexture = this.m_surfaceTexture;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                this.m_surfaceTexture = null;
            }
        } catch (Exception e2) {
            Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
            this.m_captureSessionWaitingClose.set(null);
        }
        this.m_previewSize = null;
    }

    public boolean stopRecord() {
        if (!this.m_isRecording) {
            return false;
        }
        boolean z = true;
        try {
            this.m_captureSession.stopRepeating();
            this.m_captureSession.abortCaptures();
            this.m_captureSessionWaitingClose.set(this.m_captureSession);
            this.m_captureSession.close();
            this.m_replyEvent.waitEvent(m_replyTimeout);
            this.m_captureSessionWaitingClose.set(null);
            this.m_captureSession = null;
            if (this.m_imageReader != null) {
                drainImageReader();
            }
            this.m_mediaRecorder.stop();
            this.m_mediaRecorder.reset();
        } catch (Exception e2) {
            Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
            this.m_captureSessionWaitingClose.set(null);
            z = false;
        }
        this.m_isRecording = false;
        doStartPreview();
        return z;
    }

    public boolean switchToContinuousFocus() {
        if (this.m_captureSession != null && this.m_cameraInfo.m_supportContinuousFocus) {
            try {
                Integer num = (Integer) this.m_requestBuilder.get(CaptureRequest.CONTROL_AF_MODE);
                if (num != null && num.intValue() == 3) {
                    return true;
                }
                this.m_requestBuilder.set(CaptureRequest.CONTROL_AF_MODE, 3);
                this.m_captureSession.setRepeatingRequest(this.m_requestBuilder.build(), this.m_cameraCaptureSessionCaptureCallback, this.m_handler);
                return true;
            } catch (Exception e2) {
                Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
            }
        }
        return false;
    }

    public boolean takePicture() {
        if (this.m_captureSession == null || this.m_previewSize == null) {
            Log.e(TAG, "You must call startPreview() before calling takePicture()!");
            return false;
        }
        if (this.m_isRecording || this.m_imageReaderToTakePicture == null) {
            return false;
        }
        try {
            CaptureRequest.Builder createCaptureRequest = this.m_cameraDevice.createCaptureRequest(2);
            initCaptureRequestBuilder(createCaptureRequest);
            createCaptureRequest.addTarget(this.m_imageReaderToTakePicture.getSurface());
            if (this.m_capturePictureWithNewSession) {
                this.m_captureSessionWaitingReady.set(this.m_captureSession);
                this.m_captureSession.stopRepeating();
                this.m_captureSession.abortCaptures();
                this.m_replyEvent.waitEvent(m_replyTimeout);
                this.m_captureSessionWaitingReady.set(null);
                this.m_captureSession = null;
                this.m_cameraDevice.createCaptureSession(Arrays.asList(this.m_imageReaderToTakePicture.getSurface()), this.m_cameraCaptureSessionStateCallback, this.m_handler);
                this.m_replyEvent.waitEvent(m_replyTimeout);
                if (this.m_captureSession == null) {
                    Log.e(TAG, "Failed to create capture session to take picture!");
                    return false;
                }
            }
            this.m_capturePictureSucceeded = false;
            this.m_captureSession.capture(createCaptureRequest.build(), new CameraCaptureSession.CaptureCallback() { // from class: com.cdv.io.NvAndroidCamera2.6
                @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
                public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
                    NvAndroidCamera2.this.m_capturePictureSucceeded = true;
                    Log.d(NvAndroidCamera2.TAG, "Capture picture succeeded!");
                    NvAndroidCamera2.this.m_replyEvent.setEvent();
                }

                @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
                public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
                    Log.e(NvAndroidCamera2.TAG, "Capture picture failed!");
                    NvAndroidCamera2.this.m_replyEvent.setEvent();
                }
            }, this.m_handler);
            this.m_replyEvent.waitEvent(m_replyTimeout);
            if (this.m_capturePictureWithNewSession) {
                doStartPreview();
            }
            return true;
        } catch (Exception e2) {
            Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
            this.m_captureSessionWaitingReady.set(null);
            return false;
        }
    }

    public void toggleOpticalStabilization(boolean z) {
        CaptureRequest.Builder builder;
        if (!this.m_cameraInfo.m_supportOpticalStabilization || this.m_captureSession == null || (builder = this.m_requestBuilder) == null) {
            return;
        }
        Integer num = (Integer) builder.get(CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE);
        if (num == null || num.intValue() != z) {
            try {
                this.m_requestBuilder.set(CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE, Integer.valueOf(z ? 1 : 0));
                this.m_captureSession.setRepeatingRequest(this.m_requestBuilder.build(), this.m_cameraCaptureSessionCaptureCallback, this.m_handler);
            } catch (Exception e2) {
                Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
            }
        }
    }

    public void updateSurfaceTextureImage() {
        try {
            SurfaceTexture surfaceTexture = this.m_surfaceTexture;
            if (surfaceTexture != null) {
                surfaceTexture.updateTexImage();
            }
        } catch (Exception e2) {
            Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
        }
    }
}

package org.chromium.media;

import WV.AbstractC0721ah;
import WV.C1996uY;
import WV.C2060vY;
import android.hardware.Camera;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.util.Log;
import android.util.SparseArray;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class VideoCaptureFactory {
    public static VideoCapture createVideoCapture(int i, long j) {
        if (isLegacyOrDeprecatedDevice(i)) {
            return new C2060vY(i, j);
        }
        return new C1996uY(i, j);
    }

    public static int getCaptureApiType(int i) {
        if (isLegacyOrDeprecatedDevice(i)) {
            if (C2060vY.k(i) == null) {
                return 0;
            }
            return 7;
        }
        CameraCharacteristics o = C1996uY.o(C1996uY.q(i));
        if (o != null) {
            int intValue = ((Integer) o.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL)).intValue();
            if (intValue != 2) {
                for (int i2 : (int[]) o.get(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES)) {
                    if (i2 == 0) {
                        if (intValue != 0) {
                            if (intValue != 1) {
                                return 8;
                            }
                            return 9;
                        }
                        return 10;
                    }
                }
            } else {
                return 8;
            }
        }
        return 0;
    }

    public static int getCaptureFormatFramerate(VideoCaptureFormat videoCaptureFormat) {
        return videoCaptureFormat.c;
    }

    public static int getCaptureFormatHeight(VideoCaptureFormat videoCaptureFormat) {
        return videoCaptureFormat.b;
    }

    public static int getCaptureFormatPixelFormat(VideoCaptureFormat videoCaptureFormat) {
        return videoCaptureFormat.d;
    }

    public static int getCaptureFormatWidth(VideoCaptureFormat videoCaptureFormat) {
        return videoCaptureFormat.a;
    }

    public static String getDeviceId(int i) {
        if (isLegacyOrDeprecatedDevice(i)) {
            SparseArray sparseArray = C2060vY.s;
            return Integer.toString(i);
        }
        return C1996uY.p(i);
    }

    public static String getDeviceName(int i) {
        String str;
        String str2 = "back";
        if (isLegacyOrDeprecatedDevice(i)) {
            Camera.CameraInfo k = C2060vY.k(i);
            if (k == null) {
                return null;
            }
            if (k.facing == 1) {
                str2 = "front";
            }
            return "camera " + i + ", facing " + str2;
        }
        CameraCharacteristics o = C1996uY.o(C1996uY.q(i));
        if (o == null) {
            return null;
        }
        int intValue = ((Integer) o.get(CameraCharacteristics.LENS_FACING)).intValue();
        if (intValue == 0) {
            str2 = "front";
        } else if (intValue != 1) {
            if (intValue != 2) {
                str2 = "unknown";
            } else {
                str2 = "external";
            }
        }
        Integer num = (Integer) o.get(CameraCharacteristics.SENSOR_INFO_COLOR_FILTER_ARRANGEMENT);
        if (num != null && num.equals(6)) {
            str = " infrared";
        } else {
            str = "";
        }
        return "camera2 " + i + ", facing " + str2 + str;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:21|(2:23|(2:27|28)(2:25|26))|29|30|(1:32)|33|(1:35)|36|(8:39|(1:41)|42|(1:44)|45|(2:48|46)|49|37)|50|28|19) */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0066, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0067, code lost:
    
        android.util.Log.e("cr_VideoCapture", "Camera.Parameters.getSupportedPreviewFpsRange: ", r0);
        r0 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.chromium.media.VideoCaptureFormat[] getDeviceSupportedFormats(int r20) {
        /*
            Method dump skipped, instructions count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.chromium.media.VideoCaptureFactory.getDeviceSupportedFormats(int):org.chromium.media.VideoCaptureFormat[]");
    }

    public static int getFacingMode(int i) {
        if (isLegacyOrDeprecatedDevice(i)) {
            Camera.CameraInfo k = C2060vY.k(i);
            if (k != null) {
                int i2 = k.facing;
                if (i2 == 0) {
                    return 2;
                }
                if (i2 == 1) {
                    return 1;
                }
            }
            return 0;
        }
        CameraCharacteristics o = C1996uY.o(C1996uY.q(i));
        if (o != null) {
            int intValue = ((Integer) o.get(CameraCharacteristics.LENS_FACING)).intValue();
            if (intValue == 0) {
                return 1;
            }
            if (intValue == 1) {
                return 2;
            }
        }
        return 0;
    }

    public static int getNumberOfCameras() {
        String[] strArr = C1996uY.H;
        try {
            CameraManager cameraManager = (CameraManager) AbstractC0721ah.a.getSystemService("camera");
            if (cameraManager != null) {
                try {
                    return cameraManager.getCameraIdList().length;
                } catch (CameraAccessException | AssertionError | SecurityException e) {
                    Log.e("cr_VideoCapture", "getNumberOfCameras: getCameraIdList(): ", e);
                    return 0;
                }
            }
            return 0;
        } catch (IllegalArgumentException e2) {
            Log.e("cr_VideoCapture", "getSystemService(Context.CAMERA_SERVICE): ", e2);
            return 0;
        }
    }

    public static boolean isLegacyOrDeprecatedDevice(int i) {
        CameraCharacteristics o = C1996uY.o(i);
        if (o != null && ((Integer) o.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL)).intValue() == 2) {
            return true;
        }
        return false;
    }

    public static boolean isZoomSupported(int i) {
        if (isLegacyOrDeprecatedDevice(i)) {
            SparseArray sparseArray = C2060vY.s;
            try {
                Camera open = Camera.open(i);
                Camera.Parameters l = C2060vY.l(open);
                if (l != null) {
                    boolean isZoomSupported = l.isZoomSupported();
                    open.release();
                    return isZoomSupported;
                }
            } catch (RuntimeException e) {
                Log.e("cr_VideoCapture", "Camera.open: ", e);
            }
            return false;
        }
        CameraCharacteristics o = C1996uY.o(C1996uY.q(i));
        if (o == null || ((Float) o.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM)).floatValue() <= 1.0f) {
            return false;
        }
        return true;
    }
}

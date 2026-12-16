package android.hardware;

import android.common.OplusFeatureCache;
import android.hardware.Camera;
import android.os.Binder;
import android.os.SystemProperties;
import android.telephony.PhoneNumberUtilsExtImpl;
import android.text.TextUtils;
import com.oplus.permission.IOplusPermissionCheckInjector;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class CameraExtImpl implements ICameraExt {
    private static final String TAG = "CameraExtImpl";
    private static CameraExtImpl sInstance;
    private Camera.Parameters mParameters = null;

    public CameraExtImpl(Object base) {
    }

    public boolean interceptOpenWithCameraId() {
        return !OplusFeatureCache.getOrCreate(IOplusPermissionCheckInjector.DEFAULT, new Object[0]).checkPermission("android.permission.CAMERA", Binder.getCallingPid(), Binder.getCallingUid(), "openCamera");
    }

    public boolean interceptOpen() {
        return !OplusFeatureCache.getOrCreate(IOplusPermissionCheckInjector.DEFAULT, new Object[0]).checkPermission("android.permission.CAMERA", Binder.getCallingPid(), Binder.getCallingUid(), "openCamera");
    }

    public boolean interceptOpenLegacy() {
        return !OplusFeatureCache.getOrCreate(IOplusPermissionCheckInjector.DEFAULT, new Object[0]).checkPermission("android.permission.CAMERA", Binder.getCallingPid(), Binder.getCallingUid(), "openLegacyCamera");
    }

    public String getComponentName() {
        return OplusCameraUtils.getInstance().getComponentName();
    }

    public void extendCamera(int cameraId, long connectTime) {
    }

    public void extendRelease(long disconnectTime) {
    }

    public void extendtakePicture(Camera.Parameters parameters) {
    }

    public void extendstopPreview(Camera.Parameters parameters) {
        this.mParameters = parameters;
    }

    public void extendhandleMessage(int curFaceCount) {
    }

    public int getNumPhysicalCameras(String packageName, int defaultNum) {
        int numPhysicalCameras = 2;
        if (packageName == null) {
            return 2;
        }
        String packageList = OplusCameraUtils.getInstance().getStringResource(201589281);
        if (packageList.length() > 0) {
            TextUtils.StringSplitter splitter = new TextUtils.SimpleStringSplitter(PhoneNumberUtilsExtImpl.PAUSE);
            splitter.setString(packageList);
            Iterator it = splitter.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String str = (String) it.next();
                if (packageName.equals(str)) {
                    numPhysicalCameras = defaultNum;
                    break;
                }
            }
        }
        boolean exposeAuxCamera = false;
        String packageList2 = SystemProperties.get("vendor.camera.aux.packagelist");
        if (packageList2.length() > 0) {
            TextUtils.StringSplitter splitter2 = new TextUtils.SimpleStringSplitter(PhoneNumberUtilsExtImpl.PAUSE);
            splitter2.setString(packageList2);
            Iterator it2 = splitter2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                String str2 = (String) it2.next();
                if (packageName.equals(str2)) {
                    exposeAuxCamera = true;
                    break;
                }
            }
        }
        if (!exposeAuxCamera) {
            String packageList3 = OplusCameraUtils.getInstance().getStringResource(201589178);
            if (packageList3.length() > 0) {
                TextUtils.StringSplitter splitter3 = new TextUtils.SimpleStringSplitter(PhoneNumberUtilsExtImpl.PAUSE);
                splitter3.setString(packageList3);
                Iterator it3 = splitter3.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    String str3 = (String) it3.next();
                    if (packageName.equals(str3)) {
                        numPhysicalCameras = OplusCameraUtils.getInstance().getIntegerResource(202178563);
                        break;
                    }
                }
            }
            String packageList4 = OplusCameraUtils.getInstance().getStringResource(201589179);
            if (packageList4.length() > 0) {
                TextUtils.StringSplitter splitter4 = new TextUtils.SimpleStringSplitter(PhoneNumberUtilsExtImpl.PAUSE);
                splitter4.setString(packageList4);
                Iterator it4 = splitter4.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        break;
                    }
                    String str4 = (String) it4.next();
                    if (packageName.startsWith(str4)) {
                        numPhysicalCameras = OplusCameraUtils.getInstance().getIntegerResource(202178563);
                        break;
                    }
                }
            }
        }
        if (numPhysicalCameras < 2) {
            return 2;
        }
        return numPhysicalCameras;
    }

    public boolean interceptTakePicture() {
        return !OplusFeatureCache.getOrCreate(IOplusPermissionCheckInjector.DEFAULT, new Object[0]).checkPermission("android.permission.CAMERA_TAKEPICTURE", Binder.getCallingPid(), Binder.getCallingUid(), "takePicture");
    }
}

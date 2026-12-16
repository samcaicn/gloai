package android.app;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public class CameraCompatTaskInfo implements Parcelable {
    public static final int CAMERA_COMPAT_CONTROL_DISMISSED = 3;
    public static final int CAMERA_COMPAT_CONTROL_HIDDEN = 0;
    public static final int CAMERA_COMPAT_CONTROL_TREATMENT_APPLIED = 2;
    public static final int CAMERA_COMPAT_CONTROL_TREATMENT_SUGGESTED = 1;
    public static final int CAMERA_COMPAT_FREEFORM_LANDSCAPE = 2;
    public static final int CAMERA_COMPAT_FREEFORM_NONE = 0;
    public static final int CAMERA_COMPAT_FREEFORM_PORTRAIT = 1;
    public static final Parcelable.Creator<CameraCompatTaskInfo> CREATOR = new Parcelable.Creator<CameraCompatTaskInfo>() { // from class: android.app.CameraCompatTaskInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CameraCompatTaskInfo createFromParcel(Parcel in) {
            return new CameraCompatTaskInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CameraCompatTaskInfo[] newArray(int size) {
            return new CameraCompatTaskInfo[size];
        }
    };
    public int cameraCompatControlState;
    public int freeformCameraCompatMode;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public @interface CameraCompatControlState {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public @interface FreeformCameraCompatMode {
    }

    private CameraCompatTaskInfo() {
        this.cameraCompatControlState = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static CameraCompatTaskInfo create() {
        return new CameraCompatTaskInfo();
    }

    private CameraCompatTaskInfo(Parcel source) {
        this.cameraCompatControlState = 0;
        readFromParcel(source);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    void readFromParcel(Parcel source) {
        this.cameraCompatControlState = source.readInt();
        this.freeformCameraCompatMode = source.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.cameraCompatControlState);
        dest.writeInt(this.freeformCameraCompatMode);
    }

    public boolean hasCameraCompatControl() {
        return (this.cameraCompatControlState == 0 || this.cameraCompatControlState == 3) ? false : true;
    }

    public boolean hasCameraCompatUI() {
        return hasCameraCompatControl();
    }

    public boolean equalsForTaskOrganizer(CameraCompatTaskInfo that) {
        return that != null && this.freeformCameraCompatMode == that.freeformCameraCompatMode;
    }

    public boolean equalsForCompatUi(CameraCompatTaskInfo that) {
        return that != null && this.cameraCompatControlState == that.cameraCompatControlState && this.freeformCameraCompatMode == that.freeformCameraCompatMode;
    }

    public String toString() {
        return "CameraCompatTaskInfo { cameraCompatControlState=" + cameraCompatControlStateToString(this.cameraCompatControlState) + " freeformCameraCompatMode=" + freeformCameraCompatModeToString(this.freeformCameraCompatMode) + "}";
    }

    public static String cameraCompatControlStateToString(int cameraCompatControlState) {
        switch (cameraCompatControlState) {
            case 0:
                return "hidden";
            case 1:
                return "treatment-suggested";
            case 2:
                return "treatment-applied";
            case 3:
                return "dismissed";
            default:
                throw new AssertionError("Unexpected camera compat control state: " + cameraCompatControlState);
        }
    }

    public static String freeformCameraCompatModeToString(int freeformCameraCompatMode) {
        switch (freeformCameraCompatMode) {
            case 0:
                return "inactive";
            case 1:
                return "portrait";
            case 2:
                return "landscape";
            default:
                throw new AssertionError("Unexpected camera compat mode: " + freeformCameraCompatMode);
        }
    }
}

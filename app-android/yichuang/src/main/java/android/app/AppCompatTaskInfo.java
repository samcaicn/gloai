package android.app;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public class AppCompatTaskInfo implements Parcelable {
    public static final Parcelable.Creator<AppCompatTaskInfo> CREATOR = new Parcelable.Creator<AppCompatTaskInfo>() { // from class: android.app.AppCompatTaskInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AppCompatTaskInfo createFromParcel(Parcel in) {
            return new AppCompatTaskInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AppCompatTaskInfo[] newArray(int size) {
            return new AppCompatTaskInfo[size];
        }
    };
    public CameraCompatTaskInfo cameraCompatTaskInfo;
    public boolean isFromLetterboxDoubleTap;
    public boolean isLetterboxDoubleTapEnabled;
    public boolean isLetterboxEducationEnabled;
    public boolean isSystemFullscreenOverrideEnabled;
    public boolean isUserFullscreenOverrideEnabled;
    public boolean topActivityBoundsLetterboxed;
    public boolean topActivityEligibleForLetterboxEducation;
    public boolean topActivityEligibleForUserAspectRatioButton;
    public boolean topActivityInOplusCompatMode;
    public boolean topActivityInSizeCompat;
    public int topActivityLetterboxHeight;
    public int topActivityLetterboxHorizontalPosition;
    public int topActivityLetterboxVerticalPosition;
    public int topActivityLetterboxWidth;

    private AppCompatTaskInfo() {
        this.cameraCompatTaskInfo = CameraCompatTaskInfo.create();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static AppCompatTaskInfo create() {
        return new AppCompatTaskInfo();
    }

    private AppCompatTaskInfo(Parcel source) {
        this.cameraCompatTaskInfo = CameraCompatTaskInfo.create();
        readFromParcel(source);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean hasCompatUI() {
        return this.cameraCompatTaskInfo.hasCameraCompatUI() || this.topActivityInSizeCompat || this.topActivityEligibleForLetterboxEducation || this.topActivityInOplusCompatMode || this.isLetterboxDoubleTapEnabled || this.topActivityEligibleForUserAspectRatioButton;
    }

    public boolean isTopActivityPillarboxed() {
        return this.topActivityLetterboxWidth < this.topActivityLetterboxHeight;
    }

    public boolean equalsForTaskOrganizer(AppCompatTaskInfo that) {
        return that != null && this.isFromLetterboxDoubleTap == that.isFromLetterboxDoubleTap && this.topActivityEligibleForUserAspectRatioButton == that.topActivityEligibleForUserAspectRatioButton && this.topActivityLetterboxVerticalPosition == that.topActivityLetterboxVerticalPosition && this.topActivityLetterboxWidth == that.topActivityLetterboxWidth && this.topActivityLetterboxHeight == that.topActivityLetterboxHeight && this.topActivityLetterboxHorizontalPosition == that.topActivityLetterboxHorizontalPosition && this.isUserFullscreenOverrideEnabled == that.isUserFullscreenOverrideEnabled && this.isSystemFullscreenOverrideEnabled == that.isSystemFullscreenOverrideEnabled && this.cameraCompatTaskInfo.equalsForTaskOrganizer(that.cameraCompatTaskInfo);
    }

    public boolean equalsForCompatUi(AppCompatTaskInfo that) {
        return that != null && this.topActivityInSizeCompat == that.topActivityInSizeCompat && this.topActivityInOplusCompatMode == that.topActivityInOplusCompatMode && this.isFromLetterboxDoubleTap == that.isFromLetterboxDoubleTap && this.topActivityEligibleForUserAspectRatioButton == that.topActivityEligibleForUserAspectRatioButton && this.topActivityEligibleForLetterboxEducation == that.topActivityEligibleForLetterboxEducation && this.isLetterboxEducationEnabled == that.isLetterboxEducationEnabled && this.topActivityLetterboxVerticalPosition == that.topActivityLetterboxVerticalPosition && this.topActivityLetterboxHorizontalPosition == that.topActivityLetterboxHorizontalPosition && this.topActivityLetterboxWidth == that.topActivityLetterboxWidth && this.topActivityLetterboxHeight == that.topActivityLetterboxHeight && this.isUserFullscreenOverrideEnabled == that.isUserFullscreenOverrideEnabled && this.isSystemFullscreenOverrideEnabled == that.isSystemFullscreenOverrideEnabled && this.cameraCompatTaskInfo.equalsForCompatUi(that.cameraCompatTaskInfo);
    }

    void readFromParcel(Parcel source) {
        this.isLetterboxEducationEnabled = source.readBoolean();
        this.topActivityInSizeCompat = source.readBoolean();
        this.topActivityEligibleForLetterboxEducation = source.readBoolean();
        this.isLetterboxDoubleTapEnabled = source.readBoolean();
        this.topActivityEligibleForUserAspectRatioButton = source.readBoolean();
        this.topActivityBoundsLetterboxed = source.readBoolean();
        this.isFromLetterboxDoubleTap = source.readBoolean();
        this.topActivityLetterboxVerticalPosition = source.readInt();
        this.topActivityLetterboxHorizontalPosition = source.readInt();
        this.topActivityLetterboxWidth = source.readInt();
        this.topActivityLetterboxHeight = source.readInt();
        this.isUserFullscreenOverrideEnabled = source.readBoolean();
        this.isSystemFullscreenOverrideEnabled = source.readBoolean();
        this.topActivityInOplusCompatMode = source.readBoolean();
        this.cameraCompatTaskInfo = (CameraCompatTaskInfo) source.readTypedObject(CameraCompatTaskInfo.CREATOR);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeBoolean(this.isLetterboxEducationEnabled);
        dest.writeBoolean(this.topActivityInSizeCompat);
        dest.writeBoolean(this.topActivityEligibleForLetterboxEducation);
        dest.writeBoolean(this.isLetterboxDoubleTapEnabled);
        dest.writeBoolean(this.topActivityEligibleForUserAspectRatioButton);
        dest.writeBoolean(this.topActivityBoundsLetterboxed);
        dest.writeBoolean(this.isFromLetterboxDoubleTap);
        dest.writeInt(this.topActivityLetterboxVerticalPosition);
        dest.writeInt(this.topActivityLetterboxHorizontalPosition);
        dest.writeInt(this.topActivityLetterboxWidth);
        dest.writeInt(this.topActivityLetterboxHeight);
        dest.writeBoolean(this.isUserFullscreenOverrideEnabled);
        dest.writeBoolean(this.isSystemFullscreenOverrideEnabled);
        dest.writeBoolean(this.topActivityInOplusCompatMode);
        dest.writeTypedObject(this.cameraCompatTaskInfo, flags);
    }

    public String toString() {
        return "AppCompatTaskInfo { topActivityInSizeCompat=" + this.topActivityInSizeCompat + " topActivityInOplusCompatMode=" + this.topActivityInOplusCompatMode + " topActivityEligibleForLetterboxEducation= " + this.topActivityEligibleForLetterboxEducation + "isLetterboxEducationEnabled= " + this.isLetterboxEducationEnabled + " isLetterboxDoubleTapEnabled= " + this.isLetterboxDoubleTapEnabled + " topActivityEligibleForUserAspectRatioButton= " + this.topActivityEligibleForUserAspectRatioButton + " topActivityBoundsLetterboxed= " + this.topActivityBoundsLetterboxed + " isFromLetterboxDoubleTap= " + this.isFromLetterboxDoubleTap + " topActivityLetterboxVerticalPosition= " + this.topActivityLetterboxVerticalPosition + " topActivityLetterboxHorizontalPosition= " + this.topActivityLetterboxHorizontalPosition + " topActivityLetterboxWidth=" + this.topActivityLetterboxWidth + " topActivityLetterboxHeight=" + this.topActivityLetterboxHeight + " isUserFullscreenOverrideEnabled=" + this.isUserFullscreenOverrideEnabled + " isSystemFullscreenOverrideEnabled=" + this.isSystemFullscreenOverrideEnabled + " cameraCompatTaskInfo=" + this.cameraCompatTaskInfo.toString() + "}";
    }
}

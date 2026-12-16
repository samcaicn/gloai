package android.adservices.measurement;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public class WebTriggerRegistrationRequestInternal implements Parcelable {
    public static final Parcelable.Creator<WebTriggerRegistrationRequestInternal> CREATOR = new Parcelable.Creator<WebTriggerRegistrationRequestInternal>() { // from class: android.adservices.measurement.WebTriggerRegistrationRequestInternal.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public WebTriggerRegistrationRequestInternal createFromParcel(Parcel in) {
            return new WebTriggerRegistrationRequestInternal(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public WebTriggerRegistrationRequestInternal[] newArray(int size) {
            return new WebTriggerRegistrationRequestInternal[size];
        }
    };
    private final String mAppPackageName;
    private final boolean mIsAdIdPermissionGranted;
    private final String mSdkPackageName;
    private final WebTriggerRegistrationRequest mTriggerRegistrationRequest;

    private WebTriggerRegistrationRequestInternal(Builder builder) {
        this.mTriggerRegistrationRequest = builder.mTriggerRegistrationRequest;
        this.mAppPackageName = builder.mAppPackageName;
        this.mSdkPackageName = builder.mSdkPackageName;
        this.mIsAdIdPermissionGranted = builder.mIsAdIdPermissionGranted;
    }

    private WebTriggerRegistrationRequestInternal(Parcel in) {
        Objects.requireNonNull(in);
        this.mTriggerRegistrationRequest = WebTriggerRegistrationRequest.CREATOR.createFromParcel(in);
        this.mAppPackageName = in.readString();
        this.mSdkPackageName = in.readString();
        this.mIsAdIdPermissionGranted = in.readBoolean();
    }

    public WebTriggerRegistrationRequest getTriggerRegistrationRequest() {
        return this.mTriggerRegistrationRequest;
    }

    public String getAppPackageName() {
        return this.mAppPackageName;
    }

    public String getSdkPackageName() {
        return this.mSdkPackageName;
    }

    public boolean isAdIdPermissionGranted() {
        return this.mIsAdIdPermissionGranted;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof WebTriggerRegistrationRequestInternal)) {
            return false;
        }
        WebTriggerRegistrationRequestInternal that = (WebTriggerRegistrationRequestInternal) o;
        return Objects.equals(this.mTriggerRegistrationRequest, that.mTriggerRegistrationRequest) && Objects.equals(this.mAppPackageName, that.mAppPackageName) && Objects.equals(this.mSdkPackageName, that.mSdkPackageName) && Objects.equals(Boolean.valueOf(this.mIsAdIdPermissionGranted), Boolean.valueOf(that.mIsAdIdPermissionGranted));
    }

    public int hashCode() {
        return Objects.hash(this.mTriggerRegistrationRequest, this.mAppPackageName, this.mSdkPackageName, Boolean.valueOf(this.mIsAdIdPermissionGranted));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        Objects.requireNonNull(out);
        this.mTriggerRegistrationRequest.writeToParcel(out, flags);
        out.writeString(this.mAppPackageName);
        out.writeString(this.mSdkPackageName);
        out.writeBoolean(this.mIsAdIdPermissionGranted);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private final String mAppPackageName;
        private boolean mIsAdIdPermissionGranted;
        private final String mSdkPackageName;
        private final WebTriggerRegistrationRequest mTriggerRegistrationRequest;

        public Builder(WebTriggerRegistrationRequest triggerRegistrationRequest, String appPackageName, String sdkPackageName) {
            Objects.requireNonNull(triggerRegistrationRequest);
            Objects.requireNonNull(appPackageName);
            Objects.requireNonNull(sdkPackageName);
            this.mTriggerRegistrationRequest = triggerRegistrationRequest;
            this.mAppPackageName = appPackageName;
            this.mSdkPackageName = sdkPackageName;
        }

        public WebTriggerRegistrationRequestInternal build() {
            return new WebTriggerRegistrationRequestInternal(this);
        }

        public Builder setAdIdPermissionGranted(boolean isAdIdPermissionGranted) {
            this.mIsAdIdPermissionGranted = isAdIdPermissionGranted;
            return this;
        }
    }
}

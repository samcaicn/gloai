package android.adservices.measurement;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public class WebSourceRegistrationRequestInternal implements Parcelable {
    public static final Parcelable.Creator<WebSourceRegistrationRequestInternal> CREATOR = new Parcelable.Creator<WebSourceRegistrationRequestInternal>() { // from class: android.adservices.measurement.WebSourceRegistrationRequestInternal.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public WebSourceRegistrationRequestInternal createFromParcel(Parcel in) {
            return new WebSourceRegistrationRequestInternal(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public WebSourceRegistrationRequestInternal[] newArray(int size) {
            return new WebSourceRegistrationRequestInternal[size];
        }
    };
    private final String mAppPackageName;
    private final boolean mIsAdIdPermissionGranted;
    private final long mRequestTime;
    private final String mSdkPackageName;
    private final WebSourceRegistrationRequest mSourceRegistrationRequest;

    private WebSourceRegistrationRequestInternal(Builder builder) {
        this.mSourceRegistrationRequest = builder.mSourceRegistrationRequest;
        this.mAppPackageName = builder.mAppPackageName;
        this.mSdkPackageName = builder.mSdkPackageName;
        this.mRequestTime = builder.mRequestTime;
        this.mIsAdIdPermissionGranted = builder.mIsAdIdPermissionGranted;
    }

    private WebSourceRegistrationRequestInternal(Parcel in) {
        Objects.requireNonNull(in);
        this.mSourceRegistrationRequest = WebSourceRegistrationRequest.CREATOR.createFromParcel(in);
        this.mAppPackageName = in.readString();
        this.mSdkPackageName = in.readString();
        this.mRequestTime = in.readLong();
        this.mIsAdIdPermissionGranted = in.readBoolean();
    }

    public WebSourceRegistrationRequest getSourceRegistrationRequest() {
        return this.mSourceRegistrationRequest;
    }

    public String getAppPackageName() {
        return this.mAppPackageName;
    }

    public String getSdkPackageName() {
        return this.mSdkPackageName;
    }

    public long getRequestTime() {
        return this.mRequestTime;
    }

    public boolean isAdIdPermissionGranted() {
        return this.mIsAdIdPermissionGranted;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof WebSourceRegistrationRequestInternal)) {
            return false;
        }
        WebSourceRegistrationRequestInternal that = (WebSourceRegistrationRequestInternal) o;
        return Objects.equals(this.mSourceRegistrationRequest, that.mSourceRegistrationRequest) && Objects.equals(this.mAppPackageName, that.mAppPackageName) && Objects.equals(this.mSdkPackageName, that.mSdkPackageName) && this.mRequestTime == that.mRequestTime && this.mIsAdIdPermissionGranted == that.mIsAdIdPermissionGranted;
    }

    public int hashCode() {
        return Objects.hash(this.mSourceRegistrationRequest, this.mAppPackageName, this.mSdkPackageName, Boolean.valueOf(this.mIsAdIdPermissionGranted));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        Objects.requireNonNull(out);
        this.mSourceRegistrationRequest.writeToParcel(out, flags);
        out.writeString(this.mAppPackageName);
        out.writeString(this.mSdkPackageName);
        out.writeLong(this.mRequestTime);
        out.writeBoolean(this.mIsAdIdPermissionGranted);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private final String mAppPackageName;
        private boolean mIsAdIdPermissionGranted;
        private final long mRequestTime;
        private final String mSdkPackageName;
        private final WebSourceRegistrationRequest mSourceRegistrationRequest;

        public Builder(WebSourceRegistrationRequest sourceRegistrationRequest, String appPackageName, String sdkPackageName, long requestTime) {
            Objects.requireNonNull(sourceRegistrationRequest);
            Objects.requireNonNull(appPackageName);
            Objects.requireNonNull(sdkPackageName);
            this.mSourceRegistrationRequest = sourceRegistrationRequest;
            this.mAppPackageName = appPackageName;
            this.mSdkPackageName = sdkPackageName;
            this.mRequestTime = requestTime;
        }

        public WebSourceRegistrationRequestInternal build() {
            return new WebSourceRegistrationRequestInternal(this);
        }

        public Builder setAdIdPermissionGranted(boolean isAdIdPermissionGranted) {
            this.mIsAdIdPermissionGranted = isAdIdPermissionGranted;
            return this;
        }
    }
}

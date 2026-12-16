package android.adservices.measurement;

import android.adservices.adselection.ReportInteractionInput$$ExternalSyntheticLambda1;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.adservices.AdServicesParcelableUtil;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public class SourceRegistrationRequestInternal implements Parcelable {
    public static final Parcelable.Creator<SourceRegistrationRequestInternal> CREATOR = new Parcelable.Creator<SourceRegistrationRequestInternal>() { // from class: android.adservices.measurement.SourceRegistrationRequestInternal.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SourceRegistrationRequestInternal createFromParcel(Parcel in) {
            return new SourceRegistrationRequestInternal(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SourceRegistrationRequestInternal[] newArray(int size) {
            return new SourceRegistrationRequestInternal[size];
        }
    };
    private final String mAdIdValue;
    private final String mAppPackageName;
    private final long mBootRelativeRequestTime;
    private final String mSdkPackageName;
    private final SourceRegistrationRequest mSourceRegistrationRequest;

    private SourceRegistrationRequestInternal(Builder builder) {
        this.mSourceRegistrationRequest = builder.mRegistrationRequest;
        this.mAppPackageName = builder.mAppPackageName;
        this.mSdkPackageName = builder.mSdkPackageName;
        this.mBootRelativeRequestTime = builder.mBootRelativeRequestTime;
        this.mAdIdValue = builder.mAdIdValue;
    }

    private SourceRegistrationRequestInternal(Parcel in) {
        Objects.requireNonNull(in);
        this.mSourceRegistrationRequest = SourceRegistrationRequest.CREATOR.createFromParcel(in);
        this.mAppPackageName = in.readString();
        this.mSdkPackageName = in.readString();
        this.mBootRelativeRequestTime = in.readLong();
        this.mAdIdValue = (String) AdServicesParcelableUtil.readNullableFromParcel(in, new AdServicesParcelableUtil.ParcelReader() { // from class: android.adservices.measurement.SourceRegistrationRequestInternal$$ExternalSyntheticLambda0
            @Override // com.android.adservices.AdServicesParcelableUtil.ParcelReader
            public final Object read(Parcel parcel) {
                return parcel.readString();
            }
        });
    }

    public SourceRegistrationRequest getSourceRegistrationRequest() {
        return this.mSourceRegistrationRequest;
    }

    public String getAppPackageName() {
        return this.mAppPackageName;
    }

    public String getSdkPackageName() {
        return this.mSdkPackageName;
    }

    public long getBootRelativeRequestTime() {
        return this.mBootRelativeRequestTime;
    }

    public String getAdIdValue() {
        return this.mAdIdValue;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SourceRegistrationRequestInternal)) {
            return false;
        }
        SourceRegistrationRequestInternal that = (SourceRegistrationRequestInternal) o;
        return Objects.equals(this.mSourceRegistrationRequest, that.mSourceRegistrationRequest) && Objects.equals(this.mAppPackageName, that.mAppPackageName) && Objects.equals(this.mSdkPackageName, that.mSdkPackageName) && this.mBootRelativeRequestTime == that.mBootRelativeRequestTime && Objects.equals(this.mAdIdValue, that.mAdIdValue);
    }

    public int hashCode() {
        return Objects.hash(this.mSourceRegistrationRequest, this.mAppPackageName, this.mSdkPackageName, Long.valueOf(this.mBootRelativeRequestTime), this.mAdIdValue);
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
        out.writeLong(this.mBootRelativeRequestTime);
        AdServicesParcelableUtil.writeNullableToParcel(out, this.mAdIdValue, new ReportInteractionInput$$ExternalSyntheticLambda1());
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private String mAdIdValue;
        private final String mAppPackageName;
        private final long mBootRelativeRequestTime;
        private final SourceRegistrationRequest mRegistrationRequest;
        private final String mSdkPackageName;

        public Builder(SourceRegistrationRequest registrationRequest, String appPackageName, String sdkPackageName, long bootRelativeRequestTime) {
            Objects.requireNonNull(registrationRequest);
            Objects.requireNonNull(appPackageName);
            Objects.requireNonNull(sdkPackageName);
            this.mRegistrationRequest = registrationRequest;
            this.mAppPackageName = appPackageName;
            this.mSdkPackageName = sdkPackageName;
            this.mBootRelativeRequestTime = bootRelativeRequestTime;
        }

        public SourceRegistrationRequestInternal build() {
            return new SourceRegistrationRequestInternal(this);
        }

        public Builder setAdIdValue(String adIdValue) {
            this.mAdIdValue = adIdValue;
            return this;
        }
    }
}

package android.adservices.common;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class GetAdServicesCommonStatesParams implements Parcelable {
    public static final Parcelable.Creator<GetAdServicesCommonStatesParams> CREATOR = new Parcelable.Creator<GetAdServicesCommonStatesParams>() { // from class: android.adservices.common.GetAdServicesCommonStatesParams.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GetAdServicesCommonStatesParams createFromParcel(Parcel in) {
            return new GetAdServicesCommonStatesParams(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GetAdServicesCommonStatesParams[] newArray(int size) {
            return new GetAdServicesCommonStatesParams[size];
        }
    };
    private final String mAppPackageName;
    private final String mSdkPackageName;

    private GetAdServicesCommonStatesParams(String sdkPackageName, String appPackageName) {
        this.mSdkPackageName = sdkPackageName;
        this.mAppPackageName = appPackageName;
    }

    private GetAdServicesCommonStatesParams(Parcel in) {
        this.mSdkPackageName = in.readString();
        this.mAppPackageName = in.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeString(this.mSdkPackageName);
        out.writeString(this.mAppPackageName);
    }

    public String getSdkPackageName() {
        return this.mSdkPackageName;
    }

    public String getAppPackageName() {
        return this.mAppPackageName;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private String mAppPackageName;
        private String mSdkPackageName;

        public Builder(String appPackageName, String sdkPackageName) {
            this.mAppPackageName = appPackageName;
            this.mSdkPackageName = sdkPackageName;
        }

        public Builder setSdkPackageName(String sdkPackageName) {
            this.mSdkPackageName = sdkPackageName;
            return this;
        }

        public Builder setAppPackageName(String appPackageName) {
            this.mAppPackageName = appPackageName;
            return this;
        }

        public GetAdServicesCommonStatesParams build() {
            if (this.mAppPackageName == null || this.mAppPackageName.isEmpty()) {
                throw new IllegalArgumentException("App PackageName must not be empty or null");
            }
            return new GetAdServicesCommonStatesParams(this.mSdkPackageName, this.mAppPackageName);
        }
    }
}

package android.adservices.adid;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class GetAdIdParam implements Parcelable {
    public static final Parcelable.Creator<GetAdIdParam> CREATOR = new Parcelable.Creator<GetAdIdParam>() { // from class: android.adservices.adid.GetAdIdParam.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GetAdIdParam createFromParcel(Parcel in) {
            return new GetAdIdParam(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GetAdIdParam[] newArray(int size) {
            return new GetAdIdParam[size];
        }
    };
    private final String mAppPackageName;
    private final String mSdkPackageName;

    private GetAdIdParam(String sdkPackageName, String appPackageName) {
        this.mSdkPackageName = sdkPackageName;
        this.mAppPackageName = appPackageName;
    }

    private GetAdIdParam(Parcel in) {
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

        public Builder setSdkPackageName(String sdkPackageName) {
            this.mSdkPackageName = sdkPackageName;
            return this;
        }

        public Builder setAppPackageName(String appPackageName) {
            this.mAppPackageName = appPackageName;
            return this;
        }

        public GetAdIdParam build() {
            if (this.mSdkPackageName == null) {
                this.mSdkPackageName = "";
            }
            if (this.mAppPackageName == null || this.mAppPackageName.isEmpty()) {
                throw new IllegalArgumentException("App PackageName must not be empty or null");
            }
            return new GetAdIdParam(this.mSdkPackageName, this.mAppPackageName);
        }
    }
}

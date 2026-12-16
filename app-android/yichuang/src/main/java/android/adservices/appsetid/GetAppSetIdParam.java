package android.adservices.appsetid;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class GetAppSetIdParam implements Parcelable {
    public static final Parcelable.Creator<GetAppSetIdParam> CREATOR = new Parcelable.Creator<GetAppSetIdParam>() { // from class: android.adservices.appsetid.GetAppSetIdParam.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GetAppSetIdParam createFromParcel(Parcel in) {
            return new GetAppSetIdParam(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GetAppSetIdParam[] newArray(int size) {
            return new GetAppSetIdParam[size];
        }
    };
    private final String mAppPackageName;
    private final String mSdkPackageName;

    private GetAppSetIdParam(String sdkPackageName, String appPackageName) {
        this.mSdkPackageName = sdkPackageName;
        this.mAppPackageName = appPackageName;
    }

    private GetAppSetIdParam(Parcel in) {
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

        public GetAppSetIdParam build() {
            if (this.mSdkPackageName == null) {
                this.mSdkPackageName = "";
            }
            if (this.mAppPackageName == null || this.mAppPackageName.isEmpty()) {
                throw new IllegalArgumentException("App PackageName must not be empty or null");
            }
            return new GetAppSetIdParam(this.mSdkPackageName, this.mAppPackageName);
        }
    }
}

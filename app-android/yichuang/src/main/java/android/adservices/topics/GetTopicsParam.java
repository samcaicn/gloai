package android.adservices.topics;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class GetTopicsParam implements Parcelable {
    public static final Parcelable.Creator<GetTopicsParam> CREATOR = new Parcelable.Creator<GetTopicsParam>() { // from class: android.adservices.topics.GetTopicsParam.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GetTopicsParam createFromParcel(Parcel in) {
            return new GetTopicsParam(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GetTopicsParam[] newArray(int size) {
            return new GetTopicsParam[size];
        }
    };
    private final String mAppPackageName;
    private final boolean mRecordObservation;
    private final String mSdkName;
    private final String mSdkPackageName;

    private GetTopicsParam(String sdkName, String sdkPackageName, String appPackageName, boolean recordObservation) {
        this.mSdkName = sdkName;
        this.mSdkPackageName = sdkPackageName;
        this.mAppPackageName = appPackageName;
        this.mRecordObservation = recordObservation;
    }

    private GetTopicsParam(Parcel in) {
        this.mSdkName = in.readString();
        this.mSdkPackageName = in.readString();
        this.mAppPackageName = in.readString();
        this.mRecordObservation = in.readBoolean();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeString(this.mSdkName);
        out.writeString(this.mSdkPackageName);
        out.writeString(this.mAppPackageName);
        out.writeBoolean(this.mRecordObservation);
    }

    public String getSdkName() {
        return this.mSdkName;
    }

    public String getSdkPackageName() {
        return this.mSdkPackageName;
    }

    public String getAppPackageName() {
        return this.mAppPackageName;
    }

    public boolean shouldRecordObservation() {
        return this.mRecordObservation;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private String mAppPackageName;
        private boolean mRecordObservation = true;
        private String mSdkName;
        private String mSdkPackageName;

        public Builder setSdkName(String sdkName) {
            this.mSdkName = sdkName;
            return this;
        }

        public Builder setSdkPackageName(String sdkPackageName) {
            this.mSdkPackageName = sdkPackageName;
            return this;
        }

        public Builder setAppPackageName(String appPackageName) {
            this.mAppPackageName = appPackageName;
            return this;
        }

        public Builder setShouldRecordObservation(boolean recordObservation) {
            this.mRecordObservation = recordObservation;
            return this;
        }

        public GetTopicsParam build() {
            if (this.mSdkName == null) {
                this.mSdkName = "";
            }
            if (this.mSdkPackageName == null) {
                this.mSdkPackageName = "";
            }
            if (this.mAppPackageName == null || this.mAppPackageName.isEmpty()) {
                throw new IllegalArgumentException("App PackageName must not be empty or null");
            }
            return new GetTopicsParam(this.mSdkName, this.mSdkPackageName, this.mAppPackageName, this.mRecordObservation);
        }
    }
}

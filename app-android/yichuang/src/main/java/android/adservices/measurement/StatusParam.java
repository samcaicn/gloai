package android.adservices.measurement;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class StatusParam implements Parcelable {
    public static final Parcelable.Creator<StatusParam> CREATOR = new Parcelable.Creator<StatusParam>() { // from class: android.adservices.measurement.StatusParam.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public StatusParam createFromParcel(Parcel in) {
            return new StatusParam(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public StatusParam[] newArray(int size) {
            return new StatusParam[size];
        }
    };
    private final String mAppPackageName;
    private final String mSdkPackageName;

    private StatusParam(Builder builder) {
        this.mAppPackageName = builder.mAppPackageName;
        this.mSdkPackageName = builder.mSdkPackageName;
    }

    private StatusParam(Parcel in) {
        this.mAppPackageName = in.readString();
        this.mSdkPackageName = in.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        Objects.requireNonNull(out);
        out.writeString(this.mAppPackageName);
        out.writeString(this.mSdkPackageName);
    }

    public String getAppPackageName() {
        return this.mAppPackageName;
    }

    public String getSdkPackageName() {
        return this.mSdkPackageName;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private final String mAppPackageName;
        private final String mSdkPackageName;

        public Builder(String appPackageName, String sdkPackageName) {
            Objects.requireNonNull(appPackageName);
            Objects.requireNonNull(sdkPackageName);
            this.mAppPackageName = appPackageName;
            this.mSdkPackageName = sdkPackageName;
        }

        public StatusParam build() {
            return new StatusParam(this);
        }
    }
}

package android.adservices.common;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class IsAdServicesEnabledResult implements Parcelable {
    public static final Parcelable.Creator<IsAdServicesEnabledResult> CREATOR = new Parcelable.Creator<IsAdServicesEnabledResult>() { // from class: android.adservices.common.IsAdServicesEnabledResult.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public IsAdServicesEnabledResult createFromParcel(Parcel in) {
            return new IsAdServicesEnabledResult(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public IsAdServicesEnabledResult[] newArray(int size) {
            return new IsAdServicesEnabledResult[size];
        }
    };
    private final boolean mAdServicesEnabled;
    private final String mErrorMessage;

    private IsAdServicesEnabledResult(String errorMessage, boolean enabled) {
        this.mErrorMessage = errorMessage;
        this.mAdServicesEnabled = enabled;
    }

    private IsAdServicesEnabledResult(Parcel in) {
        this.mErrorMessage = in.readString();
        this.mAdServicesEnabled = in.readBoolean();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeString(this.mErrorMessage);
        out.writeBoolean(this.mAdServicesEnabled);
    }

    public String getErrorMessage() {
        return this.mErrorMessage;
    }

    public boolean getAdServicesEnabled() {
        return this.mAdServicesEnabled;
    }

    public String toString() {
        return "GetAdserviceStatusResult{, mErrorMessage='" + this.mErrorMessage + ", mAdservicesEnabled=" + this.mAdServicesEnabled + '}';
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof IsAdServicesEnabledResult)) {
            return false;
        }
        IsAdServicesEnabledResult that = (IsAdServicesEnabledResult) o;
        return Objects.equals(this.mErrorMessage, that.mErrorMessage) && this.mAdServicesEnabled == that.mAdServicesEnabled;
    }

    public int hashCode() {
        return Objects.hash(this.mErrorMessage, Boolean.valueOf(this.mAdServicesEnabled));
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private boolean mAdServicesEnabled;
        private String mErrorMessage;

        public Builder setErrorMessage(String errorMessage) {
            this.mErrorMessage = errorMessage;
            return this;
        }

        public Builder setAdServicesEnabled(boolean adServicesEnabled) {
            this.mAdServicesEnabled = adServicesEnabled;
            return this;
        }

        public IsAdServicesEnabledResult build() {
            return new IsAdServicesEnabledResult(this.mErrorMessage, this.mAdServicesEnabled);
        }
    }
}

package android.adservices.common;

import android.annotation.SystemApi;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class UpdateAdIdRequest implements Parcelable {
    public static final Parcelable.Creator<UpdateAdIdRequest> CREATOR = new Parcelable.Creator<UpdateAdIdRequest>() { // from class: android.adservices.common.UpdateAdIdRequest.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UpdateAdIdRequest createFromParcel(Parcel in) {
            Objects.requireNonNull(in);
            return new UpdateAdIdRequest(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UpdateAdIdRequest[] newArray(int size) {
            return new UpdateAdIdRequest[size];
        }
    };
    private final String mAdId;
    private final boolean mLimitAdTrackingEnabled;

    private UpdateAdIdRequest(String adId, boolean isLimitAdTrackingEnabled) {
        this.mAdId = (String) Objects.requireNonNull(adId);
        this.mLimitAdTrackingEnabled = isLimitAdTrackingEnabled;
    }

    private UpdateAdIdRequest(Parcel in) {
        this(in.readString(), in.readBoolean());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        Objects.requireNonNull(out);
        out.writeString(this.mAdId);
        out.writeBoolean(this.mLimitAdTrackingEnabled);
    }

    public String getAdId() {
        return this.mAdId;
    }

    public boolean isLimitAdTrackingEnabled() {
        return this.mLimitAdTrackingEnabled;
    }

    public String toString() {
        return "UpdateAdIdRequest{mAdId=" + this.mAdId + ", mLimitAdTrackingEnabled=" + this.mLimitAdTrackingEnabled + '}';
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof UpdateAdIdRequest)) {
            return false;
        }
        UpdateAdIdRequest that = (UpdateAdIdRequest) o;
        return Objects.equals(this.mAdId, that.mAdId) && this.mLimitAdTrackingEnabled == that.mLimitAdTrackingEnabled;
    }

    public int hashCode() {
        return Objects.hash(this.mAdId, Boolean.valueOf(this.mLimitAdTrackingEnabled));
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private final String mAdId;
        private boolean mLimitAdTrackingEnabled;

        public Builder(String adId) {
            this.mAdId = (String) Objects.requireNonNull(adId);
        }

        public Builder setLimitAdTrackingEnabled(boolean isLimitAdTrackingEnabled) {
            this.mLimitAdTrackingEnabled = isLimitAdTrackingEnabled;
            return this;
        }

        public UpdateAdIdRequest build() {
            return new UpdateAdIdRequest(this.mAdId, this.mLimitAdTrackingEnabled);
        }
    }
}

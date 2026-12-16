package android.adservices.adid;

import android.adservices.common.AdServicesResponse;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class GetAdIdResult extends AdServicesResponse {
    public static final Parcelable.Creator<GetAdIdResult> CREATOR = new Parcelable.Creator<GetAdIdResult>() { // from class: android.adservices.adid.GetAdIdResult.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GetAdIdResult createFromParcel(Parcel in) {
            Objects.requireNonNull(in);
            return new GetAdIdResult(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GetAdIdResult[] newArray(int size) {
            return new GetAdIdResult[size];
        }
    };
    private final String mAdId;
    private final boolean mLimitAdTrackingEnabled;

    private GetAdIdResult(int resultCode, String errorMessage, String adId, boolean isLimitAdTrackingEnabled) {
        super(resultCode, errorMessage);
        this.mAdId = adId;
        this.mLimitAdTrackingEnabled = isLimitAdTrackingEnabled;
    }

    private GetAdIdResult(Parcel in) {
        super(in);
        Objects.requireNonNull(in);
        this.mAdId = in.readString();
        this.mLimitAdTrackingEnabled = in.readBoolean();
    }

    @Override // android.adservices.common.AdServicesResponse, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.adservices.common.AdServicesResponse, android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeInt(this.mStatusCode);
        out.writeString(this.mErrorMessage);
        out.writeString(this.mAdId);
        out.writeBoolean(this.mLimitAdTrackingEnabled);
    }

    @Override // android.adservices.common.AdServicesResponse
    public String getErrorMessage() {
        return this.mErrorMessage;
    }

    public String getAdId() {
        return this.mAdId;
    }

    public boolean isLatEnabled() {
        return this.mLimitAdTrackingEnabled;
    }

    public String toString() {
        return "GetAdIdResult{mResultCode=" + this.mStatusCode + ", mErrorMessage='" + this.mErrorMessage + "', mAdId=" + this.mAdId + ", mLimitAdTrackingEnabled=" + this.mLimitAdTrackingEnabled + '}';
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof GetAdIdResult)) {
            return false;
        }
        GetAdIdResult that = (GetAdIdResult) o;
        return this.mStatusCode == that.mStatusCode && Objects.equals(this.mErrorMessage, that.mErrorMessage) && Objects.equals(this.mAdId, that.mAdId) && this.mLimitAdTrackingEnabled == that.mLimitAdTrackingEnabled;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mStatusCode), this.mErrorMessage, this.mAdId, Boolean.valueOf(this.mLimitAdTrackingEnabled));
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private String mAdId;
        private String mErrorMessage;
        private boolean mLimitAdTrackingEnabled;
        private int mStatusCode;

        public Builder setStatusCode(int statusCode) {
            this.mStatusCode = statusCode;
            return this;
        }

        public Builder setErrorMessage(String errorMessage) {
            this.mErrorMessage = errorMessage;
            return this;
        }

        public Builder setAdId(String adId) {
            this.mAdId = adId;
            return this;
        }

        public Builder setLatEnabled(boolean isLimitAdTrackingEnabled) {
            this.mLimitAdTrackingEnabled = isLimitAdTrackingEnabled;
            return this;
        }

        public GetAdIdResult build() {
            if (this.mAdId == null) {
                throw new IllegalArgumentException("adId is null");
            }
            return new GetAdIdResult(this.mStatusCode, this.mErrorMessage, this.mAdId, this.mLimitAdTrackingEnabled);
        }
    }
}

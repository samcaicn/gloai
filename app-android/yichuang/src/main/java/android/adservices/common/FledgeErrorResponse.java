package android.adservices.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.android.internal.util.Preconditions;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class FledgeErrorResponse extends AdServicesResponse {
    public static final Parcelable.Creator<FledgeErrorResponse> CREATOR = new Parcelable.Creator<FledgeErrorResponse>() { // from class: android.adservices.common.FledgeErrorResponse.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FledgeErrorResponse createFromParcel(Parcel in) {
            Objects.requireNonNull(in);
            return new FledgeErrorResponse(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FledgeErrorResponse[] newArray(int size) {
            return new FledgeErrorResponse[size];
        }
    };

    private FledgeErrorResponse(int statusCode, String errorMessage) {
        super(statusCode, errorMessage);
    }

    private FledgeErrorResponse(Parcel in) {
        super(in);
    }

    @Override // android.adservices.common.AdServicesResponse, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.adservices.common.AdServicesResponse, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Objects.requireNonNull(dest);
        dest.writeInt(this.mStatusCode);
        dest.writeString(this.mErrorMessage);
    }

    public String toString() {
        return "FledgeErrorResponse{mStatusCode=" + this.mStatusCode + ", mErrorMessage='" + this.mErrorMessage + "'}";
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private String mErrorMessage;
        private int mStatusCode = -1;

        public Builder setStatusCode(int statusCode) {
            this.mStatusCode = statusCode;
            return this;
        }

        public Builder setErrorMessage(String errorMessage) {
            this.mErrorMessage = errorMessage;
            return this;
        }

        public FledgeErrorResponse build() {
            Preconditions.checkArgument(this.mStatusCode != -1, "Status code has not been set!");
            return new FledgeErrorResponse(this.mStatusCode, this.mErrorMessage);
        }
    }
}

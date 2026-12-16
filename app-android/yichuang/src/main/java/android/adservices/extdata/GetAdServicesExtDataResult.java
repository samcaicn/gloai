package android.adservices.extdata;

import android.adservices.common.AdServicesResponse;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class GetAdServicesExtDataResult extends AdServicesResponse {
    public static final Parcelable.Creator<GetAdServicesExtDataResult> CREATOR = new Parcelable.Creator<GetAdServicesExtDataResult>() { // from class: android.adservices.extdata.GetAdServicesExtDataResult.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GetAdServicesExtDataResult createFromParcel(Parcel in) {
            Objects.requireNonNull(in);
            return new GetAdServicesExtDataResult(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GetAdServicesExtDataResult[] newArray(int size) {
            return new GetAdServicesExtDataResult[size];
        }
    };
    private final AdServicesExtDataParams mAdServicesExtDataParams;

    private GetAdServicesExtDataResult(int resultCode, String errorMessage, AdServicesExtDataParams adServicesExtDataParams) {
        super(resultCode, errorMessage);
        this.mAdServicesExtDataParams = (AdServicesExtDataParams) Objects.requireNonNull(adServicesExtDataParams);
    }

    private GetAdServicesExtDataResult(Parcel in) {
        super(in);
        Objects.requireNonNull(in);
        this.mAdServicesExtDataParams = (AdServicesExtDataParams) in.readParcelable(AdServicesExtDataParams.class.getClassLoader());
    }

    @Override // android.adservices.common.AdServicesResponse, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.adservices.common.AdServicesResponse, android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeInt(this.mStatusCode);
        out.writeString(this.mErrorMessage);
        out.writeParcelable(this.mAdServicesExtDataParams, flags);
    }

    @Override // android.adservices.common.AdServicesResponse
    public String getErrorMessage() {
        return this.mErrorMessage;
    }

    public AdServicesExtDataParams getAdServicesExtDataParams() {
        return this.mAdServicesExtDataParams;
    }

    public String toString() {
        return String.format("GetAdServicesExtIntDataResult{mResultCode=%d, mErrorMessage=%s, mAdServicesExtDataParams=%s}", Integer.valueOf(this.mStatusCode), this.mErrorMessage, this.mAdServicesExtDataParams.toString());
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private AdServicesExtDataParams mAdServicesExtDataParams;
        private String mErrorMessage;
        private int mStatusCode;

        public Builder setStatusCode(int statusCode) {
            this.mStatusCode = statusCode;
            return this;
        }

        public Builder setErrorMessage(String errorMessage) {
            this.mErrorMessage = errorMessage;
            return this;
        }

        public Builder setAdServicesExtDataParams(AdServicesExtDataParams adServicesExtDataParams) {
            this.mAdServicesExtDataParams = adServicesExtDataParams;
            return this;
        }

        public GetAdServicesExtDataResult build() {
            if (this.mAdServicesExtDataParams == null) {
                throw new IllegalArgumentException("AdServicesExtDataParams is null");
            }
            return new GetAdServicesExtDataResult(this.mStatusCode, this.mErrorMessage, this.mAdServicesExtDataParams);
        }
    }
}

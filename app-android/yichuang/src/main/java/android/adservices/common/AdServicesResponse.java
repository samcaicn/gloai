package android.adservices.common;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public class AdServicesResponse implements Parcelable {
    public static final Parcelable.Creator<AdServicesResponse> CREATOR = new Parcelable.Creator<AdServicesResponse>() { // from class: android.adservices.common.AdServicesResponse.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdServicesResponse createFromParcel(Parcel in) {
            Objects.requireNonNull(in);
            return new AdServicesResponse(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdServicesResponse[] newArray(int size) {
            return new AdServicesResponse[size];
        }
    };
    protected final String mErrorMessage;
    protected final int mStatusCode;

    protected AdServicesResponse(Builder builder) {
        this.mStatusCode = builder.mStatusCode;
        this.mErrorMessage = builder.mErrorMessage;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AdServicesResponse(Parcel in) {
        Objects.requireNonNull(in);
        this.mStatusCode = in.readInt();
        this.mErrorMessage = in.readString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AdServicesResponse(int statusCode, String errorMessage) {
        this.mStatusCode = statusCode;
        this.mErrorMessage = errorMessage;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Objects.requireNonNull(dest);
        dest.writeInt(this.mStatusCode);
        dest.writeString(this.mErrorMessage);
    }

    public int getStatusCode() {
        return this.mStatusCode;
    }

    public boolean isSuccess() {
        return getStatusCode() == 0;
    }

    public String getErrorMessage() {
        return this.mErrorMessage;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private String mErrorMessage;
        private int mStatusCode = 0;

        public Builder setStatusCode(int statusCode) {
            this.mStatusCode = statusCode;
            return this;
        }

        public Builder setErrorMessage(String errorMessage) {
            this.mErrorMessage = errorMessage;
            return this;
        }

        public AdServicesResponse build() {
            return new AdServicesResponse(this);
        }
    }
}

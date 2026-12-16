package android.adservices.common;

import android.annotation.SystemApi;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.internal.util.Preconditions;
import java.util.Objects;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class EnableAdServicesResponse implements Parcelable {
    public static final Parcelable.Creator<EnableAdServicesResponse> CREATOR = new Parcelable.Creator<EnableAdServicesResponse>() { // from class: android.adservices.common.EnableAdServicesResponse.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EnableAdServicesResponse createFromParcel(Parcel in) {
            Objects.requireNonNull(in);
            return new EnableAdServicesResponse(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EnableAdServicesResponse[] newArray(int size) {
            return new EnableAdServicesResponse[size];
        }
    };
    private String mErrorMessage;
    private boolean mIsApiEnabled;
    private boolean mIsSuccess;
    private int mStatusCode;

    private EnableAdServicesResponse(int statusCode, String errorMessage, boolean isSuccess, boolean isApiEnabled) {
        this.mStatusCode = statusCode;
        this.mErrorMessage = errorMessage;
        this.mIsSuccess = isSuccess;
        this.mIsApiEnabled = isApiEnabled;
    }

    private EnableAdServicesResponse(Parcel in) {
        this.mStatusCode = in.readInt();
        this.mErrorMessage = in.readString();
        this.mIsSuccess = in.readBoolean();
        this.mIsApiEnabled = in.readBoolean();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getStatusCode() {
        return this.mStatusCode;
    }

    public boolean isSuccess() {
        return this.mIsSuccess;
    }

    public boolean isApiEnabled() {
        return this.mIsApiEnabled;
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
        dest.writeBoolean(this.mIsSuccess);
        dest.writeBoolean(this.mIsApiEnabled);
    }

    public String toString() {
        return "EnableAdServicesResponse{mStatusCode=" + this.mStatusCode + ", mErrorMessage=" + this.mErrorMessage + ", mIsSuccess=" + this.mIsSuccess + ", mIsApiEnabled=" + this.mIsApiEnabled + "'}";
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private String mErrorMessage;
        private boolean mIsApiEnabled;
        private boolean mIsSuccess;
        private int mStatusCode = -1;

        public Builder setStatusCode(int statusCode) {
            this.mStatusCode = statusCode;
            return this;
        }

        public Builder setErrorMessage(String errorMessage) {
            this.mErrorMessage = errorMessage;
            return this;
        }

        public Builder setSuccess(boolean isSuccess) {
            this.mIsSuccess = isSuccess;
            return this;
        }

        public Builder setApiEnabled(boolean isApiEnabled) {
            this.mIsApiEnabled = isApiEnabled;
            return this;
        }

        public EnableAdServicesResponse build() {
            Preconditions.checkArgument(this.mStatusCode != -1, "Status code has not been set!");
            return new EnableAdServicesResponse(this.mStatusCode, this.mErrorMessage, this.mIsSuccess, this.mIsApiEnabled);
        }
    }
}
